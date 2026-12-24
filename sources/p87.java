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
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class p87 implements c87 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final f87 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public teb n;
    public teb o;
    public bi9 p;
    public po4 q;
    public TLRPC.TL_chatInviteImporter r;
    public o87 s;
    public String t;
    public g87 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final i87 f = new i87(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final g87 C = new g87(this, (byte) 0);
    public final zq2 D = new zq2(this, 25);

    public p87(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = bf2.U(currentAccount, j);
        this.l = z;
        this.i = f87.a(currentAccount);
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

    public final teb a() {
        if (this.n == null) {
            e eVar = this.g;
            teb tebVar = new teb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = tebVar;
            boolean z = this.a;
            tebVar.d.setText(wi6.M0(z ? 2131747743 : 2131747792, null));
            this.n.e.setText(wi6.M0(z ? 2131747742 : 2131747791, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final po4 b() {
        if (this.q == null) {
            e eVar = this.g;
            po4 po4Var = new po4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = po4Var;
            po4Var.setAlpha(0.0f);
            if (this.B) {
                r1c.h(p0c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(p0c.X5, p0c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final teb c() {
        if (this.o == null) {
            e eVar = this.g;
            teb tebVar = new teb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = tebVar;
            if (this.B) {
                r1c.h(p0c.X5, eVar.getResourceProvider(), tebVar);
            }
            this.o.d.setText(wi6.M0(2131747764, null));
            this.o.e.setText(wi6.M0(2131745397, null));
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
        TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = new TLMethod_messages_hideChatJoinRequest();
        tLMethod_messages_hideChatJoinRequest.approved = z;
        int i = this.k;
        tLMethod_messages_hideChatJoinRequest.peer = pk7.u1(i).l1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = pk7.u1(i).s1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new qi2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        bm.g3(new ync((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            teb tebVar = this.n;
            if (tebVar != null) {
                tebVar.setVisibility(z3 ? 4 : 0);
            }
            teb tebVar2 = this.o;
            if (tebVar2 != null) {
                tebVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            teb tebVar3 = this.n;
            if (tebVar3 != null) {
                tebVar3.setVisibility(4);
            }
            teb tebVar4 = this.o;
            if (tebVar4 != null) {
                tebVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            teb tebVar5 = this.n;
            if (tebVar5 != null) {
                tebVar5.setVisibility(0);
            }
            teb tebVar6 = this.o;
            if (tebVar6 != null) {
                tebVar6.setVisibility(4);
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
        i87 i87Var = this.f;
        if (z) {
            i87Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        i87Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    p87 p87Var = i87Var.c;
                    ArrayList arrayList4 = p87Var.c;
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
                    i87Var.p((arrayList4.size() + (!p87Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        i87Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            p87 p87Var2 = i87Var.c;
            ArrayList arrayList42 = p87Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            i87Var.p((arrayList42.size() + (!p87Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                i87Var.i(i87Var.b() - 1);
            } else {
                i87Var.s(i87Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof d87) {
            if (this.y) {
                bm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            bm.h3(new xo6((Object) this, view, (byte) 22), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        bi9 bi9Var = this.p;
        if (bi9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= bi9Var.getChildCount()) {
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
        i87 i87Var = this.f;
        if (isEmpty) {
            i87Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            teb tebVar = this.o;
            if (tebVar != null) {
                tebVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().w().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            i87Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            wr3 wr3Var = Utilities.g;
            g87 g87Var = new g87(this, (byte) 2);
            this.u = g87Var;
            wr3Var.c(g87Var, 300L);
        }
        if (str != null) {
            teb tebVar2 = this.n;
            if (tebVar2 != null) {
                tebVar2.setVisibility(4);
            }
            teb tebVar3 = this.o;
            if (tebVar3 != null) {
                tebVar3.setVisibility(4);
            }
        }
    }
}
