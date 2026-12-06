// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class l01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l01(int i, TLRPC.User user, TLRPC.Document document, int i2, cv0 cv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = cv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        dt6 dt6Var;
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
                b11 b11Var = (b11) obj3;
                w01 w01Var = (w01) obj2;
                s01 s01Var = (s01) obj;
                byte b2 = s01Var.a;
                ArrayList arrayList = b11Var.P;
                q01 q01Var = b11Var.a;
                if (i3 == b11Var.b) {
                    int i5 = w01Var.g;
                    x01 x01Var = w01Var.a;
                    if (i5 == i4 && w01Var.e != null && arrayList.contains(w01Var)) {
                        w01Var.e = null;
                        b11Var.v--;
                        if (b2 == 1) {
                            b11Var.A(w01Var.h, q01Var.h(), w01Var.i);
                            w01Var.f = q01Var.j(new c40(b11Var, w01Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(w01Var);
                            if (b2 == 0) {
                                b11Var.x(w01Var.d, s01Var.c);
                                a11 a11Var = new a11(w01Var.b, w01Var.c, w01Var.d, s01Var.b, s01Var.c);
                                ArrayList arrayList2 = x01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((a11) arrayList2.get(i6)).a.equals(w01Var.b)) {
                                        arrayList2.set(i6, a11Var);
                                    }
                                }
                                x01 x01Var2 = new x01(x01Var.a, 0, null, 0, x01Var.e);
                                x01Var2.f.add(a11Var);
                                q01Var.c(x01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                b11 b11Var2 = (b11) obj3;
                r01 r01Var = (r01) obj2;
                s01 s01Var2 = (s01) obj;
                if (i3 == b11Var2.b) {
                    int i7 = r01Var.e;
                    long j = r01Var.a;
                    if (i7 == i4 && b11Var2.d.get(Long.valueOf(j)) == r01Var && r01Var.c != null) {
                        boolean z = b11Var2.F;
                        q01 q01Var2 = b11Var2.a;
                        long h = q01Var2.h();
                        r01Var.c = null;
                        b11Var2.v--;
                        byte b3 = s01Var2.a;
                        int i8 = s01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        q01Var2.a("rejoin needed at " + j);
                                        b11Var2.e(false);
                                        b11Var2.c = (byte) 3;
                                        b11Var2.o = h;
                                        q01Var2.f();
                                        break;
                                    }
                                } else {
                                    b11Var2.A(r01Var.f, h, r01Var.g);
                                    q01Var2.a("resync at " + j);
                                    if (z) {
                                        b11Var2.z(s01Var2.d);
                                        break;
                                    } else {
                                        b11Var2.e(false);
                                        b11.d(b11Var2.l);
                                        b11Var2.l = null;
                                        b11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                b11Var2.A(r01Var.f, h, r01Var.g);
                                r01Var.d = q01Var2.j(new c40(b11Var2, r01Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            r01Var.h = s01Var2.b;
                            r01Var.i = i8;
                            r01Var.j = s01Var2.e;
                            if (z) {
                                r01Var.l += i8;
                                HashMap hashMap = s01Var2.f;
                                if (hashMap != null) {
                                    b11Var2.I = hashMap;
                                    b11Var2.v(r01Var, hashMap);
                                }
                                b11Var2.i(r01Var, h);
                                break;
                            } else {
                                q74 k = b11Var2.k();
                                double max = h - Math.max(r01Var.f, b11Var2.w);
                                if (r01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                b11Var2.x(r01Var.b, i8);
                                b11Var2.w = h;
                                b11Var2.x = r01Var.b;
                                b11Var2.j();
                                b11Var2.w();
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
                if (mediaController.a1 == i3 && (dt6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    dt6Var.h = messages_messages.next_rate;
                    gk7.a0(i4).o1(messages_messages.users, messages_messages.chats, true, true);
                    qh7.s1(i4).k4(messages_messages.users, false);
                    qh7.s1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        k97 k97Var = new k97(i4, messages_messages.messages.get(i10), false, true);
                        if (!k97Var.S4() && !hashMap2.containsKey(Integer.valueOf(k97Var.f1()))) {
                            arrayList3.add(0, k97Var);
                            hashMap2.put(Integer.valueOf(k97Var.f1()), k97Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (fma.I0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        yt7.f(mediaController.v0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                en9 en9Var = (en9) obj2;
                ttb ttbVar = (ttb) obj;
                sm9 sm9Var = ((pm9) obj3).a;
                if (en9Var.length() >= i3 && en9Var.getSelectionStart() != en9Var.getSelectionEnd() && ttbVar.i0(sm9Var, 0, i4, i3)) {
                    sm9Var.n = true;
                    en9Var.setSelection(i3);
                    sm9Var.n = false;
                    break;
                }
                break;
            case 4:
                en9 en9Var2 = (en9) obj2;
                ttb ttbVar2 = (ttb) obj;
                os9 os9Var = (os9) ((cp8) obj3).b;
                if (en9Var2.length() >= i3 && en9Var2.getSelectionStart() != en9Var2.getSelectionEnd()) {
                    if (ttbVar2.w()) {
                        os9Var.x = true;
                        en9Var2.setSelection(i3);
                        os9Var.x = false;
                        break;
                    } else if (ttbVar2.i0(os9Var, 0, i4, i3)) {
                        os9Var.x = true;
                        en9Var2.setSelection(i3);
                        os9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                en9 en9Var3 = (en9) obj2;
                ttb ttbVar3 = (ttb) obj;
                ws9 ws9Var = (ws9) ((n59) obj3).b;
                if (en9Var3.length() >= i3 && en9Var3.getSelectionStart() != en9Var3.getSelectionEnd() && ttbVar3.i0(ws9Var, 0, i4, i3)) {
                    ws9Var.H = true;
                    en9Var3.setSelection(i3);
                    ws9Var.H = false;
                    break;
                }
                break;
            case 6:
                en9 en9Var4 = (en9) obj2;
                ttb ttbVar4 = (ttb) obj;
                kt9 kt9Var = ((ft9) obj3).a;
                if (en9Var4.length() >= i3 && en9Var4.getSelectionStart() != en9Var4.getSelectionEnd()) {
                    if (ttbVar4.w()) {
                        kt9Var.G = true;
                        en9Var4.setSelection(i3);
                        kt9Var.G = false;
                        break;
                    } else if (ttbVar4.i0(kt9Var, 0, i4, i3)) {
                        kt9Var.G = true;
                        en9Var4.setSelection(i3);
                        kt9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                en9 en9Var5 = (en9) obj2;
                ttb ttbVar5 = (ttb) obj;
                kt9 kt9Var2 = ((gt9) obj3).a;
                if (en9Var5.length() >= i3 && en9Var5.getSelectionStart() != en9Var5.getSelectionEnd()) {
                    if (ttbVar5.w()) {
                        kt9Var2.n = true;
                        en9Var5.setSelection(i3);
                        kt9Var2.n = false;
                        break;
                    } else if (ttbVar5.i0(kt9Var2, 1, i4, i3)) {
                        kt9Var2.n = true;
                        en9Var5.setSelection(i3);
                        kt9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                n2a n2aVar = (n2a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                n2aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    ul.e3(new hc7((Object) n2aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) n2aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = fg6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = qh7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (n2aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = nx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = fg6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (ijc.B(X1)) {
                                strArr3[2] = fg6.M0(2131745939, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = fg6.M0(2131745574, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || to9.t(" ", str, str2))) {
                                            z2 = true;
                                            String p = ijc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(ul.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(ul.s0("@" + ijc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = ijc.p(X1);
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
                    if (n2aVar.H == null) {
                        n2aVar.H = new ArrayList();
                        ArrayList arrayList8 = nx2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            kx2 kx2Var = (kx2) obj4;
                            m2a m2aVar = new m2a();
                            m2aVar.b = kx2Var;
                            m2aVar.a = (kx2Var.i + " " + kx2Var.j).toLowerCase();
                            (kx2Var.j + " " + kx2Var.i).toLowerCase();
                            n2aVar.H.add(m2aVar);
                        }
                    }
                    for (int i18 = 0; i18 < n2aVar.H.size(); i18++) {
                        m2a m2aVar2 = (m2a) n2aVar.H.get(i18);
                        if ((S0 != null && (m2aVar2.a.toLowerCase().contains(S0) || m2aVar2.a.toLowerCase().contains(S0))) || m2aVar2.a.toLowerCase().contains(lowerCase) || m2aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(m2aVar2.b);
                        }
                    }
                    ul.e3(new hc7((Object) n2aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                tja.g(i3, (TLRPC.User) obj3, document, i4, new mja((cv0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ l01(b11 b11Var, int i, Object obj, int i2, s01 s01Var, byte b) {
        this.a = b;
        this.b = b11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = s01Var;
    }

    public /* synthetic */ l01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ l01(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
