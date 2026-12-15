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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class m77 implements z67 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final c77 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public zcb n;
    public zcb o;
    public gg9 p;
    public ro4 q;
    public TLRPC.TL_chatInviteImporter r;
    public l77 s;
    public String t;
    public d77 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final f77 f = new f77(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final d77 C = new d77(this, (byte) 0);
    public final br2 D = new br2(this, 25);

    public m77(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = bf2.U(currentAccount, j);
        this.l = z;
        this.i = c77.a(currentAccount);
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

    public final zcb a() {
        if (this.n == null) {
            e eVar = this.g;
            zcb zcbVar = new zcb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = zcbVar;
            boolean z = this.a;
            zcbVar.d.setText(ki6.M0(z ? 2131747792 : 2131747841, null));
            this.n.e.setText(ki6.M0(z ? 2131747791 : 2131747840, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final ro4 b() {
        if (this.q == null) {
            e eVar = this.g;
            ro4 ro4Var = new ro4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = ro4Var;
            ro4Var.setAlpha(0.0f);
            if (this.B) {
                izb.h(gyb.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(gyb.X5, gyb.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final zcb c() {
        if (this.o == null) {
            e eVar = this.g;
            zcb zcbVar = new zcb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = zcbVar;
            if (this.B) {
                izb.h(gyb.X5, eVar.getResourceProvider(), zcbVar);
            }
            this.o.d.setText(ki6.M0(2131747813, null));
            this.o.e.setText(ki6.M0(2131745447, null));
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
        tL_messages_hideChatJoinRequest.peer = oj7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = oj7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new qi2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        bm.f3(new glc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            zcb zcbVar = this.n;
            if (zcbVar != null) {
                zcbVar.setVisibility(z3 ? 4 : 0);
            }
            zcb zcbVar2 = this.o;
            if (zcbVar2 != null) {
                zcbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            zcb zcbVar3 = this.n;
            if (zcbVar3 != null) {
                zcbVar3.setVisibility(4);
            }
            zcb zcbVar4 = this.o;
            if (zcbVar4 != null) {
                zcbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            zcb zcbVar5 = this.n;
            if (zcbVar5 != null) {
                zcbVar5.setVisibility(0);
            }
            zcb zcbVar6 = this.o;
            if (zcbVar6 != null) {
                zcbVar6.setVisibility(4);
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
        f77 f77Var = this.f;
        if (z) {
            f77Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        f77Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    m77 m77Var = f77Var.c;
                    ArrayList arrayList4 = m77Var.c;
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
                    f77Var.p((arrayList4.size() + (!m77Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        f77Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            m77 m77Var2 = f77Var.c;
            ArrayList arrayList42 = m77Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            f77Var.p((arrayList42.size() + (!m77Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                f77Var.i(f77Var.b() - 1);
            } else {
                f77Var.s(f77Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof a77) {
            if (this.y) {
                bm.w1(this.g.getParentActivity().getCurrentFocus());
            }
            bm.g3(new qo6((Object) this, view, (byte) 20), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        gg9 gg9Var = this.p;
        if (gg9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= gg9Var.getChildCount()) {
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
        f77 f77Var = this.f;
        if (isEmpty) {
            f77Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            zcb zcbVar = this.o;
            if (zcbVar != null) {
                zcbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().x().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            f77Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            tr3 tr3Var = Utilities.g;
            d77 d77Var = new d77(this, (byte) 2);
            this.u = d77Var;
            tr3Var.c(d77Var, 300L);
        }
        if (str != null) {
            zcb zcbVar2 = this.n;
            if (zcbVar2 != null) {
                zcbVar2.setVisibility(4);
            }
            zcb zcbVar3 = this.o;
            if (zcbVar3 != null) {
                zcbVar3.setVisibility(4);
            }
        }
    }
}
