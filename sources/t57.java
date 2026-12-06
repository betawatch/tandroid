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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class t57 implements g57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final j57 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public pab n;
    public pab o;
    public ce9 p;
    public wn4 q;
    public TLRPC.TL_chatInviteImporter r;
    public s57 s;
    public String t;
    public k57 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final m57 f = new m57(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final k57 C = new k57(this, (byte) 0);
    public final lq2 D = new lq2(this, 24);

    public t57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = se2.U(currentAccount, j);
        this.l = z;
        this.i = j57.a(currentAccount);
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

    public final pab a() {
        if (this.n == null) {
            e eVar = this.g;
            pab pabVar = new pab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = pabVar;
            boolean z = this.a;
            pabVar.d.setText(fg6.M0(z ? 2131747825 : 2131747874, null));
            this.n.e.setText(fg6.M0(z ? 2131747824 : 2131747873, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final wn4 b() {
        if (this.q == null) {
            e eVar = this.g;
            wn4 wn4Var = new wn4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = wn4Var;
            wn4Var.setAlpha(0.0f);
            if (this.B) {
                qwb.h(svb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(svb.d6, svb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final pab c() {
        if (this.o == null) {
            e eVar = this.g;
            pab pabVar = new pab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = pabVar;
            if (this.B) {
                qwb.h(svb.d6, eVar.getResourceProvider(), pabVar);
            }
            this.o.d.setText(fg6.M0(2131747846, null));
            this.o.e.setText(fg6.M0(2131745480, null));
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
        tL_messages_hideChatJoinRequest.peer = qh7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = qh7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new bi2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        ul.e3(new tic((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            pab pabVar = this.n;
            if (pabVar != null) {
                pabVar.setVisibility(z3 ? 4 : 0);
            }
            pab pabVar2 = this.o;
            if (pabVar2 != null) {
                pabVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            pab pabVar3 = this.n;
            if (pabVar3 != null) {
                pabVar3.setVisibility(4);
            }
            pab pabVar4 = this.o;
            if (pabVar4 != null) {
                pabVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            pab pabVar5 = this.n;
            if (pabVar5 != null) {
                pabVar5.setVisibility(0);
            }
            pab pabVar6 = this.o;
            if (pabVar6 != null) {
                pabVar6.setVisibility(4);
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
        m57 m57Var = this.f;
        if (z) {
            m57Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        m57Var.r(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    t57 t57Var = m57Var.c;
                    ArrayList arrayList4 = t57Var.c;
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
                    m57Var.p((arrayList4.size() + (!t57Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        m57Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            t57 t57Var2 = m57Var.c;
            ArrayList arrayList42 = t57Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            m57Var.p((arrayList42.size() + (!t57Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                m57Var.i(m57Var.b() - 1);
            } else {
                m57Var.r(m57Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof h57) {
            if (this.y) {
                ul.v1(this.g.getParentActivity().getCurrentFocus());
            }
            ul.f3(new qq6((Object) this, view, (byte) 18), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        ce9 ce9Var = this.p;
        if (ce9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= ce9Var.getChildCount()) {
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
        m57 m57Var = this.f;
        if (isEmpty) {
            m57Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            pab pabVar = this.o;
            if (pabVar != null) {
                pabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().x().j(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            m57Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            ar3 ar3Var = Utilities.g;
            k57 k57Var = new k57(this, (byte) 2);
            this.u = k57Var;
            ar3Var.c(k57Var, 300L);
        }
        if (str != null) {
            pab pabVar2 = this.n;
            if (pabVar2 != null) {
                pabVar2.setVisibility(4);
            }
            pab pabVar3 = this.o;
            if (pabVar3 != null) {
                pabVar3.setVisibility(4);
            }
        }
    }
}
