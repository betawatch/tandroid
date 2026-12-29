// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class q87 implements e87 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final h87 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public scb n;
    public scb o;
    public ch9 p;
    public lp4 q;
    public myb r;
    public p87 s;
    public String t;
    public i87 u;
    public int v;
    public boolean w;
    public boolean y;
    public boolean z;
    public final ArrayList c = new ArrayList();
    public final LongSparseArray d = new LongSparseArray();
    public final ArrayList e = new ArrayList();
    public final vc f = new vc(this, 11);
    public boolean x = true;
    public boolean A = true;
    public boolean B = true;
    public final i87 C = new i87(this, (byte) 0);
    public final fq2 D = new fq2(this, 27);

    public q87(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = qe2.U(currentAccount, j);
        this.l = z;
        this.i = h87.a(currentAccount);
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

    public final scb a() {
        if (this.n == null) {
            e eVar = this.g;
            scb scbVar = new scb(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = scbVar;
            boolean z = this.a;
            scbVar.d.setText(fj6.M0(z ? 2131747682 : 2131747731, null));
            this.n.e.setText(fj6.M0(z ? 2131747681 : 2131747730, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final lp4 b() {
        if (this.q == null) {
            e eVar = this.g;
            lp4 lp4Var = new lp4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = lp4Var;
            lp4Var.setAlpha(0.0f);
            if (this.B) {
                ane.h(yle.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(yle.X5, yle.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final scb c() {
        if (this.o == null) {
            e eVar = this.g;
            scb scbVar = new scb(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = scbVar;
            if (this.B) {
                ane.h(yle.X5, eVar.getResourceProvider(), scbVar);
            }
            this.o.d.setText(fj6.M0(2131747703, null));
            this.o.e.setText(fj6.M0(2131745336, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(myb mybVar, boolean z) {
        k2d k2dVar = (k2d) this.d.get(mybVar.user_id);
        if (k2dVar == null) {
            return;
        }
        q3e q3eVar = new q3e();
        q3eVar.approved = z;
        int i = this.k;
        q3eVar.peer = mk7.w1(i).n1(-this.j);
        q3eVar.user_id = mk7.w1(i).u1(k2dVar);
        ConnectionsManager.getInstance(i).sendRequest(q3eVar, new ci2(this, mybVar, z, k2dVar, q3eVar));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            kdd kddVar = (kdd) this.i.a.get(this.j);
            if (kddVar != null) {
                this.z = true;
                g(kddVar, null, true, true);
                z = false;
            }
        }
        nm.h3(new s9f(this, z, (byte) 28));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            scb scbVar = this.n;
            if (scbVar != null) {
                scbVar.setVisibility(z3 ? 4 : 0);
            }
            scb scbVar2 = this.o;
            if (scbVar2 != null) {
                scbVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            scb scbVar3 = this.n;
            if (scbVar3 != null) {
                scbVar3.setVisibility(4);
            }
            scb scbVar4 = this.o;
            if (scbVar4 != null) {
                scbVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            scb scbVar5 = this.n;
            if (scbVar5 != null) {
                scbVar5.setVisibility(0);
            }
            scb scbVar6 = this.o;
            if (scbVar6 != null) {
                scbVar6.setVisibility(4);
            }
            k(this.q, false, false);
            if (this.y && this.l) {
                this.g.getActionBar().y().h(true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(kdd kddVar, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<myb> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < kddVar.users.size(); i2++) {
            k2d k2dVar = kddVar.users.get(i2);
            this.d.put(k2dVar.id, k2dVar);
        }
        ArrayList<myb> arrayList3 = kddVar.importers;
        vc vcVar = this.f;
        if (z) {
            vcVar.L(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (kddVar.importers.size() + arrayList2.size() < kddVar.count) {
                    z3 = true;
                    if (z3) {
                        vcVar.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = kddVar.importers;
                    q87 q87Var = (q87) vcVar.d;
                    ArrayList arrayList4 = q87Var.c;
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
                            if (((myb) arrayList4.get(i3)).user_id == j) {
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
                    vcVar.p((arrayList4.size() + (!q87Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        vcVar.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = kddVar.importers;
            q87 q87Var2 = (q87) vcVar.d;
            ArrayList arrayList42 = q87Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            vcVar.p((arrayList42.size() + (!q87Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(kddVar.importers);
            if (this.l) {
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < kddVar.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                vcVar.i(vcVar.b() - 1);
            } else {
                vcVar.s(vcVar.b());
            }
        }
    }

    public final void h(View view) {
        if (view instanceof f87) {
            if (this.y) {
                nm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            nm.i3(new y57(this, (f87) view, (byte) 3), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        ch9 ch9Var = this.p;
        if (ch9Var == null || (i = !((q87) this.f.d).B ? 1 : 0) < 0 || i >= ch9Var.getChildCount()) {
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
        vc vcVar = this.f;
        if (isEmpty) {
            vcVar.L(this.e);
            k(this.p, true, true);
            k(this.q, false, false);
            scb scbVar = this.o;
            if (scbVar != null) {
                scbVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            vcVar.L(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            js3 js3Var = Utilities.g;
            i87 i87Var = new i87(this, (byte) 2);
            this.u = i87Var;
            js3Var.c(i87Var, 300L);
        }
        if (str != null) {
            scb scbVar2 = this.n;
            if (scbVar2 != null) {
                scbVar2.setVisibility(4);
            }
            scb scbVar3 = this.o;
            if (scbVar3 != null) {
                scbVar3.setVisibility(4);
            }
        }
    }
}
