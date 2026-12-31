// default package

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class o30 extends zx5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o30(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // zx5
    public final void a(RecyclerView recyclerView, rc9 rc9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, rc9Var);
                View view = rc9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, rc9Var);
                View view2 = rc9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, rc9Var);
                View view3 = rc9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, rc9Var);
                rc9Var.a.setPressed(false);
                break;
            case 8:
                pgf pgfVar = (pgf) this.f;
                super.a(recyclerView, rc9Var);
                View view4 = rc9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof wk9) {
                    wk9 wk9Var = (wk9) view4.getBackground();
                    if (wk9Var.c) {
                        wk9Var.c = false;
                        wk9Var.invalidateSelf();
                    }
                }
                if (pgfVar.M1()) {
                    pgfVar.R1(rc9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(t43.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, rc9Var);
                break;
        }
    }

    @Override // zx5
    public final int f(RecyclerView recyclerView, rc9 rc9Var) {
        ox9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (rc9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                qs0 qs0Var = (qs0) obj;
                if (!qs0Var.J.L.r1 || !qs0Var.n.L(rc9Var.b())) {
                    break;
                } else {
                    qs0Var.c.setItemAnimator(qs0Var.e);
                    break;
                }
            case 2:
                if (rc9Var.f != 4 || !((uf1) rc9Var.a).L) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (rc9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (rc9Var.f != 1 || !((uf1) rc9Var.a).L) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (rc9Var.f != 5 || !u(rc9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                b0a b0aVar = (b0a) obj;
                if (rc9Var.b() >= b0aVar.w && rc9Var.b() < b0aVar.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = zx5.m(0, 0);
                tla tlaVar = ((gla) obj).y;
                if (tlaVar.r1 && recyclerView.getAdapter() != tlaVar.L && (v = v(rc9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                pgf pgfVar = (pgf) obj;
                if (pgfVar.n3 && pgfVar.j3.H(rc9Var.b()) >= 0) {
                    boolean z = pgfVar.i3.o;
                    boolean z2 = pgfVar.m3;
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
                if (!((trf) obj).H.Q(rc9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return zx5.m(0, 0);
    }

    @Override // zx5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((qs0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((fa2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((b0a) obj).M.R();
            case 8:
                pgf pgfVar = (pgf) obj;
                return pgfVar.n3 && pgfVar.p3;
        }
    }

    @Override // zx5
    public final void n(Canvas canvas, RecyclerView recyclerView, rc9 rc9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                pgf pgfVar = (pgf) obj;
                if (i != 2 || z || !pgfVar.M1()) {
                    super.n(canvas, recyclerView, rc9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        pgfVar.Q1(rc9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, rc9Var, f, f2, i, z);
                ((trf) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, rc9Var, f, f2, i, z);
                break;
        }
    }

    @Override // zx5
    public final boolean o(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = rc9Var.b();
                int b3 = rc9Var2.b();
                e40 e40Var = (e40) obj;
                if (!e40Var.n2) {
                    e40Var.o2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    e40Var.o2.c(b2 - 1, b3 - 1);
                }
                e40Var.p2.clear();
                e40Var.p2.addAll(e40Var.o2.c);
                e40Var.s1.j(b2, b3);
                break;
            case 1:
                ls0 ls0Var = ((qs0) obj).n;
                if (!ls0Var.L(rc9Var.b()) || !ls0Var.L(rc9Var2.b())) {
                    break;
                } else {
                    int b4 = rc9Var.b();
                    int b5 = rc9Var2.b();
                    ArrayList arrayList2 = ls0Var.h;
                    f8b f8bVar = ls0Var.e;
                    if (f8bVar != null && b4 >= 0 && b4 < f8bVar.i.size() && b5 >= 0 && b5 < ls0Var.e.i.size()) {
                        if (qp8.B(ls0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < ls0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((z77) ls0Var.e.i.get(i5)).j1()));
                            }
                        } else {
                            arrayList = new ArrayList(ls0Var.e.g);
                        }
                        if (!ls0Var.n) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            ls0Var.n = true;
                        }
                        z77 z77Var = (z77) ls0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(z77Var.j1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(z77Var.j1()));
                        ls0Var.e.C(arrayList, false);
                        ls0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (rc9Var.f == rc9Var2.f) {
                    View view = rc9Var2.a;
                    if (!(view instanceof uf1) || ((uf1) view).L) {
                        xc xcVar = ((yf1) obj).c;
                        int b6 = rc9Var.b();
                        int b7 = rc9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        yf1 yf1Var = (yf1) xcVar.d;
                        ArrayList arrayList3 = yf1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                yf1Var.d = true;
                            }
                            arrayList3.add(i7, (sad) arrayList3.remove(i6));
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
                if (rc9Var.f != rc9Var2.f) {
                    break;
                } else {
                    st stVar = ((i72) obj).N;
                    int b8 = rc9Var.b();
                    int b9 = rc9Var2.b();
                    i72 i72Var = (i72) stVar.e;
                    int i9 = i72Var.I0;
                    sm8 sm8Var = i72Var.C1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = i72Var.e0) && i11 < i) {
                        jm8 b10 = sm8Var.b(i10);
                        SparseArray sparseArray = sm8Var.a;
                        sparseArray.put(i10, sm8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = i72Var.c0;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = i72Var.d0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        stVar.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (rc9Var.f == rc9Var2.f) {
                    View view2 = rc9Var2.a;
                    if (!(view2 instanceof uf1) || ((uf1) view2).L) {
                        xc xcVar2 = ((fa2) obj).i3;
                        int b11 = rc9Var.b();
                        int b12 = rc9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        fa2 fa2Var = (fa2) xcVar2.d;
                        ga2 ga2Var = fa2Var.l3;
                        ArrayList arrayList4 = ga2Var.R;
                        if (i12 < ga2Var.R.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                fa2Var.j3 = true;
                            }
                            sad sadVar = (sad) arrayList4.get(i12);
                            arrayList4.set(i12, (sad) arrayList4.get(i13));
                            arrayList4.set(i13, sadVar);
                            xcVar2.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                xcVar2.h(b11, 3);
                                xcVar2.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (rc9Var.f != rc9Var2.f || !u(rc9Var.b()) || !u(rc9Var2.b())) {
                    break;
                } else {
                    st stVar2 = ((fn8) obj).b;
                    int b13 = rc9Var.b();
                    int b14 = rc9Var2.b();
                    fn8 fn8Var = (fn8) stVar2.e;
                    int i14 = fn8Var.r0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = fn8Var.H) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = fn8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = fn8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = fn8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        stVar2.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = rc9Var2.b();
                b0a b0aVar = (b0a) obj;
                ArrayList arrayList5 = b0aVar.e;
                if (b15 >= b0aVar.w && rc9Var2.b() < b0aVar.x) {
                    int b16 = rc9Var.b();
                    int b17 = rc9Var2.b();
                    int i18 = b0aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - b0aVar.w);
                    z77 z77Var2 = (z77) arrayList5.get(i19);
                    z77 z77Var3 = (z77) arrayList5.get(i20);
                    arrayList5.set(i19, z77Var3);
                    arrayList5.set(i20, z77Var2);
                    ls3 q = ls3.q(b0aVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(z77Var2);
                    int indexOf2 = arrayList6.indexOf(z77Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, z77Var3);
                        arrayList6.set(indexOf2, z77Var2);
                    }
                    q.y();
                    b0aVar.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                gla glaVar = (gla) obj;
                ArrayList arrayList7 = glaVar.f;
                tla tlaVar = glaVar.y;
                if (tlaVar.r1 && recyclerView.getAdapter() != tlaVar.L) {
                    ox9 v = v(rc9Var);
                    ox9 v2 = v(rc9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = rc9Var.b();
                        int b19 = rc9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        glaVar.j(b18, b19);
                        glaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                pgf pgfVar = (pgf) obj;
                kgf kgfVar = pgfVar.j3;
                if (kgfVar.H(rc9Var.b()) < 0 || kgfVar.H(rc9Var.b()) != kgfVar.H(rc9Var2.b())) {
                    break;
                } else {
                    int b20 = rc9Var.b();
                    int b21 = rc9Var2.b();
                    ArrayList arrayList8 = kgfVar.H;
                    if (kgfVar.Q != null) {
                        int H = kgfVar.H(b20);
                        int H2 = kgfVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = kgfVar.J(b20);
                            boolean J2 = kgfVar.J(b21);
                            arrayList8.add(b21, (aff) arrayList8.remove(b20));
                            kgfVar.j(b20, b21);
                            if (kgfVar.J(b21) != J) {
                                kgfVar.h(b21, 3);
                            }
                            if (kgfVar.J(b20) != J2) {
                                kgfVar.h(b20, 3);
                            }
                            if (kgfVar.P && (i3 = kgfVar.O) != H) {
                                kgfVar.F(i3);
                            }
                            kgfVar.P = true;
                            kgfVar.O = H;
                        }
                    }
                    pgfVar.T1();
                    break;
                }
                break;
            default:
                int b22 = rc9Var.b();
                int b23 = rc9Var2.b();
                trf trfVar = (trf) obj;
                ArrayList arrayList9 = trfVar.h;
                if (!trfVar.H.Q(b22) || !trfVar.H.Q(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    trfVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((qrf) obj3).a));
                    }
                    trfVar.H.n0(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // zx5
    public final void p(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, rc9Var, rc9Var2, i, i2, i3);
                break;
        }
    }

    @Override // zx5
    public final void q(rc9 rc9Var, int i) {
        yja yjaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 1;
        switch (b) {
            case 0:
                m30 m30Var = ((e40) obj).q1;
                if (rc9Var != null) {
                    m30Var.j1(false);
                }
                if (i != 0) {
                    m30Var.P0(false);
                    if (rc9Var != null) {
                        rc9Var.a.setPressed(true);
                    }
                }
                if (rc9Var != null) {
                    rc9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                qs0 qs0Var = (qs0) obj;
                ks0 ks0Var = qs0Var.c;
                if (rc9Var != null) {
                    ks0Var.j1(false);
                }
                if (i == 0) {
                    ls0 ls0Var = qs0Var.n;
                    ArrayList arrayList = ls0Var.h;
                    if (ls0Var.e != null && ls0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < ls0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((z77) ls0Var.e.i.get(i2)).j1()));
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
                            ls0Var.e.C(arrayList2, true);
                        }
                        ls0Var.n = false;
                    }
                    ks0Var.setItemAnimator(null);
                    break;
                } else {
                    ks0Var.P0(false);
                    if (rc9Var != null) {
                        rc9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                yf1 yf1Var = (yf1) obj;
                if (i == 0) {
                    yf1Var.s0();
                } else {
                    yf1Var.b.P0(false);
                    rc9Var.a.setPressed(true);
                }
                if (rc9Var != null) {
                    rc9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                i72 i72Var = (i72) obj;
                pve pveVar = i72Var.O;
                if (i != 0) {
                    pveVar.setItemAnimator(i72Var.P);
                    pveVar.P0(false);
                    rc9Var.a.setPressed(true);
                    bwe.h(ave.b5, i72Var.c, rc9Var.a);
                    break;
                }
                break;
            case 4:
                fa2 fa2Var = (fa2) obj;
                ga2 ga2Var = fa2Var.l3;
                if (i == 0) {
                    ga2Var.P = false;
                    if (fa2Var.j3) {
                        iqb iqbVar = ga2Var.b0;
                        ArrayList arrayList3 = ga2Var.R;
                        ArrayList arrayList4 = ga2Var.Q;
                        if (iqbVar != null) {
                            fa2Var.j3 = false;
                            d3e d3eVar = new d3e();
                            d3eVar.order = new ArrayList<>();
                            d0c d0cVar = new d0c();
                            iqb iqbVar2 = ga2Var.b0;
                            d0cVar.channel_id = iqbVar2.id;
                            d0cVar.access_hash = iqbVar2.access_hash;
                            d3eVar.channel = d0cVar;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((sad) arrayList4.get(i4)).active) {
                                    arrayList5.add(((sad) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((sad) arrayList3.get(i5)).active) {
                                    arrayList5.add(((sad) arrayList3.get(i5)).username);
                                }
                            }
                            d3eVar.order = arrayList5;
                            ga2Var.getConnectionsManager().sendRequest(d3eVar, new mf1(b2));
                            ga2Var.b0.usernames.clear();
                            ga2Var.b0.usernames.addAll(arrayList4);
                            ga2Var.b0.usernames.addAll(arrayList3);
                            ga2Var.getMessagesController().f4(true, ga2Var.b0);
                            break;
                        }
                    }
                } else {
                    ga2Var.P = true;
                    fa2Var.P0(false);
                    rc9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((fn8) obj).c.P0(false);
                    rc9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((b0a) obj).b.P0(false);
                    rc9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                gla glaVar = (gla) obj;
                d5a d5aVar = glaVar.n;
                if (rc9Var != null && (yjaVar = glaVar.s) != null) {
                    yjaVar.j1(false);
                }
                if (i == 0) {
                    pm.r(d5aVar);
                    pm.i3(d5aVar, 300L);
                    break;
                }
                break;
            case 8:
                pgf pgfVar = (pgf) obj;
                if (rc9Var != null) {
                    pgfVar.j1(false);
                }
                if (i == 0) {
                    kgf kgfVar = pgfVar.j3;
                    if (kgfVar.P) {
                        kgfVar.F(kgfVar.O);
                    }
                    if (pgfVar.o3 != null) {
                        pgfVar.P1();
                        pgfVar.o3 = null;
                        break;
                    }
                } else {
                    pgfVar.P0(false);
                    if (rc9Var != null) {
                        View view = rc9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof wk9) {
                            wk9 wk9Var = (wk9) view.getBackground();
                            if (!wk9Var.c) {
                                wk9Var.c = true;
                                wk9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            pgfVar.o3 = rc9Var;
                            pgfVar.S1(rc9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // zx5
    public final void r(rc9 rc9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        fn8 fn8Var = (fn8) this.f;
        return !fn8Var.M || i - fn8Var.r0 >= fn8Var.y;
    }

    public final ox9 v(rc9 rc9Var) {
        int b;
        ArrayList arrayList = ((gla) this.f).f;
        if (rc9Var == null || (b = rc9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (ox9) arrayList.get(b);
    }

    private final void A(rc9 rc9Var) {
    }

    private final void B(rc9 rc9Var) {
    }

    private final void C(rc9 rc9Var) {
    }

    private final void D(rc9 rc9Var) {
    }

    private final void E(rc9 rc9Var) {
    }

    private final void F(rc9 rc9Var) {
    }

    private final void G(rc9 rc9Var) {
    }

    private final void H(rc9 rc9Var) {
    }

    private final void y(rc9 rc9Var) {
    }

    private final void z(rc9 rc9Var) {
    }

    private final void w(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, rc9 rc9Var, rc9 rc9Var2, int i, int i2, int i3) {
    }
}
