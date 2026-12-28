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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class k77 implements x67 {
    public final boolean a;
    public boolean b;
    public final e g;
    public final FrameLayout h;
    public final a77 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public zab n;
    public zab o;
    public kf9 p;
    public kp4 q;
    public ewb r;
    public j77 s;
    public String t;
    public b77 u;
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
    public final b77 C = new b77(this, (byte) 0);
    public final eq2 D = new eq2(this, 27);

    public k77(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = pe2.U(currentAccount, j);
        this.l = z;
        this.i = a77.a(currentAccount);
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

    public final zab a() {
        if (this.n == null) {
            e eVar = this.g;
            zab zabVar = new zab(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = zabVar;
            boolean z = this.a;
            zabVar.d.setText(ki6.M0(z ? 2131747715 : 2131747764, null));
            this.n.e.setText(ki6.M0(z ? 2131747714 : 2131747763, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final kp4 b() {
        if (this.q == null) {
            e eVar = this.g;
            kp4 kp4Var = new kp4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = kp4Var;
            kp4Var.setAlpha(0.0f);
            if (this.B) {
                cke.h(aje.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(aje.X5, aje.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final zab c() {
        if (this.o == null) {
            e eVar = this.g;
            zab zabVar = new zab(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = zabVar;
            if (this.B) {
                cke.h(aje.X5, eVar.getResourceProvider(), zabVar);
            }
            this.o.d.setText(ki6.M0(2131747736, null));
            this.o.e.setText(ki6.M0(2131745369, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(ewb ewbVar, boolean z) {
        qzc qzcVar = (qzc) this.d.get(ewbVar.user_id);
        if (qzcVar == null) {
            return;
        }
        t0e t0eVar = new t0e();
        t0eVar.approved = z;
        int i = this.k;
        t0eVar.peer = gj7.w1(i).n1(-this.j);
        t0eVar.user_id = gj7.w1(i).u1(qzcVar);
        ConnectionsManager.getInstance(i).sendRequest(t0eVar, new bi2(this, ewbVar, z, qzcVar, t0eVar));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            qad qadVar = (qad) this.i.a.get(this.j);
            if (qadVar != null) {
                this.z = true;
                g(qadVar, null, true, true);
                z = false;
            }
        }
        nm.h3(new a6f(this, z, (byte) 27));
    }

    public void f(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            zab zabVar = this.n;
            if (zabVar != null) {
                zabVar.setVisibility(z3 ? 4 : 0);
            }
            zab zabVar2 = this.o;
            if (zabVar2 != null) {
                zabVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            zab zabVar3 = this.n;
            if (zabVar3 != null) {
                zabVar3.setVisibility(4);
            }
            zab zabVar4 = this.o;
            if (zabVar4 != null) {
                zabVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        k(this.p, z3, true);
        if (arrayList.isEmpty()) {
            zab zabVar5 = this.n;
            if (zabVar5 != null) {
                zabVar5.setVisibility(0);
            }
            zab zabVar6 = this.o;
            if (zabVar6 != null) {
                zabVar6.setVisibility(4);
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
    public final void g(qad qadVar, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<ewb> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < qadVar.users.size(); i2++) {
            qzc qzcVar = qadVar.users.get(i2);
            this.d.put(qzcVar.id, qzcVar);
        }
        ArrayList<ewb> arrayList3 = qadVar.importers;
        vc vcVar = this.f;
        if (z) {
            vcVar.L(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (qadVar.importers.size() + arrayList2.size() < qadVar.count) {
                    z3 = true;
                    if (z3) {
                        vcVar.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = qadVar.importers;
                    k77 k77Var = (k77) vcVar.d;
                    ArrayList arrayList4 = k77Var.c;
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
                            if (((ewb) arrayList4.get(i3)).user_id == j) {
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
                    vcVar.p((arrayList4.size() + (!k77Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        vcVar.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = qadVar.importers;
            k77 k77Var2 = (k77) vcVar.d;
            ArrayList arrayList42 = k77Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            vcVar.p((arrayList42.size() + (!k77Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(qadVar.importers);
            if (this.l) {
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < qadVar.count ? z4 : false;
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
        if (view instanceof y67) {
            if (this.y) {
                nm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            nm.i3(new d77(this, (y67) view, (byte) 0), this.y ? 100L : 0L);
        }
    }

    public final void i(boolean z) {
        int i;
        kf9 kf9Var = this.p;
        if (kf9Var == null || (i = !((k77) this.f.d).B ? 1 : 0) < 0 || i >= kf9Var.getChildCount()) {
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
            zab zabVar = this.o;
            if (zabVar != null) {
                zabVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            vcVar.L(Collections.EMPTY_LIST);
            k(this.p, false, false);
            k(this.q, true, true);
            is3 is3Var = Utilities.g;
            b77 b77Var = new b77(this, (byte) 2);
            this.u = b77Var;
            is3Var.c(b77Var, 300L);
        }
        if (str != null) {
            zab zabVar2 = this.n;
            if (zabVar2 != null) {
                zabVar2.setVisibility(4);
            }
            zab zabVar3 = this.o;
            if (zabVar3 != null) {
                zabVar3.setVisibility(4);
            }
        }
    }
}
