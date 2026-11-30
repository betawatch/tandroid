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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class i27 implements v17 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final y17 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public o5b n;
    public o5b o;
    public l99 p;
    public pl4 q;
    public TLRPC.TL_chatInviteImporter r;
    public h27 s;
    public String t;
    public z17 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final b27 f = new b27(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final z17 C = new z17(this, (byte) 0);
    public final cp2 D = new cp2(this, 23);

    public i27(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = fd2.U(currentAccount, j);
        this.l = z;
        this.i = y17.a(currentAccount);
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

    public final o5b a() {
        if (this.n == null) {
            e eVar = this.g;
            o5b o5bVar = new o5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = o5bVar;
            boolean z = this.a;
            o5bVar.d.setText(sc6.M0(z ? 2131747869 : 2131747918, null));
            this.n.e.setText(sc6.M0(z ? 2131747868 : 2131747917, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final pl4 b() {
        if (this.q == null) {
            e eVar = this.g;
            pl4 pl4Var = new pl4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = pl4Var;
            pl4Var.setAlpha(0.0f);
            if (this.B) {
                nrb.h(pqb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(pqb.d6, pqb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final o5b c() {
        if (this.o == null) {
            e eVar = this.g;
            o5b o5bVar = new o5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = o5bVar;
            if (this.B) {
                nrb.h(pqb.d6, eVar.getResourceProvider(), o5bVar);
            }
            this.o.d.setText(sc6.M0(2131747890, null));
            this.o.e.setText(sc6.M0(2131745527, null));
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
        tL_messages_hideChatJoinRequest.peer = ce7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ce7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new pg2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        gl.d3(new odc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            o5b o5bVar = this.n;
            if (o5bVar != null) {
                o5bVar.setVisibility(z3 ? 4 : 0);
            }
            o5b o5bVar2 = this.o;
            if (o5bVar2 != null) {
                o5bVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            o5b o5bVar3 = this.n;
            if (o5bVar3 != null) {
                o5bVar3.setVisibility(4);
            }
            o5b o5bVar4 = this.o;
            if (o5bVar4 != null) {
                o5bVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            o5b o5bVar5 = this.n;
            if (o5bVar5 != null) {
                o5bVar5.setVisibility(0);
            }
            o5b o5bVar6 = this.o;
            if (o5bVar6 != null) {
                o5bVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().u().i(true);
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
        b27 b27Var = this.f;
        if (z) {
            b27Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        b27Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    i27 i27Var = b27Var.c;
                    ArrayList arrayList4 = i27Var.c;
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
                    b27Var.p((arrayList4.size() + (!i27Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        b27Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            i27 i27Var2 = b27Var.c;
            ArrayList arrayList42 = i27Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            b27Var.p((arrayList42.size() + (!i27Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().u().j(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                b27Var.i(b27Var.b() - 1);
            } else {
                b27Var.s(b27Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof w17) {
            if (this.y) {
                gl.u1(this.g.getParentActivity().getCurrentFocus());
            }
            gl.e3(new ro6((Object) this, view, (byte) 16), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        l99 l99Var = this.p;
        if (l99Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= l99Var.getChildCount()) {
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
        b27 b27Var = this.f;
        if (isEmpty) {
            b27Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            o5b o5bVar = this.o;
            if (o5bVar != null) {
                o5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().u().j(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            b27Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            dp3 dp3Var = Utilities.g;
            z17 z17Var = new z17(this, (byte) 2);
            this.u = z17Var;
            dp3Var.d(z17Var, 300L);
        }
        if (str != null) {
            o5b o5bVar2 = this.n;
            if (o5bVar2 != null) {
                o5bVar2.setVisibility(4);
            }
            o5b o5bVar3 = this.o;
            if (o5bVar3 != null) {
                o5bVar3.setVisibility(4);
            }
        }
    }
}
