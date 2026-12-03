// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class g01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g01(int i, TLRPC.User user, TLRPC.Document document, int i2, xu0 xu0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = xu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ns6 ns6Var;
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
                w01 w01Var = (w01) obj3;
                r01 r01Var = (r01) obj2;
                n01 n01Var = (n01) obj;
                byte b2 = n01Var.a;
                ArrayList arrayList = w01Var.P;
                l01 l01Var = w01Var.a;
                if (i3 == w01Var.b) {
                    int i5 = r01Var.g;
                    s01 s01Var = r01Var.a;
                    if (i5 == i4 && r01Var.e != null && arrayList.contains(r01Var)) {
                        r01Var.e = null;
                        w01Var.v--;
                        if (b2 == 1) {
                            w01Var.A(r01Var.h, l01Var.h(), r01Var.i);
                            r01Var.f = l01Var.j(new x30(w01Var, r01Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(r01Var);
                            if (b2 == 0) {
                                w01Var.x(r01Var.d, n01Var.c);
                                v01 v01Var = new v01(r01Var.b, r01Var.c, r01Var.d, n01Var.b, n01Var.c);
                                ArrayList arrayList2 = s01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((v01) arrayList2.get(i6)).a.equals(r01Var.b)) {
                                        arrayList2.set(i6, v01Var);
                                    }
                                }
                                s01 s01Var2 = new s01(s01Var.a, 0, null, 0, s01Var.e);
                                s01Var2.f.add(v01Var);
                                l01Var.b(s01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                w01 w01Var2 = (w01) obj3;
                m01 m01Var = (m01) obj2;
                n01 n01Var2 = (n01) obj;
                if (i3 == w01Var2.b) {
                    int i7 = m01Var.e;
                    long j = m01Var.a;
                    if (i7 == i4 && w01Var2.d.get(Long.valueOf(j)) == m01Var && m01Var.c != null) {
                        boolean z = w01Var2.F;
                        l01 l01Var2 = w01Var2.a;
                        long h = l01Var2.h();
                        m01Var.c = null;
                        w01Var2.v--;
                        byte b3 = n01Var2.a;
                        int i8 = n01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        l01Var2.c("rejoin needed at " + j);
                                        w01Var2.e(false);
                                        w01Var2.c = (byte) 3;
                                        w01Var2.o = h;
                                        l01Var2.f();
                                        break;
                                    }
                                } else {
                                    w01Var2.A(m01Var.f, h, m01Var.g);
                                    l01Var2.c("resync at " + j);
                                    if (z) {
                                        w01Var2.z(n01Var2.d);
                                        break;
                                    } else {
                                        w01Var2.e(false);
                                        w01.d(w01Var2.l);
                                        w01Var2.l = null;
                                        w01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                w01Var2.A(m01Var.f, h, m01Var.g);
                                m01Var.d = l01Var2.j(new x30(w01Var2, m01Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            m01Var.h = n01Var2.b;
                            m01Var.i = i8;
                            m01Var.j = n01Var2.e;
                            if (z) {
                                m01Var.l += i8;
                                HashMap hashMap = n01Var2.f;
                                if (hashMap != null) {
                                    w01Var2.I = hashMap;
                                    w01Var2.v(m01Var, hashMap);
                                }
                                w01Var2.i(m01Var, h);
                                break;
                            } else {
                                n74 k = w01Var2.k();
                                double max = h - Math.max(m01Var.f, w01Var2.w);
                                if (m01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                w01Var2.x(m01Var.b, i8);
                                w01Var2.w = h;
                                w01Var2.x = m01Var.b;
                                w01Var2.j();
                                w01Var2.w();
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
                if (mediaController.a1 == i3 && (ns6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ns6Var.h = messages_messages.next_rate;
                    pj7.a0(i4).o1(messages_messages.users, messages_messages.chats, true, true);
                    ah7.s1(i4).k4(messages_messages.users, false);
                    ah7.s1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        u87 u87Var = new u87(i4, messages_messages.messages.get(i10), false, true);
                        if (!u87Var.S4() && !hashMap2.containsKey(Integer.valueOf(u87Var.f1()))) {
                            arrayList3.add(0, u87Var);
                            hashMap2.put(Integer.valueOf(u87Var.f1()), u87Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (mka.I0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        es7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                nl9 nl9Var = (nl9) obj2;
                zrb zrbVar = (zrb) obj;
                bl9 bl9Var = ((yk9) obj3).a;
                if (nl9Var.length() >= i3 && nl9Var.getSelectionStart() != nl9Var.getSelectionEnd() && zrbVar.i0(bl9Var, 0, i4, i3)) {
                    bl9Var.n = true;
                    nl9Var.setSelection(i3);
                    bl9Var.n = false;
                    break;
                }
                break;
            case 4:
                nl9 nl9Var2 = (nl9) obj2;
                zrb zrbVar2 = (zrb) obj;
                zq9 zq9Var = (zq9) ((yt8) obj3).b;
                if (nl9Var2.length() >= i3 && nl9Var2.getSelectionStart() != nl9Var2.getSelectionEnd()) {
                    if (zrbVar2.w()) {
                        zq9Var.x = true;
                        nl9Var2.setSelection(i3);
                        zq9Var.x = false;
                        break;
                    } else if (zrbVar2.i0(zq9Var, 0, i4, i3)) {
                        zq9Var.x = true;
                        nl9Var2.setSelection(i3);
                        zq9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                nl9 nl9Var3 = (nl9) obj2;
                zrb zrbVar3 = (zrb) obj;
                hr9 hr9Var = (hr9) ((gw8) obj3).b;
                if (nl9Var3.length() >= i3 && nl9Var3.getSelectionStart() != nl9Var3.getSelectionEnd() && zrbVar3.i0(hr9Var, 0, i4, i3)) {
                    hr9Var.H = true;
                    nl9Var3.setSelection(i3);
                    hr9Var.H = false;
                    break;
                }
                break;
            case 6:
                nl9 nl9Var4 = (nl9) obj2;
                zrb zrbVar4 = (zrb) obj;
                ur9 ur9Var = ((pr9) obj3).a;
                if (nl9Var4.length() >= i3 && nl9Var4.getSelectionStart() != nl9Var4.getSelectionEnd()) {
                    if (zrbVar4.w()) {
                        ur9Var.G = true;
                        nl9Var4.setSelection(i3);
                        ur9Var.G = false;
                        break;
                    } else if (zrbVar4.i0(ur9Var, 0, i4, i3)) {
                        ur9Var.G = true;
                        nl9Var4.setSelection(i3);
                        ur9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                nl9 nl9Var5 = (nl9) obj2;
                zrb zrbVar5 = (zrb) obj;
                ur9 ur9Var2 = ((qr9) obj3).a;
                if (nl9Var5.length() >= i3 && nl9Var5.getSelectionStart() != nl9Var5.getSelectionEnd()) {
                    if (zrbVar5.w()) {
                        ur9Var2.n = true;
                        nl9Var5.setSelection(i3);
                        ur9Var2.n = false;
                        break;
                    } else if (zrbVar5.i0(ur9Var2, 1, i4, i3)) {
                        ur9Var2.n = true;
                        nl9Var5.setSelection(i3);
                        ur9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                v0a v0aVar = (v0a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                v0aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    pl.e3(new ob7((Object) v0aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) v0aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = qf6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = ah7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (v0aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = jx2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = qf6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (mhc.B(X1)) {
                                strArr3[2] = qf6.M0(2131745978, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = qf6.M0(2131745614, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || ep9.s(" ", str, str2))) {
                                            z2 = true;
                                            String p = mhc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(pl.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(pl.s0("@" + mhc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = mhc.p(X1);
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
                    if (v0aVar.H == null) {
                        v0aVar.H = new ArrayList();
                        ArrayList arrayList8 = jx2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            gx2 gx2Var = (gx2) obj4;
                            u0a u0aVar = new u0a();
                            u0aVar.b = gx2Var;
                            u0aVar.a = (gx2Var.i + " " + gx2Var.j).toLowerCase();
                            (gx2Var.j + " " + gx2Var.i).toLowerCase();
                            v0aVar.H.add(u0aVar);
                        }
                    }
                    for (int i18 = 0; i18 < v0aVar.H.size(); i18++) {
                        u0a u0aVar2 = (u0a) v0aVar.H.get(i18);
                        if ((S0 != null && (u0aVar2.a.toLowerCase().contains(S0) || u0aVar2.a.toLowerCase().contains(S0))) || u0aVar2.a.toLowerCase().contains(lowerCase) || u0aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(u0aVar2.b);
                        }
                    }
                    pl.e3(new ob7((Object) v0aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                bia.g(i3, (TLRPC.User) obj3, document, i4, new uha((xu0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ g01(w01 w01Var, int i, Object obj, int i2, n01 n01Var, byte b) {
        this.a = b;
        this.b = w01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = n01Var;
    }

    public /* synthetic */ g01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ g01(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
