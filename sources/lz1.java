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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lz1 implements te, rb9, q79, dn0, j15, k15, o7, i42, qk, r62, m12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ lz1(f12 f12Var, byte b) {
        this.a = b;
        this.b = f12Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ee, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v21, types: [w4a] */
    @Override // r62
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(fec fecVar, Editable editable, i88 i88Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        s77 s77Var;
        final n57 n57Var;
        ku1 ku1Var;
        final n57 n57Var2;
        final j4a j4aVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 16:
                ku1 ku1Var2 = (ku1) f12Var.n1;
                efc efcVar = (efc) fecVar;
                if (ku1Var2.y5()) {
                    s6a g = s6a.g(null, null, null, null, null, null, null, null, null, null, ku1Var2.q6, null, ku1Var2.K5, ku1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    g.l = efcVar;
                    g.K = ku1Var2.h7();
                    g.S = j;
                    g.T = ku1Var2.t7();
                    g.V = ku1Var2.D5;
                    ku1Var2.getSendMessagesHelper().q0(g);
                    ku1Var2.K4();
                    break;
                }
                break;
            default:
                ku1 ku1Var3 = (ku1) f12Var.n1;
                bfc bfcVar = (bfc) fecVar;
                if (ku1Var3.y5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = ku1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final w80 w80Var = new w80(i88Var, bfcVar, nextLong, str, arrayList2, arrayList);
                    final l5 accountInstance = ku1Var3.getAccountInstance();
                    long j5 = ku1Var3.q6;
                    n57 n57Var3 = ku1Var3.K5;
                    n57 n57Var4 = ku1Var3.q4;
                    final bu1 bu1Var = ku1Var3.I5;
                    j4a h7 = ku1Var3.h7();
                    final long t7 = ku1Var3.t7();
                    final s77 s77Var2 = ku1Var3.D5;
                    kp3 kp3Var = u6a.M;
                    if (i88Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        n57Var = n57Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = (SparseArray) i88Var.b;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            pj8 pj8Var = (pj8) sparseArray.valueAt(i6);
                            ku1 ku1Var4 = ku1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (pj8Var instanceof wj8) {
                                arrayList9.add(((wj8) pj8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (pj8Var instanceof sj8) {
                                t6a t6aVar = ((sj8) pj8Var).c;
                                t6aVar.B = keyAt;
                                arrayList3.add(t6aVar);
                            } else if (pj8Var instanceof rj8) {
                                rj8 rj8Var = (rj8) pj8Var;
                                String str2 = rj8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = rj8Var.c;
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
                            sparseArray = sparseArray2;
                            ku1Var3 = ku1Var4;
                        }
                        ku1 ku1Var5 = ku1Var3;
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
                        ku1Var = ku1Var5;
                        accountInstance = accountInstance;
                        final v4a v4aVar = new v4a(arrayList4, arrayList7, accountInstance, arrayList5, j2, n57Var, n57Var4, bu1Var, z, i, h7, j, t7, s77Var2, w80Var, arrayList6, arrayList8);
                        n57Var2 = n57Var4;
                        j4aVar = h7;
                        ?? r1 = new Runnable() { // from class: w4a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                v4a v4aVar2 = v4aVar;
                                if (isEmpty) {
                                    v4aVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                u6a.W(accountInstance, arrayList11, j2, n57Var, n57Var2, null, bu1Var, false, true, null, null, z, i, 0, false, null, j4aVar, 0L, false, j, t7, s77Var2, w80Var, i8 > 0);
                                u6a.M.b(new j1a(v4aVar2, (byte) 6));
                            }
                        };
                        w80Var = w80Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = t7;
                            s77Var = s77Var2;
                            c5a c5aVar = new c5a(w80Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, n57Var, n57Var2, z, i, 0, null, j4aVar, 0L, false, j, r1);
                            w80Var = w80Var;
                            accountInstance = accountInstance;
                            n57Var2 = n57Var2;
                            j4aVar = j4aVar;
                            j4 = j;
                            new Thread(c5aVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = t7;
                            s77Var = s77Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        s77Var = s77Var2;
                        n57Var = n57Var3;
                        ku1Var = ku1Var3;
                        n57Var2 = n57Var4;
                        j4aVar = h7;
                        j3 = t7;
                        j4 = j;
                    }
                    s6a g2 = s6a.g(null, null, null, null, null, null, null, null, (bfc) w80Var.b, null, j2, null, n57Var, n57Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    g2.b = (String) w80Var.d;
                    g2.L = true;
                    g2.w = (ArrayList) w80Var.e;
                    g2.K = j4aVar;
                    g2.S = j4;
                    g2.T = j3;
                    g2.V = s77Var;
                    g2.j = w80Var;
                    u6a.B(accountInstance.a).q0(g2);
                    ku1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // i42
    public final void d(fec fecVar, int i, boolean z, int i2, long j) {
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 12:
                ((ku1) f12Var.n1).d(fecVar, i, z, i2, 0L);
                break;
            case 15:
                ((ku1) f12Var.n1).d(fecVar, i, z, i2, j);
                break;
            default:
                ((ku1) f12Var.n1).d(fecVar, i, z, i2, j);
                break;
        }
    }

    @Override // m12
    public final void e(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        f12 f12Var = this.b;
        m12 m12Var = f12Var.c1;
        if (m12Var != null) {
            m12Var.e(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = f12Var.n1;
        if (eVar == null || !(eVar instanceof ku1)) {
            z02 z02Var = f12Var.g3;
            if (z02Var != null) {
                z02Var.n1(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        ku1 ku1Var = (ku1) eVar;
        if (ku1Var.y5()) {
            ku1Var.N6(editable, null);
            l5 accountInstance = ku1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = ku1Var.q6;
            n57 n57Var = ku1Var.K5;
            n57 n57Var2 = ku1Var.q4;
            n57 n57Var3 = ku1Var.M5;
            j4a h7 = ku1Var.h7();
            kp3 kp3Var = u6a.M;
            new Thread(new c5a(null, arrayList, j3, accountInstance, editable2, false, null, n57Var3, n57Var, n57Var2, z, i, i2, null, h7, j, z2, j2, null)).start();
            ku1Var.K4();
        }
    }

    @Override // q79
    public final boolean f(int i, View view) {
        w8d w8dVar;
        if (!(view instanceof u02)) {
            return false;
        }
        u02 u02Var = (u02) view;
        f12 f12Var = this.b;
        if (f12Var.Z0 || (w8dVar = u02Var.b) == null) {
            return false;
        }
        f12Var.E0(u02Var.c, w8dVar);
        return true;
    }

    @Override // dn0
    public final int g(ave aveVar, boolean z) {
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 4:
                float f = a3i.e(262144) ? 0.85f : 0.76f;
                int u0 = eve.u0(z ? eve.U6 : eve.c5, aveVar);
                int u02 = eve.u0(eve.X5, aveVar);
                return f12Var.o3 ? im2.f(0.75f, u02, f12Var.p3) : n3h.n(f, u0, u02);
            case 5:
                if (f12Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (f12Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (f12Var.o3) {
                    if (pm.B(f12Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // rb9
    public final void h(sb9 sb9Var) {
        this.b.B0();
    }

    @Override // k15
    public final int j() {
        return eve.u0(eve.X5, this.b.a);
    }

    @Override // o7
    public final void o(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                f12Var.I4 = true;
                f12Var.dismiss();
                break;
            default:
                f12Var.D0();
                break;
        }
    }

    @Override // j15
    public final void s(int i) {
        f12 f12Var = this.b;
        n15 n15Var = f12Var.e;
        c15 c15Var = f12Var.K4;
        if (Build.VERSION.SDK_INT < 31 || c15Var == null || !n15.f().a) {
            return;
        }
        if (h3h.a(i, 4) || h3h.a(i, 2)) {
            x15 e = n15Var.e();
            e.b(0.0f, f12Var.d.getWidth(), f12Var.d.getHeight());
            c15Var.g(e);
        }
        c15Var.c = f12Var.O4;
        c15Var.d = f12Var.d;
        c15Var.f(!(n15Var.j > 0));
        int i2 = n15Var.k;
        int i3 = n15Var.l;
        c15Var.t = i2;
        c15Var.u = i3;
        c15Var.h();
        f12Var.P4++;
        c15Var.e();
    }

    @Override // qk
    public final void y(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                f12 f12Var = this.b;
                t02 t02Var = f12Var.K1;
                if (t02Var != f12Var.s1 && t02Var != f12Var.z1) {
                    if (!t02Var.W(z, i, i2, 0L, f12Var.w0())) {
                        f12Var.I4 = true;
                        f12Var.dismiss();
                        break;
                    }
                } else {
                    f12Var.R0(z, i, 0, f12Var.Z1, f12Var.w0());
                    break;
                }
                break;
            default:
                f12 f12Var2 = this.b;
                fx1 fx1Var = f12Var2.p1;
                long i3 = fx1Var != null ? fx1Var.i() : 0L;
                j02 j02Var = f12Var2.U1;
                f12Var2.Z1 = i3;
                j02Var.setEffect(i3);
                t02 t02Var2 = f12Var2.K1;
                if (t02Var2 == f12Var2.s1 || t02Var2 == f12Var2.z1) {
                    R0 = f12Var2.R0(z, i, i2, i3, f12Var2.w0());
                } else {
                    if (!t02Var2.W(z, i, i2, i3, f12Var2.w0())) {
                        f12Var2.dismiss();
                    }
                    R0 = false;
                }
                fx1 fx1Var2 = f12Var2.p1;
                if (fx1Var2 != null) {
                    fx1Var2.f(!R0);
                    f12Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    @Override // rb9
    public final void c() {
    }
}
