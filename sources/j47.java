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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public abstract class j47 implements w37 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final z37 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public z7b n;
    public z7b o;
    public tb9 p;
    public sm4 q;
    public TLRPC.TL_chatInviteImporter r;
    public i47 s;
    public String t;
    public a47 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final c47 f = new c47(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final a47 C = new a47(this, (byte) 0);
    public final tp2 D = new tp2(this, 24);

    public j47(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ae2.U(currentAccount, j);
        this.l = z;
        this.i = z37.a(currentAccount);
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

    public final z7b a() {
        if (this.n == null) {
            e eVar = this.g;
            z7b z7bVar = new z7b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = z7bVar;
            boolean z = this.a;
            z7bVar.d.setText(ve6.M0(z ? 2131747869 : 2131747918, null));
            this.n.e.setText(ve6.M0(z ? 2131747868 : 2131747917, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final sm4 b() {
        if (this.q == null) {
            e eVar = this.g;
            sm4 sm4Var = new sm4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = sm4Var;
            sm4Var.setAlpha(0.0f);
            if (this.B) {
                aub.h(ctb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(ctb.d6, ctb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final z7b c() {
        if (this.o == null) {
            e eVar = this.g;
            z7b z7bVar = new z7b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = z7bVar;
            if (this.B) {
                aub.h(ctb.d6, eVar.getResourceProvider(), z7bVar);
            }
            this.o.d.setText(ve6.M0(2131747890, null));
            this.o.e.setText(ve6.M0(2131745527, null));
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
        tL_messages_hideChatJoinRequest.peer = fg7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = fg7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new jh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        gl.d3(new agc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            z7b z7bVar = this.n;
            if (z7bVar != null) {
                z7bVar.setVisibility(z3 ? 4 : 0);
            }
            z7b z7bVar2 = this.o;
            if (z7bVar2 != null) {
                z7bVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            z7b z7bVar3 = this.n;
            if (z7bVar3 != null) {
                z7bVar3.setVisibility(4);
            }
            z7b z7bVar4 = this.o;
            if (z7bVar4 != null) {
                z7bVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            z7b z7bVar5 = this.n;
            if (z7bVar5 != null) {
                z7bVar5.setVisibility(0);
            }
            z7b z7bVar6 = this.o;
            if (z7bVar6 != null) {
                z7bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().x().i(true);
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
        c47 c47Var = this.f;
        if (z) {
            c47Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        c47Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    j47 j47Var = c47Var.c;
                    ArrayList arrayList4 = j47Var.c;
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
                    c47Var.p((arrayList4.size() + (!j47Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        c47Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            j47 j47Var2 = c47Var.c;
            ArrayList arrayList42 = j47Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            c47Var.p((arrayList42.size() + (!j47Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().x().j(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                c47Var.i(c47Var.b() - 1);
            } else {
                c47Var.s(c47Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof x37) {
            if (this.y) {
                gl.u1(this.g.getParentActivity().getCurrentFocus());
            }
            gl.e3(new tq6((Object) this, view, (byte) 16), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        tb9 tb9Var = this.p;
        if (tb9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= tb9Var.getChildCount()) {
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
        c47 c47Var = this.f;
        if (isEmpty) {
            c47Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            z7b z7bVar = this.o;
            if (z7bVar != null) {
                z7bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().x().j(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            c47Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            aq3 aq3Var = Utilities.g;
            a47 a47Var = new a47(this, (byte) 2);
            this.u = a47Var;
            aq3Var.d(a47Var, 300L);
        }
        if (str != null) {
            z7b z7bVar2 = this.n;
            if (z7bVar2 != null) {
                z7bVar2.setVisibility(4);
            }
            z7b z7bVar3 = this.o;
            if (z7bVar3 != null) {
                z7bVar3.setVisibility(4);
            }
        }
    }
}
