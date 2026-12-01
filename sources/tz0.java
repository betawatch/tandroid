// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tz0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ tz0(int i, TLRPC.User user, TLRPC.Document document, int i2, ku0 ku0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = ku0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tr6 tr6Var;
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
                j01 j01Var = (j01) obj3;
                e01 e01Var = (e01) obj2;
                a01 a01Var = (a01) obj;
                byte b2 = a01Var.a;
                ArrayList arrayList = j01Var.P;
                yz0 yz0Var = j01Var.a;
                if (i3 == j01Var.b) {
                    int i5 = e01Var.g;
                    f01 f01Var = e01Var.a;
                    if (i5 == i4 && e01Var.e != null && arrayList.contains(e01Var)) {
                        e01Var.e = null;
                        j01Var.v--;
                        if (b2 == 1) {
                            j01Var.A(e01Var.h, yz0Var.h(), e01Var.i);
                            e01Var.f = yz0Var.j(new j30(j01Var, e01Var, (byte) 24), 100L);
                            break;
                        } else {
                            arrayList.remove(e01Var);
                            if (b2 == 0) {
                                j01Var.x(e01Var.d, a01Var.c);
                                i01 i01Var = new i01(e01Var.b, e01Var.c, e01Var.d, a01Var.b, a01Var.c);
                                ArrayList arrayList2 = f01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((i01) arrayList2.get(i6)).a.equals(e01Var.b)) {
                                        arrayList2.set(i6, i01Var);
                                    }
                                }
                                f01 f01Var2 = new f01(f01Var.a, 0, null, 0, f01Var.e);
                                f01Var2.f.add(i01Var);
                                yz0Var.b(f01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                j01 j01Var2 = (j01) obj3;
                zz0 zz0Var = (zz0) obj2;
                a01 a01Var2 = (a01) obj;
                if (i3 == j01Var2.b) {
                    int i7 = zz0Var.e;
                    long j = zz0Var.a;
                    if (i7 == i4 && j01Var2.d.get(Long.valueOf(j)) == zz0Var && zz0Var.c != null) {
                        boolean z = j01Var2.F;
                        yz0 yz0Var2 = j01Var2.a;
                        long h = yz0Var2.h();
                        zz0Var.c = null;
                        j01Var2.v--;
                        byte b3 = a01Var2.a;
                        int i8 = a01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        yz0Var2.c("rejoin needed at " + j);
                                        j01Var2.e(false);
                                        j01Var2.c = (byte) 3;
                                        j01Var2.o = h;
                                        yz0Var2.f();
                                        break;
                                    }
                                } else {
                                    j01Var2.A(zz0Var.f, h, zz0Var.g);
                                    yz0Var2.c("resync at " + j);
                                    if (z) {
                                        j01Var2.z(a01Var2.d);
                                        break;
                                    } else {
                                        j01Var2.e(false);
                                        j01.d(j01Var2.l);
                                        j01Var2.l = null;
                                        j01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                j01Var2.A(zz0Var.f, h, zz0Var.g);
                                zz0Var.d = yz0Var2.j(new j30(j01Var2, zz0Var, (byte) 23), 100L);
                                break;
                            }
                        } else {
                            zz0Var.h = a01Var2.b;
                            zz0Var.i = i8;
                            zz0Var.j = a01Var2.e;
                            if (z) {
                                zz0Var.l += i8;
                                HashMap hashMap = a01Var2.f;
                                if (hashMap != null) {
                                    j01Var2.I = hashMap;
                                    j01Var2.v(zz0Var, hashMap);
                                }
                                j01Var2.i(zz0Var, h);
                                break;
                            } else {
                                s64 k = j01Var2.k();
                                double max = h - Math.max(zz0Var.f, j01Var2.w);
                                if (zz0Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                j01Var2.x(zz0Var.b, i8);
                                j01Var2.w = h;
                                j01Var2.x = zz0Var.b;
                                j01Var2.j();
                                j01Var2.w();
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
                if (mediaController.a1 == i3 && (tr6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    tr6Var.h = messages_messages.next_rate;
                    vi7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    fg7.s1(i4).j4(messages_messages.users, false);
                    fg7.s1(i4).c4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        a87 a87Var = new a87(i4, messages_messages.messages.get(i10), false, true);
                        if (!a87Var.R4() && !hashMap2.containsKey(Integer.valueOf(a87Var.e1()))) {
                            arrayList3.add(0, a87Var);
                            hashMap2.put(Integer.valueOf(a87Var.e1()), a87Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (vja.J0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        nr7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                wk9 wk9Var = (wk9) obj2;
                erb erbVar = (erb) obj;
                kk9 kk9Var = ((hk9) obj3).a;
                if (wk9Var.length() >= i3 && wk9Var.getSelectionStart() != wk9Var.getSelectionEnd() && erbVar.i0(kk9Var, 0, i4, i3)) {
                    kk9Var.n = true;
                    wk9Var.setSelection(i3);
                    kk9Var.n = false;
                    break;
                }
                break;
            case 4:
                wk9 wk9Var2 = (wk9) obj2;
                erb erbVar2 = (erb) obj;
                hq9 hq9Var = (hq9) ((ic9) obj3).b;
                if (wk9Var2.length() >= i3 && wk9Var2.getSelectionStart() != wk9Var2.getSelectionEnd()) {
                    if (erbVar2.w()) {
                        hq9Var.x = true;
                        wk9Var2.setSelection(i3);
                        hq9Var.x = false;
                        break;
                    } else if (erbVar2.i0(hq9Var, 0, i4, i3)) {
                        hq9Var.x = true;
                        wk9Var2.setSelection(i3);
                        hq9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                wk9 wk9Var3 = (wk9) obj2;
                erb erbVar3 = (erb) obj;
                qq9 qq9Var = (qq9) ((ac9) obj3).b;
                if (wk9Var3.length() >= i3 && wk9Var3.getSelectionStart() != wk9Var3.getSelectionEnd() && erbVar3.i0(qq9Var, 0, i4, i3)) {
                    qq9Var.H = true;
                    wk9Var3.setSelection(i3);
                    qq9Var.H = false;
                    break;
                }
                break;
            case 6:
                wk9 wk9Var4 = (wk9) obj2;
                erb erbVar4 = (erb) obj;
                dr9 dr9Var = ((yq9) obj3).a;
                if (wk9Var4.length() >= i3 && wk9Var4.getSelectionStart() != wk9Var4.getSelectionEnd()) {
                    if (erbVar4.w()) {
                        dr9Var.G = true;
                        wk9Var4.setSelection(i3);
                        dr9Var.G = false;
                        break;
                    } else if (erbVar4.i0(dr9Var, 0, i4, i3)) {
                        dr9Var.G = true;
                        wk9Var4.setSelection(i3);
                        dr9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                wk9 wk9Var5 = (wk9) obj2;
                erb erbVar5 = (erb) obj;
                dr9 dr9Var2 = ((zq9) obj3).a;
                if (wk9Var5.length() >= i3 && wk9Var5.getSelectionStart() != wk9Var5.getSelectionEnd()) {
                    if (erbVar5.w()) {
                        dr9Var2.n = true;
                        wk9Var5.setSelection(i3);
                        dr9Var2.n = false;
                        break;
                    } else if (erbVar5.i0(dr9Var2, 1, i4, i3)) {
                        dr9Var2.n = true;
                        wk9Var5.setSelection(i3);
                        dr9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                e0a e0aVar = (e0a) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                e0aVar.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    gl.d3(new va7((Object) e0aVar, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) e0aVar.I, (byte) 24));
                    break;
                } else {
                    String S0 = ve6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User X1 = fg7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (e0aVar.w || !X1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = pw2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = ve6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (ogc.B(X1)) {
                                strArr3[2] = ve6.M0(2131745985, null).toLowerCase();
                            } else if (X1.self) {
                                strArr3[2] = ve6.M0(2131745621, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || mm9.s(" ", str, str2))) {
                                            z2 = true;
                                            String p = ogc.p(X1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(gl.s0(X1.first_name, X1.last_name, str));
                                                } else {
                                                    arrayList6.add(gl.s0("@" + ogc.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = ogc.p(X1);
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
                    if (e0aVar.H == null) {
                        e0aVar.H = new ArrayList();
                        ArrayList arrayList8 = pw2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            mw2 mw2Var = (mw2) obj4;
                            d0a d0aVar = new d0a();
                            d0aVar.b = mw2Var;
                            d0aVar.a = (mw2Var.i + " " + mw2Var.j).toLowerCase();
                            (mw2Var.j + " " + mw2Var.i).toLowerCase();
                            e0aVar.H.add(d0aVar);
                        }
                    }
                    for (int i18 = 0; i18 < e0aVar.H.size(); i18++) {
                        d0a d0aVar2 = (d0a) e0aVar.H.get(i18);
                        if ((S0 != null && (d0aVar2.a.toLowerCase().contains(S0) || d0aVar2.a.toLowerCase().contains(S0))) || d0aVar2.a.toLowerCase().contains(lowerCase) || d0aVar2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(d0aVar2.b);
                        }
                    }
                    gl.d3(new va7((Object) e0aVar, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 24));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                lha.g(i3, (TLRPC.User) obj3, document, i4, new eha((ku0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ tz0(j01 j01Var, int i, Object obj, int i2, a01 a01Var, byte b) {
        this.a = b;
        this.b = j01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = a01Var;
    }

    public /* synthetic */ tz0(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ tz0(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
