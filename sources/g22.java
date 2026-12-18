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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g22 implements wd, vq9, rm9, mn0, x85, y85, o7, i72, ck, x92, k42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d42 b;

    public /* synthetic */ g22(d42 d42Var, byte b) {
        this.a = b;
        this.b = d42Var;
    }

    @Override // ck
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                d42 d42Var = this.b;
                r32 r32Var = d42Var.K1;
                if (r32Var != d42Var.s1 && r32Var != d42Var.z1) {
                    if (!r32Var.W(z, i, i2, 0L, d42Var.v0())) {
                        d42Var.I4 = true;
                        d42Var.dismiss();
                        break;
                    }
                } else {
                    d42Var.R0(z, i, 0, d42Var.Z1, d42Var.v0());
                    break;
                }
                break;
            default:
                d42 d42Var2 = this.b;
                vz1 vz1Var = d42Var2.p1;
                long i3 = vz1Var != null ? vz1Var.i() : 0L;
                f32 f32Var = d42Var2.U1;
                d42Var2.Z1 = i3;
                f32Var.setEffect(i3);
                r32 r32Var2 = d42Var2.K1;
                if (r32Var2 == d42Var2.s1 || r32Var2 == d42Var2.z1) {
                    R0 = d42Var2.R0(z, i, i2, i3, d42Var2.v0());
                } else {
                    if (!r32Var2.W(z, i, i2, i3, d42Var2.v0())) {
                        d42Var2.dismiss();
                    }
                    R0 = false;
                }
                vz1 vz1Var2 = d42Var2.p1;
                if (vz1Var2 != null) {
                    vz1Var2.f(!R0);
                    d42Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [nma] */
    @Override // x92
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, ww8 ww8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        ij7 ij7Var;
        final ug7 ug7Var;
        zw1 zw1Var;
        final ug7 ug7Var2;
        final yla ylaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 16:
                zw1 zw1Var2 = (zw1) d42Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (zw1Var2.x5()) {
                    loa c = loa.c(null, null, null, null, null, null, null, null, null, null, zw1Var2.o6, null, zw1Var2.I5, zw1Var2.p4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = zw1Var2.d7();
                    c.S = j;
                    c.T = zw1Var2.p7();
                    c.V = zw1Var2.B5;
                    zw1Var2.getSendMessagesHelper().q0(c);
                    zw1Var2.K4();
                    break;
                }
                break;
            default:
                zw1 zw1Var3 = (zw1) d42Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (zw1Var3.x5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = zw1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final yx8 yx8Var = new yx8(ww8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = zw1Var3.getAccountInstance();
                    long j5 = zw1Var3.o6;
                    ug7 ug7Var3 = zw1Var3.I5;
                    ug7 ug7Var4 = zw1Var3.p4;
                    final ow1 ow1Var = zw1Var3.G5;
                    yla d7 = zw1Var3.d7();
                    final long p7 = zw1Var3.p7();
                    final ij7 ij7Var2 = zw1Var3.B5;
                    iu3 iu3Var = noa.M;
                    if (ww8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        ug7Var = ug7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = ww8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            nw8 nw8Var = (nw8) sparseArray.valueAt(i6);
                            zw1 zw1Var4 = zw1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (nw8Var instanceof vw8) {
                                arrayList9.add(((vw8) nw8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (nw8Var instanceof rw8) {
                                moa moaVar = ((rw8) nw8Var).c;
                                moaVar.B = keyAt;
                                arrayList3.add(moaVar);
                            } else if (nw8Var instanceof qw8) {
                                qw8 qw8Var = (qw8) nw8Var;
                                String str2 = qw8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = qw8Var.c;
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
                            zw1Var3 = zw1Var4;
                            sparseArray = sparseArray2;
                        }
                        zw1 zw1Var5 = zw1Var3;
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
                        zw1Var = zw1Var5;
                        accountInstance = accountInstance;
                        final mma mmaVar = new mma(arrayList4, arrayList7, accountInstance, arrayList5, j2, ug7Var, ug7Var4, ow1Var, z, i, d7, j, p7, ij7Var2, yx8Var, arrayList6, arrayList8);
                        ug7Var2 = ug7Var4;
                        ylaVar = d7;
                        ?? r1 = new Runnable() { // from class: nma
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                mma mmaVar2 = mmaVar;
                                if (isEmpty) {
                                    mmaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                noa.W(accountInstance, arrayList11, j2, ug7Var, ug7Var2, null, ow1Var, false, true, null, null, z, i, 0, false, null, ylaVar, 0L, false, j, p7, ij7Var2, yx8Var, i8 > 0);
                                noa.M.b(new cla(mmaVar2, (byte) 1));
                            }
                        };
                        yx8Var = yx8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = p7;
                            ij7Var = ij7Var2;
                            kma kmaVar = new kma(yx8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, ug7Var, ug7Var2, z, i, 0, null, ylaVar, 0L, false, j, r1);
                            yx8Var = yx8Var;
                            accountInstance = accountInstance;
                            ug7Var2 = ug7Var2;
                            ylaVar = ylaVar;
                            j4 = j;
                            new Thread(kmaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = p7;
                            ij7Var = ij7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        ij7Var = ij7Var2;
                        ug7Var = ug7Var3;
                        zw1Var = zw1Var3;
                        ug7Var2 = ug7Var4;
                        ylaVar = d7;
                        j3 = p7;
                        j4 = j;
                    }
                    loa c2 = loa.c(null, null, null, null, null, null, null, null, yx8Var.a, null, j2, null, ug7Var, ug7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = yx8Var.d;
                    c2.L = true;
                    c2.w = yx8Var.e;
                    c2.K = ylaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = ij7Var;
                    c2.j = yx8Var;
                    noa.B(accountInstance.a).q0(c2);
                    zw1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // i72
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 12:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((zw1) d42Var.n1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // rm9
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof s32)) {
            return false;
        }
        s32 s32Var = (s32) view;
        d42 d42Var = this.b;
        if (d42Var.Z0 || (user = s32Var.b) == null) {
            return false;
        }
        d42Var.E0(s32Var.c, user);
        return true;
    }

    @Override // vq9
    public final void e(wq9 wq9Var) {
        this.b.B0();
    }

    @Override // k42
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        d42 d42Var = this.b;
        k42 k42Var = d42Var.c1;
        if (k42Var != null) {
            k42Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = d42Var.n1;
        if (eVar == null || !(eVar instanceof zw1)) {
            x32 x32Var = d42Var.g3;
            if (x32Var != null) {
                x32Var.x0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        zw1 zw1Var = (zw1) eVar;
        if (zw1Var.x5()) {
            zw1Var.L6(editable, null);
            k5 accountInstance = zw1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = zw1Var.o6;
            ug7 ug7Var = zw1Var.I5;
            ug7 ug7Var2 = zw1Var.p4;
            ug7 ug7Var3 = zw1Var.K5;
            yla d7 = zw1Var.d7();
            iu3 iu3Var = noa.M;
            new Thread(new kma(null, arrayList, j3, accountInstance, editable2, false, null, ug7Var3, ug7Var, ug7Var2, z, i, i2, null, d7, j, z2, j2, null)).start();
            zw1Var.K4();
        }
    }

    @Override // o7
    public final void g(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // y85
    public final int h() {
        return j6c.u0(j6c.X5, this.b.a);
    }

    @Override // mn0
    public final int o(f6c f6cVar, boolean z) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 4:
                float f = fk6.e(262144) ? 0.85f : 0.76f;
                int u0 = j6c.u0(z ? j6c.U6 : j6c.c5, f6cVar);
                int u02 = j6c.u0(j6c.X5, f6cVar);
                return d42Var.o3 ? lq2.f(0.75f, u02, d42Var.p3) : pfe.m(f, u0, u02);
            case 5:
                if (d42Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (d42Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (d42Var.o3) {
                    if (cm.B(d42Var.p3) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        d42 d42Var = this.b;
        switch (b) {
            case 0:
                d42Var.I4 = true;
                d42Var.dismiss();
                break;
            default:
                d42Var.D0();
                break;
        }
    }

    @Override // x85
    public final void r(int i) {
        d42 d42Var = this.b;
        b95 b95Var = d42Var.e;
        q85 q85Var = d42Var.K4;
        if (Build.VERSION.SDK_INT < 31 || q85Var == null || !b95.f().a) {
            return;
        }
        if (dfe.a(i, 4) || dfe.a(i, 2)) {
            l95 e = b95Var.e();
            e.b(0.0f, d42Var.d.getWidth(), d42Var.d.getHeight());
            q85Var.g(e);
        }
        q85Var.c = d42Var.O4;
        q85Var.d = d42Var.d;
        q85Var.f(!(b95Var.j > 0));
        int i2 = b95Var.k;
        int i3 = b95Var.l;
        q85Var.t = i2;
        q85Var.u = i3;
        q85Var.h();
        d42Var.P4++;
        q85Var.e();
    }

    @Override // vq9
    public final void c() {
    }
}
