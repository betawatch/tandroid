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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v20 extends vy5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v20(Object obj, byte b) {
        this.e = b;
        this.f = obj;
    }

    @Override // vy5
    public final void a(RecyclerView recyclerView, ef9 ef9Var) {
        switch (this.e) {
            case 0:
                super.a(recyclerView, ef9Var);
                View view = ef9Var.a;
                view.setPressed(false);
                view.setTag(R.id.dragging, null);
                break;
            case 1:
                super.a(recyclerView, ef9Var);
                ef9Var.a.setPressed(false);
                break;
            case 2:
                super.a(recyclerView, ef9Var);
                View view2 = ef9Var.a;
                view2.setPressed(false);
                view2.setTag(R.id.dragging, null);
                break;
            case 3:
                super.a(recyclerView, ef9Var);
                View view3 = ef9Var.a;
                view3.setPressed(false);
                view3.setBackground(null);
                break;
            case 4:
                super.a(recyclerView, ef9Var);
                ef9Var.a.setPressed(false);
                break;
            case 5:
                super.a(recyclerView, ef9Var);
                ef9Var.a.setPressed(false);
                break;
            case 6:
                super.a(recyclerView, ef9Var);
                ef9Var.a.setPressed(false);
                break;
            case 7:
                super.a(recyclerView, ef9Var);
                ef9Var.a.setPressed(false);
                break;
            case 8:
                mhc mhcVar = (mhc) this.f;
                super.a(recyclerView, ef9Var);
                View view4 = ef9Var.a;
                view4.setPressed(false);
                if (view4.getBackground() instanceof vn9) {
                    vn9 vn9Var = (vn9) view4.getBackground();
                    if (vn9Var.c) {
                        vn9Var.c = false;
                        vn9Var.invalidateSelf();
                    }
                }
                if (mhcVar.K1()) {
                    mhcVar.P1(ef9Var);
                    view4.animate().scaleX(0.5f).scaleY(0.5f).setDuration(200L).setInterpolator(n63.h).start();
                    break;
                }
                break;
            default:
                super.a(recyclerView, ef9Var);
                break;
        }
    }

    @Override // vy5
    public final int f(RecyclerView recyclerView, ef9 ef9Var) {
        o0a v;
        byte b = this.e;
        int i = 15;
        Object obj = this.f;
        switch (b) {
            case 0:
                if (ef9Var.f == 0) {
                    break;
                }
                break;
            case 1:
                js0 js0Var = (js0) obj;
                if (!js0Var.a0.H.F1 || !js0Var.w.L(ef9Var.b())) {
                    break;
                } else {
                    js0Var.f.setItemAnimator(js0Var.n);
                    break;
                }
            case 2:
                if (ef9Var.f != 4 || !((yf1) ef9Var.a).H) {
                    break;
                } else {
                    break;
                }
                break;
            case 3:
                if (ef9Var.f == 5) {
                    break;
                } else {
                    break;
                }
            case 4:
                if (ef9Var.f != 1 || !((yf1) ef9Var.a).H) {
                    break;
                } else {
                    break;
                }
            case 5:
                if (ef9Var.f != 5 || !u(ef9Var.b())) {
                    break;
                } else {
                    break;
                }
                break;
            case 6:
                c3a c3aVar = (c3a) obj;
                if (ef9Var.b() >= c3aVar.w && ef9Var.b() < c3aVar.x) {
                    break;
                } else {
                    break;
                }
            case 7:
                int m = vy5.m(0, 0);
                oqa oqaVar = ((zpa) obj).y;
                if (oqaVar.F1 && recyclerView.getAdapter() != oqaVar.V && (v = v(ef9Var)) != null && v.b) {
                    break;
                }
                break;
            case 8:
                mhc mhcVar = (mhc) obj;
                if (mhcVar.l3 && mhcVar.h3.H(ef9Var.b()) >= 0) {
                    boolean z = mhcVar.g3.o;
                    boolean z2 = mhcVar.k3;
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
                if (!((sqc) obj).E.v(ef9Var.b())) {
                    break;
                } else {
                    break;
                }
        }
        return vy5.m(0, 0);
    }

    @Override // vy5
    public final boolean l() {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 1:
                return ((js0) obj).a0.H.F1;
            case 5:
                return true;
            case 6:
                return ((c3a) obj).J.v();
            case 8:
                mhc mhcVar = (mhc) obj;
                return mhcVar.l3 && mhcVar.n3;
            default:
                return super.l();
        }
    }

    @Override // vy5
    public final void n(Canvas canvas, RecyclerView recyclerView, ef9 ef9Var, float f, float f2, int i, boolean z) {
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case 8:
                mhc mhcVar = (mhc) obj;
                if (i != 2 || z || !mhcVar.K1()) {
                    super.n(canvas, recyclerView, ef9Var, f, f2, i, z);
                    if (i == 2 && z) {
                        mhcVar.O1(ef9Var);
                        break;
                    }
                }
                break;
            case 9:
                super.n(canvas, recyclerView, ef9Var, f, f2, i, z);
                ((sqc) obj).invalidate();
                break;
            default:
                super.n(canvas, recyclerView, ef9Var, f, f2, i, z);
                break;
        }
    }

    @Override // vy5
    public final boolean o(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2) {
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        byte b = this.e;
        Object obj = this.f;
        int i4 = 0;
        switch (b) {
            case 0:
                int b2 = ef9Var.b();
                int b3 = ef9Var2.b();
                l30 l30Var = (l30) obj;
                if (!l30Var.k2) {
                    l30Var.l2.c(b2, b3);
                } else if (b2 <= 0 || b3 <= 0) {
                    break;
                } else {
                    l30Var.l2.c(b2 - 1, b3 - 1);
                }
                l30Var.m2.clear();
                l30Var.m2.addAll(l30Var.l2.c);
                l30Var.p1.j(b2, b3);
                break;
            case 1:
                es0 es0Var = ((js0) obj).w;
                if (!es0Var.L(ef9Var.b()) || !es0Var.L(ef9Var2.b())) {
                    break;
                } else {
                    int b4 = ef9Var.b();
                    int b5 = ef9Var2.b();
                    ArrayList arrayList2 = es0Var.n;
                    idb idbVar = es0Var.e;
                    if (idbVar != null && b4 >= 0 && b4 < idbVar.i.size() && b5 >= 0 && b5 < es0Var.e.i.size()) {
                        if (er8.A(es0Var.e)) {
                            arrayList = new ArrayList();
                            for (int i5 = 0; i5 < es0Var.e.i.size(); i5++) {
                                arrayList.add(Integer.valueOf(((k97) es0Var.e.i.get(i5)).f1()));
                            }
                        } else {
                            arrayList = new ArrayList(es0Var.e.g);
                        }
                        if (!es0Var.r) {
                            arrayList2.clear();
                            arrayList2.addAll(arrayList);
                            es0Var.r = true;
                        }
                        k97 k97Var = (k97) es0Var.e.i.get(b4);
                        arrayList.remove(Integer.valueOf(k97Var.f1()));
                        arrayList.add(Utilities.j(b5, arrayList.size(), 0), Integer.valueOf(k97Var.f1()));
                        es0Var.e.C(arrayList, false);
                        es0Var.j(b4, b5);
                        break;
                    }
                }
                break;
            case 2:
                if (ef9Var.f == ef9Var2.f) {
                    View view = ef9Var2.a;
                    if (!(view instanceof yf1) || ((yf1) view).H) {
                        vf1 vf1Var = ((cg1) obj).c;
                        int b6 = ef9Var.b();
                        int b7 = ef9Var2.b();
                        int i6 = b6 - 4;
                        int i7 = b7 - 4;
                        cg1 cg1Var = vf1Var.c;
                        ArrayList arrayList3 = cg1Var.w;
                        if (i6 < arrayList3.size() && i7 < arrayList3.size()) {
                            if (b6 != b7) {
                                cg1Var.d = true;
                            }
                            arrayList3.add(i7, (TLRPC.TL_username) arrayList3.remove(i6));
                            vf1Var.j(b6, b7);
                            int size = arrayList3.size();
                            int i8 = size + 3;
                            if (b6 == i8 || b7 == i8) {
                                vf1Var.h(b7, 3);
                                if (b7 == i8) {
                                    i8 = size + 2;
                                }
                                vf1Var.h(i8, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 3:
                if (ef9Var.f != ef9Var2.f) {
                    break;
                } else {
                    v30 v30Var = ((t82) obj).K;
                    int b8 = ef9Var.b();
                    int b9 = ef9Var2.b();
                    t82 t82Var = (t82) v30Var.e;
                    int i9 = t82Var.F0;
                    co8 co8Var = t82Var.z1;
                    int i10 = b8 - i9;
                    int i11 = b9 - i9;
                    if (i10 >= 0 && i11 >= 0 && i10 < (i = t82Var.b0) && i11 < i) {
                        tn8 b10 = co8Var.b(i10);
                        SparseArray sparseArray = co8Var.a;
                        sparseArray.put(i10, co8Var.b(i11));
                        sparseArray.put(i11, b10);
                        CharSequence[] charSequenceArr = t82Var.W;
                        CharSequence charSequence = charSequenceArr[i10];
                        charSequenceArr[i10] = charSequenceArr[i11];
                        charSequenceArr[i11] = charSequence;
                        boolean[] zArr = t82Var.a0;
                        boolean z = zArr[i10];
                        zArr[i10] = zArr[i11];
                        zArr[i11] = z;
                        v30Var.j(b8, b9);
                        break;
                    }
                }
                break;
            case 4:
                if (ef9Var.f == ef9Var2.f) {
                    View view2 = ef9Var2.a;
                    if (!(view2 instanceof yf1) || ((yf1) view2).H) {
                        mb2 mb2Var = ((nb2) obj).g3;
                        int b11 = ef9Var.b();
                        int b12 = ef9Var2.b();
                        int i12 = b11 - 1;
                        int i13 = b12 - 1;
                        nb2 nb2Var = mb2Var.c;
                        ob2 ob2Var = nb2Var.j3;
                        ArrayList arrayList4 = ob2Var.O;
                        if (i12 < ob2Var.O.size() && i13 < arrayList4.size()) {
                            if (b11 != b12) {
                                nb2Var.h3 = true;
                            }
                            TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList4.get(i12);
                            arrayList4.set(i12, (TLRPC.TL_username) arrayList4.get(i13));
                            arrayList4.set(i13, tL_username);
                            mb2Var.j(b11, b12);
                            int size2 = arrayList4.size();
                            if (b11 == size2 || b12 == size2) {
                                mb2Var.h(b11, 3);
                                mb2Var.h(b12, 3);
                                break;
                            }
                        }
                    }
                }
                break;
            case 5:
                if (ef9Var.f != ef9Var2.f || !u(ef9Var.b()) || !u(ef9Var2.b())) {
                    break;
                } else {
                    oo8 oo8Var = ((qo8) obj).b;
                    int b13 = ef9Var.b();
                    int b14 = ef9Var2.b();
                    qo8 qo8Var = oo8Var.d;
                    int i14 = qo8Var.o0;
                    int i15 = b13 - i14;
                    int i16 = b14 - i14;
                    if (i15 >= 0 && i16 >= 0 && i15 < (i2 = qo8Var.E) && i16 < i2) {
                        CharSequence[] charSequenceArr2 = qo8Var.w;
                        CharSequence charSequence2 = charSequenceArr2[i15];
                        charSequenceArr2[i15] = charSequenceArr2[i16];
                        charSequenceArr2[i16] = charSequence2;
                        int[] iArr = qo8Var.r;
                        if (iArr != null) {
                            int i17 = iArr[i15];
                            iArr[i15] = iArr[i16];
                            iArr[i16] = i17;
                        }
                        boolean[] zArr2 = qo8Var.x;
                        boolean z2 = zArr2[i15];
                        zArr2[i15] = zArr2[i16];
                        zArr2[i16] = z2;
                        oo8Var.j(b13, b14);
                        break;
                    }
                }
                break;
            case 6:
                int b15 = ef9Var2.b();
                c3a c3aVar = (c3a) obj;
                ArrayList arrayList5 = c3aVar.e;
                if (b15 >= c3aVar.w && ef9Var2.b() < c3aVar.x) {
                    int b16 = ef9Var.b();
                    int b17 = ef9Var2.b();
                    int i18 = c3aVar.w;
                    int i19 = b16 - i18;
                    int i20 = b17 - i18;
                    arrayList5.indexOf(Integer.valueOf(i19));
                    arrayList5.get(b16 - c3aVar.w);
                    k97 k97Var2 = (k97) arrayList5.get(i19);
                    k97 k97Var3 = (k97) arrayList5.get(i20);
                    arrayList5.set(i19, k97Var3);
                    arrayList5.set(i20, k97Var2);
                    ss3 q = ss3.q(c3aVar.d);
                    ArrayList arrayList6 = q.H;
                    int indexOf = arrayList6.indexOf(k97Var2);
                    int indexOf2 = arrayList6.indexOf(k97Var3);
                    if (indexOf >= 0 && indexOf2 >= 0) {
                        arrayList6.set(indexOf, k97Var3);
                        arrayList6.set(indexOf2, k97Var2);
                    }
                    q.y();
                    c3aVar.c.j(b16, b17);
                    break;
                }
                break;
            case 7:
                zpa zpaVar = (zpa) obj;
                ArrayList arrayList7 = zpaVar.f;
                oqa oqaVar = zpaVar.y;
                if (oqaVar.F1 && recyclerView.getAdapter() != oqaVar.V) {
                    o0a v = v(ef9Var);
                    o0a v2 = v(ef9Var2);
                    if (v != null && v2 != null && v.b && v2.b) {
                        int b18 = ef9Var.b();
                        int b19 = ef9Var2.b();
                        arrayList7.remove(b18);
                        arrayList7.add(b19, v);
                        zpaVar.j(b18, b19);
                        zpaVar.h = true;
                        break;
                    }
                }
                break;
            case 8:
                mhc mhcVar = (mhc) obj;
                hhc hhcVar = mhcVar.h3;
                if (hhcVar.H(ef9Var.b()) < 0 || hhcVar.H(ef9Var.b()) != hhcVar.H(ef9Var2.b())) {
                    break;
                } else {
                    int b20 = ef9Var.b();
                    int b21 = ef9Var2.b();
                    ArrayList arrayList8 = hhcVar.E;
                    if (hhcVar.N != null) {
                        int H = hhcVar.H(b20);
                        int H2 = hhcVar.H(b21);
                        if (H >= 0 && H == H2) {
                            boolean J = hhcVar.J(b20);
                            boolean J2 = hhcVar.J(b21);
                            arrayList8.add(b21, (yfc) arrayList8.remove(b20));
                            hhcVar.j(b20, b21);
                            if (hhcVar.J(b21) != J) {
                                hhcVar.h(b21, 3);
                            }
                            if (hhcVar.J(b20) != J2) {
                                hhcVar.h(b20, 3);
                            }
                            if (hhcVar.M && (i3 = hhcVar.L) != H) {
                                hhcVar.F(i3);
                            }
                            hhcVar.M = true;
                            hhcVar.L = H;
                        }
                    }
                    mhcVar.R1();
                    break;
                }
                break;
            default:
                int b22 = ef9Var.b();
                int b23 = ef9Var2.b();
                sqc sqcVar = (sqc) obj;
                ArrayList arrayList9 = sqcVar.h;
                if (!sqcVar.E.v(b22) || !sqcVar.E.v(b23)) {
                    break;
                } else {
                    Pattern pattern = Utilities.a;
                    Object obj2 = arrayList9.get(b22);
                    arrayList9.set(b22, arrayList9.get(b23));
                    arrayList9.set(b23, obj2);
                    sqcVar.y.j(b22, b23);
                    ArrayList arrayList10 = new ArrayList();
                    int size3 = arrayList9.size();
                    while (i4 < size3) {
                        Object obj3 = arrayList9.get(i4);
                        i4++;
                        arrayList10.add(Integer.valueOf(((pqc) obj3).a));
                    }
                    sqcVar.E.K(arrayList10);
                    break;
                }
                break;
        }
        return false;
    }

    @Override // vy5
    public final void p(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
        switch (this.e) {
            case 2:
            case 8:
                break;
            default:
                super.p(recyclerView, ef9Var, ef9Var2, i, i2, i3);
                break;
        }
    }

    @Override // vy5
    public final void q(ef9 ef9Var, int i) {
        tna tnaVar;
        byte b = this.e;
        Object obj = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                t20 t20Var = ((l30) obj).n1;
                if (ef9Var != null) {
                    t20Var.i1(false);
                }
                if (i != 0) {
                    t20Var.N0(false);
                    if (ef9Var != null) {
                        ef9Var.a.setPressed(true);
                    }
                }
                if (ef9Var != null) {
                    ef9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 1:
                js0 js0Var = (js0) obj;
                bs0 bs0Var = js0Var.f;
                if (ef9Var != null) {
                    bs0Var.i1(false);
                }
                if (i == 0) {
                    es0 es0Var = js0Var.w;
                    ArrayList arrayList = es0Var.n;
                    if (es0Var.e != null && es0Var.r) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < es0Var.e.i.size(); i2++) {
                            arrayList2.add(Integer.valueOf(((k97) es0Var.e.i.get(i2)).f1()));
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
                            es0Var.e.C(arrayList2, true);
                        }
                        es0Var.r = false;
                    }
                    bs0Var.setItemAnimator(null);
                    break;
                } else {
                    bs0Var.N0(false);
                    if (ef9Var != null) {
                        ef9Var.a.setPressed(true);
                        break;
                    }
                }
                break;
            case 2:
                cg1 cg1Var = (cg1) obj;
                if (i == 0) {
                    cg1Var.l0();
                } else {
                    cg1Var.b.N0(false);
                    ef9Var.a.setPressed(true);
                }
                if (ef9Var != null) {
                    ef9Var.a.setTag(R.id.dragging, i == 2 ? Boolean.TRUE : null);
                    break;
                }
                break;
            case 3:
                t82 t82Var = (t82) obj;
                iwb iwbVar = t82Var.L;
                if (i != 0) {
                    iwbVar.setItemAnimator(t82Var.M);
                    iwbVar.N0(false);
                    ef9Var.a.setPressed(true);
                    qwb.h(svb.h5, t82Var.c, ef9Var.a);
                    break;
                }
                break;
            case 4:
                nb2 nb2Var = (nb2) obj;
                ob2 ob2Var = nb2Var.j3;
                if (i == 0) {
                    ob2Var.M = false;
                    if (nb2Var.h3) {
                        TLRPC.Chat chat = ob2Var.Y;
                        ArrayList arrayList3 = ob2Var.O;
                        ArrayList arrayList4 = ob2Var.N;
                        if (chat != null) {
                            nb2Var.h3 = false;
                            TLRPC.TL_channels_reorderUsernames tL_channels_reorderUsernames = new TLRPC.TL_channels_reorderUsernames();
                            TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                            TLRPC.Chat chat2 = ob2Var.Y;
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
                            ob2Var.getConnectionsManager().sendRequest(tL_channels_reorderUsernames, new sg2(b2));
                            ob2Var.Y.usernames.clear();
                            ob2Var.Y.usernames.addAll(arrayList4);
                            ob2Var.Y.usernames.addAll(arrayList3);
                            ob2Var.getMessagesController().b4(ob2Var.Y, true);
                            break;
                        }
                    }
                } else {
                    ob2Var.M = true;
                    nb2Var.N0(false);
                    ef9Var.a.setPressed(true);
                    break;
                }
                break;
            case 5:
                if (i != 0) {
                    ((qo8) obj).c.N0(false);
                    ef9Var.a.setPressed(true);
                    break;
                }
                break;
            case 6:
                if (i != 0) {
                    ((c3a) obj).b.N0(false);
                    ef9Var.a.setPressed(true);
                    break;
                }
                break;
            case 7:
                zpa zpaVar = (zpa) obj;
                kna knaVar = zpaVar.n;
                if (ef9Var != null && (tnaVar = zpaVar.s) != null) {
                    tnaVar.i1(false);
                }
                if (i == 0) {
                    ul.r(knaVar);
                    ul.f3(knaVar, 300L);
                    break;
                }
                break;
            case 8:
                mhc mhcVar = (mhc) obj;
                if (ef9Var != null) {
                    mhcVar.i1(false);
                }
                if (i == 0) {
                    hhc hhcVar = mhcVar.h3;
                    if (hhcVar.M) {
                        hhcVar.F(hhcVar.L);
                    }
                    if (mhcVar.m3 != null) {
                        mhcVar.N1();
                        mhcVar.m3 = null;
                        break;
                    }
                } else {
                    mhcVar.N0(false);
                    if (ef9Var != null) {
                        View view = ef9Var.a;
                        view.setPressed(true);
                        if (view.getBackground() instanceof vn9) {
                            vn9 vn9Var = (vn9) view.getBackground();
                            if (!vn9Var.c) {
                                vn9Var.c = true;
                                vn9Var.invalidateSelf();
                            }
                        }
                        if (i == 2) {
                            mhcVar.m3 = ef9Var;
                            mhcVar.Q1(ef9Var);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // vy5
    public final void r(ef9 ef9Var) {
        byte b = this.e;
    }

    public final boolean u(int i) {
        qo8 qo8Var = (qo8) this.f;
        return !qo8Var.J || i - qo8Var.o0 >= qo8Var.y;
    }

    public final o0a v(ef9 ef9Var) {
        int b;
        ArrayList arrayList = ((zpa) this.f).f;
        if (ef9Var == null || (b = ef9Var.b()) < 0 || b >= arrayList.size()) {
            return null;
        }
        return (o0a) arrayList.get(b);
    }

    private final void A(ef9 ef9Var) {
    }

    private final void B(ef9 ef9Var) {
    }

    private final void C(ef9 ef9Var) {
    }

    private final void D(ef9 ef9Var) {
    }

    private final void E(ef9 ef9Var) {
    }

    private final void F(ef9 ef9Var) {
    }

    private final void G(ef9 ef9Var) {
    }

    private final void H(ef9 ef9Var) {
    }

    private final void y(ef9 ef9Var) {
    }

    private final void z(ef9 ef9Var) {
    }

    private final void w(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
    }

    private final void x(RecyclerView recyclerView, ef9 ef9Var, ef9 ef9Var2, int i, int i2, int i3) {
    }
}
