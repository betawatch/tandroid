// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class a21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ a21(int i, TLRPC.User user, TLRPC.Document document, int i2, pw0 pw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = pw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u17 u17Var;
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
                q21 q21Var = (q21) obj3;
                l21 l21Var = (l21) obj2;
                h21 h21Var = (h21) obj;
                byte b2 = h21Var.a;
                ArrayList arrayList = q21Var.P;
                f21 f21Var = q21Var.a;
                if (i4 == q21Var.b) {
                    int i5 = l21Var.g;
                    m21 m21Var = l21Var.a;
                    if (i5 == i3 && l21Var.e != null && arrayList.contains(l21Var)) {
                        l21Var.e = null;
                        q21Var.v--;
                        if (b2 == 1) {
                            q21Var.A(l21Var.h, f21Var.h(), l21Var.i);
                            l21Var.f = f21Var.j(new y20(q21Var, l21Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(l21Var);
                            if (b2 == 0) {
                                q21Var.x(l21Var.d, h21Var.c);
                                p21 p21Var = new p21(l21Var.b, l21Var.c, l21Var.d, h21Var.b, h21Var.c);
                                ArrayList arrayList2 = m21Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((p21) arrayList2.get(i6)).a.equals(l21Var.b)) {
                                        arrayList2.set(i6, p21Var);
                                    }
                                }
                                m21 m21Var2 = new m21(m21Var.a, 0, null, 0, m21Var.e);
                                m21Var2.f.add(p21Var);
                                f21Var.c(m21Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                q21 q21Var2 = (q21) obj3;
                g21 g21Var = (g21) obj2;
                h21 h21Var2 = (h21) obj;
                if (i4 == q21Var2.b) {
                    int i7 = g21Var.e;
                    long j = g21Var.a;
                    if (i7 == i3 && q21Var2.d.get(Long.valueOf(j)) == g21Var && g21Var.c != null) {
                        boolean z = q21Var2.F;
                        f21 f21Var2 = q21Var2.a;
                        long h = f21Var2.h();
                        g21Var.c = null;
                        q21Var2.v--;
                        byte b3 = h21Var2.a;
                        int i8 = h21Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        f21Var2.a("rejoin needed at " + j);
                                        q21Var2.e(false);
                                        q21Var2.c = (byte) 3;
                                        q21Var2.o = h;
                                        f21Var2.f();
                                        break;
                                    }
                                } else {
                                    q21Var2.A(g21Var.f, h, g21Var.g);
                                    f21Var2.a("resync at " + j);
                                    if (z) {
                                        q21Var2.z(h21Var2.d);
                                        break;
                                    } else {
                                        q21Var2.e(false);
                                        q21.d(q21Var2.l);
                                        q21Var2.l = null;
                                        q21Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                q21Var2.A(g21Var.f, h, g21Var.g);
                                g21Var.d = f21Var2.j(new y20(q21Var2, g21Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            g21Var.h = h21Var2.b;
                            g21Var.i = i8;
                            g21Var.j = h21Var2.e;
                            if (z) {
                                g21Var.l += i8;
                                HashMap hashMap = h21Var2.f;
                                if (hashMap != null) {
                                    q21Var2.I = hashMap;
                                    q21Var2.v(g21Var, hashMap);
                                }
                                q21Var2.i(g21Var, h);
                                break;
                            } else {
                                gc4 k = q21Var2.k();
                                double max = h - Math.max(g21Var.f, q21Var2.w);
                                if (g21Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                q21Var2.x(g21Var.b, i8);
                                q21Var2.w = h;
                                q21Var2.x = g21Var.b;
                                q21Var2.j();
                                q21Var2.w();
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
                if (mediaController.d1 == i4 && (u17Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    u17Var.h = messages_messages.next_rate;
                    at7.b0(i3).r1(messages_messages.users, messages_messages.chats, true, true);
                    kq7.w1(i3).q4(messages_messages.users, false);
                    kq7.w1(i3).j4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        vh7 vh7Var = new vh7(i3, messages_messages.messages.get(i10), false, true);
                        if (!vh7Var.e5() && !hashMap2.containsKey(Integer.valueOf(vh7Var.i1()))) {
                            arrayList3.add(0, vh7Var);
                            hashMap2.put(Integer.valueOf(vh7Var.i1()), vh7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (pxa.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        e38.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                ix9 ix9Var = (ix9) obj2;
                qpd qpdVar = (qpd) obj;
                ww9 ww9Var = ((tw9) obj3).a;
                if (ix9Var.length() >= i4 && ix9Var.getSelectionStart() != ix9Var.getSelectionEnd() && qpdVar.i0(ww9Var, 0, i3, i4)) {
                    ww9Var.n = true;
                    ix9Var.setSelection(i4);
                    ww9Var.n = false;
                    break;
                }
                break;
            case 4:
                ix9 ix9Var2 = (ix9) obj2;
                qpd qpdVar2 = (qpd) obj;
                u2a u2aVar = (u2a) ((c89) obj3).b;
                if (ix9Var2.length() >= i4 && ix9Var2.getSelectionStart() != ix9Var2.getSelectionEnd()) {
                    if (qpdVar2.w()) {
                        u2aVar.x = true;
                        ix9Var2.setSelection(i4);
                        u2aVar.x = false;
                        break;
                    } else if (qpdVar2.i0(u2aVar, 0, i3, i4)) {
                        u2aVar.x = true;
                        ix9Var2.setSelection(i4);
                        u2aVar.x = false;
                        break;
                    }
                }
                break;
            case 5:
                ix9 ix9Var3 = (ix9) obj2;
                qpd qpdVar3 = (qpd) obj;
                c3a c3aVar = (c3a) ((kc5) obj3).b;
                if (ix9Var3.length() >= i4 && ix9Var3.getSelectionStart() != ix9Var3.getSelectionEnd() && qpdVar3.i0(c3aVar, 0, i3, i4)) {
                    c3aVar.K = true;
                    ix9Var3.setSelection(i4);
                    c3aVar.K = false;
                    break;
                }
                break;
            case 6:
                ix9 ix9Var4 = (ix9) obj2;
                qpd qpdVar4 = (qpd) obj;
                p3a p3aVar = ((k3a) obj3).a;
                if (ix9Var4.length() >= i4 && ix9Var4.getSelectionStart() != ix9Var4.getSelectionEnd()) {
                    if (qpdVar4.w()) {
                        p3aVar.J = true;
                        ix9Var4.setSelection(i4);
                        p3aVar.J = false;
                        break;
                    } else if (qpdVar4.i0(p3aVar, 0, i3, i4)) {
                        p3aVar.J = true;
                        ix9Var4.setSelection(i4);
                        p3aVar.J = false;
                        break;
                    }
                }
                break;
            case 7:
                ix9 ix9Var5 = (ix9) obj2;
                qpd qpdVar5 = (qpd) obj;
                p3a p3aVar2 = ((l3a) obj3).a;
                if (ix9Var5.length() >= i4 && ix9Var5.getSelectionStart() != ix9Var5.getSelectionEnd()) {
                    if (qpdVar5.w()) {
                        p3aVar2.n = true;
                        ix9Var5.setSelection(i4);
                        p3aVar2.n = false;
                        break;
                    } else if (qpdVar5.i0(p3aVar2, 1, i3, i4)) {
                        p3aVar2.n = true;
                        ix9Var5.setSelection(i4);
                        p3aVar2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                hda hdaVar = (hda) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                hdaVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    an.h3(new tk7((Object) hdaVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) hdaVar.L, (byte) 25));
                    break;
                } else {
                    String S0 = qo6.D0().S0(lowerCase, true, false);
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
                            if (hdaVar.K == null) {
                                hdaVar.K = new ArrayList();
                                ArrayList arrayList8 = b03.r(i3).e0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    yz2 yz2Var = (yz2) obj4;
                                    gda gdaVar = new gda();
                                    gdaVar.b = yz2Var;
                                    gdaVar.a = (yz2Var.i + " " + yz2Var.j).toLowerCase();
                                    (yz2Var.j + " " + yz2Var.i).toLowerCase();
                                    hdaVar.K.add(gdaVar);
                                }
                            }
                            for (int i15 = 0; i15 < hdaVar.K.size(); i15++) {
                                gda gdaVar2 = (gda) hdaVar.K.get(i15);
                                if ((S0 != null && (gdaVar2.a.toLowerCase().contains(S0) || gdaVar2.a.toLowerCase().contains(S0))) || gdaVar2.a.toLowerCase().contains(lowerCase) || gdaVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(gdaVar2.b);
                                }
                            }
                            an.h3(new tk7((Object) hdaVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            TLRPC.User b22 = kq7.w1(i3).b2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                            if (hdaVar.w || !b22.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = b03.m(0, b22.first_name, b22.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = qo6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (zfe.B(b22)) {
                                    strArr3[2] = qo6.M0(2131745828, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = qo6.M0(2131745463, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || de9.s(" ", str3, str4))) {
                                                z2 = true;
                                                String p = zfe.p(b22);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(an.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(an.s0("@" + zfe.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                }
                                            }
                                        }
                                        String p2 = zfe.p(b22);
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
                eva.g(i4, (TLRPC.User) obj3, document, i3, new xua((pw0) obj, document, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                pu9 pu9Var = (pu9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    if (!tL_payments_savedStarGifts.gifts.isEmpty()) {
                        pu9Var.a(tL_payments_savedStarGifts.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    an.i3(new us1((Object) str5, this.d, (Object) pu9Var, i18, (byte) 12), geb.E3[i18]);
                    break;
                } else {
                    pu9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(uge.d(i19, str7))) {
                    o2d o2dVar = new o2d();
                    g4c g4cVar = new g4c();
                    g4cVar.username = str7;
                    o2dVar.collectible = g4cVar;
                    ConnectionsManager.getInstance(i19).sendRequest(o2dVar, new mr3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    uge.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ a21(q21 q21Var, int i, Object obj, int i2, h21 h21Var, byte b) {
        this.a = b;
        this.b = q21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = h21Var;
    }

    public /* synthetic */ a21(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ a21(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ a21(TLObject tLObject, pu9 pu9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = pu9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
