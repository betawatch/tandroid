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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d12 implements td, wh9, sd9, qm0, p25, q25, o7, f62, vj, s82, i32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ d12(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // vj
    public final void B(int i, int i2, boolean z) {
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
                vy1 vy1Var = b32Var2.m1;
                long i3 = vy1Var != null ? vy1Var.i() : 0L;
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
                vy1 vy1Var2 = b32Var2.m1;
                if (vy1Var2 != null) {
                    vy1Var2.f(!R0);
                    b32Var2.m1 = null;
                    break;
                }
                break;
        }
    }

    @Override // f62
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

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [vca] */
    @Override // s82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageMedia messageMedia, Editable editable, co8 co8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        wb7 wb7Var;
        final k97 k97Var;
        gw1 gw1Var;
        final k97 k97Var2;
        final gca gcaVar;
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
                if (gw1Var2.r5()) {
                    tea c = tea.c(null, null, null, null, null, null, null, null, null, null, gw1Var2.l6, null, gw1Var2.F5, gw1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = gw1Var2.X6();
                    c.Q = j;
                    c.R = gw1Var2.j7();
                    c.T = gw1Var2.y5;
                    gw1Var2.getSendMessagesHelper().q0(c);
                    gw1Var2.E4();
                    break;
                }
                break;
            default:
                gw1 gw1Var3 = (gw1) b32Var.k1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (gw1Var3.r5()) {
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
                    final gp8 gp8Var = new gp8(co8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = gw1Var3.getAccountInstance();
                    long j5 = gw1Var3.l6;
                    k97 k97Var3 = gw1Var3.F5;
                    k97 k97Var4 = gw1Var3.m4;
                    final vv1 vv1Var = gw1Var3.D5;
                    gca X6 = gw1Var3.X6();
                    final long j7 = gw1Var3.j7();
                    final wb7 wb7Var2 = gw1Var3.y5;
                    ar3 ar3Var = vea.J;
                    if (co8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        k97Var = k97Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = co8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            tn8 tn8Var = (tn8) sparseArray.valueAt(i6);
                            gw1 gw1Var4 = gw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (tn8Var instanceof bo8) {
                                arrayList9.add(((bo8) tn8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (tn8Var instanceof xn8) {
                                uea ueaVar = ((xn8) tn8Var).c;
                                ueaVar.B = keyAt;
                                arrayList3.add(ueaVar);
                            } else if (tn8Var instanceof wn8) {
                                wn8 wn8Var = (wn8) tn8Var;
                                String str2 = wn8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = wn8Var.c;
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
                        final uca ucaVar = new uca(arrayList4, arrayList7, accountInstance, arrayList5, j2, k97Var, k97Var4, vv1Var, z, i, X6, j, j7, wb7Var2, gp8Var, arrayList6, arrayList8);
                        k97Var2 = k97Var4;
                        gcaVar = X6;
                        ?? r1 = new Runnable() { // from class: vca
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                uca ucaVar2 = ucaVar;
                                if (isEmpty) {
                                    ucaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                vea.W(accountInstance, arrayList11, j2, k97Var, k97Var2, null, vv1Var, false, true, null, null, z, i, 0, false, null, gcaVar, 0L, false, j, j7, wb7Var2, gp8Var, i8 > 0);
                                vea.J.b(new lx9(ucaVar2, (byte) 22));
                            }
                        };
                        gp8Var = gp8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            wb7Var = wb7Var2;
                            sca scaVar = new sca(gp8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, k97Var, k97Var2, z, i, 0, null, gcaVar, 0L, false, j, r1);
                            gp8Var = gp8Var;
                            accountInstance = accountInstance;
                            k97Var2 = k97Var2;
                            gcaVar = gcaVar;
                            j4 = j;
                            new Thread(scaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            wb7Var = wb7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        wb7Var = wb7Var2;
                        k97Var = k97Var3;
                        gw1Var = gw1Var3;
                        k97Var2 = k97Var4;
                        gcaVar = X6;
                        j3 = j7;
                        j4 = j;
                    }
                    tea c2 = tea.c(null, null, null, null, null, null, null, null, gp8Var.a, null, j2, null, k97Var, k97Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = gp8Var.d;
                    c2.L = true;
                    c2.w = gp8Var.e;
                    c2.K = gcaVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = wb7Var;
                    c2.j = gp8Var;
                    vea.B(accountInstance.a).q0(c2);
                    gw1Var.E4();
                    break;
                }
                break;
        }
    }

    @Override // sd9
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
                v22Var.o0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        gw1 gw1Var = (gw1) eVar;
        if (gw1Var.r5()) {
            gw1Var.F6(editable, null);
            k5 accountInstance = gw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = gw1Var.l6;
            k97 k97Var = gw1Var.F5;
            k97 k97Var2 = gw1Var.m4;
            k97 k97Var3 = gw1Var.H5;
            gca X6 = gw1Var.X6();
            ar3 ar3Var = vea.J;
            new Thread(new sca(null, arrayList, j3, accountInstance, editable2, false, null, k97Var3, k97Var, k97Var2, z, i, i2, null, X6, j, z2, j2, null)).start();
            gw1Var.E4();
        }
    }

    @Override // o7
    public final void g(int i) {
        this.b.g2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // wh9
    public final void h(xh9 xh9Var) {
        this.b.B0();
    }

    @Override // q25
    public final int i() {
        return svb.w0(svb.d6, this.b.a);
    }

    @Override // p25
    public final void j(int i) {
        b32 b32Var = this.b;
        t25 t25Var = b32Var.e;
        h25 h25Var = b32Var.H4;
        if (Build.VERSION.SDK_INT < 31 || h25Var == null || !t25.f().a) {
            return;
        }
        if (v1e.a(i, 4) || v1e.a(i, 2)) {
            d35 e = t25Var.e();
            e.b(0.0f, b32Var.d.getWidth(), b32Var.d.getHeight());
            h25Var.g(e);
        }
        h25Var.c = b32Var.L4;
        h25Var.d = b32Var.d;
        h25Var.f(!(t25Var.j > 0));
        int i2 = t25Var.k;
        int i3 = t25Var.l;
        h25Var.t = i2;
        h25Var.u = i3;
        h25Var.h();
        b32Var.M4++;
        h25Var.e();
    }

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 4:
                float f = wc6.e(262144) ? 0.85f : 0.76f;
                int w0 = svb.w0(z ? svb.a7 : svb.i5, nvbVar);
                int w02 = svb.w0(svb.d6, nvbVar);
                return b32Var.l3 ? qo2.f(0.75f, w02, b32Var.m3) : c2e.m(f, w0, w02);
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
                    if (ul.B(b32Var.m3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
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

    @Override // wh9
    public final void a() {
    }
}
