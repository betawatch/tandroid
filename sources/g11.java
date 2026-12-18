// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class g11 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g11(int i, TLRPC.User user, TLRPC.Document document, int i2, vv0 vv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = vv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        q07 q07Var;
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
                w11 w11Var = (w11) obj3;
                r11 r11Var = (r11) obj2;
                n11 n11Var = (n11) obj;
                byte b2 = n11Var.a;
                ArrayList arrayList = w11Var.P;
                l11 l11Var = w11Var.a;
                if (i3 == w11Var.b) {
                    int i5 = r11Var.g;
                    s11 s11Var = r11Var.a;
                    if (i5 == i4 && r11Var.e != null && arrayList.contains(r11Var)) {
                        r11Var.e = null;
                        w11Var.v--;
                        if (b2 == 1) {
                            w11Var.A(r11Var.h, l11Var.h(), r11Var.i);
                            r11Var.f = l11Var.j(new n40(w11Var, r11Var, (byte) 26), 100L);
                            break;
                        } else {
                            arrayList.remove(r11Var);
                            if (b2 == 0) {
                                w11Var.x(r11Var.d, n11Var.c);
                                v11 v11Var = new v11(r11Var.b, r11Var.c, r11Var.d, n11Var.b, n11Var.c);
                                ArrayList arrayList2 = s11Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((v11) arrayList2.get(i6)).a.equals(r11Var.b)) {
                                        arrayList2.set(i6, v11Var);
                                    }
                                }
                                s11 s11Var2 = new s11(s11Var.a, 0, null, 0, s11Var.e);
                                s11Var2.f.add(v11Var);
                                l11Var.c(s11Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                w11 w11Var2 = (w11) obj3;
                m11 m11Var = (m11) obj2;
                n11 n11Var2 = (n11) obj;
                if (i3 == w11Var2.b) {
                    int i7 = m11Var.e;
                    long j = m11Var.a;
                    if (i7 == i4 && w11Var2.d.get(Long.valueOf(j)) == m11Var && m11Var.c != null) {
                        boolean z = w11Var2.F;
                        l11 l11Var2 = w11Var2.a;
                        long h = l11Var2.h();
                        m11Var.c = null;
                        w11Var2.v--;
                        byte b3 = n11Var2.a;
                        int i8 = n11Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        l11Var2.a("rejoin needed at " + j);
                                        w11Var2.e(false);
                                        w11Var2.c = (byte) 3;
                                        w11Var2.o = h;
                                        l11Var2.f();
                                        break;
                                    }
                                } else {
                                    w11Var2.A(m11Var.f, h, m11Var.g);
                                    l11Var2.a("resync at " + j);
                                    if (z) {
                                        w11Var2.z(n11Var2.d);
                                        break;
                                    } else {
                                        w11Var2.e(false);
                                        w11.d(w11Var2.l);
                                        w11Var2.l = null;
                                        w11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                w11Var2.A(m11Var.f, h, m11Var.g);
                                m11Var.d = l11Var2.j(new n40(w11Var2, m11Var, (byte) 25), 100L);
                                break;
                            }
                        } else {
                            m11Var.h = n11Var2.b;
                            m11Var.i = i8;
                            m11Var.j = n11Var2.e;
                            if (z) {
                                m11Var.l += i8;
                                HashMap hashMap = n11Var2.f;
                                if (hashMap != null) {
                                    w11Var2.I = hashMap;
                                    w11Var2.v(m11Var, hashMap);
                                }
                                w11Var2.i(m11Var, h);
                                break;
                            } else {
                                hb4 k = w11Var2.k();
                                double max = h - Math.max(m11Var.f, w11Var2.w);
                                if (m11Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                w11Var2.x(m11Var.b, i8);
                                w11Var2.w = h;
                                w11Var2.x = m11Var.b;
                                w11Var2.j();
                                w11Var2.w();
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
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ArrayList arrayList3 = mediaController.V0;
                HashMap hashMap2 = mediaController.W0;
                if (mediaController.d1 == i3 && (q07Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    q07Var.h = messages_messages.next_rate;
                    sr7.a0(i4).q1(messages_messages.users, messages_messages.chats, true, true);
                    ep7.s1(i4).k4(messages_messages.users, false);
                    ep7.s1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        ug7 ug7Var = new ug7(i4, messages_messages.messages.get(i10), false, true);
                        if (!ug7Var.X4() && !hashMap2.containsKey(Integer.valueOf(ug7Var.f1()))) {
                            arrayList3.add(0, ug7Var);
                            hashMap2.put(Integer.valueOf(ug7Var.f1()), ug7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (hwa.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        v18.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                yv9 yv9Var = (yv9) obj2;
                k4c k4cVar = (k4c) obj;
                lv9 lv9Var = ((iv9) obj3).a;
                if (yv9Var.length() >= i3 && yv9Var.getSelectionStart() != yv9Var.getSelectionEnd() && k4cVar.i0(lv9Var, 0, i4, i3)) {
                    lv9Var.n = true;
                    yv9Var.setSelection(i3);
                    lv9Var.n = false;
                    break;
                }
                break;
            case 4:
                yv9 yv9Var2 = (yv9) obj2;
                k4c k4cVar2 = (k4c) obj;
                l1a l1aVar = (l1a) ((it8) obj3).b;
                if (yv9Var2.length() >= i3 && yv9Var2.getSelectionStart() != yv9Var2.getSelectionEnd()) {
                    if (k4cVar2.w()) {
                        l1aVar.x = true;
                        yv9Var2.setSelection(i3);
                        l1aVar.x = false;
                        break;
                    } else if (k4cVar2.i0(l1aVar, 0, i4, i3)) {
                        l1aVar.x = true;
                        yv9Var2.setSelection(i3);
                        l1aVar.x = false;
                        break;
                    }
                }
                break;
            case 5:
                yv9 yv9Var3 = (yv9) obj2;
                k4c k4cVar3 = (k4c) obj;
                t1a t1aVar = (t1a) ((kf8) obj3).b;
                if (yv9Var3.length() >= i3 && yv9Var3.getSelectionStart() != yv9Var3.getSelectionEnd() && k4cVar3.i0(t1aVar, 0, i4, i3)) {
                    t1aVar.K = true;
                    yv9Var3.setSelection(i3);
                    t1aVar.K = false;
                    break;
                }
                break;
            case 6:
                yv9 yv9Var4 = (yv9) obj2;
                k4c k4cVar4 = (k4c) obj;
                g2a g2aVar = ((b2a) obj3).a;
                if (yv9Var4.length() >= i3 && yv9Var4.getSelectionStart() != yv9Var4.getSelectionEnd()) {
                    if (k4cVar4.w()) {
                        g2aVar.J = true;
                        yv9Var4.setSelection(i3);
                        g2aVar.J = false;
                        break;
                    } else if (k4cVar4.i0(g2aVar, 0, i4, i3)) {
                        g2aVar.J = true;
                        yv9Var4.setSelection(i3);
                        g2aVar.J = false;
                        break;
                    }
                }
                break;
            case 7:
                yv9 yv9Var5 = (yv9) obj2;
                k4c k4cVar5 = (k4c) obj;
                g2a g2aVar2 = ((c2a) obj3).a;
                if (yv9Var5.length() >= i3 && yv9Var5.getSelectionStart() != yv9Var5.getSelectionEnd()) {
                    if (k4cVar5.w()) {
                        g2aVar2.n = true;
                        yv9Var5.setSelection(i3);
                        g2aVar2.n = false;
                        break;
                    } else if (k4cVar5.i0(g2aVar2, 1, i4, i3)) {
                        g2aVar2.n = true;
                        yv9Var5.setSelection(i3);
                        g2aVar2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                bca bcaVar = (bca) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                bcaVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    cm.f3(new tj7((Object) bcaVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) bcaVar.L, (byte) 25));
                    break;
                } else {
                    String S0 = on6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = ep7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (bcaVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = gz2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = on6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (muc.B(X1)) {
                                strArr3[2] = on6.M0(2131745870, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = on6.M0(2131745505, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || le9.t(" ", str, str2))) {
                                            z2 = true;
                                            String p = muc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(cm.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(cm.s0("@" + muc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = muc.p(X1);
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
                    if (bcaVar.K == null) {
                        bcaVar.K = new ArrayList();
                        ArrayList arrayList8 = gz2.r(i4).e0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            dz2 dz2Var = (dz2) obj4;
                            aca acaVar = new aca();
                            acaVar.b = dz2Var;
                            acaVar.a = (dz2Var.i + " " + dz2Var.j).toLowerCase();
                            (dz2Var.j + " " + dz2Var.i).toLowerCase();
                            bcaVar.K.add(acaVar);
                        }
                    }
                    for (int i18 = 0; i18 < bcaVar.K.size(); i18++) {
                        aca acaVar2 = (aca) bcaVar.K.get(i18);
                        if ((S0 != null && (acaVar2.a.toLowerCase().contains(S0) || acaVar2.a.toLowerCase().contains(S0))) || acaVar2.a.toLowerCase().contains(lowerCase) || acaVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(acaVar2.b);
                        }
                    }
                    cm.f3(new tj7((Object) bcaVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                wta.g(i3, (TLRPC.User) obj3, document, i4, new ota((vv0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ g11(w11 w11Var, int i, Object obj, int i2, n11 n11Var, byte b) {
        this.a = b;
        this.b = w11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = n11Var;
    }

    public /* synthetic */ g11(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ g11(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
