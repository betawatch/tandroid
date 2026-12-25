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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class be7 implements nd7 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final qd7 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public plb n;
    public plb o;
    public un9 p;
    public nt4 q;
    public TLRPC.TL_chatInviteImporter r;
    public ae7 s;
    public String t;
    public rd7 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final ud7 f = new ud7(this);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final rd7 C = new rd7(this, (byte) 0);
    public final zs2 D = new zs2(this, 26);

    public be7(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = fh2.U(currentAccount, j);
        this.l = z;
        this.i = qd7.a(currentAccount);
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

    public final plb a() {
        if (this.n == null) {
            e eVar = this.g;
            plb plbVar = new plb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = plbVar;
            boolean z = this.a;
            plbVar.d.setText(uo6.M0(z ? 2131747715 : 2131747764, null));
            this.n.e.setText(uo6.M0(z ? 2131747714 : 2131747763, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final nt4 b() {
        if (this.q == null) {
            e eVar = this.g;
            nt4 nt4Var = new nt4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = nt4Var;
            nt4Var.setAlpha(0.0f);
            if (this.B) {
                f8c.h(d7c.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(d7c.X5, d7c.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final plb c() {
        if (this.o == null) {
            e eVar = this.g;
            plb plbVar = new plb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = plbVar;
            if (this.B) {
                f8c.h(d7c.X5, eVar.getResourceProvider(), plbVar);
            }
            this.o.d.setText(uo6.M0(2131747736, null));
            this.o.e.setText(uo6.M0(2131745369, null));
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
        tLMethod_messages_hideChatJoinRequest.peer = cq7.w1(i).n1(-this.j);
        tLMethod_messages_hideChatJoinRequest.user_id = cq7.w1(i).u1(user);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_hideChatJoinRequest, new vk2(this, tL_chatInviteImporter, z, user, tLMethod_messages_hideChatJoinRequest));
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
        cn.g3(new xuc((byte) 27, this, z));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            plb plbVar = this.n;
            if (plbVar != null) {
                plbVar.setVisibility(z3 ? 4 : 0);
            }
            plb plbVar2 = this.o;
            if (plbVar2 != null) {
                plbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            plb plbVar3 = this.n;
            if (plbVar3 != null) {
                plbVar3.setVisibility(4);
            }
            plb plbVar4 = this.o;
            if (plbVar4 != null) {
                plbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            plb plbVar5 = this.n;
            if (plbVar5 != null) {
                plbVar5.setVisibility(0);
            }
            plb plbVar6 = this.o;
            if (plbVar6 != null) {
                plbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().z().h(true);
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
        ud7 ud7Var = this.f;
        if (z) {
            ud7Var.E(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (tL_messages_chatInviteImporters.importers.size() + arrayList2.size() < tL_messages_chatInviteImporters.count) {
                    z3 = true;
                    if (z3) {
                        ud7Var.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = tL_messages_chatInviteImporters.importers;
                    be7 be7Var = ud7Var.c;
                    ArrayList arrayList4 = be7Var.c;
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
                    ud7Var.p((arrayList4.size() + (!be7Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        ud7Var.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = tL_messages_chatInviteImporters.importers;
            be7 be7Var2 = ud7Var.c;
            ArrayList arrayList42 = be7Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            ud7Var.p((arrayList42.size() + (!be7Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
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
                this.g.getActionBar().z().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < tL_messages_chatInviteImporters.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                ud7Var.i(ud7Var.b() - 1);
            } else {
                ud7Var.s(ud7Var.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof od7) {
            if (this.y) {
                cn.x1(this.g.getParentActivity().getCurrentFocus());
            }
            cn.h3(new td7(this, (od7) view, (byte) 0), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        un9 un9Var = this.p;
        if (un9Var == null || (i = !this.f.c.B ? 1 : 0) < 0 || i >= un9Var.getChildCount()) {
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
        ud7 ud7Var = this.f;
        if (isEmpty) {
            ud7Var.E(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            plb plbVar = this.o;
            if (plbVar != null) {
                plbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().z().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            ud7Var.E(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            nv3 nv3Var = Utilities.g;
            rd7 rd7Var = new rd7(this, (byte) 2);
            this.u = rd7Var;
            nv3Var.c(rd7Var, 300L);
        }
        if (str != null) {
            plb plbVar2 = this.n;
            if (plbVar2 != null) {
                plbVar2.setVisibility(4);
            }
            plb plbVar3 = this.o;
            if (plbVar3 != null) {
                plbVar3.setVisibility(4);
            }
        }
    }
}
