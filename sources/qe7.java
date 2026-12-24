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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class qe7 implements ce7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final ge7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public omb n;
    public omb o;
    public uo9 p;
    public pt4 q;
    public TLRPC.TL_chatInviteImporter r;
    public pe7 s;
    public String t;
    public he7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final je7 f = new je7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final he7 C = new he7(this, (byte) 0);
    public final bt2 D = new bt2(this, 26);

    public qe7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = hh2.U(currentAccount, j);
        this.l = z;
        this.i = ge7.a(currentAccount);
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

    public final omb a() {
        if (this.n == null) {
            e eVar = this.g;
            omb ombVar = new omb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = ombVar;
            boolean z = this.a;
            ombVar.d.setText(xo6.M0(z ? 2131747712 : 2131747761, null));
            this.n.e.setText(xo6.M0(z ? 2131747711 : 2131747760, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final pt4 b() {
        if (this.q == null) {
            e eVar = this.g;
            pt4 pt4Var = new pt4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = pt4Var;
            pt4Var.setAlpha(0.0f);
            if (this.B) {
                n9c.h(l8c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(l8c.X5, l8c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final omb c() {
        if (this.o == null) {
            e eVar = this.g;
            omb ombVar = new omb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = ombVar;
            if (this.B) {
                n9c.h(l8c.X5, eVar.getResourceProvider(), ombVar);
            }
            this.o.d.setText(xo6.M0(2131747733, null));
            this.o.e.setText(xo6.M0(2131745366, null));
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
        tLMethod_messages_hideChatJoinRequest.peer = pq7.v1(i).m1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = pq7.v1(i).t1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new xk2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        cn.g3(new gwc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            omb ombVar = this.n;
            if (ombVar != null) {
                ombVar.setVisibility(z3 ? 4 : 0);
            }
            omb ombVar2 = this.o;
            if (ombVar2 != null) {
                ombVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            omb ombVar3 = this.n;
            if (ombVar3 != null) {
                ombVar3.setVisibility(4);
            }
            omb ombVar4 = this.o;
            if (ombVar4 != null) {
                ombVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            omb ombVar5 = this.n;
            if (ombVar5 != null) {
                ombVar5.setVisibility(0);
            }
            omb ombVar6 = this.o;
            if (ombVar6 != null) {
                ombVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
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
        je7 je7Var = this.f;
        if (z) {
            je7Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        je7Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    qe7 qe7Var = je7Var.c;
                    ArrayList arrayList4 = qe7Var.c;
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
                    je7Var.p((arrayList4.size() + (!qe7Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        je7Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            qe7 qe7Var2 = je7Var.c;
            ArrayList arrayList42 = qe7Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            je7Var.p((arrayList42.size() + (!qe7Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                je7Var.i(je7Var.b() - 1);
            } else {
                je7Var.s(je7Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof de7) {
            if (this.y) {
                cn.x1(this.g.getParentActivity().getCurrentFocus());
            }
            cn.h3(new fe7(this, (de7) view, (byte) 1), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        uo9 uo9Var = this.p;
        if (uo9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= uo9Var.getChildCount()) {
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
        je7 je7Var = this.f;
        if (isEmpty) {
            je7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            omb ombVar = this.o;
            if (ombVar != null) {
                ombVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            je7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            pv3 pv3Var = Utilities.g;
            he7 he7Var = new he7(this, (byte) 2);
            this.u = he7Var;
            pv3Var.c(he7Var, 300L);
        }
        if (str != null) {
            omb ombVar2 = this.n;
            if (ombVar2 != null) {
                ombVar2.setVisibility(4);
            }
            omb ombVar3 = this.o;
            if (ombVar3 != null) {
                ombVar3.setVisibility(4);
            }
        }
    }
}
