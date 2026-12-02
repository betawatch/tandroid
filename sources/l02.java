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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l02 implements ed, qf9, kb9, yl0, f15, g15, m7, n52, gj, a82, q22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ l02(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [naa] */
    @Override // a82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, yl8 yl8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        la7 la7Var;
        final z77 z77Var;
        ov1 ov1Var;
        final z77 z77Var2;
        final y9a y9aVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 16:
                ov1 ov1Var2 = (ov1) j22Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (ov1Var2.r5()) {
                    mca c = mca.c(null, null, null, null, null, null, null, null, null, null, ov1Var2.l6, null, ov1Var2.F5, ov1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = ov1Var2.X6();
                    c.Q = j;
                    c.R = ov1Var2.j7();
                    c.T = ov1Var2.y5;
                    ov1Var2.getSendMessagesHelper().q0(c);
                    ov1Var2.E4();
                    break;
                }
                break;
            default:
                ov1 ov1Var3 = (ov1) j22Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (ov1Var3.r5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = ov1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final bn8 bn8Var = new bn8(yl8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = ov1Var3.getAccountInstance();
                    long j5 = ov1Var3.l6;
                    z77 z77Var3 = ov1Var3.F5;
                    z77 z77Var4 = ov1Var3.m4;
                    final dv1 dv1Var = ov1Var3.D5;
                    y9a X6 = ov1Var3.X6();
                    final long j7 = ov1Var3.j7();
                    final la7 la7Var2 = ov1Var3.y5;
                    zp3 zp3Var = oca.J;
                    if (yl8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        z77Var = z77Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = yl8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            pl8 pl8Var = (pl8) sparseArray.valueAt(i6);
                            ov1 ov1Var4 = ov1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (pl8Var instanceof xl8) {
                                arrayList9.add(((xl8) pl8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (pl8Var instanceof tl8) {
                                nca ncaVar = ((tl8) pl8Var).c;
                                ncaVar.B = keyAt;
                                arrayList3.add(ncaVar);
                            } else if (pl8Var instanceof sl8) {
                                sl8 sl8Var = (sl8) pl8Var;
                                String str2 = sl8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = sl8Var.c;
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
                            ov1Var3 = ov1Var4;
                            sparseArray = sparseArray2;
                        }
                        ov1 ov1Var5 = ov1Var3;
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
                        ov1Var = ov1Var5;
                        accountInstance = accountInstance;
                        final maa maaVar = new maa(arrayList4, arrayList7, accountInstance, arrayList5, j2, z77Var, z77Var4, dv1Var, z, i, X6, j, j7, la7Var2, bn8Var, arrayList6, arrayList8);
                        z77Var2 = z77Var4;
                        y9aVar = X6;
                        ?? r1 = new Runnable() { // from class: naa
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                maa maaVar2 = maaVar;
                                if (isEmpty) {
                                    maaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                oca.W(accountInstance, arrayList11, j2, z77Var, z77Var2, null, dv1Var, false, true, null, null, z, i, 0, false, null, y9aVar, 0L, false, j, j7, la7Var2, bn8Var, i8 > 0);
                                oca.J.c(new n0a(maaVar2, (byte) 18));
                            }
                        };
                        bn8Var = bn8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            la7Var = la7Var2;
                            kaa kaaVar = new kaa(bn8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, z77Var, z77Var2, z, i, 0, null, y9aVar, 0L, false, j, r1);
                            bn8Var = bn8Var;
                            accountInstance = accountInstance;
                            z77Var2 = z77Var2;
                            y9aVar = y9aVar;
                            j4 = j;
                            new Thread(kaaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            la7Var = la7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        la7Var = la7Var2;
                        z77Var = z77Var3;
                        ov1Var = ov1Var3;
                        z77Var2 = z77Var4;
                        y9aVar = X6;
                        j3 = j7;
                        j4 = j;
                    }
                    mca c2 = mca.c(null, null, null, null, null, null, null, null, bn8Var.a, null, j2, null, z77Var, z77Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = bn8Var.d;
                    c2.L = true;
                    c2.w = bn8Var.e;
                    c2.K = y9aVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = la7Var;
                    c2.j = bn8Var;
                    oca.B(accountInstance.a).q0(c2);
                    ov1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // n52
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 12:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((ov1) j22Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // kb9
    public final boolean c(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof y12)) {
            return false;
        }
        y12 y12Var = (y12) view;
        j22 j22Var = this.b;
        if (j22Var.W0 || (user = y12Var.b) == null) {
            return false;
        }
        j22Var.E0(y12Var.c, user);
        return true;
    }

    @Override // qf9
    public final void e(rf9 rf9Var) {
        this.b.B0();
    }

    @Override // q22
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        j22 j22Var = this.b;
        q22 q22Var = j22Var.Z0;
        if (q22Var != null) {
            q22Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = j22Var.k1;
        if (eVar == null || !(eVar instanceof ov1)) {
            d22 d22Var = j22Var.d3;
            if (d22Var != null) {
                d22Var.n0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        ov1 ov1Var = (ov1) eVar;
        if (ov1Var.r5()) {
            ov1Var.F6(editable, null);
            k5 accountInstance = ov1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = ov1Var.l6;
            z77 z77Var = ov1Var.F5;
            z77 z77Var2 = ov1Var.m4;
            z77 z77Var3 = ov1Var.H5;
            y9a X6 = ov1Var.X6();
            zp3 zp3Var = oca.J;
            new Thread(new kaa(null, arrayList, j3, accountInstance, editable2, false, null, z77Var3, z77Var, z77Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            ov1Var.E4();
        }
    }

    @Override // g15
    public final int g() {
        return etb.v0(etb.d6, this.b.a);
    }

    @Override // m7
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // yl0
    public final int m(atb atbVar, boolean z) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 4:
                float f = mb6.e(262144) ? 0.85f : 0.76f;
                int v0 = etb.v0(z ? etb.a7 : etb.i5, atbVar);
                int v02 = etb.v0(etb.d6, atbVar);
                return j22Var.l3 ? yn2.f(0.75f, v02, j22Var.m3) : izd.m(f, v0, v02);
            case 5:
                if (j22Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (j22Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (j22Var.l3) {
                    if (gl.B(j22Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // f15
    public final void o(int i) {
        j22 j22Var = this.b;
        j15 j15Var = j22Var.e;
        x05 x05Var = j22Var.H4;
        if (Build.VERSION.SDK_INT < 31 || x05Var == null || !j15.f().a) {
            return;
        }
        if (bzd.a(i, 4) || bzd.a(i, 2)) {
            t15 e = j15Var.e();
            e.b(0.0f, j22Var.d.getWidth(), j22Var.d.getHeight());
            x05Var.g(e);
        }
        x05Var.c = j22Var.L4;
        x05Var.d = j22Var.d;
        x05Var.f(!(j15Var.j > 0));
        int i2 = j15Var.k;
        int i3 = j15Var.l;
        x05Var.t = i2;
        x05Var.u = i3;
        x05Var.h();
        j22Var.M4++;
        x05Var.e();
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.F4 = true;
                j22Var.dismiss();
                break;
            default:
                j22Var.D0();
                break;
        }
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                j22 j22Var = this.b;
                x12 x12Var = j22Var.H1;
                if (x12Var != j22Var.p1 && x12Var != j22Var.w1) {
                    if (!x12Var.W(z, i, i2, 0L, j22Var.w0())) {
                        j22Var.F4 = true;
                        j22Var.dismiss();
                        break;
                    }
                } else {
                    j22Var.R0(z, i, 0, j22Var.W1, j22Var.w0());
                    break;
                }
                break;
            default:
                j22 j22Var2 = this.b;
                dy1 dy1Var = j22Var2.m1;
                long i3 = dy1Var != null ? dy1Var.i() : 0L;
                l12 l12Var = j22Var2.R1;
                j22Var2.W1 = i3;
                l12Var.setEffect(i3);
                x12 x12Var2 = j22Var2.H1;
                if (x12Var2 == j22Var2.p1 || x12Var2 == j22Var2.w1) {
                    R0 = j22Var2.R0(z, i, i2, i3, j22Var2.w0());
                } else {
                    if (!x12Var2.W(z, i, i2, i3, j22Var2.w0())) {
                        j22Var2.dismiss();
                    }
                    R0 = false;
                }
                dy1 dy1Var2 = j22Var2.m1;
                if (dy1Var2 != null) {
                    dy1Var2.f(!R0);
                    j22Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // qf9
    public final void d() {
    }
}
