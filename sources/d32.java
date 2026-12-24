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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements we, ns9, ko9, mo0, ga5, ha5, o7, f82, cl, ua2, h52 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a52 b;

    public /* synthetic */ d32(a52 a52Var, byte b) {
        this.a = b;
        this.b = a52Var;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        boolean R0;
        switch (this.a) {
            case 13:
                a52 a52Var = this.b;
                o42 o42Var = a52Var.K1;
                if (o42Var != a52Var.s1 && o42Var != a52Var.z1) {
                    if (!o42Var.W(z, i, i2, 0L, a52Var.w0())) {
                        a52Var.I4 = true;
                        a52Var.dismiss();
                        break;
                    }
                } else {
                    a52Var.R0(z, i, 0, a52Var.Z1, a52Var.w0());
                    break;
                }
                break;
            default:
                a52 a52Var2 = this.b;
                t02 t02Var = a52Var2.p1;
                long i3 = t02Var != null ? t02Var.i() : 0L;
                c42 c42Var = a52Var2.U1;
                a52Var2.Z1 = i3;
                c42Var.setEffect(i3);
                o42 o42Var2 = a52Var2.K1;
                if (o42Var2 == a52Var2.s1 || o42Var2 == a52Var2.z1) {
                    R0 = a52Var2.R0(z, i, i2, i3, a52Var2.w0());
                } else {
                    if (!o42Var2.W(z, i, i2, i3, a52Var2.w0())) {
                        a52Var2.dismiss();
                    }
                    R0 = false;
                }
                t02 t02Var2 = a52Var2.p1;
                if (t02Var2 != null) {
                    t02Var2.f(!R0);
                    a52Var2.p1 = null;
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [hoa] */
    @Override // ua2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, jy8 jy8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        uk7 uk7Var;
        final fi7 fi7Var;
        yx1 yx1Var;
        final fi7 fi7Var2;
        final pna pnaVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 16:
                yx1 yx1Var2 = (yx1) a52Var.n1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (yx1Var2.x5()) {
                    cqa c = cqa.c(null, null, null, null, null, null, null, null, null, null, yx1Var2.p6, null, yx1Var2.J5, yx1Var2.q4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = yx1Var2.e7();
                    c.S = j;
                    c.T = yx1Var2.q7();
                    c.V = yx1Var2.C5;
                    yx1Var2.getSendMessagesHelper().q0(c);
                    yx1Var2.K4();
                    break;
                }
                break;
            default:
                yx1 yx1Var3 = (yx1) a52Var.n1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (yx1Var3.x5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Z = yx1Var3.getMediaDataController().Z(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Z;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final lz8 lz8Var = new lz8(jy8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = yx1Var3.getAccountInstance();
                    long j5 = yx1Var3.p6;
                    fi7 fi7Var3 = yx1Var3.J5;
                    fi7 fi7Var4 = yx1Var3.q4;
                    final nx1 nx1Var = yx1Var3.H5;
                    pna e7 = yx1Var3.e7();
                    final long q7 = yx1Var3.q7();
                    final uk7 uk7Var2 = yx1Var3.C5;
                    pv3 pv3Var = eqa.M;
                    if (jy8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        fi7Var = fi7Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = jy8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            ay8 ay8Var = (ay8) sparseArray.valueAt(i6);
                            yx1 yx1Var4 = yx1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (ay8Var instanceof iy8) {
                                arrayList9.add(((iy8) ay8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (ay8Var instanceof ey8) {
                                dqa dqaVar = ((ey8) ay8Var).c;
                                dqaVar.B = keyAt;
                                arrayList3.add(dqaVar);
                            } else if (ay8Var instanceof dy8) {
                                dy8 dy8Var = (dy8) ay8Var;
                                String str2 = dy8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = dy8Var.c;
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
                            yx1Var3 = yx1Var4;
                            sparseArray = sparseArray2;
                        }
                        yx1 yx1Var5 = yx1Var3;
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
                        yx1Var = yx1Var5;
                        accountInstance = accountInstance;
                        final goa goaVar = new goa(arrayList4, arrayList7, accountInstance, arrayList5, j2, fi7Var, fi7Var4, nx1Var, z, i, e7, j, q7, uk7Var2, lz8Var, arrayList6, arrayList8);
                        fi7Var2 = fi7Var4;
                        pnaVar = e7;
                        ?? r1 = new Runnable() { // from class: hoa
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                goa goaVar2 = goaVar;
                                if (isEmpty) {
                                    goaVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                eqa.W(accountInstance, arrayList11, j2, fi7Var, fi7Var2, null, nx1Var, false, true, null, null, z, i, 0, false, null, pnaVar, 0L, false, j, q7, uk7Var2, lz8Var, i8 > 0);
                                eqa.M.b(new fka(goaVar2, (byte) 5));
                            }
                        };
                        lz8Var = lz8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = q7;
                            uk7Var = uk7Var2;
                            boa boaVar = new boa(lz8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, fi7Var, fi7Var2, z, i, 0, null, pnaVar, 0L, false, j, r1);
                            lz8Var = lz8Var;
                            accountInstance = accountInstance;
                            fi7Var2 = fi7Var2;
                            pnaVar = pnaVar;
                            j4 = j;
                            new Thread(boaVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = q7;
                            uk7Var = uk7Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        uk7Var = uk7Var2;
                        fi7Var = fi7Var3;
                        yx1Var = yx1Var3;
                        fi7Var2 = fi7Var4;
                        pnaVar = e7;
                        j3 = q7;
                        j4 = j;
                    }
                    cqa c2 = cqa.c(null, null, null, null, null, null, null, null, lz8Var.a, null, j2, null, fi7Var, fi7Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = lz8Var.d;
                    c2.L = true;
                    c2.w = lz8Var.e;
                    c2.K = pnaVar;
                    c2.S = j4;
                    c2.T = j3;
                    c2.V = uk7Var;
                    c2.j = lz8Var;
                    eqa.B(accountInstance.a).q0(c2);
                    yx1Var.K4();
                    break;
                }
                break;
        }
    }

    @Override // f82
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 12:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, 0L);
                break;
            case 15:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((yx1) a52Var.n1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // ko9
    public final boolean d(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof p42)) {
            return false;
        }
        p42 p42Var = (p42) view;
        a52 a52Var = this.b;
        if (a52Var.Z0 || (user = p42Var.b) == null) {
            return false;
        }
        a52Var.E0(p42Var.c, user);
        return true;
    }

    @Override // ns9
    public final void e(os9 os9Var) {
        this.b.B0();
    }

    @Override // h52
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        a52 a52Var = this.b;
        h52 h52Var = a52Var.c1;
        if (h52Var != null) {
            h52Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = a52Var.n1;
        if (eVar == null || !(eVar instanceof yx1)) {
            u42 u42Var = a52Var.g3;
            if (u42Var != null) {
                u42Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        yx1 yx1Var = (yx1) eVar;
        if (yx1Var.x5()) {
            yx1Var.M6(editable, null);
            k5 accountInstance = yx1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = yx1Var.p6;
            fi7 fi7Var = yx1Var.J5;
            fi7 fi7Var2 = yx1Var.q4;
            fi7 fi7Var3 = yx1Var.L5;
            pna e7 = yx1Var.e7();
            pv3 pv3Var = eqa.M;
            new Thread(new boa(null, arrayList, j3, accountInstance, editable2, false, null, fi7Var3, fi7Var, fi7Var2, z, i, i2, null, e7, j, z2, j2, null)).start();
            yx1Var.K4();
        }
    }

    @Override // o7
    public final void h(int i) {
        this.b.j2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // ha5
    public final int i() {
        return l8c.u0(l8c.X5, this.b.a);
    }

    @Override // ga5
    public final void l(int i) {
        a52 a52Var = this.b;
        ka5 ka5Var = a52Var.e;
        z95 z95Var = a52Var.K4;
        if (Build.VERSION.SDK_INT < 31 || z95Var == null || !ka5.f().a) {
            return;
        }
        if (the.a(i, 4) || the.a(i, 2)) {
            ua5 e = ka5Var.e();
            e.b(0.0f, a52Var.d.getWidth(), a52Var.d.getHeight());
            z95Var.g(e);
        }
        z95Var.c = a52Var.O4;
        z95Var.d = a52Var.d;
        z95Var.f(!(ka5Var.j > 0));
        int i2 = ka5Var.k;
        int i3 = ka5Var.l;
        z95Var.t = i2;
        z95Var.u = i3;
        z95Var.h();
        a52Var.P4++;
        z95Var.e();
    }

    @Override // mo0
    public final int n(h8c h8cVar, boolean z) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 4:
                float f = ol6.e(262144) ? 0.85f : 0.76f;
                int u0 = l8c.u0(z ? l8c.U6 : l8c.c5, h8cVar);
                int u02 = l8c.u0(l8c.X5, h8cVar);
                return a52Var.o3 ? or2.f(0.75f, u02, a52Var.p3) : fie.n(f, u0, u02);
            case 5:
                if (a52Var.o3) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (a52Var.o3) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (a52Var.o3) {
                    if (cn.B(a52Var.p3) <= 0.72f) {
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
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                a52Var.I4 = true;
                a52Var.dismiss();
                break;
            default:
                a52Var.D0();
                break;
        }
    }

    @Override // ns9
    public final void c() {
    }
}
