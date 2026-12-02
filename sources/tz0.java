// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tz0(int i, TLRPC.User user, TLRPC.Document document, int i2, ku0 ku0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = ku0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        sr6 sr6Var;
        String[] strArr;
        int i;
        byte b = this.a;
        int i2 = 3;
        int i3 = this.c;
        Object obj = this.e;
        int i4 = this.d;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                j01 j01Var = (j01) obj3;
                e01 e01Var = (e01) obj2;
                a01 a01Var = (a01) obj;
                byte b2 = a01Var.a;
                ArrayList arrayList = j01Var.P;
                yz0 yz0Var = j01Var.a;
                if (i3 == j01Var.b) {
                    int i5 = e01Var.g;
                    f01 f01Var = e01Var.a;
                    if (i5 == i4 && e01Var.e != null && arrayList.contains(e01Var)) {
                        e01Var.e = null;
                        j01Var.v--;
                        if (b2 == 1) {
                            j01Var.A(e01Var.h, yz0Var.h(), e01Var.i);
                            e01Var.f = yz0Var.j(new j30(j01Var, e01Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(e01Var);
                            if (b2 == 0) {
                                j01Var.x(e01Var.d, a01Var.c);
                                i01 i01Var = new i01(e01Var.b, e01Var.c, e01Var.d, a01Var.b, a01Var.c);
                                ArrayList arrayList2 = f01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((i01) arrayList2.get(i6)).a.equals(e01Var.b)) {
                                        arrayList2.set(i6, i01Var);
                                    }
                                }
                                f01 f01Var2 = new f01(f01Var.a, 0, null, 0, f01Var.e);
                                f01Var2.f.add(i01Var);
                                yz0Var.b(f01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                j01 j01Var2 = (j01) obj3;
                zz0 zz0Var = (zz0) obj2;
                a01 a01Var2 = (a01) obj;
                if (i3 == j01Var2.b) {
                    int i7 = zz0Var.e;
                    long j = zz0Var.a;
                    if (i7 == i4 && j01Var2.d.get(Long.valueOf(j)) == zz0Var && zz0Var.c != null) {
                        boolean z = j01Var2.F;
                        yz0 yz0Var2 = j01Var2.a;
                        long h = yz0Var2.h();
                        zz0Var.c = null;
                        j01Var2.v--;
                        byte b3 = a01Var2.a;
                        int i8 = a01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        yz0Var2.c("rejoin needed at " + j);
                                        j01Var2.e(false);
                                        j01Var2.c = (byte) 3;
                                        j01Var2.o = h;
                                        yz0Var2.f();
                                        break;
                                    }
                                } else {
                                    j01Var2.A(zz0Var.f, h, zz0Var.g);
                                    yz0Var2.c("resync at " + j);
                                    if (z) {
                                        j01Var2.z(a01Var2.d);
                                        break;
                                    } else {
                                        j01Var2.e(false);
                                        j01.d(j01Var2.l);
                                        j01Var2.l = null;
                                        j01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                j01Var2.A(zz0Var.f, h, zz0Var.g);
                                zz0Var.d = yz0Var2.j(new j30(j01Var2, zz0Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            zz0Var.h = a01Var2.b;
                            zz0Var.i = i8;
                            zz0Var.j = a01Var2.e;
                            if (z) {
                                zz0Var.l += i8;
                                HashMap hashMap = a01Var2.f;
                                if (hashMap != null) {
                                    j01Var2.I = hashMap;
                                    j01Var2.v(zz0Var, hashMap);
                                }
                                j01Var2.i(zz0Var, h);
                                break;
                            } else {
                                r64 k = j01Var2.k();
                                double max = h - Math.max(zz0Var.f, j01Var2.w);
                                if (zz0Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                j01Var2.x(zz0Var.b, i8);
                                j01Var2.w = h;
                                j01Var2.x = zz0Var.b;
                                j01Var2.j();
                                j01Var2.w();
                                break;
                            }
                        }
                    }
                }
                break;
            case 2:
                MediaController mediaController = (MediaController) obj3;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                TLObject tLObject = (TLObject) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ArrayList arrayList3 = mediaController.S0;
                HashMap hashMap2 = mediaController.T0;
                if (mediaController.a1 == i3 && (sr6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    sr6Var.h = messages_messages.next_rate;
                    vi7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    fg7.s1(i4).j4(messages_messages.users, false);
                    fg7.s1(i4).c4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        z77 z77Var = new z77(i4, messages_messages.messages.get(i10), false, true);
                        if (!z77Var.R4() && !hashMap2.containsKey(Integer.valueOf(z77Var.e1()))) {
                            arrayList3.add(0, z77Var);
                            hashMap2.put(Integer.valueOf(z77Var.e1()), z77Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (wja.J0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        or7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                xk9 xk9Var = (xk9) obj2;
                grb grbVar = (grb) obj;
                lk9 lk9Var = ((ik9) obj3).a;
                if (xk9Var.length() >= i3 && xk9Var.getSelectionStart() != xk9Var.getSelectionEnd() && grbVar.i0(lk9Var, 0, i4, i3)) {
                    lk9Var.n = true;
                    xk9Var.setSelection(i3);
                    lk9Var.n = false;
                    break;
                }
                break;
            case 4:
                xk9 xk9Var2 = (xk9) obj2;
                grb grbVar2 = (grb) obj;
                jq9 jq9Var = (jq9) ((jc9) obj3).b;
                if (xk9Var2.length() >= i3 && xk9Var2.getSelectionStart() != xk9Var2.getSelectionEnd()) {
                    if (grbVar2.w()) {
                        jq9Var.x = true;
                        xk9Var2.setSelection(i3);
                        jq9Var.x = false;
                        break;
                    } else if (grbVar2.i0(jq9Var, 0, i4, i3)) {
                        jq9Var.x = true;
                        xk9Var2.setSelection(i3);
                        jq9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                xk9 xk9Var3 = (xk9) obj2;
                grb grbVar3 = (grb) obj;
                rq9 rq9Var = (rq9) ((bc9) obj3).b;
                if (xk9Var3.length() >= i3 && xk9Var3.getSelectionStart() != xk9Var3.getSelectionEnd() && grbVar3.i0(rq9Var, 0, i4, i3)) {
                    rq9Var.H = true;
                    xk9Var3.setSelection(i3);
                    rq9Var.H = false;
                    break;
                }
                break;
            case 6:
                xk9 xk9Var4 = (xk9) obj2;
                grb grbVar4 = (grb) obj;
                er9 er9Var = ((zq9) obj3).a;
                if (xk9Var4.length() >= i3 && xk9Var4.getSelectionStart() != xk9Var4.getSelectionEnd()) {
                    if (grbVar4.w()) {
                        er9Var.G = true;
                        xk9Var4.setSelection(i3);
                        er9Var.G = false;
                        break;
                    } else if (grbVar4.i0(er9Var, 0, i4, i3)) {
                        er9Var.G = true;
                        xk9Var4.setSelection(i3);
                        er9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                xk9 xk9Var5 = (xk9) obj2;
                grb grbVar5 = (grb) obj;
                er9 er9Var2 = ((ar9) obj3).a;
                if (xk9Var5.length() >= i3 && xk9Var5.getSelectionStart() != xk9Var5.getSelectionEnd()) {
                    if (grbVar5.w()) {
                        er9Var2.n = true;
                        xk9Var5.setSelection(i3);
                        er9Var2.n = false;
                        break;
                    } else if (grbVar5.i0(er9Var2, 1, i4, i3)) {
                        er9Var2.n = true;
                        xk9Var5.setSelection(i3);
                        er9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                f0a f0aVar = (f0a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                f0aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    gl.d3(new va7((Object) f0aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) f0aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = ue6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i12 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i12];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i13 = 0;
                    while (i13 < arrayList4.size()) {
                        int i14 = i13;
                        TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (f0aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = pw2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = ue6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (rgc.B(X1)) {
                                strArr3[2] = ue6.M0(2131745980, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = ue6.M0(2131745616, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || nm9.s(" ", str, str2))) {
                                            z2 = true;
                                            String p = rgc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(gl.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(gl.s0("@" + rgc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = rgc.p(X1);
                                    if (!z2) {
                                        z2 = 2;
                                    }
                                    if (z2) {
                                    }
                                } else {
                                    i = i12;
                                }
                            }
                        } else {
                            i = i12;
                            strArr = strArr2;
                        }
                        i13 = i14 + 1;
                        strArr2 = strArr;
                        i12 = i;
                        i2 = 3;
                    }
                    if (f0aVar.H == null) {
                        f0aVar.H = new ArrayList();
                        ArrayList arrayList8 = pw2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            mw2 mw2Var = (mw2) obj4;
                            e0a e0aVar = new e0a();
                            e0aVar.b = mw2Var;
                            e0aVar.a = (mw2Var.i + " " + mw2Var.j).toLowerCase();
                            (mw2Var.j + " " + mw2Var.i).toLowerCase();
                            f0aVar.H.add(e0aVar);
                        }
                    }
                    for (int i18 = 0; i18 < f0aVar.H.size(); i18++) {
                        e0a e0aVar2 = (e0a) f0aVar.H.get(i18);
                        if ((S0 != null && (e0aVar2.a.toLowerCase().contains(S0) || e0aVar2.a.toLowerCase().contains(S0))) || e0aVar2.a.toLowerCase().contains(lowerCase) || e0aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(e0aVar2.b);
                        }
                    }
                    gl.d3(new va7((Object) f0aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                mha.g(i3, (TLRPC.User) obj3, document, i4, new fha((ku0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ tz0(j01 j01Var, int i, Object obj, int i2, a01 a01Var, byte b) {
        this.a = b;
        this.b = j01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = a01Var;
    }

    public /* synthetic */ tz0(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ tz0(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
