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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class c12 implements re, vk9, sg9, mn0, z55, a65, m7, z52, ok, o82, d32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ c12(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // ok
    public final void C(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                w22 w22Var = this.b;
                k22 k22Var = w22Var.K1;
                if (k22Var != w22Var.s1 && k22Var != w22Var.z1) {
                    if (!k22Var.X(z, i, i2, 0L, w22Var.w0())) {
                        w22Var.I4 = true;
                        w22Var.dismiss();
                        break;
                    }
                } else {
                    w22Var.R0(z, i, 0, w22Var.Z1, w22Var.w0());
                    break;
                }
                break;
            default:
                w22 w22Var2 = this.b;
                sy1 sy1Var = w22Var2.p1;
                long i3 = sy1Var != null ? sy1Var.i() : 0L;
                a22 a22Var = w22Var2.U1;
                w22Var2.Z1 = i3;
                a22Var.setEffect(i3);
                k22 k22Var2 = w22Var2.K1;
                if (k22Var2 == w22Var2.s1 || k22Var2 == w22Var2.z1) {
                    R0 = w22Var2.R0(z, i, i2, i3, w22Var2.w0());
                } else {
                    if (!k22Var2.X(z, i, i2, i3, w22Var2.w0())) {
                        w22Var2.dismiss();
                    }
                    R0 = false;
                }
                sy1 sy1Var2 = w22Var2.p1;
                if (sy1Var2 != null) {
                    sy1Var2.f(!R0);
                    w22Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [rfa] */
    @Override // o82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, mr8 mr8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        ne7 ne7Var;
        final dc7 dc7Var;
        yv1 yv1Var;
        final dc7 dc7Var2;
        final zea zeaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 16:
                yv1 yv1Var2 = (yv1) w22Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (yv1Var2.y5()) {
                    mha d = mha.d(null, null, null, null, null, null, null, null, null, null, yv1Var2.q6, null, yv1Var2.K5, yv1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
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
                yv1 yv1Var3 = (yv1) w22Var.n1;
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
                    final os8 os8Var = new os8(mr8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final j5 accountInstance = yv1Var3.getAccountInstance();
                    long j5 = yv1Var3.q6;
                    dc7 dc7Var3 = yv1Var3.K5;
                    dc7 dc7Var4 = yv1Var3.q4;
                    final pv1 pv1Var = yv1Var3.I5;
                    zea h7 = yv1Var3.h7();
                    final long t7 = yv1Var3.t7();
                    final ne7 ne7Var2 = yv1Var3.D5;
                    js3 js3Var = oha.M;
                    if (mr8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        dc7Var = dc7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = mr8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            dr8 dr8Var = (dr8) sparseArray.valueAt(i6);
                            yv1 yv1Var4 = yv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (dr8Var instanceof lr8) {
                                arrayList9.add(((lr8) dr8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (dr8Var instanceof hr8) {
                                nha nhaVar = ((hr8) dr8Var).c;
                                nhaVar.B = keyAt;
                                arrayList3.add(nhaVar);
                            } else if (dr8Var instanceof gr8) {
                                gr8 gr8Var = (gr8) dr8Var;
                                String str2 = gr8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = gr8Var.c;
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
                        final qfa qfaVar = new qfa(arrayList4, arrayList7, accountInstance, arrayList5, j2, dc7Var, dc7Var4, pv1Var, z, i, h7, j, t7, ne7Var2, os8Var, arrayList6, arrayList8);
                        dc7Var2 = dc7Var4;
                        zeaVar = h7;
                        ?? r1 = new Runnable() { // from class: rfa
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                qfa qfaVar2 = qfaVar;
                                if (isEmpty) {
                                    qfaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                oha.W(accountInstance, arrayList11, j2, dc7Var, dc7Var2, null, pv1Var, false, true, null, null, z, i, 0, false, null, zeaVar, 0L, false, j, t7, ne7Var2, os8Var, i8 > 0);
                                oha.M.b(new l8a(qfaVar2, (byte) 10));
                            }
                        };
                        os8Var = os8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            ne7Var = ne7Var2;
                            lfa lfaVar = new lfa(os8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, dc7Var, dc7Var2, z, i, 0, null, zeaVar, 0L, false, j, r1);
                            os8Var = os8Var;
                            accountInstance = accountInstance;
                            dc7Var2 = dc7Var2;
                            zeaVar = zeaVar;
                            j4 = j;
                            new Thread(lfaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            ne7Var = ne7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        ne7Var = ne7Var2;
                        dc7Var = dc7Var3;
                        yv1Var = yv1Var3;
                        dc7Var2 = dc7Var4;
                        zeaVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    mha d2 = mha.d(null, null, null, null, null, null, null, null, os8Var.a, null, j2, null, dc7Var, dc7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    d2.b = os8Var.d;
                    d2.L = true;
                    d2.w = os8Var.e;
                    d2.K = zeaVar;
                    d2.S = j4;
                    d2.T = j3;
                    d2.V = ne7Var;
                    d2.j = os8Var;
                    oha.B(accountInstance.a).q0(d2);
                    yv1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // z52
    public final void c(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 12:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, j);
                break;
            default:
                ((yv1) w22Var.n1).c(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // d32
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        w22 w22Var = this.b;
        d32 d32Var = w22Var.c1;
        if (d32Var != null) {
            d32Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = w22Var.n1;
        if (eVar == null || !(eVar instanceof yv1)) {
            q22 q22Var = w22Var.g3;
            if (q22Var != null) {
                q22Var.N0(arrayList, editable, z, i, i2, j, z2, j2);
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
            dc7 dc7Var = yv1Var.K5;
            dc7 dc7Var2 = yv1Var.q4;
            dc7 dc7Var3 = yv1Var.M5;
            zea h7 = yv1Var.h7();
            js3 js3Var = oha.M;
            new Thread(new lfa(null, arrayList, j3, accountInstance, editable2, false, null, dc7Var3, dc7Var, dc7Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            yv1Var.K4();
        }
    }

    @Override // mn0
    public final int e(ule uleVar, boolean z) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 4:
                float f = tuh.e(262144) ? 0.85f : 0.76f;
                int u0 = yle.u0(z ? yle.U6 : yle.c5, uleVar);
                int u02 = yle.u0(yle.X5, uleVar);
                return w22Var.o3 ? so2.f(0.75f, u02, w22Var.p3) : awg.n(f, u0, u02);
            case 5:
                if (w22Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (w22Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (w22Var.o3) {
                    if (nm.B(w22Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // sg9
    public final boolean f(int i, View view) {
        k2d k2dVar;
        if (!(view instanceof l22)) {
            return false;
        }
        l22 l22Var = (l22) view;
        w22 w22Var = this.b;
        if (w22Var.Z0 || (k2dVar = l22Var.b) == null) {
            return false;
        }
        w22Var.E0(l22Var.c, k2dVar);
        return true;
    }

    @Override // vk9
    public final void g(wk9 wk9Var) {
        this.b.B0();
    }

    @Override // m7
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // a65
    public final int k() {
        return yle.u0(yle.X5, this.b.a);
    }

    @Override // z55
    public final void l(int i) {
        w22 w22Var = this.b;
        d65 d65Var = w22Var.e;
        s55 s55Var = w22Var.K4;
        if (Build.VERSION.SDK_INT < 31 || s55Var == null || !d65.f().a) {
            return;
        }
        if (uvg.a(i, 4) || uvg.a(i, 2)) {
            n65 e = d65Var.e();
            e.b(0.0f, w22Var.d.getWidth(), w22Var.d.getHeight());
            s55Var.g(e);
        }
        s55Var.c = w22Var.O4;
        s55Var.d = w22Var.d;
        s55Var.f(!(d65Var.j > 0));
        int i2 = d65Var.k;
        int i3 = d65Var.l;
        s55Var.t = i2;
        s55Var.u = i3;
        s55Var.h();
        w22Var.P4++;
        s55Var.e();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                w22Var.I4 = true;
                w22Var.dismiss();
                break;
            default:
                w22Var.D0();
                break;
        }
    }

    @Override // vk9
    public final void b() {
    }
}
