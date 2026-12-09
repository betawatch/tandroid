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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h12 implements vd, zi9, xe9, vm0, u35, v35, o7, j62, bk, w82, m32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ h12(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // bk
    public final void A(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                f32 f32Var = this.b;
                t22 t22Var = f32Var.H1;
                if (t22Var != f32Var.p1 && t22Var != f32Var.w1) {
                    if (!t22Var.W(z, i, i2, 0L, f32Var.w0())) {
                        f32Var.F4 = true;
                        f32Var.dismiss();
                        break;
                    }
                } else {
                    f32Var.R0(z, i, 0, f32Var.W1, f32Var.w0());
                    break;
                }
                break;
            default:
                f32 f32Var2 = this.b;
                az1 az1Var = f32Var2.m1;
                long i3 = az1Var != null ? az1Var.i() : 0L;
                h22 h22Var = f32Var2.R1;
                f32Var2.W1 = i3;
                h22Var.setEffect(i3);
                t22 t22Var2 = f32Var2.H1;
                if (t22Var2 == f32Var2.p1 || t22Var2 == f32Var2.w1) {
                    R0 = f32Var2.R0(z, i, i2, i3, f32Var2.w0());
                } else {
                    if (!t22Var2.W(z, i, i2, i3, f32Var2.w0())) {
                        f32Var2.dismiss();
                    }
                    R0 = false;
                }
                az1 az1Var2 = f32Var2.m1;
                if (az1Var2 != null) {
                    az1Var2.f(!R0);
                    f32Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // j62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 12:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((kw1) f32Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [pda] */
    @Override // w82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, Editable editable, jp8 jp8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        bd7 bd7Var;
        final pa7 pa7Var;
        kw1 kw1Var;
        final pa7 pa7Var2;
        final ada adaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 16:
                kw1 kw1Var2 = (kw1) f32Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (kw1Var2.r5()) {
                    ofa c = ofa.c(null, null, null, null, null, null, null, null, null, null, kw1Var2.l6, null, kw1Var2.F5, kw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = kw1Var2.X6();
                    c.Q = j;
                    c.R = kw1Var2.j7();
                    c.T = kw1Var2.y5;
                    kw1Var2.getSendMessagesHelper().q0(c);
                    kw1Var2.E4();
                    break;
                }
                break;
            default:
                kw1 kw1Var3 = (kw1) f32Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (kw1Var3.r5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = kw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final lq8 lq8Var = new lq8(jp8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = kw1Var3.getAccountInstance();
                    long j5 = kw1Var3.l6;
                    pa7 pa7Var3 = kw1Var3.F5;
                    pa7 pa7Var4 = kw1Var3.m4;
                    final zv1 zv1Var = kw1Var3.D5;
                    ada X6 = kw1Var3.X6();
                    final long j7 = kw1Var3.j7();
                    final bd7 bd7Var2 = kw1Var3.y5;
                    dr3 dr3Var = qfa.J;
                    if (jp8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        pa7Var = pa7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = jp8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            ap8 ap8Var = (ap8) sparseArray.valueAt(i6);
                            kw1 kw1Var4 = kw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (ap8Var instanceof ip8) {
                                arrayList9.add(((ip8) ap8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (ap8Var instanceof ep8) {
                                pfa pfaVar = ((ep8) ap8Var).c;
                                pfaVar.B = keyAt;
                                arrayList3.add(pfaVar);
                            } else if (ap8Var instanceof dp8) {
                                dp8 dp8Var = (dp8) ap8Var;
                                String str2 = dp8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = dp8Var.c;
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
                            kw1Var3 = kw1Var4;
                            sparseArray = sparseArray2;
                        }
                        kw1 kw1Var5 = kw1Var3;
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
                        kw1Var = kw1Var5;
                        accountInstance = accountInstance;
                        final oda odaVar = new oda(arrayList4, arrayList7, accountInstance, arrayList5, j2, pa7Var, pa7Var4, zv1Var, z, i, X6, j, j7, bd7Var2, lq8Var, arrayList6, arrayList8);
                        pa7Var2 = pa7Var4;
                        adaVar = X6;
                        ?? r1 = new Runnable() { // from class: pda
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                oda odaVar2 = odaVar;
                                if (isEmpty) {
                                    odaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                qfa.W(accountInstance, arrayList11, j2, pa7Var, pa7Var2, null, zv1Var, false, true, null, null, z, i, 0, false, null, adaVar, 0L, false, j, j7, bd7Var2, lq8Var, i8 > 0);
                                qfa.J.b(new ku9(odaVar2, (byte) 28));
                            }
                        };
                        lq8Var = lq8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            bd7Var = bd7Var2;
                            mda mdaVar = new mda(lq8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, pa7Var, pa7Var2, z, i, 0, null, adaVar, 0L, false, j, r1);
                            lq8Var = lq8Var;
                            accountInstance = accountInstance;
                            pa7Var2 = pa7Var2;
                            adaVar = adaVar;
                            j4 = j;
                            new Thread(mdaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            bd7Var = bd7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        bd7Var = bd7Var2;
                        pa7Var = pa7Var3;
                        kw1Var = kw1Var3;
                        pa7Var2 = pa7Var4;
                        adaVar = X6;
                        j3 = j7;
                        j4 = j;
                    }
                    ofa c2 = ofa.c(null, null, null, null, null, null, null, null, lq8Var.a, null, j2, null, pa7Var, pa7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = lq8Var.d;
                    c2.L = true;
                    c2.w = lq8Var.e;
                    c2.K = adaVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = bd7Var;
                    c2.j = lq8Var;
                    qfa.B(accountInstance.a).q0(c2);
                    kw1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // xe9
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof u22)) {
            return false;
        }
        u22 u22Var = (u22) view;
        f32 f32Var = this.b;
        if (f32Var.W0 || (user = u22Var.b) == null) {
            return false;
        }
        f32Var.E0(u22Var.c, user);
        return true;
    }

    @Override // m32
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        f32 f32Var = this.b;
        m32 m32Var = f32Var.Z0;
        if (m32Var != null) {
            m32Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = f32Var.k1;
        if (eVar == null || !(eVar instanceof kw1)) {
            z22 z22Var = f32Var.d3;
            if (z22Var != null) {
                z22Var.a0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        kw1 kw1Var = (kw1) eVar;
        if (kw1Var.r5()) {
            kw1Var.F6(editable, null);
            k5 accountInstance = kw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = kw1Var.l6;
            pa7 pa7Var = kw1Var.F5;
            pa7 pa7Var2 = kw1Var.m4;
            pa7 pa7Var3 = kw1Var.H5;
            ada X6 = kw1Var.X6();
            dr3 dr3Var = qfa.J;
            new Thread(new mda(null, arrayList, j3, accountInstance, editable2, false, null, pa7Var3, pa7Var, pa7Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            kw1Var.E4();
        }
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.d6, this.b.a);
    }

    @Override // zi9
    public final void h(aj9 aj9Var) {
        this.b.B0();
    }

    @Override // o7
    public final void k(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // vm0
    public final int l(iwb iwbVar, boolean z) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 4:
                float f = be6.e(262144) ? 0.85f : 0.76f;
                int w0 = nwb.w0(z ? nwb.a7 : nwb.i5, iwbVar);
                int w02 = nwb.w0(nwb.d6, iwbVar);
                return f32Var.l3 ? vo2.f(0.75f, w02, f32Var.m3) : v2e.m(f, w0, w02);
            case 5:
                if (f32Var.l3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (f32Var.l3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (f32Var.l3) {
                    if (bm.B(f32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                f32Var.F4 = true;
                f32Var.dismiss();
                break;
            default:
                f32Var.D0();
                break;
        }
    }

    @Override // u35
    public final void p(int i) {
        f32 f32Var = this.b;
        y35 y35Var = f32Var.e;
        m35 m35Var = f32Var.H4;
        if (Build.VERSION.SDK_INT < 31 || m35Var == null || !y35.f().a) {
            return;
        }
        if (o2e.a(i, 4) || o2e.a(i, 2)) {
            i45 e = y35Var.e();
            e.b(0.0f, f32Var.d.getWidth(), f32Var.d.getHeight());
            m35Var.g(e);
        }
        m35Var.c = f32Var.L4;
        m35Var.d = f32Var.d;
        m35Var.f(!(y35Var.j > 0));
        int i2 = y35Var.k;
        int i3 = y35Var.l;
        m35Var.t = i2;
        m35Var.u = i3;
        m35Var.h();
        f32Var.M4++;
        m35Var.e();
    }

    @Override // zi9
    public final void a() {
    }
}
