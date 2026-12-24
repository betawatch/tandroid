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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class n01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n01(int i, TLRPC.User user, TLRPC.Document document, int i2, dv0 dv0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = dv0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        yv6 yv6Var;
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
                d11 d11Var = (d11) obj3;
                y01 y01Var = (y01) obj2;
                u01 u01Var = (u01) obj;
                byte b2 = u01Var.a;
                ArrayList arrayList = d11Var.P;
                s01 s01Var = d11Var.a;
                if (i4 == d11Var.b) {
                    int i5 = y01Var.g;
                    z01 z01Var = y01Var.a;
                    if (i5 == i3 && y01Var.e != null && arrayList.contains(y01Var)) {
                        y01Var.e = null;
                        d11Var.v--;
                        if (b2 == 1) {
                            d11Var.A(y01Var.h, s01Var.h(), y01Var.i);
                            y01Var.f = s01Var.j(new d40(d11Var, y01Var, (byte) 25), 100L);
                            break;
                        } else {
                            arrayList.remove(y01Var);
                            if (b2 == 0) {
                                d11Var.x(y01Var.d, u01Var.c);
                                c11 c11Var = new c11(y01Var.b, y01Var.c, y01Var.d, u01Var.b, u01Var.c);
                                ArrayList arrayList2 = z01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((c11) arrayList2.get(i6)).a.equals(y01Var.b)) {
                                        arrayList2.set(i6, c11Var);
                                    }
                                }
                                z01 z01Var2 = new z01(z01Var.a, 0, null, 0, z01Var.e);
                                z01Var2.f.add(c11Var);
                                s01Var.c(z01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                d11 d11Var2 = (d11) obj3;
                t01 t01Var = (t01) obj2;
                u01 u01Var2 = (u01) obj;
                if (i4 == d11Var2.b) {
                    int i7 = t01Var.e;
                    long j = t01Var.a;
                    if (i7 == i3 && d11Var2.d.get(Long.valueOf(j)) == t01Var && t01Var.c != null) {
                        boolean z = d11Var2.F;
                        s01 s01Var2 = d11Var2.a;
                        long h = s01Var2.h();
                        t01Var.c = null;
                        d11Var2.v--;
                        byte b3 = u01Var2.a;
                        int i8 = u01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        s01Var2.a("rejoin needed at " + j);
                                        d11Var2.e(false);
                                        d11Var2.c = (byte) 3;
                                        d11Var2.o = h;
                                        s01Var2.f();
                                        break;
                                    }
                                } else {
                                    d11Var2.A(t01Var.f, h, t01Var.g);
                                    s01Var2.a("resync at " + j);
                                    if (z) {
                                        d11Var2.z(u01Var2.d);
                                        break;
                                    } else {
                                        d11Var2.e(false);
                                        d11.d(d11Var2.l);
                                        d11Var2.l = null;
                                        d11Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                d11Var2.A(t01Var.f, h, t01Var.g);
                                t01Var.d = s01Var2.j(new d40(d11Var2, t01Var, (byte) 24), 100L);
                                break;
                            }
                        } else {
                            t01Var.h = u01Var2.b;
                            t01Var.i = i8;
                            t01Var.j = u01Var2.e;
                            if (z) {
                                t01Var.l += i8;
                                HashMap hashMap = u01Var2.f;
                                if (hashMap != null) {
                                    d11Var2.I = hashMap;
                                    d11Var2.v(t01Var, hashMap);
                                }
                                d11Var2.i(t01Var, h);
                                break;
                            } else {
                                h84 k = d11Var2.k();
                                double max = h - Math.max(t01Var.f, d11Var2.w);
                                if (t01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                d11Var2.x(t01Var.b, i8);
                                d11Var2.w = h;
                                d11Var2.x = t01Var.b;
                                d11Var2.j();
                                d11Var2.w();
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
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                ArrayList arrayList3 = mediaController.S0;
                HashMap hashMap2 = mediaController.T0;
                if (mediaController.a1 == i4 && (yv6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    yv6Var.h = messages_messages.next_rate;
                    en7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                    pk7.u1(i3).m4(messages_messages.users, false);
                    pk7.u1(i3).f4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        fc7 fc7Var = new fc7(i3, messages_messages.messages.get(i10), false, true);
                        if (!fc7Var.c5() && !hashMap2.containsKey(Integer.valueOf(fc7Var.i1()))) {
                            arrayList3.add(0, fc7Var);
                            hashMap2.put(Integer.valueOf(fc7Var.i1()), fc7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (hqa.K0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        xw7.f(mediaController.v0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                wq9 wq9Var = (wq9) obj2;
                qyb qybVar = (qyb) obj;
                jq9 jq9Var = ((gq9) obj3).a;
                if (wq9Var.length() >= i4 && wq9Var.getSelectionStart() != wq9Var.getSelectionEnd() && qybVar.i0(jq9Var, 0, i3, i4)) {
                    jq9Var.n = true;
                    wq9Var.setSelection(i4);
                    jq9Var.n = false;
                    break;
                }
                break;
            case 4:
                wq9 wq9Var2 = (wq9) obj2;
                qyb qybVar2 = (qyb) obj;
                iw9 iw9Var = (iw9) ((hm8) obj3).b;
                if (wq9Var2.length() >= i4 && wq9Var2.getSelectionStart() != wq9Var2.getSelectionEnd()) {
                    if (qybVar2.w()) {
                        iw9Var.x = true;
                        wq9Var2.setSelection(i4);
                        iw9Var.x = false;
                        break;
                    } else if (qybVar2.i0(iw9Var, 0, i3, i4)) {
                        iw9Var.x = true;
                        wq9Var2.setSelection(i4);
                        iw9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                wq9 wq9Var3 = (wq9) obj2;
                qyb qybVar3 = (qyb) obj;
                qw9 qw9Var = (qw9) ((wh8) obj3).b;
                if (wq9Var3.length() >= i4 && wq9Var3.getSelectionStart() != wq9Var3.getSelectionEnd() && qybVar3.i0(qw9Var, 0, i3, i4)) {
                    qw9Var.H = true;
                    wq9Var3.setSelection(i4);
                    qw9Var.H = false;
                    break;
                }
                break;
            case 6:
                wq9 wq9Var4 = (wq9) obj2;
                qyb qybVar4 = (qyb) obj;
                dx9 dx9Var = ((yw9) obj3).a;
                if (wq9Var4.length() >= i4 && wq9Var4.getSelectionStart() != wq9Var4.getSelectionEnd()) {
                    if (qybVar4.w()) {
                        dx9Var.G = true;
                        wq9Var4.setSelection(i4);
                        dx9Var.G = false;
                        break;
                    } else if (qybVar4.i0(dx9Var, 0, i3, i4)) {
                        dx9Var.G = true;
                        wq9Var4.setSelection(i4);
                        dx9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                wq9 wq9Var5 = (wq9) obj2;
                qyb qybVar5 = (qyb) obj;
                dx9 dx9Var2 = ((zw9) obj3).a;
                if (wq9Var5.length() >= i4 && wq9Var5.getSelectionStart() != wq9Var5.getSelectionEnd()) {
                    if (qybVar5.w()) {
                        dx9Var2.n = true;
                        wq9Var5.setSelection(i4);
                        dx9Var2.n = false;
                        break;
                    } else if (qybVar5.i0(dx9Var2, 1, i3, i4)) {
                        dx9Var2.n = true;
                        wq9Var5.setSelection(i4);
                        dx9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                f6a f6aVar = (f6a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                f6aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    bm.g3(new ef7((Object) f6aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) f6aVar.I, (byte) 25));
                    break;
                } else {
                    String S0 = wi6.D0().S0(lowerCase, true, false);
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
                            if (f6aVar.H == null) {
                                f6aVar.H = new ArrayList();
                                ArrayList arrayList8 = yx2.r(i3).b0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    vx2 vx2Var = (vx2) obj4;
                                    e6a e6aVar = new e6a();
                                    e6aVar.b = vx2Var;
                                    e6aVar.a = (vx2Var.i + " " + vx2Var.j).toLowerCase();
                                    (vx2Var.j + " " + vx2Var.i).toLowerCase();
                                    f6aVar.H.add(e6aVar);
                                }
                            }
                            for (int i15 = 0; i15 < f6aVar.H.size(); i15++) {
                                e6a e6aVar2 = (e6a) f6aVar.H.get(i15);
                                if ((S0 != null && (e6aVar2.a.toLowerCase().contains(S0) || e6aVar2.a.toLowerCase().contains(S0))) || e6aVar2.a.toLowerCase().contains(lowerCase) || e6aVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(e6aVar2.b);
                                }
                            }
                            bm.g3(new ef7((Object) f6aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            TLRPC.User Z1 = pk7.u1(i3).Z1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                            if (f6aVar.w || !Z1.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = yx2.m(0, Z1.first_name, Z1.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = wi6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (moc.B(Z1)) {
                                    strArr3[2] = wi6.M0(2131745856, str2).toLowerCase();
                                } else if (Z1.self) {
                                    strArr3[2] = wi6.M0(2131745491, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || nu9.t(" ", str3, str4))) {
                                                z2 = true;
                                                String p = moc.p(Z1);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(bm.s0(Z1.first_name, Z1.last_name, str3));
                                                    } else {
                                                        arrayList6.add(bm.s0("@" + moc.p(Z1), null, "@" + str3));
                                                    }
                                                    arrayList5.add(Z1);
                                                }
                                            }
                                        }
                                        String p2 = moc.p(Z1);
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
                wna.g(i4, (TLRPC.User) obj3, document, i3, new pna((dv0) obj, document, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                co9 co9Var = (co9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    if (!tL_payments_savedStarGifts.gifts.isEmpty()) {
                        co9Var.a(tL_payments_savedStarGifts.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    bm.h3(new cr1((Object) str5, this.d, (Object) co9Var, i18, (byte) 12), o6b.B3[i18]);
                    break;
                } else {
                    co9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(fpc.d(i19, str7))) {
                    TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                    TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                    tL_inputCollectibleUsername.username = str7;
                    tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                    ConnectionsManager.getInstance(i19).sendRequest(tLMethod_fragment_getCollectibleInfo, new ao3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    fpc.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ n01(d11 d11Var, int i, Object obj, int i2, u01 u01Var, byte b) {
        this.a = b;
        this.b = d11Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = u01Var;
    }

    public /* synthetic */ n01(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ n01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ n01(TLObject tLObject, co9 co9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = co9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
