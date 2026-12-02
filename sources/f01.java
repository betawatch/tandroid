// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class f01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ f01(int i, TLRPC.User user, TLRPC.Document document, int i2, wu0 wu0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = wu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ms6 ms6Var;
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
                v01 v01Var = (v01) obj3;
                q01 q01Var = (q01) obj2;
                m01 m01Var = (m01) obj;
                byte b2 = m01Var.a;
                ArrayList arrayList = v01Var.P;
                k01 k01Var = v01Var.a;
                if (i3 == v01Var.b) {
                    int i5 = q01Var.g;
                    r01 r01Var = q01Var.a;
                    if (i5 == i4 && q01Var.e != null && arrayList.contains(q01Var)) {
                        q01Var.e = null;
                        v01Var.v--;
                        if (b2 == 1) {
                            v01Var.A(q01Var.h, k01Var.h(), q01Var.i);
                            q01Var.f = k01Var.j(new w30(v01Var, q01Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(q01Var);
                            if (b2 == 0) {
                                v01Var.x(q01Var.d, m01Var.c);
                                u01 u01Var = new u01(q01Var.b, q01Var.c, q01Var.d, m01Var.b, m01Var.c);
                                ArrayList arrayList2 = r01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((u01) arrayList2.get(i6)).a.equals(q01Var.b)) {
                                        arrayList2.set(i6, u01Var);
                                    }
                                }
                                r01 r01Var2 = new r01(r01Var.a, 0, null, 0, r01Var.e);
                                r01Var2.f.add(u01Var);
                                k01Var.b(r01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                v01 v01Var2 = (v01) obj3;
                l01 l01Var = (l01) obj2;
                m01 m01Var2 = (m01) obj;
                if (i3 == v01Var2.b) {
                    int i7 = l01Var.e;
                    long j = l01Var.a;
                    if (i7 == i4 && v01Var2.d.get(Long.valueOf(j)) == l01Var && l01Var.c != null) {
                        boolean z = v01Var2.F;
                        k01 k01Var2 = v01Var2.a;
                        long h = k01Var2.h();
                        l01Var.c = null;
                        v01Var2.v--;
                        byte b3 = m01Var2.a;
                        int i8 = m01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        k01Var2.c("rejoin needed at " + j);
                                        v01Var2.e(false);
                                        v01Var2.c = (byte) 3;
                                        v01Var2.o = h;
                                        k01Var2.f();
                                        break;
                                    }
                                } else {
                                    v01Var2.A(l01Var.f, h, l01Var.g);
                                    k01Var2.c("resync at " + j);
                                    if (z) {
                                        v01Var2.z(m01Var2.d);
                                        break;
                                    } else {
                                        v01Var2.e(false);
                                        v01.d(v01Var2.l);
                                        v01Var2.l = null;
                                        v01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                v01Var2.A(l01Var.f, h, l01Var.g);
                                l01Var.d = k01Var2.j(new w30(v01Var2, l01Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            l01Var.h = m01Var2.b;
                            l01Var.i = i8;
                            l01Var.j = m01Var2.e;
                            if (z) {
                                l01Var.l += i8;
                                HashMap hashMap = m01Var2.f;
                                if (hashMap != null) {
                                    v01Var2.I = hashMap;
                                    v01Var2.v(l01Var, hashMap);
                                }
                                v01Var2.i(l01Var, h);
                                break;
                            } else {
                                m74 k = v01Var2.k();
                                double max = h - Math.max(l01Var.f, v01Var2.w);
                                if (l01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                v01Var2.x(l01Var.b, i8);
                                v01Var2.w = h;
                                v01Var2.x = l01Var.b;
                                v01Var2.j();
                                v01Var2.w();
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
                if (mediaController.a1 == i3 && (ms6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    ms6Var.h = messages_messages.next_rate;
                    pj7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    zg7.s1(i4).i4(messages_messages.users, false);
                    zg7.s1(i4).b4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        t87 t87Var = new t87(i4, messages_messages.messages.get(i10), false, true);
                        if (!t87Var.R4() && !hashMap2.containsKey(Integer.valueOf(t87Var.e1()))) {
                            arrayList3.add(0, t87Var);
                            hashMap2.put(Integer.valueOf(t87Var.e1()), t87Var);
                            i9++;
                        }
                    }
                    mediaController.w0();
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
                    ol.d3(new ob7((Object) v0aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) v0aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = pf6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = zg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (v0aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = ix2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = pf6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (mhc.B(X1)) {
                                strArr3[2] = pf6.M0(2131745980, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = pf6.M0(2131745616, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || dn9.t(" ", str, str2))) {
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
                                                    arrayList6.add(ol.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(ol.s0("@" + mhc.p(X1), null, "@" + str));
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
                        ArrayList arrayList8 = ix2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            fx2 fx2Var = (fx2) obj4;
                            u0a u0aVar = new u0a();
                            u0aVar.b = fx2Var;
                            u0aVar.a = (fx2Var.i + " " + fx2Var.j).toLowerCase();
                            (fx2Var.j + " " + fx2Var.i).toLowerCase();
                            v0aVar.H.add(u0aVar);
                        }
                    }
                    for (int i18 = 0; i18 < v0aVar.H.size(); i18++) {
                        u0a u0aVar2 = (u0a) v0aVar.H.get(i18);
                        if ((S0 != null && (u0aVar2.a.toLowerCase().contains(S0) || u0aVar2.a.toLowerCase().contains(S0))) || u0aVar2.a.toLowerCase().contains(lowerCase) || u0aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(u0aVar2.b);
                        }
                    }
                    ol.d3(new ob7((Object) v0aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                bia.g(i3, (TLRPC.User) obj3, document, i4, new uha((wu0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ f01(v01 v01Var, int i, Object obj, int i2, m01 m01Var, byte b) {
        this.a = b;
        this.b = v01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = m01Var;
    }

    public /* synthetic */ f01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ f01(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
