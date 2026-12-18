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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class cd7 implements pc7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final sc7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public rkb n;
    public rkb o;
    public bn9 p;
    public js4 q;
    public TLRPC.TL_chatInviteImporter r;
    public bd7 s;
    public String t;
    public tc7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final vc7 f = new vc7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final tc7 C = new tc7(this, (byte) 0);
    public final gs2 D = new gs2(this, 25);

    public cd7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = dg2.U(currentAccount, j);
        this.l = z;
        this.i = sc7.a(currentAccount);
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

    public final rkb a() {
        if (this.n == null) {
            e eVar = this.g;
            rkb rkbVar = new rkb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = rkbVar;
            boolean z = this.a;
            rkbVar.d.setText(on6.M0(z ? 2131747756 : 2131747805, null));
            this.n.e.setText(on6.M0(z ? 2131747755 : 2131747804, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final js4 b() {
        if (this.q == null) {
            e eVar = this.g;
            js4 js4Var = new js4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = js4Var;
            js4Var.setAlpha(0.0f);
            if (this.B) {
                m7c.h(j6c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(j6c.X5, j6c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final rkb c() {
        if (this.o == null) {
            e eVar = this.g;
            rkb rkbVar = new rkb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = rkbVar;
            if (this.B) {
                m7c.h(j6c.X5, eVar.getResourceProvider(), rkbVar);
            }
            this.o.d.setText(on6.M0(2131747777, null));
            this.o.e.setText(on6.M0(2131745411, null));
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
        tL_messages_hideChatJoinRequest.peer = ep7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ep7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new tj2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        cm.f3(new ytc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            rkb rkbVar = this.n;
            if (rkbVar != null) {
                rkbVar.setVisibility(z3 ? 4 : 0);
            }
            rkb rkbVar2 = this.o;
            if (rkbVar2 != null) {
                rkbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            rkb rkbVar3 = this.n;
            if (rkbVar3 != null) {
                rkbVar3.setVisibility(4);
            }
            rkb rkbVar4 = this.o;
            if (rkbVar4 != null) {
                rkbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            rkb rkbVar5 = this.n;
            if (rkbVar5 != null) {
                rkbVar5.setVisibility(0);
            }
            rkb rkbVar6 = this.o;
            if (rkbVar6 != null) {
                rkbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().h(true);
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
        vc7 vc7Var = this.f;
        if (z) {
            vc7Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        vc7Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    cd7 cd7Var = vc7Var.c;
                    ArrayList arrayList4 = cd7Var.c;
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
                    vc7Var.p((arrayList4.size() + (!cd7Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        vc7Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            cd7 cd7Var2 = vc7Var.c;
            ArrayList arrayList42 = cd7Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            vc7Var.p((arrayList42.size() + (!cd7Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().w().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                vc7Var.i(vc7Var.b() - 1);
            } else {
                vc7Var.s(vc7Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof qc7) {
            if (this.y) {
                cm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            cm.g3(new ps6((Object) this, view, (byte) 29), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        bn9 bn9Var = this.p;
        if (bn9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= bn9Var.getChildCount()) {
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
        vc7 vc7Var = this.f;
        if (isEmpty) {
            vc7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            rkb rkbVar = this.o;
            if (rkbVar != null) {
                rkbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().w().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            vc7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            iu3 iu3Var = Utilities.g;
            tc7 tc7Var = new tc7(this, (byte) 2);
            this.u = tc7Var;
            iu3Var.c(tc7Var, 300L);
        }
        if (str != null) {
            rkb rkbVar2 = this.n;
            if (rkbVar2 != null) {
                rkbVar2.setVisibility(4);
            }
            rkb rkbVar3 = this.o;
            if (rkbVar3 != null) {
                rkbVar3.setVisibility(4);
            }
        }
    }
}
