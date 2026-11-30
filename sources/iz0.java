// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class iz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ iz0(int i, TLRPC.User user, TLRPC.Document document, int i2, yt0 yt0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = yt0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        vq6 vq6Var;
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
                yz0 yz0Var = (yz0) obj3;
                tz0 tz0Var = (tz0) obj2;
                pz0 pz0Var = (pz0) obj;
                byte b2 = pz0Var.a;
                ArrayList arrayList = yz0Var.P;
                nz0 nz0Var = yz0Var.a;
                if (i3 == yz0Var.b) {
                    int i5 = tz0Var.g;
                    uz0 uz0Var = tz0Var.a;
                    if (i5 == i4 && tz0Var.e != null && arrayList.contains(tz0Var)) {
                        tz0Var.e = null;
                        yz0Var.v--;
                        if (b2 == 1) {
                            yz0Var.A(tz0Var.h, nz0Var.h(), tz0Var.i);
                            tz0Var.f = nz0Var.j(new z20(yz0Var, tz0Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(tz0Var);
                            if (b2 == 0) {
                                yz0Var.x(tz0Var.d, pz0Var.c);
                                xz0 xz0Var = new xz0(tz0Var.b, tz0Var.c, tz0Var.d, pz0Var.b, pz0Var.c);
                                ArrayList arrayList2 = uz0Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((xz0) arrayList2.get(i6)).a.equals(tz0Var.b)) {
                                        arrayList2.set(i6, xz0Var);
                                    }
                                }
                                uz0 uz0Var2 = new uz0(uz0Var.a, 0, null, 0, uz0Var.e);
                                uz0Var2.f.add(xz0Var);
                                nz0Var.b(uz0Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                yz0 yz0Var2 = (yz0) obj3;
                oz0 oz0Var = (oz0) obj2;
                pz0 pz0Var2 = (pz0) obj;
                if (i3 == yz0Var2.b) {
                    int i7 = oz0Var.e;
                    long j = oz0Var.a;
                    if (i7 == i4 && yz0Var2.d.get(Long.valueOf(j)) == oz0Var && oz0Var.c != null) {
                        boolean z = yz0Var2.F;
                        nz0 nz0Var2 = yz0Var2.a;
                        long h = nz0Var2.h();
                        oz0Var.c = null;
                        yz0Var2.v--;
                        byte b3 = pz0Var2.a;
                        int i8 = pz0Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        nz0Var2.c("rejoin needed at " + j);
                                        yz0Var2.e(false);
                                        yz0Var2.c = (byte) 3;
                                        yz0Var2.o = h;
                                        nz0Var2.f();
                                        break;
                                    }
                                } else {
                                    yz0Var2.A(oz0Var.f, h, oz0Var.g);
                                    nz0Var2.c("resync at " + j);
                                    if (z) {
                                        yz0Var2.z(pz0Var2.d);
                                        break;
                                    } else {
                                        yz0Var2.e(false);
                                        yz0.d(yz0Var2.l);
                                        yz0Var2.l = null;
                                        yz0Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                yz0Var2.A(oz0Var.f, h, oz0Var.g);
                                oz0Var.d = nz0Var2.j(new z20(yz0Var2, oz0Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            oz0Var.h = pz0Var2.b;
                            oz0Var.i = i8;
                            oz0Var.j = pz0Var2.e;
                            if (z) {
                                oz0Var.l += i8;
                                HashMap hashMap = pz0Var2.f;
                                if (hashMap != null) {
                                    yz0Var2.I = hashMap;
                                    yz0Var2.v(oz0Var, hashMap);
                                }
                                yz0Var2.i(oz0Var, h);
                                break;
                            } else {
                                w54 k = yz0Var2.k();
                                double max = h - Math.max(oz0Var.f, yz0Var2.w);
                                if (oz0Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                yz0Var2.x(oz0Var.b, i8);
                                yz0Var2.w = h;
                                yz0Var2.x = oz0Var.b;
                                yz0Var2.j();
                                yz0Var2.w();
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
                if (mediaController.a1 == i3 && (vq6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    vq6Var.h = messages_messages.next_rate;
                    uh7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    ef7.s1(i4).j4(messages_messages.users, false);
                    ef7.s1(i4).c4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        a77 a77Var = new a77(i4, messages_messages.messages.get(i10), false, true);
                        if (!a77Var.R4() && !hashMap2.containsKey(Integer.valueOf(a77Var.e1()))) {
                            arrayList3.add(0, a77Var);
                            hashMap2.put(Integer.valueOf(a77Var.e1()), a77Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (qia.J0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        lq7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                tj9 tj9Var = (tj9) obj2;
                ypb ypbVar = (ypb) obj;
                hj9 hj9Var = ((ej9) obj3).a;
                if (tj9Var.length() >= i3 && tj9Var.getSelectionStart() != tj9Var.getSelectionEnd() && ypbVar.i0(hj9Var, 0, i4, i3)) {
                    hj9Var.n = true;
                    tj9Var.setSelection(i3);
                    hj9Var.n = false;
                    break;
                }
                break;
            case 4:
                tj9 tj9Var2 = (tj9) obj2;
                ypb ypbVar2 = (ypb) obj;
                ep9 ep9Var = (ep9) ((es8) obj3).b;
                if (tj9Var2.length() >= i3 && tj9Var2.getSelectionStart() != tj9Var2.getSelectionEnd()) {
                    if (ypbVar2.w()) {
                        ep9Var.x = true;
                        tj9Var2.setSelection(i3);
                        ep9Var.x = false;
                        break;
                    } else if (ypbVar2.i0(ep9Var, 0, i4, i3)) {
                        ep9Var.x = true;
                        tj9Var2.setSelection(i3);
                        ep9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                tj9 tj9Var3 = (tj9) obj2;
                ypb ypbVar3 = (ypb) obj;
                np9 np9Var = (np9) ((eb9) obj3).b;
                if (tj9Var3.length() >= i3 && tj9Var3.getSelectionStart() != tj9Var3.getSelectionEnd() && ypbVar3.i0(np9Var, 0, i4, i3)) {
                    np9Var.H = true;
                    tj9Var3.setSelection(i3);
                    np9Var.H = false;
                    break;
                }
                break;
            case 6:
                tj9 tj9Var4 = (tj9) obj2;
                ypb ypbVar4 = (ypb) obj;
                aq9 aq9Var = ((vp9) obj3).a;
                if (tj9Var4.length() >= i3 && tj9Var4.getSelectionStart() != tj9Var4.getSelectionEnd()) {
                    if (ypbVar4.w()) {
                        aq9Var.G = true;
                        tj9Var4.setSelection(i3);
                        aq9Var.G = false;
                        break;
                    } else if (ypbVar4.i0(aq9Var, 0, i4, i3)) {
                        aq9Var.G = true;
                        tj9Var4.setSelection(i3);
                        aq9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                tj9 tj9Var5 = (tj9) obj2;
                ypb ypbVar5 = (ypb) obj;
                aq9 aq9Var2 = ((wp9) obj3).a;
                if (tj9Var5.length() >= i3 && tj9Var5.getSelectionStart() != tj9Var5.getSelectionEnd()) {
                    if (ypbVar5.w()) {
                        aq9Var2.n = true;
                        tj9Var5.setSelection(i3);
                        aq9Var2.n = false;
                        break;
                    } else if (ypbVar5.i0(aq9Var2, 1, i4, i3)) {
                        aq9Var2.n = true;
                        tj9Var5.setSelection(i3);
                        aq9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                cz9 cz9Var = (cz9) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                cz9Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    hl.d3(new u97((Object) cz9Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) cz9Var.I, (byte) 24));
                    break;
                } else {
                    String S0 = xd6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = ef7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (cz9Var.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = wv2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = xd6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (jfc.B(X1)) {
                                strArr3[2] = xd6.M0(2131745985, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = xd6.M0(2131745621, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || jl9.s(" ", str, str2))) {
                                            z2 = true;
                                            String p = jfc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(hl.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(hl.s0("@" + jfc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = jfc.p(X1);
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
                    if (cz9Var.H == null) {
                        cz9Var.H = new ArrayList();
                        ArrayList arrayList8 = wv2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            tv2 tv2Var = (tv2) obj4;
                            bz9 bz9Var = new bz9();
                            bz9Var.b = tv2Var;
                            bz9Var.a = (tv2Var.i + " " + tv2Var.j).toLowerCase();
                            (tv2Var.j + " " + tv2Var.i).toLowerCase();
                            cz9Var.H.add(bz9Var);
                        }
                    }
                    for (int i18 = 0; i18 < cz9Var.H.size(); i18++) {
                        bz9 bz9Var2 = (bz9) cz9Var.H.get(i18);
                        if ((S0 != null && (bz9Var2.a.toLowerCase().contains(S0) || bz9Var2.a.toLowerCase().contains(S0))) || bz9Var2.a.toLowerCase().contains(lowerCase) || bz9Var2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(bz9Var2.b);
                        }
                    }
                    hl.d3(new u97((Object) cz9Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 24));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                hga.g(i3, (TLRPC.User) obj3, document, i4, new aga((yt0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ iz0(yz0 yz0Var, int i, Object obj, int i2, pz0 pz0Var, byte b) {
        this.a = b;
        this.b = yz0Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = pz0Var;
    }

    public /* synthetic */ iz0(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ iz0(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
