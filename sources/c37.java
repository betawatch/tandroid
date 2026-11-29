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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class c37 implements p27 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final s27 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public v5b n;
    public v5b o;
    public u99 p;
    public xl4 q;
    public TLRPC.TL_chatInviteImporter r;
    public b37 s;
    public String t;
    public t27 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final v27 f = new v27(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final t27 C = new t27(this, (byte) 0);
    public final wp2 D = new wp2(this, 24);

    public c37(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = de2.U(currentAccount, j);
        this.l = z;
        this.i = s27.a(currentAccount);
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

    public final v5b a() {
        if (this.n == null) {
            e eVar = this.g;
            v5b v5bVar = new v5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = v5bVar;
            boolean z = this.a;
            v5bVar.d.setText(nd6.M0(z ? 2131747845 : 2131747894, null));
            this.n.e.setText(nd6.M0(z ? 2131747844 : 2131747893, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final xl4 b() {
        if (this.q == null) {
            e eVar = this.g;
            xl4 xl4Var = new xl4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = xl4Var;
            xl4Var.setAlpha(0.0f);
            if (this.B) {
                asb.h(brb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(brb.d6, brb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final v5b c() {
        if (this.o == null) {
            e eVar = this.g;
            v5b v5bVar = new v5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = v5bVar;
            if (this.B) {
                asb.h(brb.d6, eVar.getResourceProvider(), v5bVar);
            }
            this.o.d.setText(nd6.M0(2131747866, null));
            this.o.e.setText(nd6.M0(2131745503, null));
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
        tL_messages_hideChatJoinRequest.peer = ye7.t1(i).k1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = ye7.t1(i).r1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new mh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        hm.c3(new zdc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            v5b v5bVar = this.n;
            if (v5bVar != null) {
                v5bVar.setVisibility(z3 ? 4 : 0);
            }
            v5b v5bVar2 = this.o;
            if (v5bVar2 != null) {
                v5bVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            v5b v5bVar3 = this.n;
            if (v5bVar3 != null) {
                v5bVar3.setVisibility(4);
            }
            v5b v5bVar4 = this.o;
            if (v5bVar4 != null) {
                v5bVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            v5b v5bVar5 = this.n;
            if (v5bVar5 != null) {
                v5bVar5.setVisibility(0);
            }
            v5b v5bVar6 = this.o;
            if (v5bVar6 != null) {
                v5bVar6.setVisibility(4);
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
        v27 v27Var = this.f;
        if (z) {
            v27Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        v27Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    c37 c37Var = v27Var.c;
                    ArrayList arrayList4 = c37Var.c;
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
                    v27Var.p((arrayList4.size() + (!c37Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        v27Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            c37 c37Var2 = v27Var.c;
            ArrayList arrayList42 = c37Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            v27Var.p((arrayList42.size() + (!c37Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                v27Var.i(v27Var.b() - 1);
            } else {
                v27Var.s(v27Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof q27) {
            if (this.y) {
                hm.t1(this.g.getParentActivity().getCurrentFocus());
            }
            hm.d3(new mp6((Object) this, view, (byte) 17), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        u99 u99Var = this.p;
        if (u99Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= u99Var.getChildCount()) {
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
        v27 v27Var = this.f;
        if (isEmpty) {
            v27Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            v5b v5bVar = this.o;
            if (v5bVar != null) {
                v5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().u().j(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            v27Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            aq3 aq3Var = Utilities.g;
            t27 t27Var = new t27(this, (byte) 2);
            this.u = t27Var;
            aq3Var.d(t27Var, 300L);
        }
        if (str != null) {
            v5b v5bVar2 = this.n;
            if (v5bVar2 != null) {
                v5bVar2.setVisibility(4);
            }
            v5b v5bVar3 = this.o;
            if (v5bVar3 != null) {
                v5bVar3.setVisibility(4);
            }
        }
    }
}
