// default package

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class n30 extends xv5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // xv5
    public final void a(RecyclerView recyclerView, z89 z89Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, z89Var);
                View view = z89Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, z89Var);
                View view2 = z89Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, z89Var);
                View view3 = z89Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, z89Var);
                z89Var.a.setPressed(false);
                break;
            case 8:
                ogf ogfVar = (ogf) this.f;
                super.a(recyclerView, z89Var);
                View view4 = z89Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof zg9) {
                    zg9 zg9Var = (zg9) view4.getBackground();
                    if (zg9Var.c) {
                        zg9Var.c = false;
                        zg9Var.invalidateSelf();
                    }
                }
                if (ogfVar.M1()) {
                    ogfVar.R1(z89Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(q33.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, z89Var);
                break;
        }
    }

    @Override // xv5
    public final int f(RecyclerView recyclerView, z89 z89Var) {
        gt9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 1:
                ns0 ns0Var = (ns0) obj;
                if (!ns0Var.J.L.r1 || !ns0Var.n.L(z89Var.b())) {
                    break;
                } else {
                    ns0Var.c.setItemAnimator(ns0Var.e);
                    break;
                }
            case 2:
                if (z89Var.f != 4 || !((of1) z89Var.a).L) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (z89Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (z89Var.f != 1 || !((of1) z89Var.a).L) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (z89Var.f != 5 || !u(z89Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                rv9 rv9Var = (rv9) obj;
                if (z89Var.b() >= rv9Var.w && z89Var.b() < rv9Var.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = xv5.m(0, 0);
                yga ygaVar = ((mga) obj).y;
                if (ygaVar.r1 && recyclerView.getAdapter() != ygaVar.L && (v = v(z89Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                ogf ogfVar = (ogf) obj;
                if (ogfVar.n3 && ogfVar.j3.H(z89Var.b()) >= 0) {
                    boolean z = ogfVar.i3.o;
                    boolean z2 = ogfVar.m3;
                    if (z) {
                        if (!z2) {
                            i = 3;
                        }
                    } else if (!z2) {
                        i = 12;
                    }
                    break;
                } else {
                    break;
                }
                break;
            default:
                if (!((rrf) obj).H.r(z89Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return xv5.m(0, 0);
    }

    @Override // xv5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((ns0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((l92) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((rv9) obj).M.r();
            case 8:
                ogf ogfVar = (ogf) obj;
                return ogfVar.n3 && ogfVar.p3;
        }
    }

    @Override // xv5
    public final void n(Canvas canvas, RecyclerView recyclerView, z89 z89Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                ogf ogfVar = (ogf) obj;
                if (i != 2 || z || !ogfVar.M1()) {
                    super.n(canvas, recyclerView, z89Var, f, f2, i, z);
                    if (i == 2 && z) {
                        ogfVar.Q1(z89Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, z89Var, f, f2, i, z);
                ((rrf) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, z89Var, f, f2, i, z);
                break;
        }
    }

    @Override // xv5
    public final boolean o(RecyclerView recyclerView, z89 z89Var, z89 z89Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = z89Var.b();
                int b3 = z89Var2.b();
                d40 d40Var = (d40) obj;
                if (!d40Var.n2) {
                    d40Var.o2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    d40Var.o2.c(b2 - 1, b3 - 1);
                }
                d40Var.p2.clear();
                d40Var.p2.addAll(d40Var.o2.c);
                d40Var.s1.j(b2, b3);
                break;
            case 1:
                is0 is0Var = ((ns0) obj).n;
                if (!is0Var.L(z89Var.b()) || !is0Var.L(z89Var2.b())) {
                    break;
                } else {
                    int b4 = z89Var.b();
                    int b5 = z89Var2.b();
                    ArrayList arrayList2 = is0Var.h;
                    a3b a3bVar = is0Var.e;
                    if (a3bVar != null && b4 >= 0 && b4 < a3bVar.i.size() && b5 >= 0 && b5 < is0Var.e.i.size()) {
                        if (qm8.B(is0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < is0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((n57) is0Var.e.i.get(i5)).j1()));
                            }
                        } else {
                            arrayList = new ArrayList(is0Var.e.g);
                        }
                        if (!is0Var.n) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            is0Var.n = true;
                        }
                        n57 n57Var = (n57) is0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(n57Var.j1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(n57Var.j1()));
                        is0Var.e.C(arrayList, false);
                        is0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (z89Var.f == z89Var2.f) {
                    View view = z89Var2.a;
                    if (!(view instanceof of1) || ((of1) view).L) {
                        xc xcVar = ((sf1) obj).c;
                        int b6 = z89Var.b();
                        int b7 = z89Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        sf1 sf1Var = (sf1) xcVar.d;
                        ArrayList arrayList3 = sf1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                sf1Var.d = true;
                            }
                            arrayList3.add(i7, (wad) arrayList3.remove(i6));
                            xcVar.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                xcVar.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                xcVar.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (z89Var.f != z89Var2.f) {
                    break;
                } else {
                    st stVar = ((s62) obj).N;
                    int b8 = z89Var.b();
                    int b9 = z89Var2.b();
                    s62 s62Var = (s62) stVar.e;
                    int i9 = s62Var.I0;
                    i88 i88Var = s62Var.C1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = s62Var.e0) && i11 < i) {
                        pj8 X = i88Var.X(i10);
                        SparseArray sparseArray = (SparseArray) i88Var.b;
                        sparseArray.put(i10, i88Var.X(i11));
                        sparseArray.put(i11, X);
                        CharSequence[] charSequenceArr = s62Var.c0;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = s62Var.d0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        stVar.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (z89Var.f == z89Var2.f) {
                    View view2 = z89Var2.a;
                    if (!(view2 instanceof of1) || ((of1) view2).L) {
                        xc xcVar2 = ((l92) obj).i3;
                        int b10 = z89Var.b();
                        int b11 = z89Var2.b();
                        int i12 = b10 - 1;
                        int i13 = b11 - 1;
                        l92 l92Var = (l92) xcVar2.d;
                        m92 m92Var = l92Var.l3;
                        ArrayList arrayList4 = m92Var.R;
                        if (i12 < m92Var.R.size() && i13 < arrayList4.size()) {
                            if (b10 != b11) {
                                l92Var.j3 = true;
                            }
                            wad wadVar = (wad) arrayList4.get(i12);
                            arrayList4.set(i12, (wad) arrayList4.get(i13));
                            arrayList4.set(i13, wadVar);
                            xcVar2.j(b10, b11);
                            int size2 = arrayList4.size();
                            if (b10 == size2 || b11 == size2) {
                                xcVar2.h(b10, 3);
                                xcVar2.h(b11, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (z89Var.f != z89Var2.f || !u(z89Var.b()) || !u(z89Var2.b())) {
                    break;
                } else {
                    st stVar2 = ((gk8) obj).b;
                    int b12 = z89Var.b();
                    int b13 = z89Var2.b();
                    gk8 gk8Var = (gk8) stVar2.e;
                    int i14 = gk8Var.r0;
                    int i15 = b12 - i14;
                    int i16 = b13 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = gk8Var.H) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = gk8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = gk8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = gk8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        stVar2.j(b12, b13);
                        break;
                    }
                }
                break;
            case 6:
                int b14 = z89Var2.b();
                rv9 rv9Var = (rv9) obj;
                ArrayList arrayList5 = rv9Var.e;
                if (b14 >= rv9Var.w && z89Var2.b() < rv9Var.x) {
                    int b15 = z89Var.b();
                    int b16 = z89Var2.b();
                    int i18 = rv9Var.w;
                    int i19 = b15 - i18;
                    int i20 = b16 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b15 - rv9Var.w);
                    n57 n57Var2 = (n57) arrayList5.get(i19);
                    n57 n57Var3 = (n57) arrayList5.get(i20);
                    arrayList5.set(i19, n57Var3);
                    arrayList5.set(i20, n57Var2);
                    cr3 q = cr3.q(rv9Var.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(n57Var2);
                    int indexOf2 = arrayList6.indexOf(n57Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, n57Var3);
                        arrayList6.set(indexOf2, n57Var2);
                    }
                    q.y();
                    rv9Var.c.j(b15, b16);
                    break;
                }
                break;
            case 7:
                mga mgaVar = (mga) obj;
                ArrayList arrayList7 = mgaVar.f;
                yga ygaVar = mgaVar.y;
                if (ygaVar.r1 && recyclerView.getAdapter() != ygaVar.L) {
                    gt9 v = v(z89Var);
                    gt9 v2 = v(z89Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b17 = z89Var.b();
                        int b18 = z89Var2.b();
                        arrayList7.remove(b17);
                        arrayList7.add(b18, v);
                        mgaVar.j(b17, b18);
                        mgaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                ogf ogfVar = (ogf) obj;
                jgf jgfVar = ogfVar.j3;
                if (jgfVar.H(z89Var.b()) < 0 || jgfVar.H(z89Var.b()) != jgfVar.H(z89Var2.b())) {
                    break;
                } else {
                    int b19 = z89Var.b();
                    int b20 = z89Var2.b();
                    ArrayList arrayList8 = jgfVar.H;
                    if (jgfVar.Q != null) {
                        int H = jgfVar.H(b19);
                        int H2 = jgfVar.H(b20);
                        if (H >= 0 && H == H2) {
                            boolean J = jgfVar.J(b19);
                            boolean J2 = jgfVar.J(b20);
                            arrayList8.add(b20, (zef) arrayList8.remove(b19));
                            jgfVar.j(b19, b20);
                            if (jgfVar.J(b20) != J) {
                                jgfVar.h(b20, 3);
                            }
                            if (jgfVar.J(b19) != J2) {
                                jgfVar.h(b19, 3);
                            }
                            if (jgfVar.P && (i3 = jgfVar.O) != H) {
                                jgfVar.F(i3);
                            }
                            jgfVar.P = true;
                            jgfVar.O = H;
                        }
                    }
                    ogfVar.T1();
                    break;
                }
                break;
            default:
                int b21 = z89Var.b();
                int b22 = z89Var2.b();
                rrf rrfVar = (rrf) obj;
                ArrayList arrayList9 = rrfVar.h;
                if (!rrfVar.H.r(b21) || !rrfVar.H.r(b22)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b21);
                    arrayList9.set(b21, arrayList9.get(b22));
                    arrayList9.set(b22, obj2);
                    rrfVar.y.j(b21, b22);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((orf) obj3).a));
                    }
                    rrfVar.H.u(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // xv5
    public final void p(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, z89Var, z89Var2, i, i2, i3);
                break;
        }
    }

    @Override // xv5
    public final void q(z89 z89Var, int i) {
        ifa ifaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 1;
        switch (b) {
            case 0:
                l30 l30Var = ((d40) obj).q1;
                if (z89Var != null) {
                    l30Var.j1(false);
                }
                if (i != 0) {
                    l30Var.P0(false);
                    if (z89Var != null) {
                        z89Var.a.setPressed(true);
                    }
                }
                if (z89Var != null) {
                    z89Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                ns0 ns0Var = (ns0) obj;
                hs0 hs0Var = ns0Var.c;
                if (z89Var != null) {
                    hs0Var.j1(false);
                }
                if (i == 0) {
                    is0 is0Var = ns0Var.n;
                    ArrayList arrayList = is0Var.h;
                    if (is0Var.e != null && is0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < is0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((n57) is0Var.e.i.get(i2)).j1()));
                        }
                        boolean z = arrayList.size() != arrayList2.size();
                        if (!z) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < arrayList.size()) {
                                    if (arrayList.get(i3) != arrayList2.get(i3)) {
                                        z = true;
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                        if (z) {
                            is0Var.e.C(arrayList2, true);
                        }
                        is0Var.n = false;
                    }
                    hs0Var.setItemAnimator(null);
                    break;
                } else {
                    hs0Var.P0(false);
                    if (z89Var != null) {
                        z89Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                sf1 sf1Var = (sf1) obj;
                if (i == 0) {
                    sf1Var.t0();
                } else {
                    sf1Var.b.P0(false);
                    z89Var.a.setPressed(true);
                }
                if (z89Var != null) {
                    z89Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                s62 s62Var = (s62) obj;
                tve tveVar = s62Var.O;
                if (i != 0) {
                    tveVar.setItemAnimator(s62Var.P);
                    tveVar.P0(false);
                    z89Var.a.setPressed(true);
                    fwe.h(eve.b5, s62Var.c, z89Var.a);
                    break;
                }
                break;
            case 4:
                l92 l92Var = (l92) obj;
                m92 m92Var = l92Var.l3;
                if (i == 0) {
                    m92Var.P = false;
                    if (l92Var.j3) {
                        jlb jlbVar = m92Var.b0;
                        ArrayList arrayList3 = m92Var.R;
                        ArrayList arrayList4 = m92Var.Q;
                        if (jlbVar != null) {
                            l92Var.j3 = false;
                            i3e i3eVar = new i3e();
                            i3eVar.order = new ArrayList<>();
                            iyb iybVar = new iyb();
                            jlb jlbVar2 = m92Var.b0;
                            iybVar.channel_id = jlbVar2.id;
                            iybVar.access_hash = jlbVar2.access_hash;
                            i3eVar.channel = iybVar;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((wad) arrayList4.get(i4)).active) {
                                    arrayList5.add(((wad) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((wad) arrayList3.get(i5)).active) {
                                    arrayList5.add(((wad) arrayList3.get(i5)).username);
                                }
                            }
                            i3eVar.order = arrayList5;
                            m92Var.getConnectionsManager().sendRequest(i3eVar, new gf1(b2));
                            m92Var.b0.usernames.clear();
                            m92Var.b0.usernames.addAll(arrayList4);
                            m92Var.b0.usernames.addAll(arrayList3);
                            m92Var.getMessagesController().f4(true, m92Var.b0);
                            break;
                        }
                    }
                } else {
                    m92Var.P = true;
                    l92Var.P0(false);
                    z89Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((gk8) obj).c.P0(false);
                    z89Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((rv9) obj).b.P0(false);
                    z89Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                mga mgaVar = (mga) obj;
                j1a j1aVar = mgaVar.n;
                if (z89Var != null && (ifaVar = mgaVar.s) != null) {
                    ifaVar.j1(false);
                }
                if (i == 0) {
                    pm.r(j1aVar);
                    pm.i3(j1aVar, 300L);
                    break;
                }
                break;
            case 8:
                ogf ogfVar = (ogf) obj;
                if (z89Var != null) {
                    ogfVar.j1(false);
                }
                if (i == 0) {
                    jgf jgfVar = ogfVar.j3;
                    if (jgfVar.P) {
                        jgfVar.F(jgfVar.O);
                    }
                    if (ogfVar.o3 != null) {
                        ogfVar.P1();
                        ogfVar.o3 = null;
                        break;
                    }
                } else {
                    ogfVar.P0(false);
                    if (z89Var != null) {
                        View view = z89Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof zg9) {
                            zg9 zg9Var = (zg9) view.getBackground();
                            if (!zg9Var.c) {
                                zg9Var.c = true;
                                zg9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            ogfVar.o3 = z89Var;
                            ogfVar.S1(z89Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // xv5
    public final void r(z89 z89Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        gk8 gk8Var = (gk8) this.f;
        return !gk8Var.M || i - gk8Var.r0 >= gk8Var.y;
    }

    public final gt9 v(z89 z89Var) {
        int b;
        ArrayList arrayList = ((mga) this.f).f;
        if (z89Var == null || (b = z89Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (gt9) arrayList.get(b);
    }

    private final void A(z89 z89Var) {
    }

    private final void B(z89 z89Var) {
    }

    private final void C(z89 z89Var) {
    }

    private final void D(z89 z89Var) {
    }

    private final void E(z89 z89Var) {
    }

    private final void F(z89 z89Var) {
    }

    private final void G(z89 z89Var) {
    }

    private final void H(z89 z89Var) {
    }

    private final void y(z89 z89Var) {
    }

    private final void z(z89 z89Var) {
    }

    private final void w(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, z89 z89Var, z89 z89Var2, int i, int i2, int i3) {
    }
}
