// default package

import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements vd, vj9, tf9, wm0, h45, i45, o7, g62, bk, u82, i32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ e12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // bk
    public final void H(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                b32 b32Var = this.b;
                p22 p22Var = b32Var.H1;
                if (p22Var != b32Var.p1 && p22Var != b32Var.w1) {
                    if (!p22Var.X(z, i, i2, 0L, b32Var.w0())) {
                        b32Var.F4 = true;
                        b32Var.dismiss();
                        break;
                    }
                } else {
                    b32Var.R0(z, i, 0, b32Var.W1, b32Var.w0());
                    break;
                }
                break;
            default:
                b32 b32Var2 = this.b;
                wy1 wy1Var = b32Var2.m1;
                long i3 = wy1Var != null ? wy1Var.i() : 0L;
                d22 d22Var = b32Var2.R1;
                b32Var2.W1 = i3;
                d22Var.setEffect(i3);
                p22 p22Var2 = b32Var2.H1;
                if (p22Var2 == b32Var2.p1 || p22Var2 == b32Var2.w1) {
                    R0 = b32Var2.R0(z, i, i2, i3, b32Var2.w0());
                } else {
                    if (!p22Var2.X(z, i, i2, i3, b32Var2.w0())) {
                        b32Var2.dismiss();
                    }
                    R0 = false;
                }
                wy1 wy1Var2 = b32Var2.m1;
                if (wy1Var2 != null) {
                    wy1Var2.f(!R0);
                    b32Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [pea] */
    @Override // u82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, cq8 cq8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        pd7 pd7Var;
        final ab7 ab7Var;
        gw1 gw1Var;
        final ab7 ab7Var2;
        final aea aeaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 16:
                gw1 gw1Var2 = (gw1) b32Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (gw1Var2.q5()) {
                    oga c = oga.c(null, null, null, null, null, null, null, null, null, null, gw1Var2.l6, null, gw1Var2.F5, gw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = gw1Var2.W6();
                    c.S = j;
                    c.T = gw1Var2.i7();
                    c.V = gw1Var2.y5;
                    gw1Var2.getSendMessagesHelper().q0(c);
                    gw1Var2.D4();
                    break;
                }
                break;
            default:
                gw1 gw1Var3 = (gw1) b32Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (gw1Var3.q5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = gw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final er8 er8Var = new er8(cq8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = gw1Var3.getAccountInstance();
                    long j5 = gw1Var3.l6;
                    ab7 ab7Var3 = gw1Var3.F5;
                    ab7 ab7Var4 = gw1Var3.m4;
                    final vv1 vv1Var = gw1Var3.D5;
                    aea W6 = gw1Var3.W6();
                    final long i7 = gw1Var3.i7();
                    final pd7 pd7Var2 = gw1Var3.y5;
                    sr3 sr3Var = qga.J;
                    if (cq8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ab7Var = ab7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = cq8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i8 = size;
                            tp8 tp8Var = (tp8) sparseArray.valueAt(i6);
                            gw1 gw1Var4 = gw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (tp8Var instanceof bq8) {
                                arrayList9.add(((bq8) tp8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (tp8Var instanceof xp8) {
                                pga pgaVar = ((xp8) tp8Var).c;
                                pgaVar.B = keyAt;
                                arrayList3.add(pgaVar);
                            } else if (tp8Var instanceof wp8) {
                                wp8 wp8Var = (wp8) tp8Var;
                                String str2 = wp8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = wp8Var.c;
                                    if (uri != null) {
                                        arrayList7.add(uri);
                                        arrayList8.add(Integer.valueOf(keyAt));
                                    }
                                } else {
                                    arrayList4.add(str2);
                                    arrayList5.add(str2);
                                    arrayList6.add(Integer.valueOf(keyAt));
                                }
                            }
                            i6++;
                            size = i8;
                            gw1Var3 = gw1Var4;
                            sparseArray = sparseArray2;
                        }
                        gw1 gw1Var5 = gw1Var3;
                        if (arrayList3.isEmpty()) {
                            i2 = 0;
                        } else {
                            iArr[0] = iArr[0] + 1;
                            i2 = 1;
                        }
                        if (arrayList4.isEmpty() && arrayList7.isEmpty()) {
                            i4 = i2;
                            i3 = 1;
                        } else {
                            i3 = 1;
                            iArr[0] = iArr[0] + 1;
                            i4 = 1;
                        }
                        if (arrayList9.isEmpty()) {
                            i5 = i4;
                        } else {
                            iArr[0] = iArr[0] + i3;
                            i5 = i3;
                        }
                        gw1Var = gw1Var5;
                        accountInstance = accountInstance;
                        final oea oeaVar = new oea(arrayList4, arrayList7, accountInstance, arrayList5, j2, ab7Var, ab7Var4, vv1Var, z, i, W6, j, i7, pd7Var2, er8Var, arrayList6, arrayList8);
                        ab7Var2 = ab7Var4;
                        aeaVar = W6;
                        ?? r1 = new Runnable() { // from class: pea
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                oea oeaVar2 = oeaVar;
                                if (isEmpty) {
                                    oeaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i9 = iArr2[0] - 1;
                                iArr2[0] = i9;
                                qga.W(accountInstance, arrayList11, j2, ab7Var, ab7Var2, null, vv1Var, false, true, null, null, z, i, 0, false, null, aeaVar, 0L, false, j, i7, pd7Var2, er8Var, i9 > 0);
                                qga.J.b(new iv9(oeaVar2, (byte) 29));
                            }
                        };
                        er8Var = er8Var;
                        if (!arrayList9.isEmpty()) {
                            int i9 = iArr[0] - 1;
                            iArr[0] = i9;
                            j3 = i7;
                            pd7Var = pd7Var2;
                            mea meaVar = new mea(er8Var, arrayList9, j2, accountInstance, "", i9 > 0, arrayList10, null, ab7Var, ab7Var2, z, i, 0, null, aeaVar, 0L, false, j, r1);
                            er8Var = er8Var;
                            accountInstance = accountInstance;
                            ab7Var2 = ab7Var2;
                            aeaVar = aeaVar;
                            j4 = j;
                            new Thread(meaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = i7;
                            pd7Var = pd7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        pd7Var = pd7Var2;
                        ab7Var = ab7Var3;
                        gw1Var = gw1Var3;
                        ab7Var2 = ab7Var4;
                        aeaVar = W6;
                        j3 = i7;
                        j4 = j;
                    }
                    oga c2 = oga.c(null, null, null, null, null, null, null, null, er8Var.a, null, j2, null, ab7Var, ab7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = er8Var.d;
                    c2.L = true;
                    c2.w = er8Var.e;
                    c2.K = aeaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = pd7Var;
                    c2.j = er8Var;
                    qga.B(accountInstance.a).q0(c2);
                    gw1Var.D4();
                    break;
                }
                break;
        }
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 12:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((gw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // tf9
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof q22)) {
            return false;
        }
        q22 q22Var = (q22) view;
        b32 b32Var = this.b;
        if (b32Var.W0 || (user = q22Var.b) == null) {
            return false;
        }
        b32Var.E0(q22Var.c, user);
        return true;
    }

    @Override // vj9
    public final void d(wj9 wj9Var) {
        this.b.B0();
    }

    @Override // i32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        b32 b32Var = this.b;
        i32 i32Var = b32Var.Z0;
        if (i32Var != null) {
            i32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar == null || !(eVar instanceof gw1)) {
            v22 v22Var = b32Var.d3;
            if (v22Var != null) {
                v22Var.V0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        gw1 gw1Var = (gw1) eVar;
        if (gw1Var.q5()) {
            gw1Var.E6(editable, null);
            k5 accountInstance = gw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = gw1Var.l6;
            ab7 ab7Var = gw1Var.F5;
            ab7 ab7Var2 = gw1Var.m4;
            ab7 ab7Var3 = gw1Var.H5;
            aea W6 = gw1Var.W6();
            sr3 sr3Var = qga.J;
            new Thread(new mea(null, arrayList, j3, accountInstance, editable2, false, null, ab7Var3, ab7Var, ab7Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
            gw1Var.D4();
        }
    }

    @Override // i45
    public final int h() {
        return cyb.u0(cyb.X5, this.b.a);
    }

    @Override // o7
    public final void l(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // wm0
    public final int m(yxb yxbVar, boolean z) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                float f = ye6.e(262144) ? 0.85f : 0.76f;
                int u0 = cyb.u0(z ? cyb.U6 : cyb.c5, yxbVar);
                int u02 = cyb.u0(cyb.X5, yxbVar);
                return b32Var.l3 ? hp2.f(0.75f, u02, b32Var.m3) : q4e.m(f, u0, u02);
            case 5:
                if (b32Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (b32Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (b32Var.l3) {
                    if (bm.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.F4 = true;
                b32Var.dismiss();
                break;
            default:
                b32Var.D0();
                break;
        }
    }

    @Override // h45
    public final void q(int i) {
        b32 b32Var = this.b;
        l45 l45Var = b32Var.e;
        a45 a45Var = b32Var.H4;
        if (Build.VERSION.SDK_INT < 31 || a45Var == null || !l45.f().a) {
            return;
        }
        if (j4e.a(i, 4) || j4e.a(i, 2)) {
            v45 e = l45Var.e();
            e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
            a45Var.g(e);
        }
        a45Var.c = b32Var.L4;
        a45Var.d = b32Var.d;
        a45Var.f(!(l45Var.j > 0));
        int i2 = l45Var.k;
        int i3 = l45Var.l;
        a45Var.t = i2;
        a45Var.u = i3;
        a45Var.h();
        b32Var.M4++;
        a45Var.e();
    }

    @Override // vj9
    public final void e() {
    }
}
