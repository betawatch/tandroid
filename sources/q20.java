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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class q20 extends qy5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // qy5
    public final void a(RecyclerView recyclerView, ue9 ue9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ue9Var);
                View view = ue9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, ue9Var);
                ue9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, ue9Var);
                View view2 = ue9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, ue9Var);
                View view3 = ue9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, ue9Var);
                ue9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, ue9Var);
                ue9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, ue9Var);
                ue9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, ue9Var);
                ue9Var.a.setPressed(false);
                break;
            case 8:
                fhc fhcVar = (fhc) this.f;
                super.a(recyclerView, ue9Var);
                View view4 = ue9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof kn9) {
                    kn9 kn9Var = (kn9) view4.getBackground();
                    if (kn9Var.c) {
                        kn9Var.c = false;
                        kn9Var.invalidateSelf();
                    }
                }
                if (fhcVar.J1()) {
                    fhcVar.O1(ue9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(j63.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, ue9Var);
                break;
        }
    }

    @Override // qy5
    public final int f(RecyclerView recyclerView, ue9 ue9Var) {
        d0a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (ue9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                es0 es0Var = (es0) obj;
                if (!es0Var.a0.H.F1 || !es0Var.w.L(ue9Var.b())) {
                    break;
                } else {
                    es0Var.f.setItemAnimator(es0Var.n);
                    break;
                }
            case 2:
                if (ue9Var.f != 4 || !((sf1) ue9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (ue9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (ue9Var.f != 1 || !((sf1) ue9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (ue9Var.f != 5 || !u(ue9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                r2a r2aVar = (r2a) obj;
                if (ue9Var.b() >= r2aVar.w && ue9Var.b() < r2aVar.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = qy5.m(0, 0);
                bqa bqaVar = ((mpa) obj).y;
                if (bqaVar.F1 && recyclerView.getAdapter() != bqaVar.V && (v = v(ue9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                fhc fhcVar = (fhc) obj;
                if (fhcVar.k3 && fhcVar.g3.H(ue9Var.b()) >= 0) {
                    boolean z = fhcVar.f3.o;
                    boolean z2 = fhcVar.j3;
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
                if (!((lqc) obj).E.z(ue9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return qy5.m(0, 0);
    }

    @Override // qy5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((es0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((r2a) obj).J.A0();
            case 8:
                fhc fhcVar = (fhc) obj;
                return fhcVar.k3 && fhcVar.m3;
            default:
                return super.l();
        }
    }

    @Override // qy5
    public final void n(Canvas canvas, RecyclerView recyclerView, ue9 ue9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                fhc fhcVar = (fhc) obj;
                if (i != 2 || z || !fhcVar.J1()) {
                    super.n(canvas, recyclerView, ue9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        fhcVar.N1(ue9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, ue9Var, f, f2, i, z);
                ((lqc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, ue9Var, f, f2, i, z);
                break;
        }
    }

    @Override // qy5
    public final boolean o(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = ue9Var.b();
                int b3 = ue9Var2.b();
                g30 g30Var = (g30) obj;
                if (!g30Var.k2) {
                    g30Var.l2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    g30Var.l2.c(b2 - 1, b3 - 1);
                }
                g30Var.m2.clear();
                g30Var.m2.addAll(g30Var.l2.c);
                g30Var.p1.j(b2, b3);
                break;
            case 1:
                zr0 zr0Var = ((es0) obj).w;
                if (!zr0Var.L(ue9Var.b()) || !zr0Var.L(ue9Var2.b())) {
                    break;
                } else {
                    int b4 = ue9Var.b();
                    int b5 = ue9Var2.b();
                    ArrayList arrayList2 = zr0Var.n;
                    zcb zcbVar = zr0Var.e;
                    if (zcbVar != null && b4 >= 0 && b4 < zcbVar.i.size() && b5 >= 0 && b5 < zr0Var.e.i.size()) {
                        if (xq8.A(zr0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < zr0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((e97) zr0Var.e.i.get(i5)).f1()));
                            }
                        } else {
                            arrayList = new ArrayList(zr0Var.e.g);
                        }
                        if (!zr0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            zr0Var.r = true;
                        }
                        e97 e97Var = (e97) zr0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(e97Var.f1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(e97Var.f1()));
                        zr0Var.e.C(arrayList, false);
                        zr0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (ue9Var.f == ue9Var2.f) {
                    View view = ue9Var2.a;
                    if (!(view instanceof sf1) || ((sf1) view).H) {
                        pf1 pf1Var = ((wf1) obj).c;
                        int b6 = ue9Var.b();
                        int b7 = ue9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        wf1 wf1Var = pf1Var.c;
                        ArrayList arrayList3 = wf1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                wf1Var.d = true;
                            }
                            arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                            pf1Var.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                pf1Var.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                pf1Var.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (ue9Var.f != ue9Var2.f) {
                    break;
                } else {
                    q30 q30Var = ((o82) obj).K;
                    int b8 = ue9Var.b();
                    int b9 = ue9Var2.b();
                    o82 o82Var = (o82) q30Var.e;
                    int i9 = o82Var.F0;
                    vn8 vn8Var = o82Var.z1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = o82Var.b0) && i11 < i) {
                        mn8 b10 = vn8Var.b(i10);
                        SparseArray sparseArray = vn8Var.a;
                        sparseArray.put(i10, vn8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = o82Var.W;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = o82Var.a0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        q30Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (ue9Var.f == ue9Var2.f) {
                    View view2 = ue9Var2.a;
                    if (!(view2 instanceof sf1) || ((sf1) view2).H) {
                        hb2 hb2Var = ((ib2) obj).f3;
                        int b11 = ue9Var.b();
                        int b12 = ue9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        ib2 ib2Var = hb2Var.c;
                        jb2 jb2Var = ib2Var.i3;
                        ArrayList arrayList4 = jb2Var.O;
                        if (i12 < jb2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                ib2Var.g3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            hb2Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                hb2Var.h(b11, 3);
                                hb2Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (ue9Var.f != ue9Var2.f || !u(ue9Var.b()) || !u(ue9Var2.b())) {
                    break;
                } else {
                    ho8 ho8Var = ((jo8) obj).b;
                    int b13 = ue9Var.b();
                    int b14 = ue9Var2.b();
                    jo8 jo8Var = ho8Var.d;
                    int i14 = jo8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = jo8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = jo8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = jo8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = jo8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        ho8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = ue9Var2.b();
                r2a r2aVar = (r2a) obj;
                ArrayList arrayList5 = r2aVar.e;
                if (b15 >= r2aVar.w && ue9Var2.b() < r2aVar.x) {
                    int b16 = ue9Var.b();
                    int b17 = ue9Var2.b();
                    int i18 = r2aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - r2aVar.w);
                    e97 e97Var2 = (e97) arrayList5.get(i19);
                    e97 e97Var3 = (e97) arrayList5.get(i20);
                    arrayList5.set(i19, e97Var3);
                    arrayList5.set(i20, e97Var2);
                    os3 q = os3.q(r2aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(e97Var2);
                    int indexOf2 = arrayList6.indexOf(e97Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, e97Var3);
                        arrayList6.set(indexOf2, e97Var2);
                    }
                    q.y();
                    r2aVar.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                mpa mpaVar = (mpa) obj;
                ArrayList arrayList7 = mpaVar.f;
                bqa bqaVar = mpaVar.y;
                if (bqaVar.F1 && recyclerView.getAdapter() != bqaVar.V) {
                    d0a v = v(ue9Var);
                    d0a v2 = v(ue9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = ue9Var.b();
                        int b19 = ue9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        mpaVar.j(b18, b19);
                        mpaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                fhc fhcVar = (fhc) obj;
                ahc ahcVar = fhcVar.g3;
                if (ahcVar.H(ue9Var.b()) < 0 || ahcVar.H(ue9Var.b()) != ahcVar.H(ue9Var2.b())) {
                    break;
                } else {
                    int b20 = ue9Var.b();
                    int b21 = ue9Var2.b();
                    ArrayList arrayList8 = ahcVar.E;
                    if (ahcVar.N != null) {
                        int H = ahcVar.H(b20);
                        int H2 = ahcVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = ahcVar.J(b20);
                            boolean J2 = ahcVar.J(b21);
                            arrayList8.add(b21, (rfc) arrayList8.remove(b20));
                            ahcVar.j(b20, b21);
                            if (ahcVar.J(b21) != J) {
                                ahcVar.h(b21, 3);
                            }
                            if (ahcVar.J(b20) != J2) {
                                ahcVar.h(b20, 3);
                            }
                            if (ahcVar.M && (i3 = ahcVar.L) != H) {
                                ahcVar.F(i3);
                            }
                            ahcVar.M = true;
                            ahcVar.L = H;
                        }
                    }
                    fhcVar.Q1();
                    break;
                }
                break;
            default:
                int b22 = ue9Var.b();
                int b23 = ue9Var2.b();
                lqc lqcVar = (lqc) obj;
                ArrayList arrayList9 = lqcVar.h;
                if (!lqcVar.E.z(b22) || !lqcVar.E.z(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    lqcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((iqc) obj3).a));
                    }
                    lqcVar.E.K(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // qy5
    public final void p(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, ue9Var, ue9Var2, i, i2, i3);
                break;
        }
    }

    @Override // qy5
    public final void q(ue9 ue9Var, int i) {
        hna hnaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                o20 o20Var = ((g30) obj).n1;
                if (ue9Var != null) {
                    o20Var.h1(false);
                }
                if (i != 0) {
                    o20Var.M0(false);
                    if (ue9Var != null) {
                        ue9Var.a.setPressed(true);
                    }
                }
                if (ue9Var != null) {
                    ue9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                es0 es0Var = (es0) obj;
                wr0 wr0Var = es0Var.f;
                if (ue9Var != null) {
                    wr0Var.h1(false);
                }
                if (i == 0) {
                    zr0 zr0Var = es0Var.w;
                    ArrayList arrayList = zr0Var.n;
                    if (zr0Var.e != null && zr0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < zr0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((e97) zr0Var.e.i.get(i2)).f1()));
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
                            zr0Var.e.C(arrayList2, true);
                        }
                        zr0Var.r = false;
                    }
                    wr0Var.setItemAnimator(null);
                    break;
                } else {
                    wr0Var.M0(false);
                    if (ue9Var != null) {
                        ue9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                wf1 wf1Var = (wf1) obj;
                if (i == 0) {
                    wf1Var.l0();
                } else {
                    wf1Var.b.M0(false);
                    ue9Var.a.setPressed(true);
                }
                if (ue9Var != null) {
                    ue9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                o82 o82Var = (o82) obj;
                bwb bwbVar = o82Var.L;
                if (i != 0) {
                    bwbVar.setItemAnimator(o82Var.M);
                    bwbVar.M0(false);
                    ue9Var.a.setPressed(true);
                    jwb.h(lvb.h5, o82Var.c, ue9Var.a);
                    break;
                }
                break;
            case 4:
                ib2 ib2Var = (ib2) obj;
                jb2 jb2Var = ib2Var.i3;
                if (i == 0) {
                    jb2Var.M = false;
                    if (ib2Var.g3) {
                        TLRPC.Chat chat = jb2Var.Y;
                        ArrayList arrayList3 = jb2Var.O;
                        ArrayList arrayList4 = jb2Var.N;
                        if (chat != null) {
                            ib2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = jb2Var.Y;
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
                            jb2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new ng2(b2));
                            jb2Var.Y.usernames.clear();
                            jb2Var.Y.usernames.addAll(arrayList4);
                            jb2Var.Y.usernames.addAll(arrayList3);
                            jb2Var.getMessagesController().b4(jb2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    jb2Var.M = true;
                    ib2Var.M0(false);
                    ue9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((jo8) obj).c.M0(false);
                    ue9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((r2a) obj).b.M0(false);
                    ue9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                mpa mpaVar = (mpa) obj;
                yma ymaVar = mpaVar.n;
                if (ue9Var != null && (hnaVar = mpaVar.s) != null) {
                    hnaVar.h1(false);
                }
                if (i == 0) {
                    pl.r(ymaVar);
                    pl.f3(ymaVar, 300L);
                    break;
                }
                break;
            case 8:
                fhc fhcVar = (fhc) obj;
                if (ue9Var != null) {
                    fhcVar.h1(false);
                }
                if (i == 0) {
                    ahc ahcVar = fhcVar.g3;
                    if (ahcVar.M) {
                        ahcVar.F(ahcVar.L);
                    }
                    if (fhcVar.l3 != null) {
                        fhcVar.M1();
                        fhcVar.l3 = null;
                        break;
                    }
                } else {
                    fhcVar.M0(false);
                    if (ue9Var != null) {
                        View view = ue9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof kn9) {
                            kn9 kn9Var = (kn9) view.getBackground();
                            if (!kn9Var.c) {
                                kn9Var.c = true;
                                kn9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            fhcVar.l3 = ue9Var;
                            fhcVar.P1(ue9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // qy5
    public final void r(ue9 ue9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        jo8 jo8Var = (jo8) this.f;
        return !jo8Var.J || i - jo8Var.o0 >= jo8Var.y;
    }

    public final d0a v(ue9 ue9Var) {
        int b;
        ArrayList arrayList = ((mpa) this.f).f;
        if (ue9Var == null || (b = ue9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (d0a) arrayList.get(b);
    }

    private final void A(ue9 ue9Var) {
    }

    private final void B(ue9 ue9Var) {
    }

    private final void C(ue9 ue9Var) {
    }

    private final void D(ue9 ue9Var) {
    }

    private final void E(ue9 ue9Var) {
    }

    private final void F(ue9 ue9Var) {
    }

    private final void G(ue9 ue9Var) {
    }

    private final void H(ue9 ue9Var) {
    }

    private final void y(ue9 ue9Var) {
    }

    private final void z(ue9 ue9Var) {
    }

    private final void w(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, ue9 ue9Var, ue9 ue9Var2, int i, int i2, int i3) {
    }
}
