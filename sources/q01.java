// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class q01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q01(int i, TLRPC.User user, TLRPC.Document document, int i2, hv0 hv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = hv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        iu6 iu6Var;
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
                g11 g11Var = (g11) obj3;
                b11 b11Var = (b11) obj2;
                x01 x01Var = (x01) obj;
                byte b2 = x01Var.a;
                ArrayList arrayList = g11Var.P;
                v01 v01Var = g11Var.a;
                if (i3 == g11Var.b) {
                    int i5 = b11Var.g;
                    c11 c11Var = b11Var.a;
                    if (i5 == i4 && b11Var.e != null && arrayList.contains(b11Var)) {
                        b11Var.e = null;
                        g11Var.v--;
                        if (b2 == 1) {
                            g11Var.A(b11Var.h, v01Var.h(), b11Var.i);
                            b11Var.f = v01Var.j(new f40(g11Var, b11Var, (byte) 25), 100L);
                            break;
                        } else {
                            arrayList.remove(b11Var);
                            if (b2 == 0) {
                                g11Var.x(b11Var.d, x01Var.c);
                                f11 f11Var = new f11(b11Var.b, b11Var.c, b11Var.d, x01Var.b, x01Var.c);
                                ArrayList arrayList2 = c11Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((f11) arrayList2.get(i6)).a.equals(b11Var.b)) {
                                        arrayList2.set(i6, f11Var);
                                    }
                                }
                                c11 c11Var2 = new c11(c11Var.a, 0, null, 0, c11Var.e);
                                c11Var2.f.add(f11Var);
                                v01Var.c(c11Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                g11 g11Var2 = (g11) obj3;
                w01 w01Var = (w01) obj2;
                x01 x01Var2 = (x01) obj;
                if (i3 == g11Var2.b) {
                    int i7 = w01Var.e;
                    long j = w01Var.a;
                    if (i7 == i4 && g11Var2.d.get(Long.valueOf(j)) == w01Var && w01Var.c != null) {
                        boolean z = g11Var2.F;
                        v01 v01Var2 = g11Var2.a;
                        long h = v01Var2.h();
                        w01Var.c = null;
                        g11Var2.v--;
                        byte b3 = x01Var2.a;
                        int i8 = x01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        v01Var2.a("rejoin needed at " + j);
                                        g11Var2.e(false);
                                        g11Var2.c = (byte) 3;
                                        g11Var2.o = h;
                                        v01Var2.f();
                                        break;
                                    }
                                } else {
                                    g11Var2.A(w01Var.f, h, w01Var.g);
                                    v01Var2.a("resync at " + j);
                                    if (z) {
                                        g11Var2.z(x01Var2.d);
                                        break;
                                    } else {
                                        g11Var2.e(false);
                                        g11.d(g11Var2.l);
                                        g11Var2.l = null;
                                        g11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                g11Var2.A(w01Var.f, h, w01Var.g);
                                w01Var.d = v01Var2.j(new f40(g11Var2, w01Var, (byte) 24), 100L);
                                break;
                            }
                        } else {
                            w01Var.h = x01Var2.b;
                            w01Var.i = i8;
                            w01Var.j = x01Var2.e;
                            if (z) {
                                w01Var.l += i8;
                                HashMap hashMap = x01Var2.f;
                                if (hashMap != null) {
                                    g11Var2.I = hashMap;
                                    g11Var2.v(w01Var, hashMap);
                                }
                                g11Var2.i(w01Var, h);
                                break;
                            } else {
                                u74 k = g11Var2.k();
                                double max = h - Math.max(w01Var.f, g11Var2.w);
                                if (w01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                g11Var2.x(w01Var.b, i8);
                                g11Var2.w = h;
                                g11Var2.x = w01Var.b;
                                g11Var2.j();
                                g11Var2.w();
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
                if (mediaController.a1 == i3 && (iu6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    iu6Var.h = messages_messages.next_rate;
                    ml7.a0(i4).o1(messages_messages.users, messages_messages.chats, true, true);
                    xi7.s1(i4).k4(messages_messages.users, false);
                    xi7.s1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        pa7 pa7Var = new pa7(i4, messages_messages.messages.get(i10), false, true);
                        if (!pa7Var.S4() && !hashMap2.containsKey(Integer.valueOf(pa7Var.f1()))) {
                            arrayList3.add(0, pa7Var);
                            hashMap2.put(Integer.valueOf(pa7Var.f1()), pa7Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (bna.I0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        dv7.f(mediaController.v0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                yn9 yn9Var = (yn9) obj2;
                pub pubVar = (pub) obj;
                mn9 mn9Var = ((jn9) obj3).a;
                if (yn9Var.length() >= i3 && yn9Var.getSelectionStart() != yn9Var.getSelectionEnd() && pubVar.i0(mn9Var, 0, i4, i3)) {
                    mn9Var.n = true;
                    yn9Var.setSelection(i3);
                    mn9Var.n = false;
                    break;
                }
                break;
            case 4:
                yn9 yn9Var2 = (yn9) obj2;
                pub pubVar2 = (pub) obj;
                jt9 jt9Var = (jt9) ((sm9) obj3).b;
                if (yn9Var2.length() >= i3 && yn9Var2.getSelectionStart() != yn9Var2.getSelectionEnd()) {
                    if (pubVar2.w()) {
                        jt9Var.x = true;
                        yn9Var2.setSelection(i3);
                        jt9Var.x = false;
                        break;
                    } else if (pubVar2.i0(jt9Var, 0, i4, i3)) {
                        jt9Var.x = true;
                        yn9Var2.setSelection(i3);
                        jt9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                yn9 yn9Var3 = (yn9) obj2;
                pub pubVar3 = (pub) obj;
                rt9 rt9Var = (rt9) ((wl8) obj3).b;
                if (yn9Var3.length() >= i3 && yn9Var3.getSelectionStart() != yn9Var3.getSelectionEnd() && pubVar3.i0(rt9Var, 0, i4, i3)) {
                    rt9Var.H = true;
                    yn9Var3.setSelection(i3);
                    rt9Var.H = false;
                    break;
                }
                break;
            case 6:
                yn9 yn9Var4 = (yn9) obj2;
                pub pubVar4 = (pub) obj;
                fu9 fu9Var = ((au9) obj3).a;
                if (yn9Var4.length() >= i3 && yn9Var4.getSelectionStart() != yn9Var4.getSelectionEnd()) {
                    if (pubVar4.w()) {
                        fu9Var.G = true;
                        yn9Var4.setSelection(i3);
                        fu9Var.G = false;
                        break;
                    } else if (pubVar4.i0(fu9Var, 0, i4, i3)) {
                        fu9Var.G = true;
                        yn9Var4.setSelection(i3);
                        fu9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                yn9 yn9Var5 = (yn9) obj2;
                pub pubVar5 = (pub) obj;
                fu9 fu9Var2 = ((bu9) obj3).a;
                if (yn9Var5.length() >= i3 && yn9Var5.getSelectionStart() != yn9Var5.getSelectionEnd()) {
                    if (pubVar5.w()) {
                        fu9Var2.n = true;
                        yn9Var5.setSelection(i3);
                        fu9Var2.n = false;
                        break;
                    } else if (pubVar5.i0(fu9Var2, 1, i4, i3)) {
                        fu9Var2.n = true;
                        yn9Var5.setSelection(i3);
                        fu9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                i3a i3aVar = (i3a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                i3aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    bm.f3(new md7((Object) i3aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) i3aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = kh6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = xi7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (i3aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = sx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = kh6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (bkc.B(X1)) {
                                strArr3[2] = kh6.M0(2131745930, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = kh6.M0(2131745565, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || op9.t(" ", str, str2))) {
                                            z2 = true;
                                            String p = bkc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(bm.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(bm.s0("@" + bkc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = bkc.p(X1);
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
                    if (i3aVar.H == null) {
                        i3aVar.H = new ArrayList();
                        ArrayList arrayList8 = sx2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            px2 px2Var = (px2) obj4;
                            h3a h3aVar = new h3a();
                            h3aVar.b = px2Var;
                            h3aVar.a = (px2Var.i + " " + px2Var.j).toLowerCase();
                            (px2Var.j + " " + px2Var.i).toLowerCase();
                            i3aVar.H.add(h3aVar);
                        }
                    }
                    for (int i18 = 0; i18 < i3aVar.H.size(); i18++) {
                        h3a h3aVar2 = (h3a) i3aVar.H.get(i18);
                        if ((S0 != null && (h3aVar2.a.toLowerCase().contains(S0) || h3aVar2.a.toLowerCase().contains(S0))) || h3aVar2.a.toLowerCase().contains(lowerCase) || h3aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(h3aVar2.b);
                        }
                    }
                    bm.f3(new md7((Object) i3aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                oka.g(i3, (TLRPC.User) obj3, document, i4, new hka((hv0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ q01(g11 g11Var, int i, Object obj, int i2, x01 x01Var, byte b) {
        this.a = b;
        this.b = g11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = x01Var;
    }

    public /* synthetic */ q01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ q01(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
