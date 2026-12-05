// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        xs6 xs6Var;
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
                                l01Var.c(s01Var2);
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
                                        l01Var2.a("rejoin needed at " + j);
                                        w01Var2.e(false);
                                        w01Var2.c = (byte) 3;
                                        w01Var2.o = h;
                                        l01Var2.f();
                                        break;
                                    }
                                } else {
                                    w01Var2.A(m01Var.f, h, m01Var.g);
                                    l01Var2.a("resync at " + j);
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
                                m74 k = w01Var2.k();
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
                if (mediaController.a1 == i3 && (xs6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    xs6Var.h = messages_messages.next_rate;
                    ak7.a0(i4).o1(messages_messages.users, messages_messages.chats, true, true);
                    kh7.s1(i4).k4(messages_messages.users, false);
                    kh7.s1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        e97 e97Var = new e97(i4, messages_messages.messages.get(i10), false, true);
                        if (!e97Var.S4() && !hashMap2.containsKey(Integer.valueOf(e97Var.f1()))) {
                            arrayList3.add(0, e97Var);
                            hashMap2.put(Integer.valueOf(e97Var.f1()), e97Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (tla.I0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        rt7.f(mediaController.v0.K1).k(77, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                tm9 tm9Var = (tm9) obj2;
                mtb mtbVar = (mtb) obj;
                hm9 hm9Var = ((em9) obj3).a;
                if (tm9Var.length() >= i3 && tm9Var.getSelectionStart() != tm9Var.getSelectionEnd() && mtbVar.i0(hm9Var, 0, i4, i3)) {
                    hm9Var.n = true;
                    tm9Var.setSelection(i3);
                    hm9Var.n = false;
                    break;
                }
                break;
            case 4:
                tm9 tm9Var2 = (tm9) obj2;
                mtb mtbVar2 = (mtb) obj;
                ds9 ds9Var = (ds9) ((vp8) obj3).b;
                if (tm9Var2.length() >= i3 && tm9Var2.getSelectionStart() != tm9Var2.getSelectionEnd()) {
                    if (mtbVar2.w()) {
                        ds9Var.x = true;
                        tm9Var2.setSelection(i3);
                        ds9Var.x = false;
                        break;
                    } else if (mtbVar2.i0(ds9Var, 0, i4, i3)) {
                        ds9Var.x = true;
                        tm9Var2.setSelection(i3);
                        ds9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                tm9 tm9Var3 = (tm9) obj2;
                mtb mtbVar3 = (mtb) obj;
                ls9 ls9Var = (ls9) ((e59) obj3).b;
                if (tm9Var3.length() >= i3 && tm9Var3.getSelectionStart() != tm9Var3.getSelectionEnd() && mtbVar3.i0(ls9Var, 0, i4, i3)) {
                    ls9Var.H = true;
                    tm9Var3.setSelection(i3);
                    ls9Var.H = false;
                    break;
                }
                break;
            case 6:
                tm9 tm9Var4 = (tm9) obj2;
                mtb mtbVar4 = (mtb) obj;
                zs9 zs9Var = ((us9) obj3).a;
                if (tm9Var4.length() >= i3 && tm9Var4.getSelectionStart() != tm9Var4.getSelectionEnd()) {
                    if (mtbVar4.w()) {
                        zs9Var.G = true;
                        tm9Var4.setSelection(i3);
                        zs9Var.G = false;
                        break;
                    } else if (mtbVar4.i0(zs9Var, 0, i4, i3)) {
                        zs9Var.G = true;
                        tm9Var4.setSelection(i3);
                        zs9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                tm9 tm9Var5 = (tm9) obj2;
                mtb mtbVar5 = (mtb) obj;
                zs9 zs9Var2 = ((vs9) obj3).a;
                if (tm9Var5.length() >= i3 && tm9Var5.getSelectionStart() != tm9Var5.getSelectionEnd()) {
                    if (mtbVar5.w()) {
                        zs9Var2.n = true;
                        tm9Var5.setSelection(i3);
                        zs9Var2.n = false;
                        break;
                    } else if (mtbVar5.i0(zs9Var2, 1, i4, i3)) {
                        zs9Var2.n = true;
                        tm9Var5.setSelection(i3);
                        zs9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                ew2 ew2Var = (ew2) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                ew2Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    pl.e3(new zb7((Object) ew2Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) ew2Var.I, (byte) 25));
                    break;
                } else {
                    String S0 = ag6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = kh7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (ew2Var.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = ix2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = ag6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (bjc.B(X1)) {
                                strArr3[2] = ag6.M0(2131745938, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = ag6.M0(2131745573, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || io9.s(" ", str, str2))) {
                                            z2 = true;
                                            String p = bjc.p(X1);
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
                                                    arrayList6.add(pl.s0("@" + bjc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = bjc.p(X1);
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
                    if (ew2Var.H == null) {
                        ew2Var.H = new ArrayList();
                        ArrayList arrayList8 = ix2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            fx2 fx2Var = (fx2) obj4;
                            b2a b2aVar = new b2a();
                            b2aVar.b = fx2Var;
                            b2aVar.a = (fx2Var.i + " " + fx2Var.j).toLowerCase();
                            (fx2Var.j + " " + fx2Var.i).toLowerCase();
                            ew2Var.H.add(b2aVar);
                        }
                    }
                    for (int i18 = 0; i18 < ew2Var.H.size(); i18++) {
                        b2a b2aVar2 = (b2a) ew2Var.H.get(i18);
                        if ((S0 != null && (b2aVar2.a.toLowerCase().contains(S0) || b2aVar2.a.toLowerCase().contains(S0))) || b2aVar2.a.toLowerCase().contains(lowerCase) || b2aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(b2aVar2.b);
                        }
                    }
                    pl.e3(new zb7((Object) ew2Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 25));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                ija.g(i3, (TLRPC.User) obj3, document, i4, new bja((xu0) obj, document, (byte) 0));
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
