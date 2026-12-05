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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public abstract class n57 implements a57 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final d57 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public gab n;
    public gab o;
    public td9 p;
    public vn4 q;
    public TLRPC.TL_chatInviteImporter r;
    public m57 s;
    public String t;
    public e57 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final g57 f = new g57(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final e57 C = new e57(this, (byte) 0);
    public final hq2 D = new hq2(this, 24);

    public n57(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = ne2.U(currentAccount, j);
        this.l = z;
        this.i = d57.a(currentAccount);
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

    public final gab a() {
        if (this.n == null) {
            e eVar = this.g;
            gab gabVar = new gab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = gabVar;
            boolean z = this.a;
            gabVar.d.setText(ag6.M0(z ? 2131747824 : 2131747873, null));
            this.n.e.setText(ag6.M0(z ? 2131747823 : 2131747872, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final vn4 b() {
        if (this.q == null) {
            e eVar = this.g;
            vn4 vn4Var = new vn4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = vn4Var;
            vn4Var.setAlpha(0.0f);
            if (this.B) {
                jwb.h(lvb.d6, eVar.getResourceProvider(), this.q);
            }
            this.q.e(lvb.d6, lvb.a7, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final gab c() {
        if (this.o == null) {
            e eVar = this.g;
            gab gabVar = new gab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = gabVar;
            if (this.B) {
                jwb.h(lvb.d6, eVar.getResourceProvider(), gabVar);
            }
            this.o.d.setText(ag6.M0(2131747845, null));
            this.o.e.setText(ag6.M0(2131745479, null));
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
        tL_messages_hideChatJoinRequest.peer = kh7.s1(i).j1(-this.j);
        tL_messages_hideChatJoinRequest.user_id = kh7.s1(i).q1(user);
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_hideChatJoinRequest, new wh2(this, tL_chatInviteImporter, z, user, tL_messages_hideChatJoinRequest));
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
        pl.e3(new mic((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            gab gabVar = this.n;
            if (gabVar != null) {
                gabVar.setVisibility(z3 ? 4 : 0);
            }
            gab gabVar2 = this.o;
            if (gabVar2 != null) {
                gabVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            gab gabVar3 = this.n;
            if (gabVar3 != null) {
                gabVar3.setVisibility(4);
            }
            gab gabVar4 = this.o;
            if (gabVar4 != null) {
                gabVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            gab gabVar5 = this.n;
            if (gabVar5 != null) {
                gabVar5.setVisibility(0);
            }
            gab gabVar6 = this.o;
            if (gabVar6 != null) {
                gabVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().w().i(true);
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
        g57 g57Var = this.f;
        if (z) {
            g57Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        g57Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    n57 n57Var = g57Var.c;
                    ArrayList arrayList4 = n57Var.c;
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
                    g57Var.p((arrayList4.size() + (!n57Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        g57Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            n57 n57Var2 = g57Var.c;
            ArrayList arrayList42 = n57Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            g57Var.p((arrayList42.size() + (!n57Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().w().j(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                g57Var.i(g57Var.b() - 1);
            } else {
                g57Var.s(g57Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof b57) {
            if (this.y) {
                pl.v1(this.g.getParentActivity().getCurrentFocus());
            }
            pl.f3(new kq6((Object) this, view, (byte) 18), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        td9 td9Var = this.p;
        if (td9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= td9Var.getChildCount()) {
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
        g57 g57Var = this.f;
        if (isEmpty) {
            g57Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            gab gabVar = this.o;
            if (gabVar != null) {
                gabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().w().j(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            g57Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            vq3 vq3Var = Utilities.g;
            e57 e57Var = new e57(this, (byte) 2);
            this.u = e57Var;
            vq3Var.c(e57Var, 300L);
        }
        if (str != null) {
            gab gabVar2 = this.n;
            if (gabVar2 != null) {
                gabVar2.setVisibility(4);
            }
            gab gabVar3 = this.o;
            if (gabVar3 != null) {
                gabVar3.setVisibility(4);
            }
        }
    }
}
