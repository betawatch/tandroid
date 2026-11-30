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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements ed, ed9, b99, pz4, nl0, oz4, m7, w42, f72, gj, z12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ a02(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [c8a] */
    @Override // f72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, kj8 kj8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        i87 i87Var;
        final y57 y57Var;
        cv1 cv1Var;
        final y57 y57Var2;
        final n7a n7aVar;
        long j3;
        long j4;
        int i2;
        int i3;
        int i4;
        int i5;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 13:
                cv1 cv1Var2 = (cv1) s12Var.Z1;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) messageMedia;
                if (cv1Var2.q5()) {
                    caa c = caa.c(null, null, null, null, null, null, null, null, null, null, cv1Var2.l6, null, cv1Var2.F5, cv1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = cv1Var2.W6();
                    c.Q = j;
                    c.R = cv1Var2.j7();
                    c.T = cv1Var2.y5;
                    cv1Var2.getSendMessagesHelper().q0(c);
                    cv1Var2.D4();
                    break;
                }
                break;
            default:
                cv1 cv1Var3 = (cv1) s12Var.Z1;
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                if (cv1Var3.q5()) {
                    long nextLong = Utilities.b.nextLong();
                    if (editable != null) {
                        CharSequence[] charSequenceArr = {editable};
                        ArrayList Y = cv1Var3.getMediaDataController().Y(charSequenceArr, true, true);
                        str = charSequenceArr[0].toString();
                        arrayList2 = Y;
                    } else {
                        str = null;
                        arrayList2 = null;
                    }
                    final mk8 mk8Var = new mk8(kj8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = cv1Var3.getAccountInstance();
                    long j5 = cv1Var3.l6;
                    y57 y57Var3 = cv1Var3.F5;
                    y57 y57Var4 = cv1Var3.m4;
                    final ru1 ru1Var = cv1Var3.D5;
                    n7a W6 = cv1Var3.W6();
                    final long j7 = cv1Var3.j7();
                    final i87 i87Var2 = cv1Var3.y5;
                    dp3 dp3Var = eaa.J;
                    if (kj8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        y57Var = y57Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = kj8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i7 = size;
                            bj8 bj8Var = (bj8) sparseArray.valueAt(i6);
                            cv1 cv1Var4 = cv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (bj8Var instanceof jj8) {
                                arrayList9.add(((jj8) bj8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (bj8Var instanceof fj8) {
                                daa daaVar = ((fj8) bj8Var).c;
                                daaVar.B = keyAt;
                                arrayList3.add(daaVar);
                            } else if (bj8Var instanceof ej8) {
                                ej8 ej8Var = (ej8) bj8Var;
                                String str2 = ej8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = ej8Var.c;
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
                            cv1Var3 = cv1Var4;
                            sparseArray = sparseArray2;
                        }
                        cv1 cv1Var5 = cv1Var3;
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
                        cv1Var = cv1Var5;
                        accountInstance = accountInstance;
                        final b8a b8aVar = new b8a(arrayList4, arrayList7, accountInstance, arrayList5, j2, y57Var, y57Var4, ru1Var, z, i, W6, j, j7, i87Var2, mk8Var, arrayList6, arrayList8);
                        y57Var2 = y57Var4;
                        n7aVar = W6;
                        ?? r1 = new Runnable() { // from class: c8a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                b8a b8aVar2 = b8aVar;
                                if (isEmpty) {
                                    b8aVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i8 = iArr2[0] - 1;
                                iArr2[0] = i8;
                                eaa.W(accountInstance, arrayList11, j2, y57Var, y57Var2, null, ru1Var, false, true, null, null, z, i, 0, false, null, n7aVar, 0L, false, j, j7, i87Var2, mk8Var, i8 > 0);
                                eaa.J.c(new jz9(b8aVar2, (byte) 14));
                            }
                        };
                        mk8Var = mk8Var;
                        if (!arrayList9.isEmpty()) {
                            int i8 = iArr[0] - 1;
                            iArr[0] = i8;
                            j3 = j7;
                            i87Var = i87Var2;
                            z7a z7aVar = new z7a(mk8Var, arrayList9, j2, accountInstance, "", i8 > 0, arrayList10, null, y57Var, y57Var2, z, i, 0, null, n7aVar, 0L, false, j, r1);
                            mk8Var = mk8Var;
                            accountInstance = accountInstance;
                            y57Var2 = y57Var2;
                            n7aVar = n7aVar;
                            j4 = j;
                            new Thread(z7aVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = j7;
                            i87Var = i87Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        i87Var = i87Var2;
                        y57Var = y57Var3;
                        cv1Var = cv1Var3;
                        y57Var2 = y57Var4;
                        n7aVar = W6;
                        j3 = j7;
                        j4 = j;
                    }
                    caa c2 = caa.c(null, null, null, null, null, null, null, null, mk8Var.a, null, j2, null, y57Var, y57Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = mk8Var.d;
                    c2.L = true;
                    c2.w = mk8Var.e;
                    c2.K = n7aVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = i87Var;
                    c2.j = mk8Var;
                    eaa.B(accountInstance.a).q0(c2);
                    cv1Var.D4();
                    break;
                }
                break;
        }
    }

    @Override // w42
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 11:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, 0L);
                break;
            case 12:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, j);
                break;
            default:
                ((cv1) s12Var.Z1).b(messageMedia, i, z, i2, j);
                break;
        }
    }

    @Override // z12
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        s12 s12Var = this.b;
        z12 z12Var = s12Var.S1;
        if (z12Var != null) {
            z12Var.d(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar == null || !(eVar instanceof cv1)) {
            q12 q12Var = s12Var.W3;
            if (q12Var != null) {
                q12Var.f0(arrayList, editable, z, i, i2, j, z2, j2);
                return;
            }
            return;
        }
        cv1 cv1Var = (cv1) eVar;
        if (cv1Var.q5()) {
            cv1Var.E6(editable, null);
            k5 accountInstance = cv1Var.getAccountInstance();
            Editable editable2 = editable != null ? editable : null;
            long j3 = cv1Var.l6;
            y57 y57Var = cv1Var.F5;
            y57 y57Var2 = cv1Var.m4;
            y57 y57Var3 = cv1Var.H5;
            n7a W6 = cv1Var.W6();
            dp3 dp3Var = eaa.J;
            new Thread(new z7a(null, arrayList, j3, accountInstance, editable2, false, null, y57Var3, y57Var, y57Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
            cv1Var.D4();
        }
    }

    @Override // b99
    public final boolean e(int i, View view) {
        TLRPC.User user;
        if (!(view instanceof l12)) {
            return false;
        }
        l12 l12Var = (l12) view;
        s12 s12Var = this.b;
        if (s12Var.P1 || (user = l12Var.b) == null) {
            return false;
        }
        s12Var.g1(l12Var.c, user);
        return true;
    }

    @Override // ed9
    public final void f(fd9 fd9Var) {
        this.b.e1();
    }

    @Override // m7
    public final void g(int i) {
        this.b.U2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // pz4
    public final int h() {
        return pqb.v0(pqb.d6, this.b.J0);
    }

    @Override // nl0
    public final int k(kqb kqbVar, boolean z) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 4:
                float f = l96.e(262144) ? 0.85f : 0.76f;
                int v0 = pqb.v0(z ? pqb.a7 : pqb.i5, kqbVar);
                int v02 = pqb.v0(pqb.d6, kqbVar);
                return s12Var.j4 ? en2.f(0.75f, v02, s12Var.k4) : awd.m(f, v0, v02);
            case 5:
                if (s12Var.j4) {
                    return 0;
                }
                return z ? 687865855 : -1;
            case 6:
                if (s12Var.j4) {
                    return 0;
                }
                return z ? 352321535 : -1;
            default:
                if (s12Var.j4) {
                    if (gl.B(s12Var.k4) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // oz4
    public final void q(int i) {
        s12 s12Var = this.b;
        dr3 dr3Var = s12Var.C4;
        if (Build.VERSION.SDK_INT < 31 || dr3Var == null) {
            return;
        }
        if (svd.a(i, 4)) {
            c05 e = s12Var.X0.e();
            e.b(s12Var.b.getY(), s12Var.b.getWidth(), s12Var.b.getY() + s12Var.b.getHeight());
            dr3Var.h(e);
        }
        dr3Var.e(s12Var.F4, s12Var.b.getWidth(), s12Var.b.getHeight());
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        s12 s12Var = this.b;
        s12Var.A4 = true;
        s12Var.dismiss();
    }

    @Override // gj
    public final void y(int i, int i2, boolean z) {
        boolean q1;
        switch (this.a) {
            case 14:
                s12 s12Var = this.b;
                k12 k12Var = s12Var.v2;
                if (k12Var != s12Var.d2 && k12Var != s12Var.k2) {
                    if (!k12Var.L(z, i, i2, 0L, s12Var.b1())) {
                        s12Var.A4 = true;
                        s12Var.dismiss();
                        break;
                    }
                } else {
                    s12Var.q1(z, i, 0, s12Var.K2, s12Var.b1());
                    break;
                }
                break;
            default:
                s12 s12Var2 = this.b;
                rx1 rx1Var = s12Var2.b2;
                long i3 = rx1Var != null ? rx1Var.i() : 0L;
                z02 z02Var = s12Var2.F2;
                s12Var2.K2 = i3;
                z02Var.setEffect(i3);
                k12 k12Var2 = s12Var2.v2;
                if (k12Var2 == s12Var2.d2 || k12Var2 == s12Var2.k2) {
                    q1 = s12Var2.q1(z, i, i2, i3, s12Var2.b1());
                } else {
                    if (!k12Var2.L(z, i, i2, i3, s12Var2.b1())) {
                        s12Var2.dismiss();
                    }
                    q1 = false;
                }
                rx1 rx1Var2 = s12Var2.b2;
                if (rx1Var2 != null) {
                    rx1Var2.f(!q1);
                    s12Var2.b2 = null;
                    break;
                }
                break;
        }
    }

    @Override // ed9
    public final void c() {
    }
}
