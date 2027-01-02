// default package

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class a27 {
    public boolean A;
    public boolean B;
    public final c27 C;
    public final un2 D;
    public final /* synthetic */ byte E;
    public final /* synthetic */ Object F;
    public final boolean a;
    public boolean b;
    public final ArrayList c;
    public final LongSparseArray d;
    public final ArrayList e;
    public final xc f;
    public final e g;
    public final FrameLayout h;
    public final b27 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public r0b n;
    public r0b o;
    public a89 p;
    public fl4 q;
    public inb r;
    public j27 s;
    public String t;
    public c27 u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public a27(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.c = new ArrayList();
        this.d = new LongSparseArray();
        this.e = new ArrayList();
        this.f = new xc(this, (byte) 15);
        this.x = true;
        this.A = true;
        this.B = true;
        this.C = new c27(this, (byte) 0);
        this.D = new un2(this, (byte) 28);
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = lc2.U(currentAccount, j);
        this.l = z;
        this.i = b27.a(currentAccount);
    }

    public static void l(View view, boolean z, boolean z2) {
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

    public final r0b a() {
        if (this.n == null) {
            e eVar = this.g;
            r0b r0bVar = new r0b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = r0bVar;
            boolean z = this.a;
            r0bVar.d.setText(md6.M0(z ? 2131747682 : 2131747731, null));
            this.n.e.setText(md6.M0(z ? 2131747681 : 2131747730, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final fl4 b() {
        if (this.q == null) {
            e eVar = this.g;
            fl4 fl4Var = new fl4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = fl4Var;
            fl4Var.setAlpha(0.0f);
            if (this.B) {
                fwe.h(eve.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(eve.X5, eve.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final r0b c() {
        if (this.o == null) {
            e eVar = this.g;
            r0b r0bVar = new r0b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = r0bVar;
            if (this.B) {
                fwe.h(eve.X5, eVar.getResourceProvider(), r0bVar);
            }
            this.o.d.setText(md6.M0(2131747703, null));
            this.o.e.setText(md6.M0(2131745336, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(inb inbVar, boolean z) {
        w8d w8dVar = (w8d) this.d.get(inbVar.user_id);
        if (w8dVar == null) {
            return;
        }
        xce xceVar = new xce();
        xceVar.approved = z;
        int i = this.k;
        xceVar.peer = rd7.w1(i).n1(-this.j);
        xceVar.user_id = rd7.w1(i).u1(w8dVar);
        ConnectionsManager.getInstance(i).sendRequest(xceVar, new uf2(this, inbVar, z, w8dVar, xceVar));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            vld vldVar = (vld) this.i.a.get(this.j);
            if (vldVar != null) {
                this.z = true;
                h(vldVar, null, true, true);
                z = false;
            }
        }
        pm.h3(new xhf(this, z, (byte) 28));
    }

    public final void f(String str, boolean z, boolean z2) {
        a aVar;
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                if (!z2) {
                    g(str, z, z2);
                    break;
                } else {
                    aVar = ((e) ((sv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                bz1 bz1Var = (bz1) obj;
                r0b r0bVar = bz1Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        g(str, z, z2);
                        break;
                    } else {
                        bz1Var.u1.O.setText("");
                        break;
                    }
                } else if (r0bVar.getVisibility() != 4) {
                    r0bVar.setVisibility(4);
                    break;
                }
                break;
        }
    }

    public final void g(String str, boolean z, boolean z2) {
        boolean z3;
        boolean isEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.e;
        if (isEmpty) {
            z3 = !arrayList.isEmpty() || z;
            r0b r0bVar = this.n;
            if (r0bVar != null) {
                r0bVar.setVisibility(z3 ? 4 : 0);
            }
            r0b r0bVar2 = this.o;
            if (r0bVar2 != null) {
                r0bVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            r0b r0bVar3 = this.n;
            if (r0bVar3 != null) {
                r0bVar3.setVisibility(4);
            }
            r0b r0bVar4 = this.o;
            if (r0bVar4 != null) {
                r0bVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        l(this.p, z3, true);
        if (arrayList.isEmpty()) {
            r0b r0bVar5 = this.n;
            if (r0bVar5 != null) {
                r0bVar5.setVisibility(0);
            }
            r0b r0bVar6 = this.o;
            if (r0bVar6 != null) {
                r0bVar6.setVisibility(4);
            }
            l(this.q, false, false);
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
    public final void h(vld vldVar, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<inb> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < vldVar.users.size(); i2++) {
            w8d w8dVar = vldVar.users.get(i2);
            this.d.put(w8dVar.id, w8dVar);
        }
        ArrayList<inb> arrayList3 = vldVar.importers;
        xc xcVar = this.f;
        if (z) {
            xcVar.Y(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (vldVar.importers.size() + arrayList2.size() < vldVar.count) {
                    z3 = true;
                    if (z3) {
                        xcVar.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = vldVar.importers;
                    a27 a27Var = (a27) xcVar.d;
                    ArrayList arrayList4 = a27Var.c;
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
                            if (((inb) arrayList4.get(i3)).user_id == j) {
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
                    xcVar.p((arrayList4.size() + (!a27Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        xcVar.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = vldVar.importers;
            a27 a27Var2 = (a27) xcVar.d;
            ArrayList arrayList42 = a27Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            xcVar.p((arrayList42.size() + (!a27Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(vldVar.importers);
            if (this.l) {
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < vldVar.count ? z4 : false;
        if (!arrayList2.isEmpty() && this.x) {
            z8 = z4;
        }
        if (z10 != z8) {
            if (this.x) {
                xcVar.i(xcVar.b() - 1);
            } else {
                xcVar.s(xcVar.b());
            }
        }
    }

    public final void i(View view) {
        if (view instanceof z17) {
            if (this.y) {
                pm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            pm.i3(new tz6(this, (z17) view, (byte) 3), this.y ? 100L : 0L);
        }
    }

    public final void j(boolean z) {
        int i;
        a89 a89Var = this.p;
        if (a89Var == null || (i = !((a27) this.f.d).B ? 1 : 0) < 0 || i >= a89Var.getChildCount()) {
            return;
        }
        this.p.getChildAt(i).setEnabled(z);
    }

    public final void k(String str) {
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
            l(this.q, false, false);
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        xc xcVar = this.f;
        if (isEmpty) {
            xcVar.Y(this.e);
            l(this.p, true, true);
            l(this.q, false, false);
            r0b r0bVar = this.o;
            if (r0bVar != null) {
                r0bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            xcVar.Y(Collections.EMPTY_LIST);
            l(this.p, false, false);
            l(this.q, true, true);
            kp3 kp3Var = Utilities.g;
            c27 c27Var = new c27(this, (byte) 2);
            this.u = c27Var;
            kp3Var.c(c27Var, 300L);
        }
        if (str != null) {
            r0b r0bVar2 = this.n;
            if (r0bVar2 != null) {
                r0bVar2.setVisibility(4);
            }
            r0b r0bVar3 = this.o;
            if (r0bVar3 != null) {
                r0bVar3.setVisibility(4);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a27(bz1 bz1Var, e eVar, ey0 ey0Var, long j) {
        this(eVar, (FrameLayout) ey0Var, j, false);
        this.E = (byte) 1;
        this.F = bz1Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a27(sv0 sv0Var, sv0 sv0Var2, FrameLayout frameLayout, long j) {
        this((e) sv0Var2, frameLayout, j, true);
        this.E = (byte) 0;
        this.F = sv0Var;
    }
}
