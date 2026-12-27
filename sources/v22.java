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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v22 implements ve, ir9, fn9, io0, z95, aa5, o7, x72, bl, ma2, z42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ v22(s42 s42Var, byte b) {
        this.a = b;
        this.b = s42Var;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                s42 s42Var = this.b;
                g42 g42Var = s42Var.K1;
                if (g42Var != s42Var.s1 && g42Var != s42Var.z1) {
                    if (!g42Var.W(z, i, i2, 0L, s42Var.w0())) {
                        s42Var.I4 = true;
                        s42Var.dismiss();
                        break;
                    }
                } else {
                    s42Var.R0(z, i, 0, s42Var.Z1, s42Var.w0());
                    break;
                }
                break;
            default:
                s42 s42Var2 = this.b;
                l02 l02Var = s42Var2.p1;
                long i3 = l02Var != null ? l02Var.i() : 0L;
                u32 u32Var = s42Var2.U1;
                s42Var2.Z1 = i3;
                u32Var.setEffect(i3);
                g42 g42Var2 = s42Var2.K1;
                if (g42Var2 == s42Var2.s1 || g42Var2 == s42Var2.z1) {
                    R0 = s42Var2.R0(z, i, i2, i3, s42Var2.w0());
                } else {
                    if (!g42Var2.W(z, i, i2, i3, s42Var2.w0())) {
                        s42Var2.dismiss();
                    }
                    R0 = false;
                }
                l02 l02Var2 = s42Var2.p1;
                if (l02Var2 != null) {
                    l02Var2.f(!R0);
                    s42Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    @Override // x72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 12:
                ((qx1) s42Var.n1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((qx1) s42Var.n1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((qx1) s42Var.n1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [ana] */
    @Override // ma2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, Editable editable, ex8 ex8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        wj7 wj7Var;
        final hh7 hh7Var;
        qx1 qx1Var;
        final hh7 hh7Var2;
        final hma hmaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 16:
                qx1 qx1Var2 = (qx1) s42Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (qx1Var2.y5()) {
                    voa c = voa.c(null, null, null, null, null, null, null, null, null, null, qx1Var2.q6, null, qx1Var2.K5, qx1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = qx1Var2.h7();
                    c.S = j;
                    c.T = qx1Var2.t7();
                    c.V = qx1Var2.D5;
                    qx1Var2.getSendMessagesHelper().q0(c);
                    qx1Var2.K4();
                    break;
                }
                break;
            default:
                qx1 qx1Var3 = (qx1) s42Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (qx1Var3.y5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = qx1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final gy8 gy8Var = new gy8(ex8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = qx1Var3.getAccountInstance();
                    long j5 = qx1Var3.q6;
                    hh7 hh7Var3 = qx1Var3.K5;
                    hh7 hh7Var4 = qx1Var3.q4;
                    final fx1 fx1Var = qx1Var3.I5;
                    hma h7 = qx1Var3.h7();
                    final long t7 = qx1Var3.t7();
                    final wj7 wj7Var2 = qx1Var3.D5;
                    iv3 iv3Var = xoa.M;
                    if (ex8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        hh7Var = hh7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = ex8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            vw8 vw8Var = (vw8) sparseArray.valueAt(i6);
                            qx1 qx1Var4 = qx1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (vw8Var instanceof dx8) {
                                arrayList9.add(((dx8) vw8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (vw8Var instanceof zw8) {
                                woa woaVar = ((zw8) vw8Var).c;
                                woaVar.B = keyAt;
                                arrayList3.add(woaVar);
                            } else if (vw8Var instanceof yw8) {
                                yw8 yw8Var = (yw8) vw8Var;
                                String str2 = yw8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = yw8Var.c;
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
                            size = i7;
                            qx1Var3 = qx1Var4;
                            sparseArray = sparseArray2;
                        }
                        qx1 qx1Var5 = qx1Var3;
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
                        qx1Var = qx1Var5;
                        accountInstance = accountInstance;
                        final zma zmaVar = new zma(arrayList4, arrayList7, accountInstance, arrayList5, j2, hh7Var, hh7Var4, fx1Var, z, i, h7, j, t7, wj7Var2, gy8Var, arrayList6, arrayList8);
                        hh7Var2 = hh7Var4;
                        hmaVar = h7;
                        ?? r1 = new Runnable() { // from class: ana
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                zma zmaVar2 = zmaVar;
                                if (isEmpty) {
                                    zmaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                xoa.W(accountInstance, arrayList11, j2, hh7Var, hh7Var2, null, fx1Var, false, true, null, null, z, i, 0, false, null, hmaVar, 0L, false, j, t7, wj7Var2, gy8Var, i8 > 0);
                                xoa.M.b(new xia(zmaVar2, (byte) 5));
                            }
                        };
                        gy8Var = gy8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            wj7Var = wj7Var2;
                            uma umaVar = new uma(gy8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, hh7Var, hh7Var2, z, i, 0, null, hmaVar, 0L, false, j, r1);
                            gy8Var = gy8Var;
                            accountInstance = accountInstance;
                            hh7Var2 = hh7Var2;
                            hmaVar = hmaVar;
                            j4 = j;
                            new Thread(umaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            wj7Var = wj7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        wj7Var = wj7Var2;
                        hh7Var = hh7Var3;
                        qx1Var = qx1Var3;
                        hh7Var2 = hh7Var4;
                        hmaVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    voa c2 = voa.c(null, null, null, null, null, null, null, null, gy8Var.a, null, j2, null, hh7Var, hh7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = gy8Var.d;
                    c2.L = true;
                    c2.w = gy8Var.e;
                    c2.K = hmaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = wj7Var;
                    c2.j = gy8Var;
                    xoa.B(accountInstance.a).q0(c2);
                    qx1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // z42
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        s42 s42Var = this.b;
        z42 z42Var = s42Var.c1;
        if (z42Var != null) {
            z42Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s42Var.n1;
        if (eVar == null || !(eVar instanceof qx1)) {
            m42 m42Var = s42Var.g3;
            if (m42Var != null) {
                m42Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        qx1 qx1Var = (qx1) eVar;
        if (qx1Var.y5()) {
            qx1Var.N6(editable, null);
            k5 accountInstance = qx1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = qx1Var.q6;
            hh7 hh7Var = qx1Var.K5;
            hh7 hh7Var2 = qx1Var.q4;
            hh7 hh7Var3 = qx1Var.M5;
            hma h7 = qx1Var.h7();
            iv3 iv3Var = xoa.M;
            new Thread(new uma(null, arrayList, j3, accountInstance, editable2, false, null, hh7Var3, hh7Var, hh7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            qx1Var.K4();
        }
    }

    @Override // fn9
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof h42)) {
            return false;
        }
        h42 h42Var = (h42) view;
        s42 s42Var = this.b;
        if (s42Var.Z0 || (user = h42Var.b) == null) {
            return false;
        }
        s42Var.E0(h42Var.c, user);
        return true;
    }

    @Override // io0
    public final int f(bqd bqdVar, boolean z) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 4:
                float f = gl6.e(262144) ? 0.85f : 0.76f;
                int u0 = fqd.u0(z ? fqd.U6 : fqd.c5, bqdVar);
                int u02 = fqd.u0(fqd.X5, bqdVar);
                return s42Var.o3 ? fr2.f(0.75f, u02, s42Var.p3) : d0g.n(f, u0, u02);
            case 5:
                if (s42Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (s42Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (s42Var.o3) {
                    if (an.B(s42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // ir9
    public final void g(jr9 jr9Var) {
        this.b.B0();
    }

    @Override // aa5
    public final int h() {
        return fqd.u0(fqd.X5, this.b.a);
    }

    @Override // o7
    public final void l(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                s42Var.I4 = true;
                s42Var.dismiss();
                break;
            default:
                s42Var.D0();
                break;
        }
    }

    @Override // z95
    public final void r(int i) {
        s42 s42Var = this.b;
        da5 da5Var = s42Var.e;
        s95 s95Var = s42Var.K4;
        if (Build.VERSION.SDK_INT < 31 || s95Var == null || !da5.f().a) {
            return;
        }
        if (wzf.a(i, 4) || wzf.a(i, 2)) {
            na5 e = da5Var.e();
            e.b(0.0f, s42Var.d.getWidth(), s42Var.d.getHeight());
            s95Var.g(e);
        }
        s95Var.c = s42Var.O4;
        s95Var.d = s42Var.d;
        s95Var.f(!(da5Var.j > 0));
        int i2 = da5Var.k;
        int i3 = da5Var.l;
        s95Var.t = i2;
        s95Var.u = i3;
        s95Var.h();
        s42Var.P4++;
        s95Var.e();
    }

    @Override // ir9
    public final void a() {
    }
}
