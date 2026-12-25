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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class e21 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ e21(int i, TLRPC.User user, TLRPC.Document document, int i2, tw0 tw0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = tw0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01fd A[LOOP:1: B:54:0x0193->B:73:0x01fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01c4 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        m17 m17Var;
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
                u21 u21Var = (u21) obj3;
                p21 p21Var = (p21) obj2;
                l21 l21Var = (l21) obj;
                byte b2 = l21Var.a;
                ArrayList arrayList = u21Var.P;
                j21 j21Var = u21Var.a;
                if (i4 == u21Var.b) {
                    int i5 = p21Var.g;
                    q21 q21Var = p21Var.a;
                    if (i5 == i3 && p21Var.e != null && arrayList.contains(p21Var)) {
                        p21Var.e = null;
                        u21Var.v--;
                        if (b2 == 1) {
                            u21Var.A(p21Var.h, j21Var.h(), p21Var.i);
                            p21Var.f = j21Var.j(new a30(u21Var, p21Var, (byte) 27), 100L);
                            break;
                        } else {
                            arrayList.remove(p21Var);
                            if (b2 == 0) {
                                u21Var.x(p21Var.d, l21Var.c);
                                t21 t21Var = new t21(p21Var.b, p21Var.c, p21Var.d, l21Var.b, l21Var.c);
                                ArrayList arrayList2 = q21Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((t21) arrayList2.get(i6)).a.equals(p21Var.b)) {
                                        arrayList2.set(i6, t21Var);
                                    }
                                }
                                q21 q21Var2 = new q21(q21Var.a, 0, null, 0, q21Var.e);
                                q21Var2.f.add(t21Var);
                                j21Var.c(q21Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                u21 u21Var2 = (u21) obj3;
                k21 k21Var = (k21) obj2;
                l21 l21Var2 = (l21) obj;
                if (i4 == u21Var2.b) {
                    int i7 = k21Var.e;
                    long j = k21Var.a;
                    if (i7 == i3 && u21Var2.d.get(Long.valueOf(j)) == k21Var && k21Var.c != null) {
                        boolean z = u21Var2.F;
                        j21 j21Var2 = u21Var2.a;
                        long h = j21Var2.h();
                        k21Var.c = null;
                        u21Var2.v--;
                        byte b3 = l21Var2.a;
                        int i8 = l21Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        j21Var2.a("rejoin needed at " + j);
                                        u21Var2.e(false);
                                        u21Var2.c = (byte) 3;
                                        u21Var2.o = h;
                                        j21Var2.f();
                                        break;
                                    }
                                } else {
                                    u21Var2.A(k21Var.f, h, k21Var.g);
                                    j21Var2.a("resync at " + j);
                                    if (z) {
                                        u21Var2.z(l21Var2.d);
                                        break;
                                    } else {
                                        u21Var2.e(false);
                                        u21.d(u21Var2.l);
                                        u21Var2.l = null;
                                        u21Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                u21Var2.A(k21Var.f, h, k21Var.g);
                                k21Var.d = j21Var2.j(new a30(u21Var2, k21Var, (byte) 26), 100L);
                                break;
                            }
                        } else {
                            k21Var.h = l21Var2.b;
                            k21Var.i = i8;
                            k21Var.j = l21Var2.e;
                            if (z) {
                                k21Var.l += i8;
                                HashMap hashMap = l21Var2.f;
                                if (hashMap != null) {
                                    u21Var2.I = hashMap;
                                    u21Var2.v(k21Var, hashMap);
                                }
                                u21Var2.i(k21Var, h);
                                break;
                            } else {
                                lc4 k = u21Var2.k();
                                double max = h - Math.max(k21Var.f, u21Var2.w);
                                if (k21Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                u21Var2.x(k21Var.b, i8);
                                u21Var2.w = h;
                                u21Var2.x = k21Var.b;
                                u21Var2.j();
                                u21Var2.w();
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
                if (mediaController.d1 == i4 && (m17Var = mediaController.G0) != null && mediaController.y0 != null && tL_error == null) {
                    mediaController.b1 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    m17Var.h = messages_messages.next_rate;
                    qs7.a0(i3).q1(messages_messages.users, messages_messages.chats, true, true);
                    cq7.w1(i3).p4(messages_messages.users, false);
                    cq7.w1(i3).i4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        qh7 qh7Var = new qh7(i3, messages_messages.messages.get(i10), false, true);
                        if (!qh7Var.e5() && !hashMap2.containsKey(Integer.valueOf(qh7Var.i1()))) {
                            arrayList3.add(0, qh7Var);
                            hashMap2.put(Integer.valueOf(qh7Var.i1()), qh7Var);
                            i9++;
                        }
                    }
                    mediaController.s0();
                    mediaController.b1 = false;
                    mediaController.G0.g = arrayList3.size() == mediaController.G0.f;
                    if (xwa.J0) {
                        mediaController.a();
                    }
                    if (i9 != 0) {
                        v28.f(mediaController.y0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                pw9 pw9Var = (pw9) obj2;
                f5c f5cVar = (f5c) obj;
                dw9 dw9Var = ((aw9) obj3).a;
                if (pw9Var.length() >= i4 && pw9Var.getSelectionStart() != pw9Var.getSelectionEnd() && f5cVar.i0(dw9Var, 0, i3, i4)) {
                    dw9Var.n = true;
                    pw9Var.setSelection(i4);
                    dw9Var.n = false;
                    break;
                }
                break;
            case 4:
                pw9 pw9Var2 = (pw9) obj2;
                f5c f5cVar2 = (f5c) obj;
                a2a a2aVar = (a2a) ((dv8) obj3).b;
                if (pw9Var2.length() >= i4 && pw9Var2.getSelectionStart() != pw9Var2.getSelectionEnd()) {
                    if (f5cVar2.w()) {
                        a2aVar.x = true;
                        pw9Var2.setSelection(i4);
                        a2aVar.x = false;
                        break;
                    } else if (f5cVar2.i0(a2aVar, 0, i3, i4)) {
                        a2aVar.x = true;
                        pw9Var2.setSelection(i4);
                        a2aVar.x = false;
                        break;
                    }
                }
                break;
            case 5:
                pw9 pw9Var3 = (pw9) obj2;
                f5c f5cVar3 = (f5c) obj;
                i2a i2aVar = (i2a) ((ef9) obj3).b;
                if (pw9Var3.length() >= i4 && pw9Var3.getSelectionStart() != pw9Var3.getSelectionEnd() && f5cVar3.i0(i2aVar, 0, i3, i4)) {
                    i2aVar.K = true;
                    pw9Var3.setSelection(i4);
                    i2aVar.K = false;
                    break;
                }
                break;
            case 6:
                pw9 pw9Var4 = (pw9) obj2;
                f5c f5cVar4 = (f5c) obj;
                v2a v2aVar = ((q2a) obj3).a;
                if (pw9Var4.length() >= i4 && pw9Var4.getSelectionStart() != pw9Var4.getSelectionEnd()) {
                    if (f5cVar4.w()) {
                        v2aVar.J = true;
                        pw9Var4.setSelection(i4);
                        v2aVar.J = false;
                        break;
                    } else if (f5cVar4.i0(v2aVar, 0, i3, i4)) {
                        v2aVar.J = true;
                        pw9Var4.setSelection(i4);
                        v2aVar.J = false;
                        break;
                    }
                }
                break;
            case 7:
                pw9 pw9Var5 = (pw9) obj2;
                f5c f5cVar5 = (f5c) obj;
                v2a v2aVar2 = ((r2a) obj3).a;
                if (pw9Var5.length() >= i4 && pw9Var5.getSelectionStart() != pw9Var5.getSelectionEnd()) {
                    if (f5cVar5.w()) {
                        v2aVar2.n = true;
                        pw9Var5.setSelection(i4);
                        v2aVar2.n = false;
                        break;
                    } else if (f5cVar5.i0(v2aVar2, 1, i3, i4)) {
                        v2aVar2.n = true;
                        pw9Var5.setSelection(i4);
                        v2aVar2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                ez2 ez2Var = (ez2) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ez2Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    cn.g3(new pk7((Object) ez2Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) ez2Var.L, (byte) 25));
                    break;
                } else {
                    String S0 = uo6.D0().S0(lowerCase, true, false);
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
                            if (ez2Var.K == null) {
                                ez2Var.K = new ArrayList();
                                ArrayList arrayList8 = h03.r(i3).e0;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj4 = arrayList8.get(i14);
                                    i14++;
                                    e03 e03Var = (e03) obj4;
                                    oca ocaVar = new oca();
                                    ocaVar.b = e03Var;
                                    ocaVar.a = (e03Var.i + " " + e03Var.j).toLowerCase();
                                    (e03Var.j + " " + e03Var.i).toLowerCase();
                                    ez2Var.K.add(ocaVar);
                                }
                            }
                            for (int i15 = 0; i15 < ez2Var.K.size(); i15++) {
                                oca ocaVar2 = (oca) ez2Var.K.get(i15);
                                if ((S0 != null && (ocaVar2.a.toLowerCase().contains(S0) || ocaVar2.a.toLowerCase().contains(S0))) || ocaVar2.a.toLowerCase().contains(lowerCase) || ocaVar2.a.toLowerCase().contains(lowerCase)) {
                                    arrayList7.add(ocaVar2.b);
                                }
                            }
                            cn.g3(new pk7((Object) ez2Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                            break;
                        } else {
                            ArrayList arrayList9 = arrayList4;
                            TLRPC.User b22 = cq7.w1(i3).b2(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                            if (ez2Var.w || !b22.self) {
                                String[] strArr3 = new String[i2];
                                strArr3[0] = h03.m(0, b22.first_name, b22.last_name).toLowerCase();
                                strArr = strArr2;
                                String S02 = uo6.D0().S0(strArr3[0], true, false);
                                strArr3[1] = S02;
                                if (strArr3[0].equals(S02)) {
                                    strArr3[1] = str2;
                                }
                                if (lvc.B(b22)) {
                                    strArr3[2] = uo6.M0(2131745828, str2).toLowerCase();
                                } else if (b22.self) {
                                    strArr3[2] = uo6.M0(2131745463, str2).toLowerCase();
                                }
                                boolean z2 = false;
                                int i16 = 0;
                                while (true) {
                                    if (i16 < i12) {
                                        String str3 = strArr[i16];
                                        i = i12;
                                        for (int i17 = 0; i17 < 3; i17++) {
                                            String str4 = strArr3[i17];
                                            if (str4 != null && (str4.startsWith(str3) || hd9.s(" ", str3, str4))) {
                                                z2 = true;
                                                String p = lvc.p(b22);
                                                if (!z2 && p != null && p.startsWith(str3)) {
                                                    z2 = 2;
                                                }
                                                if (z2) {
                                                    i16++;
                                                    i12 = i;
                                                } else {
                                                    if (z2) {
                                                        arrayList6.add(cn.s0(b22.first_name, b22.last_name, str3));
                                                    } else {
                                                        arrayList6.add(cn.s0("@" + lvc.p(b22), null, "@" + str3));
                                                    }
                                                    arrayList5.add(b22);
                                                }
                                            }
                                        }
                                        String p2 = lvc.p(b22);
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
                mua.g(i4, (TLRPC.User) obj3, document, i3, new fua((tw0) obj, document, (byte) 0));
                break;
            case 10:
                TLObject tLObject2 = (TLObject) obj3;
                ut9 ut9Var = (ut9) obj2;
                String str5 = (String) obj;
                if (tLObject2 instanceof TL_stars.TL_payments_savedStarGifts) {
                    TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject2;
                    if (!tL_payments_savedStarGifts.gifts.isEmpty()) {
                        ut9Var.a(tL_payments_savedStarGifts.gifts.get(0));
                        break;
                    }
                }
                int i18 = i4 + 1;
                if (i18 < 6) {
                    cn.h3(new ys1((Object) str5, this.d, (Object) ut9Var, i18, (byte) 12), ndb.E3[i18]);
                    break;
                } else {
                    ut9Var.a(null);
                    break;
                }
            default:
                String str6 = (String) obj3;
                String str7 = (String) obj2;
                Runnable[] runnableArr = (Runnable[]) obj;
                int i19 = this.c;
                if (str6.equals(gwc.d(i19, str7))) {
                    TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
                    TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
                    tL_inputCollectibleUsername.username = str7;
                    tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
                    ConnectionsManager.getInstance(i19).sendRequest(tLMethod_fragment_getCollectibleInfo, new rr3(str6, runnableArr, i19, str7, this.d));
                    break;
                } else {
                    gwc.a.remove(str6);
                    break;
                }
        }
    }

    public /* synthetic */ e21(u21 u21Var, int i, Object obj, int i2, l21 l21Var, byte b) {
        this.a = b;
        this.b = u21Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = l21Var;
    }

    public /* synthetic */ e21(Object obj, int i, Object obj2, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = i;
        this.f = obj2;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ e21(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ e21(TLObject tLObject, ut9 ut9Var, int i, int i2, String str) {
        this.a = (byte) 10;
        this.b = tLObject;
        this.f = ut9Var;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
