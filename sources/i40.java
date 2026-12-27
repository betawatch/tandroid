// default package

import android.graphics.Canvas;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i40 extends z66 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i40(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // z66
    public final void a(RecyclerView recyclerView, qo9 qo9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, qo9Var);
                View view = qo9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, qo9Var);
                qo9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, qo9Var);
                View view2 = qo9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, qo9Var);
                View view3 = qo9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, qo9Var);
                qo9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, qo9Var);
                qo9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, qo9Var);
                qo9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, qo9Var);
                qo9Var.a.setPressed(false);
                break;
            case 8:
                qce qceVar = (qce) this.f;
                super.a(recyclerView, qo9Var);
                View view4 = qo9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof cx9) {
                    cx9 cx9Var = (cx9) view4.getBackground();
                    if (cx9Var.c) {
                        cx9Var.c = false;
                        cx9Var.invalidateSelf();
                    }
                }
                if (qceVar.M1()) {
                    qceVar.R1(qo9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(c93.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, qo9Var);
                break;
        }
    }

    @Override // z66
    public final int f(RecyclerView recyclerView, qo9 qo9Var) {
        iaa v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (qo9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                yt0 yt0Var = (yt0) obj;
                if (!yt0Var.J.L.r1 || !yt0Var.n.L(qo9Var.b())) {
                    break;
                } else {
                    yt0Var.c.setItemAnimator(yt0Var.e);
                    break;
                }
            case 2:
                if (qo9Var.f != 4 || !((ph1) qo9Var.a).L) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (qo9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (qo9Var.f != 1 || !((ph1) qo9Var.a).L) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (qo9Var.f != 5 || !u(qo9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                zca zcaVar = (zca) obj;
                if (qo9Var.b() >= zcaVar.w && qo9Var.b() < zcaVar.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = z66.m(0, 0);
                t0b t0bVar = ((e0b) obj).y;
                if (t0bVar.r1 && recyclerView.getAdapter() != t0bVar.L && (v = v(qo9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                qce qceVar = (qce) obj;
                if (qceVar.n3 && qceVar.j3.H(qo9Var.b()) >= 0) {
                    boolean z = qceVar.i3.o;
                    boolean z2 = qceVar.m3;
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
                if (!((pne) obj).H.S(qo9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return z66.m(0, 0);
    }

    @Override // z66
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((yt0) obj).J.L.r1;
            case 2:
            case 3:
            case 7:
            default:
                return super.l();
            case 4:
                return !((od2) obj).l3.u0;
            case 5:
                return true;
            case 6:
                return ((zca) obj).M.z();
            case 8:
                qce qceVar = (qce) obj;
                return qceVar.n3 && qceVar.p3;
        }
    }

    @Override // z66
    public final void n(Canvas canvas, RecyclerView recyclerView, qo9 qo9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                qce qceVar = (qce) obj;
                if (i != 2 || z || !qceVar.M1()) {
                    super.n(canvas, recyclerView, qo9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        qceVar.Q1(qo9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, qo9Var, f, f2, i, z);
                ((pne) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, qo9Var, f, f2, i, z);
                break;
        }
    }

    @Override // z66
    public final boolean o(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = qo9Var.b();
                int b3 = qo9Var2.b();
                y40 y40Var = (y40) obj;
                if (!y40Var.n2) {
                    y40Var.o2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    y40Var.o2.c(b2 - 1, b3 - 1);
                }
                y40Var.p2.clear();
                y40Var.p2.addAll(y40Var.o2.c);
                y40Var.s1.j(b2, b3);
                break;
            case 1:
                tt0 tt0Var = ((yt0) obj).n;
                if (!tt0Var.L(qo9Var.b()) || !tt0Var.L(qo9Var2.b())) {
                    break;
                } else {
                    int b4 = qo9Var.b();
                    int b5 = qo9Var2.b();
                    ArrayList arrayList2 = tt0Var.h;
                    aob aobVar = tt0Var.e;
                    if (aobVar != null && b4 >= 0 && b4 < aobVar.i.size() && b5 >= 0 && b5 < tt0Var.e.i.size()) {
                        if (g09.B(tt0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < tt0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((hh7) tt0Var.e.i.get(i5)).i1()));
                            }
                        } else {
                            arrayList = new ArrayList(tt0Var.e.g);
                        }
                        if (!tt0Var.n) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            tt0Var.n = true;
                        }
                        hh7 hh7Var = (hh7) tt0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(hh7Var.i1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(hh7Var.i1()));
                        tt0Var.e.C(arrayList, false);
                        tt0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (qo9Var.f == qo9Var2.f) {
                    View view = qo9Var2.a;
                    if (!(view instanceof ph1) || ((ph1) view).L) {
                        zc zcVar = ((th1) obj).c;
                        int b6 = qo9Var.b();
                        int b7 = qo9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        th1 th1Var = (th1) zcVar.d;
                        ArrayList arrayList3 = th1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                th1Var.d = true;
                            }
                            arrayList3.add(i7, (uec) arrayList3.remove(i6));
                            zcVar.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                zcVar.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                zcVar.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (qo9Var.f != qo9Var2.f) {
                    break;
                } else {
                    la2 la2Var = ((na2) obj).N;
                    int b8 = qo9Var.b();
                    int b9 = qo9Var2.b();
                    na2 na2Var = (na2) la2Var.e;
                    int i9 = na2Var.I0;
                    ex8 ex8Var = na2Var.C1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = na2Var.e0) && i11 < i) {
                        vw8 b10 = ex8Var.b(i10);
                        SparseArray sparseArray = ex8Var.a;
                        sparseArray.put(i10, ex8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = na2Var.c0;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = na2Var.d0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        la2Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (qo9Var.f == qo9Var2.f) {
                    View view2 = qo9Var2.a;
                    if (!(view2 instanceof ph1) || ((ph1) view2).L) {
                        zc zcVar2 = ((od2) obj).i3;
                        int b11 = qo9Var.b();
                        int b12 = qo9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        od2 od2Var = (od2) zcVar2.d;
                        pd2 pd2Var = od2Var.l3;
                        ArrayList arrayList4 = pd2Var.R;
                        if (i12 < pd2Var.R.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                od2Var.j3 = true;
                            }
                            uec uecVar = (uec) arrayList4.get(i12);
                            arrayList4.set(i12, (uec) arrayList4.get(i13));
                            arrayList4.set(i13, uecVar);
                            zcVar2.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                zcVar2.h(b11, 3);
                                zcVar2.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (qo9Var.f != qo9Var2.f || !u(qo9Var.b()) || !u(qo9Var2.b())) {
                    break;
                } else {
                    qx8 qx8Var = ((sx8) obj).b;
                    int b13 = qo9Var.b();
                    int b14 = qo9Var2.b();
                    sx8 sx8Var = qx8Var.d;
                    int i14 = sx8Var.r0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = sx8Var.H) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = sx8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = sx8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = sx8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        qx8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = qo9Var2.b();
                zca zcaVar = (zca) obj;
                ArrayList arrayList5 = zcaVar.e;
                if (b15 >= zcaVar.w && qo9Var2.b() < zcaVar.x) {
                    int b16 = qo9Var.b();
                    int b17 = qo9Var2.b();
                    int i18 = zcaVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - zcaVar.w);
                    hh7 hh7Var2 = (hh7) arrayList5.get(i19);
                    hh7 hh7Var3 = (hh7) arrayList5.get(i20);
                    arrayList5.set(i19, hh7Var3);
                    arrayList5.set(i20, hh7Var2);
                    bx3 q = bx3.q(zcaVar.d);
                    ArrayList arrayList6 = q.K;
                    int indexOf = arrayList6.indexOf(hh7Var2);
                    int indexOf2 = arrayList6.indexOf(hh7Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, hh7Var3);
                        arrayList6.set(indexOf2, hh7Var2);
                    }
                    q.y();
                    zcaVar.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                e0b e0bVar = (e0b) obj;
                ArrayList arrayList7 = e0bVar.f;
                t0b t0bVar = e0bVar.y;
                if (t0bVar.r1 && recyclerView.getAdapter() != t0bVar.L) {
                    iaa v = v(qo9Var);
                    iaa v2 = v(qo9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = qo9Var.b();
                        int b19 = qo9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        e0bVar.j(b18, b19);
                        e0bVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                qce qceVar = (qce) obj;
                kce kceVar = qceVar.j3;
                if (kceVar.H(qo9Var.b()) < 0 || kceVar.H(qo9Var.b()) != kceVar.H(qo9Var2.b())) {
                    break;
                } else {
                    int b20 = qo9Var.b();
                    int b21 = qo9Var2.b();
                    ArrayList arrayList8 = kceVar.H;
                    if (kceVar.Q != null) {
                        int H = kceVar.H(b20);
                        int H2 = kceVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = kceVar.J(b20);
                            boolean J2 = kceVar.J(b21);
                            arrayList8.add(b21, (zae) arrayList8.remove(b20));
                            kceVar.j(b20, b21);
                            if (kceVar.J(b21) != J) {
                                kceVar.h(b21, 3);
                            }
                            if (kceVar.J(b20) != J2) {
                                kceVar.h(b20, 3);
                            }
                            if (kceVar.P && (i3 = kceVar.O) != H) {
                                kceVar.F(i3);
                            }
                            kceVar.P = true;
                            kceVar.O = H;
                        }
                    }
                    qceVar.T1();
                    break;
                }
                break;
            default:
                int b22 = qo9Var.b();
                int b23 = qo9Var2.b();
                pne pneVar = (pne) obj;
                ArrayList arrayList9 = pneVar.h;
                if (!pneVar.H.S(b22) || !pneVar.H.S(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    pneVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((mne) obj3).a));
                    }
                    pneVar.H.W0(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // z66
    public final void p(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, qo9Var, qo9Var2, i, i2, i3);
                break;
        }
    }

    @Override // z66
    public final void q(qo9 qo9Var, int i) {
        cya cyaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                g40 g40Var = ((y40) obj).q1;
                if (qo9Var != null) {
                    g40Var.j1(false);
                }
                if (i != 0) {
                    g40Var.P0(false);
                    if (qo9Var != null) {
                        qo9Var.a.setPressed(true);
                    }
                }
                if (qo9Var != null) {
                    qo9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                yt0 yt0Var = (yt0) obj;
                st0 st0Var = yt0Var.c;
                if (qo9Var != null) {
                    st0Var.j1(false);
                }
                if (i == 0) {
                    tt0 tt0Var = yt0Var.n;
                    ArrayList arrayList = tt0Var.h;
                    if (tt0Var.e != null && tt0Var.n) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < tt0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((hh7) tt0Var.e.i.get(i2)).i1()));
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
                            tt0Var.e.C(arrayList2, true);
                        }
                        tt0Var.n = false;
                    }
                    st0Var.setItemAnimator(null);
                    break;
                } else {
                    st0Var.P0(false);
                    if (qo9Var != null) {
                        qo9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                th1 th1Var = (th1) obj;
                if (i == 0) {
                    th1Var.t0();
                } else {
                    th1Var.b.P0(false);
                    qo9Var.a.setPressed(true);
                }
                if (qo9Var != null) {
                    qo9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                na2 na2Var = (na2) obj;
                vqd vqdVar = na2Var.O;
                if (i != 0) {
                    vqdVar.setItemAnimator(na2Var.P);
                    vqdVar.P0(false);
                    qo9Var.a.setPressed(true);
                    hrd.h(fqd.b5, na2Var.c, qo9Var.a);
                    break;
                }
                break;
            case 4:
                od2 od2Var = (od2) obj;
                pd2 pd2Var = od2Var.l3;
                if (i == 0) {
                    pd2Var.P = false;
                    if (od2Var.j3) {
                        TLRPC.Chat chat = pd2Var.b0;
                        ArrayList arrayList3 = pd2Var.R;
                        ArrayList arrayList4 = pd2Var.Q;
                        if (chat != null) {
                            od2Var.j3 = false;
                            vxc vxcVar = new vxc();
                            vxcVar.order = new ArrayList<>();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = pd2Var.b0;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            vxcVar.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((uec) arrayList4.get(i4)).active) {
                                    arrayList5.add(((uec) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((uec) arrayList3.get(i5)).active) {
                                    arrayList5.add(((uec) arrayList3.get(i5)).username);
                                }
                            }
                            vxcVar.order = arrayList5;
                            pd2Var.getConnectionsManager().sendRequest(vxcVar, new bj2(b2));
                            pd2Var.b0.usernames.clear();
                            pd2Var.b0.usernames.addAll(arrayList4);
                            pd2Var.b0.usernames.addAll(arrayList3);
                            pd2Var.getMessagesController().h4(pd2Var.b0, true);
                            break;
                        }
                    }
                } else {
                    pd2Var.P = true;
                    od2Var.P0(false);
                    qo9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((sx8) obj).c.P0(false);
                    qo9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((zca) obj).b.P0(false);
                    qo9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                e0b e0bVar = (e0b) obj;
                xia xiaVar = e0bVar.n;
                if (qo9Var != null && (cyaVar = e0bVar.s) != null) {
                    cyaVar.j1(false);
                }
                if (i == 0) {
                    an.r(xiaVar);
                    an.i3(xiaVar, 300L);
                    break;
                }
                break;
            case 8:
                qce qceVar = (qce) obj;
                if (qo9Var != null) {
                    qceVar.j1(false);
                }
                if (i == 0) {
                    kce kceVar = qceVar.j3;
                    if (kceVar.P) {
                        kceVar.F(kceVar.O);
                    }
                    if (qceVar.o3 != null) {
                        qceVar.P1();
                        qceVar.o3 = null;
                        break;
                    }
                } else {
                    qceVar.P0(false);
                    if (qo9Var != null) {
                        View view = qo9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof cx9) {
                            cx9 cx9Var = (cx9) view.getBackground();
                            if (!cx9Var.c) {
                                cx9Var.c = true;
                                cx9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            qceVar.o3 = qo9Var;
                            qceVar.S1(qo9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // z66
    public final void r(qo9 qo9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        sx8 sx8Var = (sx8) this.f;
        return !sx8Var.M || i - sx8Var.r0 >= sx8Var.y;
    }

    public final iaa v(qo9 qo9Var) {
        int b;
        ArrayList arrayList = ((e0b) this.f).f;
        if (qo9Var == null || (b = qo9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (iaa) arrayList.get(b);
    }

    private final void A(qo9 qo9Var) {
    }

    private final void B(qo9 qo9Var) {
    }

    private final void C(qo9 qo9Var) {
    }

    private final void D(qo9 qo9Var) {
    }

    private final void E(qo9 qo9Var) {
    }

    private final void F(qo9 qo9Var) {
    }

    private final void G(qo9 qo9Var) {
    }

    private final void H(qo9 qo9Var) {
    }

    private final void y(qo9 qo9Var) {
    }

    private final void z(qo9 qo9Var) {
    }

    private final void w(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, qo9 qo9Var, qo9 qo9Var2, int i, int i2, int i3) {
    }
}
