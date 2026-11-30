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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r10 extends mw5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r10(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // mw5
    public final void a(RecyclerView recyclerView, ub9 ub9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ub9Var);
                View view = ub9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, ub9Var);
                ub9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, ub9Var);
                View view2 = ub9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, ub9Var);
                View view3 = ub9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, ub9Var);
                ub9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, ub9Var);
                ub9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, ub9Var);
                ub9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, ub9Var);
                ub9Var.a.setPressed(false);
                break;
            case 8:
                odc odcVar = (odc) this.f;
                super.a(recyclerView, ub9Var);
                View view4 = ub9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof kk9) {
                    kk9 kk9Var = (kk9) view4.getBackground();
                    if (kk9Var.c) {
                        kk9Var.c = false;
                        kk9Var.invalidateSelf();
                    }
                }
                if (odcVar.G1()) {
                    odcVar.L1(ub9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(v43.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, ub9Var);
                break;
        }
    }

    @Override // mw5
    public final int f(RecyclerView recyclerView, ub9 ub9Var) {
        dx9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (ub9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                gr0 gr0Var = (gr0) obj;
                if (!gr0Var.a0.H.F1 || !gr0Var.w.L(ub9Var.b())) {
                    break;
                } else {
                    gr0Var.f.setItemAnimator(gr0Var.n);
                    break;
                }
            case 2:
                if (ub9Var.f != 4 || !((te1) ub9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (ub9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (ub9Var.f != 1 || !((te1) ub9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (ub9Var.f != 5 || !u(ub9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                rz9 rz9Var = (rz9) obj;
                if (ub9Var.b() >= rz9Var.w && ub9Var.b() < rz9Var.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = mw5.m(0, 0);
                yma ymaVar = ((jma) obj).y;
                if (ymaVar.F1 && recyclerView.getAdapter() != ymaVar.V && (v = v(ub9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                odc odcVar = (odc) obj;
                if (odcVar.k3 && odcVar.g3.H(ub9Var.b()) >= 0) {
                    boolean z = odcVar.f3.o;
                    boolean z2 = odcVar.j3;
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
                if (!((tmc) obj).E.z(ub9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return mw5.m(0, 0);
    }

    @Override // mw5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((gr0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((rz9) obj).J.u();
            case 8:
                odc odcVar = (odc) obj;
                return odcVar.k3 && odcVar.m3;
            default:
                return super.l();
        }
    }

    @Override // mw5
    public final void n(Canvas canvas, RecyclerView recyclerView, ub9 ub9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                odc odcVar = (odc) obj;
                if (i != 2 || z || !odcVar.G1()) {
                    super.n(canvas, recyclerView, ub9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        odcVar.K1(ub9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, ub9Var, f, f2, i, z);
                ((tmc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, ub9Var, f, f2, i, z);
                break;
        }
    }

    @Override // mw5
    public final boolean o(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = ub9Var.b();
                int b3 = ub9Var2.b();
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
                if (!br0Var.L(ub9Var.b()) || !br0Var.L(ub9Var2.b())) {
                    break;
                } else {
                    int b4 = ub9Var.b();
                    int b5 = ub9Var2.b();
                    ArrayList arrayList2 = br0Var.n;
                    m9b m9bVar = br0Var.e;
                    if (m9bVar != null && b4 >= 0 && b4 < m9bVar.i.size() && b5 >= 0 && b5 < br0Var.e.i.size()) {
                        if (tn8.A(br0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < br0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((a77) br0Var.e.i.get(i5)).e1()));
                            }
                        } else {
                            arrayList = new ArrayList(br0Var.e.g);
                        }
                        if (!br0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            br0Var.r = true;
                        }
                        a77 a77Var = (a77) br0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(a77Var.e1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(a77Var.e1()));
                        br0Var.e.C(arrayList, false);
                        br0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (ub9Var.f == ub9Var2.f) {
                    View view = ub9Var2.a;
                    if (!(view instanceof te1) || ((te1) view).H) {
                        qe1 qe1Var = ((xe1) obj).c;
                        int b6 = ub9Var.b();
                        int b7 = ub9Var2.b();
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
                if (ub9Var.f != ub9Var2.f) {
                    break;
                } else {
                    s20 s20Var = ((h72) obj).r;
                    int b8 = ub9Var.b();
                    int b9 = ub9Var2.b();
                    h72 h72Var = (h72) s20Var.e;
                    int i9 = h72Var.u0;
                    tk8 tk8Var = h72Var.n1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = h72Var.N) && i11 < i) {
                        kk8 b10 = tk8Var.b(i10);
                        SparseArray sparseArray = tk8Var.a;
                        sparseArray.put(i10, tk8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = h72Var.L;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = h72Var.M;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        s20Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (ub9Var.f == ub9Var2.f) {
                    View view2 = ub9Var2.a;
                    if (!(view2 instanceof te1) || ((te1) view2).H) {
                        aa2 aa2Var = ((ba2) obj).f3;
                        int b11 = ub9Var.b();
                        int b12 = ub9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        ba2 ba2Var = aa2Var.c;
                        ca2 ca2Var = ba2Var.i3;
                        ArrayList arrayList4 = ca2Var.O;
                        if (i12 < ca2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                ba2Var.g3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            aa2Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                aa2Var.h(b11, 3);
                                aa2Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (ub9Var.f != ub9Var2.f || !u(ub9Var.b()) || !u(ub9Var2.b())) {
                    break;
                } else {
                    fl8 fl8Var = ((hl8) obj).b;
                    int b13 = ub9Var.b();
                    int b14 = ub9Var2.b();
                    hl8 hl8Var = fl8Var.d;
                    int i14 = hl8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = hl8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = hl8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = hl8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = hl8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        fl8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = ub9Var2.b();
                rz9 rz9Var = (rz9) obj;
                ArrayList arrayList5 = rz9Var.e;
                if (b15 >= rz9Var.w && ub9Var2.b() < rz9Var.x) {
                    int b16 = ub9Var.b();
                    int b17 = ub9Var2.b();
                    int i18 = rz9Var.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - rz9Var.w);
                    a77 a77Var2 = (a77) arrayList5.get(i19);
                    a77 a77Var3 = (a77) arrayList5.get(i20);
                    arrayList5.set(i19, a77Var3);
                    arrayList5.set(i20, a77Var2);
                    yq3 q = yq3.q(rz9Var.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(a77Var2);
                    int indexOf2 = arrayList6.indexOf(a77Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, a77Var3);
                        arrayList6.set(indexOf2, a77Var2);
                    }
                    q.y();
                    rz9Var.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                jma jmaVar = (jma) obj;
                ArrayList arrayList7 = jmaVar.f;
                yma ymaVar = jmaVar.y;
                if (ymaVar.F1 && recyclerView.getAdapter() != ymaVar.V) {
                    dx9 v = v(ub9Var);
                    dx9 v2 = v(ub9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = ub9Var.b();
                        int b19 = ub9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        jmaVar.j(b18, b19);
                        jmaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                odc odcVar = (odc) obj;
                jdc jdcVar = odcVar.g3;
                if (jdcVar.H(ub9Var.b()) < 0 || jdcVar.H(ub9Var.b()) != jdcVar.H(ub9Var2.b())) {
                    break;
                } else {
                    int b20 = ub9Var.b();
                    int b21 = ub9Var2.b();
                    ArrayList arrayList8 = jdcVar.E;
                    if (jdcVar.N != null) {
                        int H = jdcVar.H(b20);
                        int H2 = jdcVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = jdcVar.J(b20);
                            boolean J2 = jdcVar.J(b21);
                            arrayList8.add(b21, (acc) arrayList8.remove(b20));
                            jdcVar.j(b20, b21);
                            if (jdcVar.J(b21) != J) {
                                jdcVar.h(b21, 3);
                            }
                            if (jdcVar.J(b20) != J2) {
                                jdcVar.h(b20, 3);
                            }
                            if (jdcVar.M && (i3 = jdcVar.L) != H) {
                                jdcVar.F(i3);
                            }
                            jdcVar.M = true;
                            jdcVar.L = H;
                        }
                    }
                    odcVar.N1();
                    break;
                }
                break;
            default:
                int b22 = ub9Var.b();
                int b23 = ub9Var2.b();
                tmc tmcVar = (tmc) obj;
                ArrayList arrayList9 = tmcVar.h;
                if (!tmcVar.E.z(b22) || !tmcVar.E.z(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    tmcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((qmc) obj3).a));
                    }
                    tmcVar.E.J(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // mw5
    public final void p(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, ub9Var, ub9Var2, i, i2, i3);
                break;
        }
    }

    @Override // mw5
    public final void q(ub9 ub9Var, int i) {
        dka dkaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                p10 p10Var = ((i20) obj).r1;
                if (ub9Var != null) {
                    p10Var.h1(false);
                }
                if (i != 0) {
                    p10Var.L0(false);
                    if (ub9Var != null) {
                        ub9Var.a.setPressed(true);
                    }
                }
                if (ub9Var != null) {
                    ub9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                gr0 gr0Var = (gr0) obj;
                yq0 yq0Var = gr0Var.f;
                if (ub9Var != null) {
                    yq0Var.h1(false);
                }
                if (i == 0) {
                    br0 br0Var = gr0Var.w;
                    ArrayList arrayList = br0Var.n;
                    if (br0Var.e != null && br0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < br0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((a77) br0Var.e.i.get(i2)).e1()));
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
                    if (ub9Var != null) {
                        ub9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                xe1 xe1Var = (xe1) obj;
                if (i == 0) {
                    xe1Var.k0();
                } else {
                    xe1Var.b.L0(false);
                    ub9Var.a.setPressed(true);
                }
                if (ub9Var != null) {
                    ub9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                h72 h72Var = (h72) obj;
                nsb nsbVar = h72Var.s;
                if (i != 0) {
                    nsbVar.setItemAnimator(h72Var.w);
                    nsbVar.L0(false);
                    ub9Var.a.setPressed(true);
                    vsb.h(xrb.h5, h72Var.a, ub9Var.a);
                    break;
                }
                break;
            case 4:
                ba2 ba2Var = (ba2) obj;
                ca2 ca2Var = ba2Var.i3;
                if (i == 0) {
                    ca2Var.M = false;
                    if (ba2Var.g3) {
                        TLRPC.Chat chat = ca2Var.Y;
                        ArrayList arrayList3 = ca2Var.O;
                        ArrayList arrayList4 = ca2Var.N;
                        if (chat != null) {
                            ba2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ca2Var.Y;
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
                            ca2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new hf2(b2));
                            ca2Var.Y.usernames.clear();
                            ca2Var.Y.usernames.addAll(arrayList4);
                            ca2Var.Y.usernames.addAll(arrayList3);
                            ca2Var.getMessagesController().a4(ca2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    ca2Var.M = true;
                    ba2Var.L0(false);
                    ub9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((hl8) obj).c.L0(false);
                    ub9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((rz9) obj).b.L0(false);
                    ub9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                jma jmaVar = (jma) obj;
                q0a q0aVar = jmaVar.n;
                if (ub9Var != null && (dkaVar = jmaVar.s) != null) {
                    dkaVar.h1(false);
                }
                if (i == 0) {
                    hl.r(q0aVar);
                    hl.e3(q0aVar, 300L);
                    break;
                }
                break;
            case 8:
                odc odcVar = (odc) obj;
                if (ub9Var != null) {
                    odcVar.h1(false);
                }
                if (i == 0) {
                    jdc jdcVar = odcVar.g3;
                    if (jdcVar.M) {
                        jdcVar.F(jdcVar.L);
                    }
                    if (odcVar.l3 != null) {
                        odcVar.J1();
                        odcVar.l3 = null;
                        break;
                    }
                } else {
                    odcVar.L0(false);
                    if (ub9Var != null) {
                        View view = ub9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof kk9) {
                            kk9 kk9Var = (kk9) view.getBackground();
                            if (!kk9Var.c) {
                                kk9Var.c = true;
                                kk9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            odcVar.l3 = ub9Var;
                            odcVar.M1(ub9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // mw5
    public final void r(ub9 ub9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        hl8 hl8Var = (hl8) this.f;
        return !hl8Var.J || i - hl8Var.o0 >= hl8Var.y;
    }

    public final dx9 v(ub9 ub9Var) {
        int b;
        ArrayList arrayList = ((jma) this.f).f;
        if (ub9Var == null || (b = ub9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (dx9) arrayList.get(b);
    }

    private final void A(ub9 ub9Var) {
    }

    private final void B(ub9 ub9Var) {
    }

    private final void C(ub9 ub9Var) {
    }

    private final void D(ub9 ub9Var) {
    }

    private final void E(ub9 ub9Var) {
    }

    private final void F(ub9 ub9Var) {
    }

    private final void G(ub9 ub9Var) {
    }

    private final void H(ub9 ub9Var) {
    }

    private final void y(ub9 ub9Var) {
    }

    private final void z(ub9 ub9Var) {
    }

    private final void w(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, ub9 ub9Var, ub9 ub9Var2, int i, int i2, int i3) {
    }
}
