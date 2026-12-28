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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b12 implements re, dj9, af9, mn0, y55, z55, m7, y52, ok, n82, c32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ b12(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                v22 v22Var = this.b;
                j22 j22Var = v22Var.K1;
                if (j22Var != v22Var.s1 && j22Var != v22Var.z1) {
                    if (!j22Var.W(z, i, i2, 0L, v22Var.w0())) {
                        v22Var.I4 = true;
                        v22Var.dismiss();
                        break;
                    }
                } else {
                    v22Var.R0(z, i, 0, v22Var.Z1, v22Var.w0());
                    break;
                }
                break;
            default:
                v22 v22Var2 = this.b;
                ry1 ry1Var = v22Var2.p1;
                long i3 = ry1Var != null ? ry1Var.i() : 0L;
                z12 z12Var = v22Var2.U1;
                v22Var2.Z1 = i3;
                z12Var.setEffect(i3);
                j22 j22Var2 = v22Var2.K1;
                if (j22Var2 == v22Var2.s1 || j22Var2 == v22Var2.z1) {
                    R0 = v22Var2.R0(z, i, i2, i3, v22Var2.w0());
                } else {
                    if (!j22Var2.W(z, i, i2, i3, v22Var2.w0())) {
                        v22Var2.dismiss();
                    }
                    R0 = false;
                }
                ry1 ry1Var2 = v22Var2.p1;
                if (ry1Var2 != null) {
                    ry1Var2.f(!R0);
                    v22Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [yda] */
    @Override // n82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, up8 up8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        hd7 hd7Var;
        final xa7 xa7Var;
        yv1 yv1Var;
        final xa7 xa7Var2;
        final fda fdaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 16:
                yv1 yv1Var2 = (yv1) v22Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (yv1Var2.y5()) {
                    tfa d = tfa.d(null, null, null, null, null, null, null, null, null, null, yv1Var2.q6, null, yv1Var2.K5, yv1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    d.l = tL_messageMediaToDo;
                    d.K = yv1Var2.h7();
                    d.S = j;
                    d.T = yv1Var2.t7();
                    d.V = yv1Var2.D5;
                    yv1Var2.getSendMessagesHelper().q0(d);
                    yv1Var2.K4();
                    break;
                }
                break;
            default:
                yv1 yv1Var3 = (yv1) v22Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (yv1Var3.y5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = yv1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final wq8 wq8Var = new wq8(up8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final j5 accountInstance = yv1Var3.getAccountInstance();
                    long j5 = yv1Var3.q6;
                    xa7 xa7Var3 = yv1Var3.K5;
                    xa7 xa7Var4 = yv1Var3.q4;
                    final pv1 pv1Var = yv1Var3.I5;
                    fda h7 = yv1Var3.h7();
                    final long t7 = yv1Var3.t7();
                    final hd7 hd7Var2 = yv1Var3.D5;
                    is3 is3Var = vfa.M;
                    if (up8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        xa7Var = xa7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = up8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            lp8 lp8Var = (lp8) sparseArray.valueAt(i6);
                            yv1 yv1Var4 = yv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (lp8Var instanceof tp8) {
                                arrayList9.add(((tp8) lp8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (lp8Var instanceof pp8) {
                                ufa ufaVar = ((pp8) lp8Var).c;
                                ufaVar.B = keyAt;
                                arrayList3.add(ufaVar);
                            } else if (lp8Var instanceof op8) {
                                op8 op8Var = (op8) lp8Var;
                                String str2 = op8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = op8Var.c;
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
                            yv1Var3 = yv1Var4;
                            sparseArray = sparseArray2;
                        }
                        yv1 yv1Var5 = yv1Var3;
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
                        yv1Var = yv1Var5;
                        accountInstance = accountInstance;
                        final xda xdaVar = new xda(arrayList4, arrayList7, accountInstance, arrayList5, j2, xa7Var, xa7Var4, pv1Var, z, i, h7, j, t7, hd7Var2, wq8Var, arrayList6, arrayList8);
                        xa7Var2 = xa7Var4;
                        fdaVar = h7;
                        ?? r1 = new Runnable() { // from class: yda
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                xda xdaVar2 = xdaVar;
                                if (isEmpty) {
                                    xdaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                vfa.W(accountInstance, arrayList11, j2, xa7Var, xa7Var2, null, pv1Var, false, true, null, null, z, i, 0, false, null, fdaVar, 0L, false, j, t7, hd7Var2, wq8Var, i8 > 0);
                                vfa.M.b(new i7a(xdaVar2, (byte) 8));
                            }
                        };
                        wq8Var = wq8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            hd7Var = hd7Var2;
                            sda sdaVar = new sda(wq8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, xa7Var, xa7Var2, z, i, 0, null, fdaVar, 0L, false, j, r1);
                            wq8Var = wq8Var;
                            accountInstance = accountInstance;
                            xa7Var2 = xa7Var2;
                            fdaVar = fdaVar;
                            j4 = j;
                            new Thread(sdaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            hd7Var = hd7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        hd7Var = hd7Var2;
                        xa7Var = xa7Var3;
                        yv1Var = yv1Var3;
                        xa7Var2 = xa7Var4;
                        fdaVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    tfa d2 = tfa.d(null, null, null, null, null, null, null, null, wq8Var.a, null, j2, null, xa7Var, xa7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    d2.b = wq8Var.d;
                    d2.L = true;
                    d2.w = wq8Var.e;
                    d2.K = fdaVar;
                    d2.S = j4;
                    d2.T = j3;
                    d2.V = hd7Var;
                    d2.j = wq8Var;
                    vfa.B(accountInstance.a).q0(d2);
                    yv1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // y52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 12:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, j);
                break;
            default:
                ((yv1) v22Var.n1).c(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // c32
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        v22 v22Var = this.b;
        c32 c32Var = v22Var.c1;
        if (c32Var != null) {
            c32Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = v22Var.n1;
        if (eVar == null || !(eVar instanceof yv1)) {
            p22 p22Var = v22Var.g3;
            if (p22Var != null) {
                p22Var.N0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        yv1 yv1Var = (yv1) eVar;
        if (yv1Var.y5()) {
            yv1Var.N6(editable, null);
            j5 accountInstance = yv1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = yv1Var.q6;
            xa7 xa7Var = yv1Var.K5;
            xa7 xa7Var2 = yv1Var.q4;
            xa7 xa7Var3 = yv1Var.M5;
            fda h7 = yv1Var.h7();
            is3 is3Var = vfa.M;
            new Thread(new sda(null, arrayList, j3, accountInstance, editable2, false, null, xa7Var3, xa7Var, xa7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            yv1Var.K4();
        }
    }

    @Override // mn0
    public final int e(wie wieVar, boolean z) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 4:
                float f = crh.e(262144) ? 0.85f : 0.76f;
                int u0 = aje.u0(z ? aje.U6 : aje.c5, wieVar);
                int u02 = aje.u0(aje.X5, wieVar);
                return v22Var.o3 ? ro2.f(0.75f, u02, v22Var.p3) : ksg.n(f, u0, u02);
            case 5:
                if (v22Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (v22Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (v22Var.o3) {
                    if (nm.B(v22Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // af9
    public final boolean f(int i, View view) {
        qzc qzcVar;
        if (!(view instanceof k22)) {
            return false;
        }
        k22 k22Var = (k22) view;
        v22 v22Var = this.b;
        if (v22Var.Z0 || (qzcVar = k22Var.b) == null) {
            return false;
        }
        v22Var.E0(k22Var.c, qzcVar);
        return true;
    }

    @Override // dj9
    public final void g(ej9 ej9Var) {
        this.b.B0();
    }

    @Override // m7
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // z55
    public final int k() {
        return aje.u0(aje.X5, this.b.a);
    }

    @Override // y55
    public final void q(int i) {
        v22 v22Var = this.b;
        c65 c65Var = v22Var.e;
        r55 r55Var = v22Var.K4;
        if (Build.VERSION.SDK_INT < 31 || r55Var == null || !c65.f().a) {
            return;
        }
        if (esg.a(i, 4) || esg.a(i, 2)) {
            m65 e = c65Var.e();
            e.b(0.0f, v22Var.d.getWidth(), v22Var.d.getHeight());
            r55Var.g(e);
        }
        r55Var.c = v22Var.O4;
        r55Var.d = v22Var.d;
        r55Var.f(!(c65Var.j > 0));
        int i2 = c65Var.k;
        int i3 = c65Var.l;
        r55Var.t = i2;
        r55Var.u = i3;
        r55Var.h();
        v22Var.P4++;
        r55Var.e();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                v22Var.I4 = true;
                v22Var.dismiss();
                break;
            default:
                v22Var.D0();
                break;
        }
    }

    @Override // dj9
    public final void b() {
    }
}
