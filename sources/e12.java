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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class e12 implements ud, qi9, oe9, wm0, u35, v35, o7, g62, ak, u82, i32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ e12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // g62
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 12:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((hw1) b32Var.k1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [ida] */
    @Override // u82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, Editable editable, zo8 zo8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        pc7 pc7Var;
        final ca7 ca7Var;
        hw1 hw1Var;
        final ca7 ca7Var2;
        final tca tcaVar;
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
                hw1 hw1Var2 = (hw1) b32Var.k1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (hw1Var2.s5()) {
                    gfa c = gfa.c(null, null, null, null, null, null, null, null, null, null, hw1Var2.l6, null, hw1Var2.F5, hw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = hw1Var2.Y6();
                    c.Q = j;
                    c.R = hw1Var2.k7();
                    c.T = hw1Var2.y5;
                    hw1Var2.getSendMessagesHelper().q0(c);
                    hw1Var2.F4();
                    break;
                }
                break;
            default:
                hw1 hw1Var3 = (hw1) b32Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (hw1Var3.s5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = hw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final bq8 bq8Var = new bq8(zo8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = hw1Var3.getAccountInstance();
                    long j5 = hw1Var3.l6;
                    ca7 ca7Var3 = hw1Var3.F5;
                    ca7 ca7Var4 = hw1Var3.m4;
                    final wv1 wv1Var = hw1Var3.D5;
                    tca Y6 = hw1Var3.Y6();
                    final long k7 = hw1Var3.k7();
                    final pc7 pc7Var2 = hw1Var3.y5;
                    cr3 cr3Var = ifa.J;
                    if (zo8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ca7Var = ca7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = zo8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            qo8 qo8Var = (qo8) sparseArray.valueAt(i6);
                            hw1 hw1Var4 = hw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (qo8Var instanceof yo8) {
                                arrayList9.add(((yo8) qo8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (qo8Var instanceof uo8) {
                                hfa hfaVar = ((uo8) qo8Var).c;
                                hfaVar.B = keyAt;
                                arrayList3.add(hfaVar);
                            } else if (qo8Var instanceof to8) {
                                to8 to8Var = (to8) qo8Var;
                                String str2 = to8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = to8Var.c;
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
                            hw1Var3 = hw1Var4;
                            sparseArray = sparseArray2;
                        }
                        hw1 hw1Var5 = hw1Var3;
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
                        hw1Var = hw1Var5;
                        accountInstance = accountInstance;
                        final hda hdaVar = new hda(arrayList4, arrayList7, accountInstance, arrayList5, j2, ca7Var, ca7Var4, wv1Var, z, i, Y6, j, k7, pc7Var2, bq8Var, arrayList6, arrayList8);
                        ca7Var2 = ca7Var4;
                        tcaVar = Y6;
                        ?? r1 = new Runnable() { // from class: ida
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                hda hdaVar2 = hdaVar;
                                if (isEmpty) {
                                    hdaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                ifa.W(accountInstance, arrayList11, j2, ca7Var, ca7Var2, null, wv1Var, false, true, null, null, z, i, 0, false, null, tcaVar, 0L, false, j, k7, pc7Var2, bq8Var, i8 > 0);
                                ifa.J.b(new mw9(hdaVar2, (byte) 26));
                            }
                        };
                        bq8Var = bq8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = k7;
                            pc7Var = pc7Var2;
                            fda fdaVar = new fda(bq8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, ca7Var, ca7Var2, z, i, 0, null, tcaVar, 0L, false, j, r1);
                            bq8Var = bq8Var;
                            accountInstance = accountInstance;
                            ca7Var2 = ca7Var2;
                            tcaVar = tcaVar;
                            j4 = j;
                            new Thread(fdaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = k7;
                            pc7Var = pc7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        pc7Var = pc7Var2;
                        ca7Var = ca7Var3;
                        hw1Var = hw1Var3;
                        ca7Var2 = ca7Var4;
                        tcaVar = Y6;
                        j3 = k7;
                        j4 = j;
                    }
                    gfa c2 = gfa.c(null, null, null, null, null, null, null, null, bq8Var.a, null, j2, null, ca7Var, ca7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = bq8Var.d;
                    c2.L = true;
                    c2.w = bq8Var.e;
                    c2.K = tcaVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = pc7Var;
                    c2.j = bq8Var;
                    ifa.B(accountInstance.a).q0(c2);
                    hw1Var.F4();
                    break;
                }
                break;
        }
    }

    @Override // oe9
    public final boolean d(int i, View view) {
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

    @Override // v35
    public final int f() {
        return jwb.w0(jwb.d6, this.b.a);
    }

    @Override // i32
    public final void g(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        b32 b32Var = this.b;
        i32 i32Var = b32Var.Z0;
        if (i32Var != null) {
            i32Var.g(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = b32Var.k1;
        if (eVar == null || !(eVar instanceof hw1)) {
            v22 v22Var = b32Var.d3;
            if (v22Var != null) {
                v22Var.y0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        hw1 hw1Var = (hw1) eVar;
        if (hw1Var.s5()) {
            hw1Var.G6(editable, null);
            k5 accountInstance = hw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = hw1Var.l6;
            ca7 ca7Var = hw1Var.F5;
            ca7 ca7Var2 = hw1Var.m4;
            ca7 ca7Var3 = hw1Var.H5;
            tca Y6 = hw1Var.Y6();
            cr3 cr3Var = ifa.J;
            new Thread(new fda(null, arrayList, j3, accountInstance, editable2, false, null, ca7Var3, ca7Var, ca7Var2, z, i, i2, null, Y6, j, z2, j2, null)).start();
            hw1Var.F4();
        }
    }

    @Override // qi9
    public final void h(ri9 ri9Var) {
        this.b.B0();
    }

    @Override // o7
    public final void j(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // wm0
    public final int m(ewb ewbVar, boolean z) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                float f = ae6.e(262144) ? 0.85f : 0.76f;
                int w0 = jwb.w0(z ? jwb.a7 : jwb.i5, ewbVar);
                int w02 = jwb.w0(jwb.d6, ewbVar);
                return b32Var.l3 ? vo2.f(0.75f, w02, b32Var.m3) : o2e.m(f, w0, w02);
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
                    if (am.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // u35
    public final void o(int i) {
        b32 b32Var = this.b;
        y35 y35Var = b32Var.e;
        m35 m35Var = b32Var.H4;
        if (Build.VERSION.SDK_INT < 31 || m35Var == null || !y35.f().a) {
            return;
        }
        if (h2e.a(i, 4) || h2e.a(i, 2)) {
            i45 e = y35Var.e();
            e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
            m35Var.g(e);
        }
        m35Var.c = b32Var.L4;
        m35Var.d = b32Var.d;
        m35Var.f(!(y35Var.j > 0));
        int i2 = y35Var.k;
        int i3 = y35Var.l;
        m35Var.t = i2;
        m35Var.u = i3;
        m35Var.h();
        b32Var.M4++;
        m35Var.e();
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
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

    @Override // ak
    public final void s(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                b32 b32Var = this.b;
                p22 p22Var = b32Var.H1;
                if (p22Var != b32Var.p1 && p22Var != b32Var.w1) {
                    if (!p22Var.W(z, i, i2, 0L, b32Var.w0())) {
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
                    if (!p22Var2.W(z, i, i2, i3, b32Var2.w0())) {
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

    @Override // qi9
    public final void a() {
    }
}
