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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class b32 implements we, nr9, kn9, lo0, ea5, fa5, o7, d82, cl, sa2, f52 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y42 b;

    public /* synthetic */ b32(y42 y42Var, byte b) {
        this.a = b;
        this.b = y42Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                y42 y42Var = this.b;
                m42 m42Var = y42Var.K1;
                if (m42Var != y42Var.s1 && m42Var != y42Var.z1) {
                    if (!m42Var.W(z, i, i2, 0L, y42Var.w0())) {
                        y42Var.I4 = true;
                        y42Var.dismiss();
                        break;
                    }
                } else {
                    y42Var.R0(z, i, 0, y42Var.Z1, y42Var.w0());
                    break;
                }
                break;
            default:
                y42 y42Var2 = this.b;
                r02 r02Var = y42Var2.p1;
                long i3 = r02Var != null ? r02Var.i() : 0L;
                a42 a42Var = y42Var2.U1;
                y42Var2.Z1 = i3;
                a42Var.setEffect(i3);
                m42 m42Var2 = y42Var2.K1;
                if (m42Var2 == y42Var2.s1 || m42Var2 == y42Var2.z1) {
                    R0 = y42Var2.R0(z, i, i2, i3, y42Var2.w0());
                } else {
                    if (!m42Var2.W(z, i, i2, i3, y42Var2.w0())) {
                        y42Var2.dismiss();
                    }
                    R0 = false;
                }
                r02 r02Var2 = y42Var2.p1;
                if (r02Var2 != null) {
                    r02Var2.f(!R0);
                    y42Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [hna] */
    @Override // sa2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, jx8 jx8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        fk7 fk7Var;
        final qh7 qh7Var;
        wx1 wx1Var;
        final qh7 qh7Var2;
        final pma pmaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 16:
                wx1 wx1Var2 = (wx1) y42Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (wx1Var2.x5()) {
                    cpa c = cpa.c(null, null, null, null, null, null, null, null, null, null, wx1Var2.p6, null, wx1Var2.J5, wx1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = wx1Var2.e7();
                    c.S = j;
                    c.T = wx1Var2.q7();
                    c.V = wx1Var2.C5;
                    wx1Var2.getSendMessagesHelper().q0(c);
                    wx1Var2.K4();
                    break;
                }
                break;
            default:
                wx1 wx1Var3 = (wx1) y42Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (wx1Var3.x5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = wx1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final ly8 ly8Var = new ly8(jx8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = wx1Var3.getAccountInstance();
                    long j5 = wx1Var3.p6;
                    qh7 qh7Var3 = wx1Var3.J5;
                    qh7 qh7Var4 = wx1Var3.q4;
                    final lx1 lx1Var = wx1Var3.H5;
                    pma e7 = wx1Var3.e7();
                    final long q7 = wx1Var3.q7();
                    final fk7 fk7Var2 = wx1Var3.C5;
                    nv3 nv3Var = epa.M;
                    if (jx8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        qh7Var = qh7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = jx8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            ax8 ax8Var = (ax8) sparseArray.valueAt(i6);
                            wx1 wx1Var4 = wx1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (ax8Var instanceof ix8) {
                                arrayList9.add(((ix8) ax8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (ax8Var instanceof ex8) {
                                dpa dpaVar = ((ex8) ax8Var).c;
                                dpaVar.B = keyAt;
                                arrayList3.add(dpaVar);
                            } else if (ax8Var instanceof dx8) {
                                dx8 dx8Var = (dx8) ax8Var;
                                String str2 = dx8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = dx8Var.c;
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
                            wx1Var3 = wx1Var4;
                            sparseArray = sparseArray2;
                        }
                        wx1 wx1Var5 = wx1Var3;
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
                        wx1Var = wx1Var5;
                        accountInstance = accountInstance;
                        final gna gnaVar = new gna(arrayList4, arrayList7, accountInstance, arrayList5, j2, qh7Var, qh7Var4, lx1Var, z, i, e7, j, q7, fk7Var2, ly8Var, arrayList6, arrayList8);
                        qh7Var2 = qh7Var4;
                        pmaVar = e7;
                        ?? r1 = new Runnable() { // from class: hna
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                gna gnaVar2 = gnaVar;
                                if (isEmpty) {
                                    gnaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                epa.W(accountInstance, arrayList11, j2, qh7Var, qh7Var2, null, lx1Var, false, true, null, null, z, i, 0, false, null, pmaVar, 0L, false, j, q7, fk7Var2, ly8Var, i8 > 0);
                                epa.M.b(new kia(gnaVar2, (byte) 7));
                            }
                        };
                        ly8Var = ly8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = q7;
                            fk7Var = fk7Var2;
                            bna bnaVar = new bna(ly8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, qh7Var, qh7Var2, z, i, 0, null, pmaVar, 0L, false, j, r1);
                            ly8Var = ly8Var;
                            accountInstance = accountInstance;
                            qh7Var2 = qh7Var2;
                            pmaVar = pmaVar;
                            j4 = j;
                            new Thread(bnaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = q7;
                            fk7Var = fk7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        fk7Var = fk7Var2;
                        qh7Var = qh7Var3;
                        wx1Var = wx1Var3;
                        qh7Var2 = qh7Var4;
                        pmaVar = e7;
                        j3 = q7;
                        j4 = j;
                    }
                    cpa c2 = cpa.c(null, null, null, null, null, null, null, null, ly8Var.a, null, j2, null, qh7Var, qh7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = ly8Var.d;
                    c2.L = true;
                    c2.w = ly8Var.e;
                    c2.K = pmaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = fk7Var;
                    c2.j = ly8Var;
                    epa.B(accountInstance.a).q0(c2);
                    wx1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // d82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 12:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((wx1) y42Var.n1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // kn9
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof n42)) {
            return false;
        }
        n42 n42Var = (n42) view;
        y42 y42Var = this.b;
        if (y42Var.Z0 || (user = n42Var.b) == null) {
            return false;
        }
        y42Var.E0(n42Var.c, user);
        return true;
    }

    @Override // nr9
    public final void e(or9 or9Var) {
        this.b.B0();
    }

    @Override // f52
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        y42 y42Var = this.b;
        f52 f52Var = y42Var.c1;
        if (f52Var != null) {
            f52Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = y42Var.n1;
        if (eVar == null || !(eVar instanceof wx1)) {
            s42 s42Var = y42Var.g3;
            if (s42Var != null) {
                s42Var.y0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        wx1 wx1Var = (wx1) eVar;
        if (wx1Var.x5()) {
            wx1Var.M6(editable, null);
            k5 accountInstance = wx1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = wx1Var.p6;
            qh7 qh7Var = wx1Var.J5;
            qh7 qh7Var2 = wx1Var.q4;
            qh7 qh7Var3 = wx1Var.L5;
            pma e7 = wx1Var.e7();
            nv3 nv3Var = epa.M;
            new Thread(new bna(null, arrayList, j3, accountInstance, editable2, false, null, qh7Var3, qh7Var, qh7Var2, z, i, i2, null, e7, j, z2, j2, null)).start();
            wx1Var.K4();
        }
    }

    @Override // o7
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // fa5
    public final int i() {
        return d7c.u0(d7c.X5, this.b.a);
    }

    @Override // ea5
    public final void l(int i) {
        y42 y42Var = this.b;
        ia5 ia5Var = y42Var.e;
        x95 x95Var = y42Var.K4;
        if (Build.VERSION.SDK_INT < 31 || x95Var == null || !ia5.f().a) {
            return;
        }
        if (pge.a(i, 4) || pge.a(i, 2)) {
            sa5 e = ia5Var.e();
            e.b(0.0f, y42Var.d.getWidth(), y42Var.d.getHeight());
            x95Var.g(e);
        }
        x95Var.c = y42Var.O4;
        x95Var.d = y42Var.d;
        x95Var.f(!(ia5Var.j > 0));
        int i2 = ia5Var.k;
        int i3 = ia5Var.l;
        x95Var.t = i2;
        x95Var.u = i3;
        x95Var.h();
        y42Var.P4++;
        x95Var.e();
    }

    @Override // lo0
    public final int n(z6c z6cVar, boolean z) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 4:
                float f = ml6.e(262144) ? 0.85f : 0.76f;
                int u0 = d7c.u0(z ? d7c.U6 : d7c.c5, z6cVar);
                int u02 = d7c.u0(d7c.X5, z6cVar);
                return y42Var.o3 ? mr2.f(0.75f, u02, y42Var.p3) : che.n(f, u0, u02);
            case 5:
                if (y42Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (y42Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (y42Var.o3) {
                    if (cn.B(y42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        y42 y42Var = this.b;
        switch (b) {
            case 0:
                y42Var.I4 = true;
                y42Var.dismiss();
                break;
            default:
                y42Var.D0();
                break;
        }
    }

    @Override // nr9
    public final void c() {
    }
}
