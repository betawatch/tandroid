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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class r10 extends jv5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r10(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // jv5
    public final void a(RecyclerView recyclerView, na9 na9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, na9Var);
                View view = na9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, na9Var);
                na9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, na9Var);
                View view2 = na9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, na9Var);
                View view3 = na9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, na9Var);
                na9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, na9Var);
                na9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, na9Var);
                na9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, na9Var);
                na9Var.a.setPressed(false);
                break;
            case 8:
                hcc hccVar = (hcc) this.f;
                super.a(recyclerView, na9Var);
                View view4 = na9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof dj9) {
                    dj9 dj9Var = (dj9) view4.getBackground();
                    if (dj9Var.c) {
                        dj9Var.c = false;
                        dj9Var.invalidateSelf();
                    }
                }
                if (hccVar.G1()) {
                    hccVar.L1(na9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(t43.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, na9Var);
                break;
        }
    }

    @Override // jv5
    public final int f(RecyclerView recyclerView, na9 na9Var) {
        vv9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (na9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                gr0 gr0Var = (gr0) obj;
                if (!gr0Var.a0.H.F1 || !gr0Var.w.L(na9Var.b())) {
                    break;
                } else {
                    gr0Var.f.setItemAnimator(gr0Var.n);
                    break;
                }
            case 2:
                if (na9Var.f != 4 || !((te1) na9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (na9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (na9Var.f != 1 || !((te1) na9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (na9Var.f != 5 || !u(na9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                ky9 ky9Var = (ky9) obj;
                if (na9Var.b() >= ky9Var.w && na9Var.b() < ky9Var.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = jv5.m(0, 0);
                sla slaVar = ((dla) obj).y;
                if (slaVar.F1 && recyclerView.getAdapter() != slaVar.V && (v = v(na9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                hcc hccVar = (hcc) obj;
                if (hccVar.k3 && hccVar.g3.H(na9Var.b()) >= 0) {
                    boolean z = hccVar.f3.o;
                    boolean z2 = hccVar.j3;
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
                if (!((llc) obj).E.A(na9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return jv5.m(0, 0);
    }

    @Override // jv5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((gr0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((ky9) obj).J.u();
            case 8:
                hcc hccVar = (hcc) obj;
                return hccVar.k3 && hccVar.m3;
            default:
                return super.l();
        }
    }

    @Override // jv5
    public final void n(Canvas canvas, RecyclerView recyclerView, na9 na9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                hcc hccVar = (hcc) obj;
                if (i != 2 || z || !hccVar.G1()) {
                    super.n(canvas, recyclerView, na9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        hccVar.K1(na9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, na9Var, f, f2, i, z);
                ((llc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, na9Var, f, f2, i, z);
                break;
        }
    }

    @Override // jv5
    public final boolean o(RecyclerView recyclerView, na9 na9Var, na9 na9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = na9Var.b();
                int b3 = na9Var2.b();
                i20 i20Var = (i20) obj;
                if (!i20Var.o2) {
                    i20Var.p2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    i20Var.p2.c(b2 - 1, b3 - 1);
                }
                i20Var.q2.clear();
                i20Var.q2.addAll(i20Var.p2.c);
                i20Var.t1.j(b2, b3);
                break;
            case 1:
                br0 br0Var = ((gr0) obj).w;
                if (!br0Var.L(na9Var.b()) || !br0Var.L(na9Var2.b())) {
                    break;
                } else {
                    int b4 = na9Var.b();
                    int b5 = na9Var2.b();
                    ArrayList arrayList2 = br0Var.n;
                    f8b f8bVar = br0Var.e;
                    if (f8bVar != null && b4 >= 0 && b4 < f8bVar.i.size() && b5 >= 0 && b5 < br0Var.e.i.size()) {
                        if (km8.A(br0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < br0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((y57) br0Var.e.i.get(i5)).e1()));
                            }
                        } else {
                            arrayList = new ArrayList(br0Var.e.g);
                        }
                        if (!br0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            br0Var.r = true;
                        }
                        y57 y57Var = (y57) br0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(y57Var.e1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(y57Var.e1()));
                        br0Var.e.C(arrayList, false);
                        br0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (na9Var.f == na9Var2.f) {
                    View view = na9Var2.a;
                    if (!(view instanceof te1) || ((te1) view).H) {
                        qe1 qe1Var = ((xe1) obj).c;
                        int b6 = na9Var.b();
                        int b7 = na9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        xe1 xe1Var = qe1Var.c;
                        ArrayList arrayList3 = xe1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                xe1Var.d = true;
                            }
                            arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                            qe1Var.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                qe1Var.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                qe1Var.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (na9Var.f != na9Var2.f) {
                    break;
                } else {
                    s20 s20Var = ((g72) obj).r;
                    int b8 = na9Var.b();
                    int b9 = na9Var2.b();
                    g72 g72Var = (g72) s20Var.e;
                    int i9 = g72Var.u0;
                    kj8 kj8Var = g72Var.n1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = g72Var.N) && i11 < i) {
                        bj8 b10 = kj8Var.b(i10);
                        SparseArray sparseArray = kj8Var.a;
                        sparseArray.put(i10, kj8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = g72Var.L;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = g72Var.M;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        s20Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (na9Var.f == na9Var2.f) {
                    View view2 = na9Var2.a;
                    if (!(view2 instanceof te1) || ((te1) view2).H) {
                        z92 z92Var = ((aa2) obj).f3;
                        int b11 = na9Var.b();
                        int b12 = na9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        aa2 aa2Var = z92Var.c;
                        ba2 ba2Var = aa2Var.i3;
                        ArrayList arrayList4 = ba2Var.O;
                        if (i12 < ba2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                aa2Var.g3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            z92Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                z92Var.h(b11, 3);
                                z92Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (na9Var.f != na9Var2.f || !u(na9Var.b()) || !u(na9Var2.b())) {
                    break;
                } else {
                    wj8 wj8Var = ((yj8) obj).b;
                    int b13 = na9Var.b();
                    int b14 = na9Var2.b();
                    yj8 yj8Var = wj8Var.d;
                    int i14 = yj8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = yj8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = yj8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = yj8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = yj8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        wj8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = na9Var2.b();
                ky9 ky9Var = (ky9) obj;
                ArrayList arrayList5 = ky9Var.e;
                if (b15 >= ky9Var.w && na9Var2.b() < ky9Var.x) {
                    int b16 = na9Var.b();
                    int b17 = na9Var2.b();
                    int i18 = ky9Var.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - ky9Var.w);
                    y57 y57Var2 = (y57) arrayList5.get(i19);
                    y57 y57Var3 = (y57) arrayList5.get(i20);
                    arrayList5.set(i19, y57Var3);
                    arrayList5.set(i20, y57Var2);
                    vq3 q = vq3.q(ky9Var.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(y57Var2);
                    int indexOf2 = arrayList6.indexOf(y57Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, y57Var3);
                        arrayList6.set(indexOf2, y57Var2);
                    }
                    q.y();
                    ky9Var.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                dla dlaVar = (dla) obj;
                ArrayList arrayList7 = dlaVar.f;
                sla slaVar = dlaVar.y;
                if (slaVar.F1 && recyclerView.getAdapter() != slaVar.V) {
                    vv9 v = v(na9Var);
                    vv9 v2 = v(na9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = na9Var.b();
                        int b19 = na9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        dlaVar.j(b18, b19);
                        dlaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                hcc hccVar = (hcc) obj;
                ccc cccVar = hccVar.g3;
                if (cccVar.H(na9Var.b()) < 0 || cccVar.H(na9Var.b()) != cccVar.H(na9Var2.b())) {
                    break;
                } else {
                    int b20 = na9Var.b();
                    int b21 = na9Var2.b();
                    ArrayList arrayList8 = cccVar.E;
                    if (cccVar.N != null) {
                        int H = cccVar.H(b20);
                        int H2 = cccVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = cccVar.J(b20);
                            boolean J2 = cccVar.J(b21);
                            arrayList8.add(b21, (tac) arrayList8.remove(b20));
                            cccVar.j(b20, b21);
                            if (cccVar.J(b21) != J) {
                                cccVar.h(b21, 3);
                            }
                            if (cccVar.J(b20) != J2) {
                                cccVar.h(b20, 3);
                            }
                            if (cccVar.M && (i3 = cccVar.L) != H) {
                                cccVar.F(i3);
                            }
                            cccVar.M = true;
                            cccVar.L = H;
                        }
                    }
                    hccVar.N1();
                    break;
                }
                break;
            default:
                int b22 = na9Var.b();
                int b23 = na9Var2.b();
                llc llcVar = (llc) obj;
                ArrayList arrayList9 = llcVar.h;
                if (!llcVar.E.A(b22) || !llcVar.E.A(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    llcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((ilc) obj3).a));
                    }
                    llcVar.E.L(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // jv5
    public final void p(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, na9Var, na9Var2, i, i2, i3);
                break;
        }
    }

    @Override // jv5
    public final void q(na9 na9Var, int i) {
        xia xiaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                p10 p10Var = ((i20) obj).r1;
                if (na9Var != null) {
                    p10Var.h1(false);
                }
                if (i != 0) {
                    p10Var.L0(false);
                    if (na9Var != null) {
                        na9Var.a.setPressed(true);
                    }
                }
                if (na9Var != null) {
                    na9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                gr0 gr0Var = (gr0) obj;
                yq0 yq0Var = gr0Var.f;
                if (na9Var != null) {
                    yq0Var.h1(false);
                }
                if (i == 0) {
                    br0 br0Var = gr0Var.w;
                    ArrayList arrayList = br0Var.n;
                    if (br0Var.e != null && br0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < br0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((y57) br0Var.e.i.get(i2)).e1()));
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
                            br0Var.e.C(arrayList2, true);
                        }
                        br0Var.r = false;
                    }
                    yq0Var.setItemAnimator(null);
                    break;
                } else {
                    yq0Var.L0(false);
                    if (na9Var != null) {
                        na9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                xe1 xe1Var = (xe1) obj;
                if (i == 0) {
                    xe1Var.j0();
                } else {
                    xe1Var.b.L0(false);
                    na9Var.a.setPressed(true);
                }
                if (na9Var != null) {
                    na9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                g72 g72Var = (g72) obj;
                frb frbVar = g72Var.s;
                if (i != 0) {
                    frbVar.setItemAnimator(g72Var.w);
                    frbVar.L0(false);
                    na9Var.a.setPressed(true);
                    nrb.h(pqb.h5, g72Var.a, na9Var.a);
                    break;
                }
                break;
            case 4:
                aa2 aa2Var = (aa2) obj;
                ba2 ba2Var = aa2Var.i3;
                if (i == 0) {
                    ba2Var.M = false;
                    if (aa2Var.g3) {
                        TLRPC.Chat chat = ba2Var.Y;
                        ArrayList arrayList3 = ba2Var.O;
                        ArrayList arrayList4 = ba2Var.N;
                        if (chat != null) {
                            aa2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ba2Var.Y;
                            tL_inputChannel.channel_id = chat2.id;
                            tL_inputChannel.access_hash = chat2.access_hash;
                            tL_channels_reorderUsernames.channel = tL_inputChannel;
                            ArrayList<String> arrayList5 = new ArrayList<>();
                            for (int i4 = 0; i4 < arrayList4.size(); i4++) {
                                if (((TLRPC.TL_username) arrayList4.get(i4)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList4.get(i4)).username);
                                }
                            }
                            for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                                if (((TLRPC.TL_username) arrayList3.get(i5)).active) {
                                    arrayList5.add(((TLRPC.TL_username) arrayList3.get(i5)).username);
                                }
                            }
                            tL_channels_reorderUsernames.order = arrayList5;
                            ba2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new gf2(b2));
                            ba2Var.Y.usernames.clear();
                            ba2Var.Y.usernames.addAll(arrayList4);
                            ba2Var.Y.usernames.addAll(arrayList3);
                            ba2Var.getMessagesController().a4(ba2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    ba2Var.M = true;
                    aa2Var.L0(false);
                    na9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((yj8) obj).c.L0(false);
                    na9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((ky9) obj).b.L0(false);
                    na9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                dla dlaVar = (dla) obj;
                jz9 jz9Var = dlaVar.n;
                if (na9Var != null && (xiaVar = dlaVar.s) != null) {
                    xiaVar.h1(false);
                }
                if (i == 0) {
                    gl.r(jz9Var);
                    gl.e3(jz9Var, 300L);
                    break;
                }
                break;
            case 8:
                hcc hccVar = (hcc) obj;
                if (na9Var != null) {
                    hccVar.h1(false);
                }
                if (i == 0) {
                    ccc cccVar = hccVar.g3;
                    if (cccVar.M) {
                        cccVar.F(cccVar.L);
                    }
                    if (hccVar.l3 != null) {
                        hccVar.J1();
                        hccVar.l3 = null;
                        break;
                    }
                } else {
                    hccVar.L0(false);
                    if (na9Var != null) {
                        View view = na9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof dj9) {
                            dj9 dj9Var = (dj9) view.getBackground();
                            if (!dj9Var.c) {
                                dj9Var.c = true;
                                dj9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            hccVar.l3 = na9Var;
                            hccVar.M1(na9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // jv5
    public final void r(na9 na9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        yj8 yj8Var = (yj8) this.f;
        return !yj8Var.J || i - yj8Var.o0 >= yj8Var.y;
    }

    public final vv9 v(na9 na9Var) {
        int b;
        ArrayList arrayList = ((dla) this.f).f;
        if (na9Var == null || (b = na9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (vv9) arrayList.get(b);
    }

    private final void A(na9 na9Var) {
    }

    private final void B(na9 na9Var) {
    }

    private final void C(na9 na9Var) {
    }

    private final void D(na9 na9Var) {
    }

    private final void E(na9 na9Var) {
    }

    private final void F(na9 na9Var) {
    }

    private final void G(na9 na9Var) {
    }

    private final void H(na9 na9Var) {
    }

    private final void y(na9 na9Var) {
    }

    private final void z(na9 na9Var) {
    }

    private final void w(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, na9 na9Var, na9 na9Var2, int i, int i2, int i3) {
    }
}
