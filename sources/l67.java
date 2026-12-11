// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class l67 implements y57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final b67 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public gbb n;
    public gbb o;
    public ye9 p;
    public ao4 q;
    public TLRPC.TL_chatInviteImporter r;
    public k67 s;
    public String t;
    public c67 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final e67 f = new e67(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final c67 C = new c67(this, (byte) 0);
    public final pq2 D = new pq2(this, 25);

    public l67(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ve2.U(currentAccount, j);
        this.l = z;
        this.i = b67.a(currentAccount);
    }

    public static void k(View view, boolean z, boolean z2) {
        if (view != null) {
            boolean z3 = view.getVisibility() == 0;
            float f = z ? 1.0f : 0.0f;
            if (z == z3 && f == view.getAlpha()) {
                return;
            }
            if (!z2) {
                view.setVisibility(z ? 0 : 4);
                return;
            }
            if (z) {
                view.setAlpha(0.0f);
            }
            view.setVisibility(0);
            view.animate().alpha(f).setDuration(150L).start();
        }
    }

    public final gbb a() {
        if (this.n == null) {
            e eVar = this.g;
            gbb gbbVar = new gbb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = gbbVar;
            boolean z = this.a;
            gbbVar.d.setText(jh6.M0(z ? 2131747808 : 2131747857, null));
            this.n.e.setText(jh6.M0(z ? 2131747807 : 2131747856, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ao4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ao4 ao4Var = new ao4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ao4Var;
            ao4Var.setAlpha(0.0f);
            if (this.B) {
                hxb.h(jwb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(jwb.d6, jwb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final gbb c() {
        if (this.o == null) {
            e eVar = this.g;
            gbb gbbVar = new gbb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = gbbVar;
            if (this.B) {
                hxb.h(jwb.d6, eVar.getResourceProvider(), gbbVar);
            }
            this.o.d.setText(jh6.M0(2131747829, null));
            this.o.e.setText(jh6.M0(2131745463, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z) {
        TLRPC.User user = (TLRPC.User) this.d.get(tL_chatInviteImporter.user_id);
        if (user == null) {
            return;
        }
        TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = new TLRPC.TL_messages_hideChatJoinRequest();
        tL_messages_hideChatJoinRequest.approved = z;
        int i = this.k;
        tL_messages_hideChatJoinRequest.peer = li7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = li7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new ei2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) this.i.a.get(this.j);
            if (tL_messages_chatInviteImporters != null) {
                this.z = true;
                g(tL_messages_chatInviteImporters, null, true, true);
                z = false;
            }
        }
        am.f3(new cjc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            gbb gbbVar = this.n;
            if (gbbVar != null) {
                gbbVar.setVisibility(z3 ? 4 : 0);
            }
            gbb gbbVar2 = this.o;
            if (gbbVar2 != null) {
                gbbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            gbb gbbVar3 = this.n;
            if (gbbVar3 != null) {
                gbbVar3.setVisibility(4);
            }
            gbb gbbVar4 = this.o;
            if (gbbVar4 != null) {
                gbbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            gbb gbbVar5 = this.n;
            if (gbbVar5 != null) {
                gbbVar5.setVisibility(0);
            }
            gbb gbbVar6 = this.o;
            if (gbbVar6 != null) {
                gbbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().h(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<TLRPC.TL_chatInviteImporter> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < tL_messages_chatInviteImporters.users.size(); i2++) {
            TLRPC.User user = tL_messages_chatInviteImporters.users.get(i2);
            this.d.put(user.id, user);
        }
        ArrayList<TLRPC.TL_chatInviteImporter> arrayList3 = tL_messages_chatInviteImporters.importers;
        e67 e67Var = this.f;
        if (z) {
            e67Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        e67Var.r(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    l67 l67Var = e67Var.c;
                    ArrayList arrayList4 = l67Var.c;
                    i = 0;
                    boolean z11 = z3;
                    while (i < arrayList.size()) {
                        long j = arrayList.get(i).user_id;
                        int i3 = 0;
                        boolean z12 = z11;
                        while (true) {
                            if (i3 >= arrayList4.size()) {
                                z6 = z9;
                                z7 = z12;
                                break;
                            }
                            z6 = z9;
                            z7 = z12;
                            if (((TLRPC.TL_chatInviteImporter) arrayList4.get(i3)).user_id == j) {
                                arrayList.remove(i);
                                i--;
                                break;
                            } else {
                                i3++;
                                z9 = z6;
                                z12 = z7;
                            }
                        }
                        i++;
                        z9 = z6;
                        z11 = z7;
                    }
                    z4 = z9;
                    z5 = z11;
                    arrayList4.addAll(arrayList);
                    e67Var.p((arrayList4.size() + (!l67Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        e67Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            l67 l67Var2 = e67Var.c;
            ArrayList arrayList42 = l67Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            e67Var.p((arrayList42.size() + (!l67Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(tL_messages_chatInviteImporters.importers);
            if (this.l) {
                this.g.getActionBar().x().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                e67Var.i(e67Var.b() - 1);
            } else {
                e67Var.r(e67Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof z57) {
            if (this.y) {
                am.w1(this.g.getParentActivity().getCurrentFocus());
            }
            am.g3(new jn6((Object) this, view, (byte) 21), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        ye9 ye9Var = this.p;
        if (ye9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= ye9Var.getChildCount()) {
            return;
        }
        this.p.getChildAt(i).setEnabled(z);
    }

    public final void j(String str) {
        if (this.u != null) {
            Utilities.g.a(this.u);
            this.u = null;
        }
        if (this.v != 0) {
            ConnectionsManager.getInstance(this.k).cancelRequest(this.v, false);
            this.v = 0;
        }
        this.t = str;
        if (this.z && this.e.isEmpty()) {
            k(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        e67 e67Var = this.f;
        if (isEmpty) {
            e67Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            gbb gbbVar = this.o;
            if (gbbVar != null) {
                gbbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().x().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            e67Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            cr3 cr3Var = Utilities.g;
            c67 c67Var = new c67(this, (byte) 2);
            this.u = c67Var;
            cr3Var.c(c67Var, 300L);
        }
        if (str != null) {
            gbb gbbVar2 = this.n;
            if (gbbVar2 != null) {
                gbbVar2.setVisibility(4);
            }
            gbb gbbVar3 = this.o;
            if (gbbVar3 != null) {
                gbbVar3.setVisibility(4);
            }
        }
    }
}
