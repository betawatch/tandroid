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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i47 {
    public boolean A;
    public boolean B;
    public final k47 C;
    public final qo2 D;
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
    public final j47 i;
    public final long j;
    public final int k;
    public final boolean l;
    public FrameLayout m;
    public r5b n;
    public r5b o;
    public rb9 p;
    public zm4 q;
    public csb r;
    public r47 s;
    public String t;
    public k47 u;
    public int v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public i47(e eVar, FrameLayout frameLayout, long j, boolean z) {
        this.c = new ArrayList();
        this.d = new LongSparseArray();
        this.e = new ArrayList();
        this.f = new xc(this, (byte) 13);
        this.x = true;
        this.A = true;
        this.B = true;
        this.C = new k47(this, (byte) 0);
        this.D = new qo2(this, (byte) 28);
        this.g = eVar;
        this.h = frameLayout;
        this.j = j;
        int currentAccount = eVar.getCurrentAccount();
        this.k = currentAccount;
        this.a = gd2.U(currentAccount, j);
        this.l = z;
        this.i = j47.a(currentAccount);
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

    public final r5b a() {
        if (this.n == null) {
            e eVar = this.g;
            r5b r5bVar = new r5b(eVar.getParentActivity(), null, 16, eVar.getResourceProvider());
            this.n = r5bVar;
            boolean z = this.a;
            r5bVar.d.setText(rf6.M0(z ? 2131747682 : 2131747731, null));
            this.n.e.setText(rf6.M0(z ? 2131747681 : 2131747730, null));
            this.n.setAnimateLayoutChange(true);
            this.n.setVisibility(8);
        }
        return this.n;
    }

    public final zm4 b() {
        if (this.q == null) {
            e eVar = this.g;
            zm4 zm4Var = new zm4(eVar.getParentActivity(), eVar.getResourceProvider());
            this.q = zm4Var;
            zm4Var.setAlpha(0.0f);
            if (this.B) {
                bwe.h(ave.X5, eVar.getResourceProvider(), this.q);
            }
            this.q.e(ave.X5, ave.U6, -1);
            this.q.setViewType(15);
            this.q.setMemberRequestButton(this.a);
        }
        return this.q;
    }

    public final r5b c() {
        if (this.o == null) {
            e eVar = this.g;
            r5b r5bVar = new r5b(eVar.getParentActivity(), null, 1, eVar.getResourceProvider());
            this.o = r5bVar;
            if (this.B) {
                bwe.h(ave.X5, eVar.getResourceProvider(), r5bVar);
            }
            this.o.d.setText(rf6.M0(2131747703, null));
            this.o.e.setText(rf6.M0(2131745336, null));
            this.o.setAnimateLayoutChange(true);
            this.o.setVisibility(8);
        }
        return this.o;
    }

    public final void d(csb csbVar, boolean z) {
        s8d s8dVar = (s8d) this.d.get(csbVar.user_id);
        if (s8dVar == null) {
            return;
        }
        rce rceVar = new rce();
        rceVar.approved = z;
        int i = this.k;
        rceVar.peer = gg7.w1(i).n1(-this.j);
        rceVar.user_id = gg7.w1(i).u1(s8dVar);
        ConnectionsManager.getInstance(i).sendRequest(rceVar, new pg2(this, csbVar, z, s8dVar, rceVar));
    }

    public final void e() {
        boolean z = true;
        if (this.A) {
            rld rldVar = (rld) this.i.a.get(this.j);
            if (rldVar != null) {
                this.z = true;
                h(rldVar, null, true, true);
                z = false;
            }
        }
        pm.h3(new yhf(this, z, (byte) 28));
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
                    aVar = ((e) ((wv0) obj)).actionBar;
                    aVar.setSearchFieldText("");
                    break;
                }
            default:
                oz1 oz1Var = (oz1) obj;
                r5b r5bVar = oz1Var.P1;
                if (!this.e.isEmpty()) {
                    if (!z2) {
                        g(str, z, z2);
                        break;
                    } else {
                        oz1Var.u1.O.setText("");
                        break;
                    }
                } else if (r5bVar.getVisibility() != 4) {
                    r5bVar.setVisibility(4);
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
            r5b r5bVar = this.n;
            if (r5bVar != null) {
                r5bVar.setVisibility(z3 ? 4 : 0);
            }
            r5b r5bVar2 = this.o;
            if (r5bVar2 != null) {
                r5bVar2.setVisibility(4);
            }
        } else {
            z3 = !this.c.isEmpty() || z;
            r5b r5bVar3 = this.n;
            if (r5bVar3 != null) {
                r5bVar3.setVisibility(4);
            }
            r5b r5bVar4 = this.o;
            if (r5bVar4 != null) {
                r5bVar4.setVisibility(z3 ? 4 : 0);
            }
        }
        l(this.p, z3, true);
        if (arrayList.isEmpty()) {
            r5b r5bVar5 = this.n;
            if (r5bVar5 != null) {
                r5bVar5.setVisibility(0);
            }
            r5b r5bVar6 = this.o;
            if (r5bVar6 != null) {
                r5bVar6.setVisibility(4);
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
    public final void h(rld rldVar, String str, boolean z, boolean z2) {
        boolean z3;
        ArrayList<csb> arrayList;
        int i;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        ArrayList arrayList2 = this.c;
        boolean z8 = false;
        boolean z9 = true;
        boolean z10 = !arrayList2.isEmpty() && this.x;
        for (int i2 = 0; i2 < rldVar.users.size(); i2++) {
            s8d s8dVar = rldVar.users.get(i2);
            this.d.put(s8dVar.id, s8dVar);
        }
        ArrayList<csb> arrayList3 = rldVar.importers;
        xc xcVar = this.f;
        if (z) {
            xcVar.S(arrayList3);
            z4 = true;
        } else {
            if (arrayList3.size() > 0) {
                if (rldVar.importers.size() + arrayList2.size() < rldVar.count) {
                    z3 = true;
                    if (z3) {
                        xcVar.s(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                    arrayList = rldVar.importers;
                    i47 i47Var = (i47) xcVar.d;
                    ArrayList arrayList4 = i47Var.c;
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
                            if (((csb) arrayList4.get(i3)).user_id == j) {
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
                    xcVar.p((arrayList4.size() + (!i47Var.B ? 1 : 0)) - arrayList.size(), arrayList.size());
                    if (z5) {
                        xcVar.i(arrayList2.size() + (!this.B ? 1 : 0));
                    }
                }
            }
            z3 = false;
            if (z3) {
            }
            arrayList = rldVar.importers;
            i47 i47Var2 = (i47) xcVar.d;
            ArrayList arrayList42 = i47Var2.c;
            i = 0;
            boolean z112 = z3;
            while (i < arrayList.size()) {
            }
            z4 = z9;
            z5 = z112;
            arrayList42.addAll(arrayList);
            xcVar.p((arrayList42.size() + (!i47Var2.B ? 1 : 0)) - arrayList.size(), arrayList.size());
            if (z5) {
            }
        }
        if (TextUtils.isEmpty(str)) {
            ArrayList arrayList5 = this.e;
            if (z) {
                arrayList5.clear();
            }
            arrayList5.addAll(rldVar.importers);
            if (this.l) {
                this.g.getActionBar().y().i(0).setVisibility(arrayList5.isEmpty() ? 8 : 0);
            }
        }
        f(str, z2, false);
        this.x = arrayList2.size() < rldVar.count ? z4 : false;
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
        if (view instanceof h47) {
            if (this.y) {
                pm.x1(this.g.getParentActivity().getCurrentFocus());
            }
            pm.i3(new a27(this, (h47) view, (byte) 3), this.y ? 100L : 0L);
        }
    }

    public final void j(boolean z) {
        int i;
        rb9 rb9Var = this.p;
        if (rb9Var == null || (i = !((i47) this.f.d).B ? 1 : 0) < 0 || i >= rb9Var.getChildCount()) {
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
            xcVar.S(this.e);
            l(this.p, true, true);
            l(this.q, false, false);
            r5b r5bVar = this.o;
            if (r5bVar != null) {
                r5bVar.setVisibility(4);
            }
            if (str == null && this.l) {
                this.g.getActionBar().y().i(0).setVisibility(this.e.isEmpty() ? 8 : 0);
            }
        } else {
            xcVar.S(Collections.EMPTY_LIST);
            l(this.p, false, false);
            l(this.q, true, true);
            tq3 tq3Var = Utilities.g;
            k47 k47Var = new k47(this, (byte) 2);
            this.u = k47Var;
            tq3Var.c(k47Var, 300L);
        }
        if (str != null) {
            r5b r5bVar2 = this.n;
            if (r5bVar2 != null) {
                r5bVar2.setVisibility(4);
            }
            r5b r5bVar3 = this.o;
            if (r5bVar3 != null) {
                r5bVar3.setVisibility(4);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i47(oz1 oz1Var, e eVar, jy0 jy0Var, long j) {
        this(eVar, (FrameLayout) jy0Var, j, false);
        this.E = (byte) 1;
        this.F = oz1Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i47(wv0 wv0Var, wv0 wv0Var2, FrameLayout frameLayout, long j) {
        this((e) wv0Var2, frameLayout, j, true);
        this.E = (byte) 0;
        this.F = wv0Var;
    }
}
