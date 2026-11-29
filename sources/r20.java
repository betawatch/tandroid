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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r20 extends ew5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // ew5
    public final void a(RecyclerView recyclerView, xa9 xa9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, xa9Var);
                View view = xa9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, xa9Var);
                xa9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, xa9Var);
                View view2 = xa9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, xa9Var);
                View view3 = xa9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, xa9Var);
                xa9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, xa9Var);
                xa9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, xa9Var);
                xa9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, xa9Var);
                xa9Var.a.setPressed(false);
                break;
            case 8:
                scc sccVar = (scc) this.f;
                super.a(recyclerView, xa9Var);
                View view4 = xa9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof nj9) {
                    nj9 nj9Var = (nj9) view4.getBackground();
                    if (nj9Var.c) {
                        nj9Var.c = false;
                        nj9Var.invalidateSelf();
                    }
                }
                if (sccVar.F1()) {
                    sccVar.K1(xa9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(r53.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, xa9Var);
                break;
        }
    }

    @Override // ew5
    public final int f(RecyclerView recyclerView, xa9 xa9Var) {
        fw9 v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (xa9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                gs0 gs0Var = (gs0) obj;
                if (!gs0Var.a0.H.F1 || !gs0Var.w.L(xa9Var.b())) {
                    break;
                } else {
                    gs0Var.f.setItemAnimator(gs0Var.n);
                    break;
                }
            case 2:
                if (xa9Var.f != 4 || !((rf1) xa9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (xa9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (xa9Var.f != 1 || !((rf1) xa9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (xa9Var.f != 5 || !u(xa9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                sy9 sy9Var = (sy9) obj;
                if (xa9Var.b() >= sy9Var.w && xa9Var.b() < sy9Var.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = ew5.m(0, 0);
                zla zlaVar = ((kla) obj).y;
                if (zlaVar.F1 && recyclerView.getAdapter() != zlaVar.V && (v = v(xa9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                scc sccVar = (scc) obj;
                if (sccVar.k3 && sccVar.g3.H(xa9Var.b()) >= 0) {
                    boolean z = sccVar.f3.o;
                    boolean z2 = sccVar.j3;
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
                if (!((wlc) obj).E.z(xa9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return ew5.m(0, 0);
    }

    @Override // ew5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((gs0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((sy9) obj).J.u();
            case 8:
                scc sccVar = (scc) obj;
                return sccVar.k3 && sccVar.m3;
            default:
                return super.l();
        }
    }

    @Override // ew5
    public final void n(Canvas canvas, RecyclerView recyclerView, xa9 xa9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                scc sccVar = (scc) obj;
                if (i != 2 || z || !sccVar.F1()) {
                    super.n(canvas, recyclerView, xa9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        sccVar.J1(xa9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, xa9Var, f, f2, i, z);
                ((wlc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, xa9Var, f, f2, i, z);
                break;
        }
    }

    @Override // ew5
    public final boolean o(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = xa9Var.b();
                int b3 = xa9Var2.b();
                i30 i30Var = (i30) obj;
                if (!i30Var.o2) {
                    i30Var.p2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    i30Var.p2.c(b2 - 1, b3 - 1);
                }
                i30Var.q2.clear();
                i30Var.q2.addAll(i30Var.p2.c);
                i30Var.t1.j(b2, b3);
                break;
            case 1:
                bs0 bs0Var = ((gs0) obj).w;
                if (!bs0Var.L(xa9Var.b()) || !bs0Var.L(xa9Var2.b())) {
                    break;
                } else {
                    int b4 = xa9Var.b();
                    int b5 = xa9Var2.b();
                    ArrayList arrayList2 = bs0Var.n;
                    m8b m8bVar = bs0Var.e;
                    if (m8bVar != null && b4 >= 0 && b4 < m8bVar.i.size() && b5 >= 0 && b5 < bs0Var.e.i.size()) {
                        if (um8.A(bs0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < bs0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((s67) bs0Var.e.i.get(i5)).e1()));
                            }
                        } else {
                            arrayList = new ArrayList(bs0Var.e.g);
                        }
                        if (!bs0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            bs0Var.r = true;
                        }
                        s67 s67Var = (s67) bs0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(s67Var.e1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(s67Var.e1()));
                        bs0Var.e.C(arrayList, false);
                        bs0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (xa9Var.f == xa9Var2.f) {
                    View view = xa9Var2.a;
                    if (!(view instanceof rf1) || ((rf1) view).H) {
                        of1 of1Var = ((vf1) obj).c;
                        int b6 = xa9Var.b();
                        int b7 = xa9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        vf1 vf1Var = of1Var.c;
                        ArrayList arrayList3 = vf1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                vf1Var.d = true;
                            }
                            arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                            of1Var.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                of1Var.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                of1Var.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (xa9Var.f != xa9Var2.f) {
                    break;
                } else {
                    s30 s30Var = ((d82) obj).r;
                    int b8 = xa9Var.b();
                    int b9 = xa9Var2.b();
                    d82 d82Var = (d82) s30Var.e;
                    int i9 = d82Var.u0;
                    uj8 uj8Var = d82Var.n1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = d82Var.N) && i11 < i) {
                        lj8 b10 = uj8Var.b(i10);
                        SparseArray sparseArray = uj8Var.a;
                        sparseArray.put(i10, uj8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = d82Var.L;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = d82Var.M;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        s30Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (xa9Var.f == xa9Var2.f) {
                    View view2 = xa9Var2.a;
                    if (!(view2 instanceof rf1) || ((rf1) view2).H) {
                        wa2 wa2Var = ((xa2) obj).f3;
                        int b11 = xa9Var.b();
                        int b12 = xa9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        xa2 xa2Var = wa2Var.c;
                        ya2 ya2Var = xa2Var.i3;
                        ArrayList arrayList4 = ya2Var.O;
                        if (i12 < ya2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                xa2Var.g3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            wa2Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                wa2Var.h(b11, 3);
                                wa2Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (xa9Var.f != xa9Var2.f || !u(xa9Var.b()) || !u(xa9Var2.b())) {
                    break;
                } else {
                    gk8 gk8Var = ((ik8) obj).b;
                    int b13 = xa9Var.b();
                    int b14 = xa9Var2.b();
                    ik8 ik8Var = gk8Var.d;
                    int i14 = ik8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = ik8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = ik8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = ik8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = ik8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        gk8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = xa9Var2.b();
                sy9 sy9Var = (sy9) obj;
                ArrayList arrayList5 = sy9Var.e;
                if (b15 >= sy9Var.w && xa9Var2.b() < sy9Var.x) {
                    int b16 = xa9Var.b();
                    int b17 = xa9Var2.b();
                    int i18 = sy9Var.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - sy9Var.w);
                    s67 s67Var2 = (s67) arrayList5.get(i19);
                    s67 s67Var3 = (s67) arrayList5.get(i20);
                    arrayList5.set(i19, s67Var3);
                    arrayList5.set(i20, s67Var2);
                    sr3 q = sr3.q(sy9Var.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(s67Var2);
                    int indexOf2 = arrayList6.indexOf(s67Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, s67Var3);
                        arrayList6.set(indexOf2, s67Var2);
                    }
                    q.y();
                    sy9Var.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                kla klaVar = (kla) obj;
                ArrayList arrayList7 = klaVar.f;
                zla zlaVar = klaVar.y;
                if (zlaVar.F1 && recyclerView.getAdapter() != zlaVar.V) {
                    fw9 v = v(xa9Var);
                    fw9 v2 = v(xa9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = xa9Var.b();
                        int b19 = xa9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        klaVar.j(b18, b19);
                        klaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                scc sccVar = (scc) obj;
                ncc nccVar = sccVar.g3;
                if (nccVar.H(xa9Var.b()) < 0 || nccVar.H(xa9Var.b()) != nccVar.H(xa9Var2.b())) {
                    break;
                } else {
                    int b20 = xa9Var.b();
                    int b21 = xa9Var2.b();
                    ArrayList arrayList8 = nccVar.E;
                    if (nccVar.N != null) {
                        int H = nccVar.H(b20);
                        int H2 = nccVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = nccVar.J(b20);
                            boolean J2 = nccVar.J(b21);
                            arrayList8.add(b21, (ebc) arrayList8.remove(b20));
                            nccVar.j(b20, b21);
                            if (nccVar.J(b21) != J) {
                                nccVar.h(b21, 3);
                            }
                            if (nccVar.J(b20) != J2) {
                                nccVar.h(b20, 3);
                            }
                            if (nccVar.M && (i3 = nccVar.L) != H) {
                                nccVar.F(i3);
                            }
                            nccVar.M = true;
                            nccVar.L = H;
                        }
                    }
                    sccVar.M1();
                    break;
                }
                break;
            default:
                int b22 = xa9Var.b();
                int b23 = xa9Var2.b();
                wlc wlcVar = (wlc) obj;
                ArrayList arrayList9 = wlcVar.h;
                if (!wlcVar.E.z(b22) || !wlcVar.E.z(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    wlcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((tlc) obj3).a));
                    }
                    wlcVar.E.J(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // ew5
    public final void p(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, xa9Var, xa9Var2, i, i2, i3);
                break;
        }
    }

    @Override // ew5
    public final void q(xa9 xa9Var, int i) {
        eja ejaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                p20 p20Var = ((i30) obj).r1;
                if (xa9Var != null) {
                    p20Var.g1(false);
                }
                if (i != 0) {
                    p20Var.K0(false);
                    if (xa9Var != null) {
                        xa9Var.a.setPressed(true);
                    }
                }
                if (xa9Var != null) {
                    xa9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                gs0 gs0Var = (gs0) obj;
                yr0 yr0Var = gs0Var.f;
                if (xa9Var != null) {
                    yr0Var.g1(false);
                }
                if (i == 0) {
                    bs0 bs0Var = gs0Var.w;
                    ArrayList arrayList = bs0Var.n;
                    if (bs0Var.e != null && bs0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < bs0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((s67) bs0Var.e.i.get(i2)).e1()));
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
                            bs0Var.e.C(arrayList2, true);
                        }
                        bs0Var.r = false;
                    }
                    yr0Var.setItemAnimator(null);
                    break;
                } else {
                    yr0Var.K0(false);
                    if (xa9Var != null) {
                        xa9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                vf1 vf1Var = (vf1) obj;
                if (i == 0) {
                    vf1Var.l0();
                } else {
                    vf1Var.b.K0(false);
                    xa9Var.a.setPressed(true);
                }
                if (xa9Var != null) {
                    xa9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                d82 d82Var = (d82) obj;
                srb srbVar = d82Var.s;
                if (i != 0) {
                    srbVar.setItemAnimator(d82Var.w);
                    srbVar.K0(false);
                    xa9Var.a.setPressed(true);
                    asb.h(brb.h5, d82Var.a, xa9Var.a);
                    break;
                }
                break;
            case 4:
                xa2 xa2Var = (xa2) obj;
                ya2 ya2Var = xa2Var.i3;
                if (i == 0) {
                    ya2Var.M = false;
                    if (xa2Var.g3) {
                        TLRPC.Chat chat = ya2Var.Y;
                        ArrayList arrayList3 = ya2Var.O;
                        ArrayList arrayList4 = ya2Var.N;
                        if (chat != null) {
                            xa2Var.g3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ya2Var.Y;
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
                            ya2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new dg2(b2));
                            ya2Var.Y.usernames.clear();
                            ya2Var.Y.usernames.addAll(arrayList4);
                            ya2Var.Y.usernames.addAll(arrayList3);
                            ya2Var.getMessagesController().b4(ya2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    ya2Var.M = true;
                    xa2Var.K0(false);
                    xa9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((ik8) obj).c.K0(false);
                    xa9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((sy9) obj).b.K0(false);
                    xa9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                kla klaVar = (kla) obj;
                xy9 xy9Var = klaVar.n;
                if (xa9Var != null && (ejaVar = klaVar.s) != null) {
                    ejaVar.g1(false);
                }
                if (i == 0) {
                    hm.r(xy9Var);
                    hm.d3(xy9Var, 300L);
                    break;
                }
                break;
            case 8:
                scc sccVar = (scc) obj;
                if (xa9Var != null) {
                    sccVar.g1(false);
                }
                if (i == 0) {
                    ncc nccVar = sccVar.g3;
                    if (nccVar.M) {
                        nccVar.F(nccVar.L);
                    }
                    if (sccVar.l3 != null) {
                        sccVar.I1();
                        sccVar.l3 = null;
                        break;
                    }
                } else {
                    sccVar.K0(false);
                    if (xa9Var != null) {
                        View view = xa9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof nj9) {
                            nj9 nj9Var = (nj9) view.getBackground();
                            if (!nj9Var.c) {
                                nj9Var.c = true;
                                nj9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            sccVar.l3 = xa9Var;
                            sccVar.L1(xa9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // ew5
    public final void r(xa9 xa9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        ik8 ik8Var = (ik8) this.f;
        return !ik8Var.J || i - ik8Var.o0 >= ik8Var.y;
    }

    public final fw9 v(xa9 xa9Var) {
        int b;
        ArrayList arrayList = ((kla) this.f).f;
        if (xa9Var == null || (b = xa9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (fw9) arrayList.get(b);
    }

    private final void A(xa9 xa9Var) {
    }

    private final void B(xa9 xa9Var) {
    }

    private final void C(xa9 xa9Var) {
    }

    private final void D(xa9 xa9Var) {
    }

    private final void E(xa9 xa9Var) {
    }

    private final void F(xa9 xa9Var) {
    }

    private final void G(xa9 xa9Var) {
    }

    private final void H(xa9 xa9Var) {
    }

    private final void y(xa9 xa9Var) {
    }

    private final void z(xa9 xa9Var) {
    }

    private final void w(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, xa9 xa9Var, xa9 xa9Var2, int i, int i2, int i3) {
    }
}
