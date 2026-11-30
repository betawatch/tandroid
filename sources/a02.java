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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements fd, le9, ha9, k05, nl0, j05, m7, w42, g72, hj, z12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ a02(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ec, code lost:
    
        if (r23 != 0) goto L56;
     */
    /* JADX WARN: Type inference failed for: r1v20, types: [j9a] */
    @Override // g72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(TLRPC.MessageMedia messageMedia, Editable editable, tk8 tk8Var, ArrayList arrayList, final boolean z, final int i, final long j) {
        String str;
        ArrayList arrayList2;
        final long j2;
        k97 k97Var;
        final a77 a77Var;
        cv1 cv1Var;
        final a77 a77Var2;
        final u8a u8aVar;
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
                    iba c = iba.c(null, null, null, null, null, null, null, null, null, null, cv1Var2.l6, null, cv1Var2.F5, cv1Var2.m4, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c.l = tL_messageMediaToDo;
                    c.K = cv1Var2.W6();
                    c.Q = j;
                    c.R = cv1Var2.i7();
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
                    final vl8 vl8Var = new vl8(tk8Var, tL_messageMediaPoll, nextLong, str, arrayList2, arrayList);
                    final k5 accountInstance = cv1Var3.getAccountInstance();
                    long j5 = cv1Var3.l6;
                    a77 a77Var3 = cv1Var3.F5;
                    a77 a77Var4 = cv1Var3.m4;
                    final ru1 ru1Var = cv1Var3.D5;
                    u8a W6 = cv1Var3.W6();
                    final long i7 = cv1Var3.i7();
                    final k97 k97Var2 = cv1Var3.y5;
                    gp3 gp3Var = kba.J;
                    if (tk8Var != null) {
                        final ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        j2 = j5;
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        ArrayList arrayList10 = new ArrayList();
                        a77Var = a77Var3;
                        final int[] iArr = new int[1];
                        SparseArray sparseArray = tk8Var.a;
                        int size = sparseArray.size();
                        int i6 = 0;
                        while (i6 < size) {
                            int i8 = size;
                            kk8 kk8Var = (kk8) sparseArray.valueAt(i6);
                            cv1 cv1Var4 = cv1Var3;
                            int keyAt = sparseArray.keyAt(i6);
                            SparseArray sparseArray2 = sparseArray;
                            if (kk8Var instanceof sk8) {
                                arrayList9.add(((sk8) kk8Var).b);
                                arrayList10.add(Integer.valueOf(keyAt));
                            } else if (kk8Var instanceof ok8) {
                                jba jbaVar = ((ok8) kk8Var).c;
                                jbaVar.B = keyAt;
                                arrayList3.add(jbaVar);
                            } else if (kk8Var instanceof nk8) {
                                nk8 nk8Var = (nk8) kk8Var;
                                String str2 = nk8Var.b;
                                if (TextUtils.isEmpty(str2)) {
                                    Uri uri = nk8Var.c;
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
                            size = i8;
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
                        final i9a i9aVar = new i9a(arrayList4, arrayList7, accountInstance, arrayList5, j2, a77Var, a77Var4, ru1Var, z, i, W6, j, i7, k97Var2, vl8Var, arrayList6, arrayList8);
                        a77Var2 = a77Var4;
                        u8aVar = W6;
                        ?? r1 = new Runnable() { // from class: j9a
                            @Override // java.lang.Runnable
                            public final void run() {
                                ArrayList arrayList11 = arrayList3;
                                boolean isEmpty = arrayList11.isEmpty();
                                i9a i9aVar2 = i9aVar;
                                if (isEmpty) {
                                    i9aVar2.run();
                                    return;
                                }
                                int[] iArr2 = iArr;
                                int i9 = iArr2[0] - 1;
                                iArr2[0] = i9;
                                kba.W(accountInstance, arrayList11, j2, a77Var, a77Var2, null, ru1Var, false, true, null, null, z, i, 0, false, null, u8aVar, 0L, false, j, i7, k97Var2, vl8Var, i9 > 0);
                                kba.J.c(new q0a(i9aVar2, (byte) 14));
                            }
                        };
                        vl8Var = vl8Var;
                        if (!arrayList9.isEmpty()) {
                            int i9 = iArr[0] - 1;
                            iArr[0] = i9;
                            j3 = i7;
                            k97Var = k97Var2;
                            g9a g9aVar = new g9a(vl8Var, arrayList9, j2, accountInstance, "", i9 > 0, arrayList10, null, a77Var, a77Var2, z, i, 0, null, u8aVar, 0L, false, j, r1);
                            vl8Var = vl8Var;
                            accountInstance = accountInstance;
                            a77Var2 = a77Var2;
                            u8aVar = u8aVar;
                            j4 = j;
                            new Thread(g9aVar).start();
                            break;
                        } else {
                            j4 = j;
                            j3 = i7;
                            k97Var = k97Var2;
                            r1.run();
                            break;
                        }
                    } else {
                        j2 = j5;
                        k97Var = k97Var2;
                        a77Var = a77Var3;
                        cv1Var = cv1Var3;
                        a77Var2 = a77Var4;
                        u8aVar = W6;
                        j3 = i7;
                        j4 = j;
                    }
                    iba c2 = iba.c(null, null, null, null, null, null, null, null, vl8Var.a, null, j2, null, a77Var, a77Var2, null, true, null, null, null, null, z, i, 0, 0, null, null, false, false);
                    c2.b = vl8Var.d;
                    c2.L = true;
                    c2.w = vl8Var.e;
                    c2.K = u8aVar;
                    c2.Q = j4;
                    c2.R = j3;
                    c2.T = k97Var;
                    c2.j = vl8Var;
                    kba.B(accountInstance.a).q0(c2);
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

    @Override // ha9
    public final boolean d(int i, View view) {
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

    @Override // le9
    public final void e(me9 me9Var) {
        this.b.e1();
    }

    @Override // z12
    public final void f(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        s12 s12Var = this.b;
        z12 z12Var = s12Var.S1;
        if (z12Var != null) {
            z12Var.f(arrayList, editable, z, i, i2, j, z2, j2);
            return;
        }
        e eVar = s12Var.Z1;
        if (eVar == null || !(eVar instanceof cv1)) {
            q12 q12Var = s12Var.W3;
            if (q12Var != null) {
                q12Var.z0(arrayList, editable, z, i, i2, j, z2, j2);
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
            a77 a77Var = cv1Var.F5;
            a77 a77Var2 = cv1Var.m4;
            a77 a77Var3 = cv1Var.H5;
            u8a W6 = cv1Var.W6();
            gp3 gp3Var = kba.J;
            new Thread(new g9a(null, arrayList, j3, accountInstance, editable2, false, null, a77Var3, a77Var, a77Var2, z, i, i2, null, W6, j, z2, j2, null)).start();
            cv1Var.D4();
        }
    }

    @Override // k05
    public final int g() {
        return xrb.v0(xrb.d6, this.b.J0);
    }

    @Override // j05
    public final void j(int i) {
        s12 s12Var = this.b;
        gr3 gr3Var = s12Var.C4;
        if (Build.VERSION.SDK_INT < 31 || gr3Var == null) {
            return;
        }
        if (uxd.a(i, 4)) {
            x05 e = s12Var.X0.e();
            e.b(s12Var.b.getY(), s12Var.b.getWidth(), s12Var.b.getY() + s12Var.b.getHeight());
            gr3Var.h(e);
        }
        gr3Var.e(s12Var.F4, s12Var.b.getWidth(), s12Var.b.getHeight());
    }

    @Override // nl0
    public final int k(trb trbVar, boolean z) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 4:
                float f = oa6.e(262144) ? 0.85f : 0.76f;
                int v0 = xrb.v0(z ? xrb.a7 : xrb.i5, trbVar);
                int v02 = xrb.v0(xrb.d6, trbVar);
                return s12Var.j4 ? fn2.f(0.75f, v02, s12Var.k4) : cyd.m(f, v0, v02);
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
                    if (hl.B(s12Var.k4) <= 0.72f) {
                        return 1090519039;
                    }
                } else if (z) {
                    return 0;
                }
                return TLObject.FLAG_29;
        }
    }

    @Override // m7
    public final void m(int i) {
        this.b.U2.getActionBarMenuOnItemClick().b(i);
    }

    @Override // fd
    public final void u(id idVar, int i) {
        s12 s12Var = this.b;
        s12Var.A4 = true;
        s12Var.dismiss();
    }

    @Override // hj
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

    @Override // le9
    public final void c() {
    }
}
