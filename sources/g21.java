// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class g21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g21(int i, TLRPC.User user, TLRPC.Document document, int i2, uw0 uw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = uw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        b27 b27Var;
        String[] strArr;
        int i;
        byte b = this.a;
        int i2 = 3;
        String str = null;
        int i3 = this.d;
        int i4 = this.c;
        Object obj = this.e;
        Object obj2 = this.f;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                w21 w21Var = (w21) obj3;
                r21 r21Var = (r21) obj2;
                n21 n21Var = (n21) obj;
                byte b2 = n21Var.a;
                ArrayList arrayList = w21Var.P;
                l21 l21Var = w21Var.a;
                if (i4 == w21Var.b) {
                    int i5 = r21Var.g;
                    s21 s21Var = r21Var.a;
                    if (i5 == i3 && r21Var.e != null && arrayList.contains(r21Var)) {
                        r21Var.e = null;
                        w21Var.v--;
                        if (b2 == 1) {
                            w21Var.A(r21Var.h, l21Var.h(), r21Var.i);
                            r21Var.f = l21Var.j(new a30(w21Var, r21Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(r21Var);
                            if (b2 == 0) {
                                w21Var.x(r21Var.d, n21Var.c);
                                v21 v21Var = new v21(r21Var.b, r21Var.c, r21Var.d, n21Var.b, n21Var.c);
                                ArrayList arrayList2 = s21Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((v21) arrayList2.get(i6)).a.equals(r21Var.b)) {
                                        arrayList2.set(i6, v21Var);
                                    }
                                }
                                s21 s21Var2 = new s21(s21Var.a, 0, null, 0, s21Var.e);
                                s21Var2.f.add(v21Var);
                                l21Var.c(s21Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                w21 w21Var2 = (w21) obj3;
                m21 m21Var = (m21) obj2;
                n21 n21Var2 = (n21) obj;
                if (i4 == w21Var2.b) {
                    int i7 = m21Var.e;
                    long j = m21Var.a;
                    if (i7 == i3 && w21Var2.d.get(Long.valueOf(j)) == m21Var && m21Var.c != null) {
                        boolean z = w21Var2.F;
                        l21 l21Var2 = w21Var2.a;
                        long h = l21Var2.h();
                        m21Var.c = null;
                        w21Var2.v--;
                        byte b3 = n21Var2.a;
                        int i8 = n21Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        l21Var2.a("rejoin needed at " + j);
                                        w21Var2.e(false);
                                        w21Var2.c = (byte) 3;
                                        w21Var2.o = h;
                                        l21Var2.f();
                                        break;
                                    }
                                } else {
                                    w21Var2.A(m21Var.f, h, m21Var.g);
                                    l21Var2.a("resync at " + j);
                                    if (z) {
                                        w21Var2.z(n21Var2.d);
                                        break;
                                    } else {
                                        w21Var2.e(false);
                                        w21.d(w21Var2.l);
                                        w21Var2.l = null;
                                        w21Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                w21Var2.A(m21Var.f, h, m21Var.g);
                                m21Var.d = l21Var2.j(new a30(w21Var2, m21Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            m21Var.h = n21Var2.b;
                            m21Var.i = i8;
                            m21Var.j = n21Var2.e;
                            if (z) {
                                m21Var.l += i8;
                                HashMap hashMap = n21Var2.f;
                                if (hashMap != null) {
                                    w21Var2.I = hashMap;
                                    w21Var2.v(m21Var, hashMap);
                                }
                                w21Var2.i(m21Var, h);
                                break;
                            } else {
                                nc4 k = w21Var2.k();
                                double max = h - Math.max(m21Var.f, w21Var2.w);
                                if (m21Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                w21Var2.x(m21Var.b, i8);
                                w21Var2.w = h;
                                w21Var2.x = m21Var.b;
                                w21Var2.j();
                                w21Var2.w();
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
                if (mediaController.d1 == i4 && (b27Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    b27Var.h = messages_messages.next_rate;
                    et7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                    pq7.v1(i3).o4(messages_messages.users, false);
                    pq7.v1(i3).h4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        fi7 fi7Var = new fi7(i3, messages_messages.messages.get(i10), false, true);
                        if (!fi7Var.e5() && !hashMap2.containsKey(Integer.valueOf(fi7Var.i1()))) {
                            arrayList3.add(0, fi7Var);
                            hashMap2.put(Integer.valueOf(fi7Var.i1()), fi7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (yxa.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        j38.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                px9 px9Var = (px9) obj2;
                m6c m6cVar = (m6c) obj;
                dx9 dx9Var = ((ax9) obj3).a;
                if (px9Var.length() >= i4 && px9Var.getSelectionStart() != px9Var.getSelectionEnd() && m6cVar.i0(dx9Var, 0, i3, i4)) {
                    dx9Var.n = true;
                    px9Var.setSelection(i4);
                    dx9Var.n = false;
                    break;
                }
                break;
            case 4:
                px9 px9Var2 = (px9) obj2;
                m6c m6cVar2 = (m6c) obj;
                b3a b3aVar = (b3a) ((dw8) obj3).b;
                if (px9Var2.length() >= i4 && px9Var2.getSelectionStart() != px9Var2.getSelectionEnd()) {
                    if (m6cVar2.w()) {
                        b3aVar.x = true;
                        px9Var2.setSelection(i4);
                        b3aVar.x = false;
                        break;
                    } else if (m6cVar2.i0(b3aVar, 0, i3, i4)) {
                        b3aVar.x = true;
                        px9Var2.setSelection(i4);
                        b3aVar.x = false;
                        break;
                    }
                }
                break;
            case 5:
                px9 px9Var3 = (px9) obj2;
                m6c m6cVar3 = (m6c) obj;
                j3a j3aVar = (j3a) ((eg9) obj3).b;
                if (px9Var3.length() >= i4 && px9Var3.getSelectionStart() != px9Var3.getSelectionEnd() && m6cVar3.i0(j3aVar, 0, i3, i4)) {
                    j3aVar.K = true;
                    px9Var3.setSelection(i4);
                    j3aVar.K = false;
                    break;
                }
                break;
            case 6:
                px9 px9Var4 = (px9) obj2;
                m6c m6cVar4 = (m6c) obj;
                w3a w3aVar = ((r3a) obj3).a;
                if (px9Var4.length() >= i4 && px9Var4.getSelectionStart() != px9Var4.getSelectionEnd()) {
                    if (m6cVar4.w()) {
                        w3aVar.J = true;
                        px9Var4.setSelection(i4);
                        w3aVar.J = false;
                        break;
                    } else if (m6cVar4.i0(w3aVar, 0, i3, i4)) {
                        w3aVar.J = true;
                        px9Var4.setSelection(i4);
                        w3aVar.J = false;
                        break;
                    }
                }
                break;
            case 7:
                px9 px9Var5 = (px9) obj2;
                m6c m6cVar5 = (m6c) obj;
                w3a w3aVar2 = ((s3a) obj3).a;
                if (px9Var5.length() >= i4 && px9Var5.getSelectionStart() != px9Var5.getSelectionEnd()) {
                    if (m6cVar5.w()) {
                        w3aVar2.n = true;
                        px9Var5.setSelection(i4);
                        w3aVar2.n = false;
                        break;
                    } else if (m6cVar5.i0(w3aVar2, 1, i3, i4)) {
                        w3aVar2.n = true;
                        px9Var5.setSelection(i4);
                        w3aVar2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                gz2 gz2Var = (gz2) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                gz2Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    cn.g3(new fl7((Object) gz2Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) gz2Var.L, (byte) 25));
                    break;
                } else {
                    String S0 = xo6.D0().S0(lowerCase, true, false);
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
                    while (true) {
                        String str2 = str;
                        if (i13 >= arrayList4.size()) {
                            if (gz2Var.K == null) {
                                gz2Var.K = new ArrayList();
                                ArrayList arrayList8 = j03.r(i3).e0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    g03 g03Var = (g03) obj4;
                                    oda odaVar = new oda();
                                    odaVar.b = g03Var;
                                    odaVar.a = (g03Var.i + " " + g03Var.j).toLowerCase();
                                    (g03Var.j + " " + g03Var.i).toLowerCase();
                                    gz2Var.K.add(odaVar);
                                }
                            }
                            for (int i15 = 0; i15 < gz2Var.K.size(); i15++) {
                                oda odaVar2 = (oda) gz2Var.K.get(i15);
                                if ((S0 != null && (odaVar2.a.toLowerCase().contains(S0) || odaVar2.a.toLowerCase().contains(S0))) || odaVar2.a.toLowerCase().contains(lowerCase) || odaVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(odaVar2.b);
                                }
                            }
                            cn.g3(new fl7((Object) gz2Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            TLRPC.User a2 = pq7.v1(i3).a2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                            if (gz2Var.w || !a2.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = j03.m(0, a2.first_name, a2.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = xo6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (uwc.B(a2)) {
                                    strArr3[2] = xo6.M0(2131745825, str2).toLowerCase();
                                } else if (a2.self) {
                                    strArr3[2] = xo6.M0(2131745460, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || dg9.t(" ", str3, str4))) {
                                                z2 = true;
                                                String p = uwc.p(a2);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(cn.s0(a2.first_name, a2.last_name, str3));
                                                    } else {
                                                        arrayList6.add(cn.s0("@" + uwc.p(a2), null, "@" + str3));
                                                    }
                                                    arrayList5.add(a2);
                                                }
                                            }
                                        }
                                        String p2 = uwc.p(a2);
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
                            i13++;
                            strArr2 = strArr;
                            arrayList4 = arrayList9;
                            i12 = i;
                            i2 = 3;
                            str = null;
                        }
                    }
                }
                break;
            case 9:
                TLRPC.Document document = (TLRPC.Document) obj2;
                mva.g(i4, (TLRPC.User) obj3, document, i3, new fva((uw0) obj, document, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                vh9 vh9Var = (vh9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    if (!tL_payments_savedStarGifts.gifts.isEmpty()) {
                        vh9Var.a(tL_payments_savedStarGifts.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    cn.h3(new at1((Object) str5, this.d, (Object) vh9Var, i18, (byte) 12), meb.E3[i18]);
                    break;
                } else {
                    vh9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(oxc.d(i19, str7))) {
                    TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                    TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                    tL_inputCollectibleUsername.username = str7;
                    tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                    ConnectionsManager.getInstance(i19).sendRequest(tLMethod_fragment_getCollectibleInfo, new tr3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    oxc.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ g21(w21 w21Var, int i, Object obj, int i2, n21 n21Var, byte b) {
        this.a = b;
        this.b = w21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = n21Var;
    }

    public /* synthetic */ g21(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ g21(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ g21(TLObject tLObject, vh9 vh9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = vh9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
