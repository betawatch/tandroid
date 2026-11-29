// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class h01 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h01(int i, TLRPC.User user, TLRPC.Document document, int i2, yu0 yu0Var) {
        this.a = (byte) 9;
        this.c = i;
        this.b = user;
        this.f = document;
        this.d = i2;
        this.e = yu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x017f A[LOOP:1: B:36:0x0115->B:55:0x017f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0146 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        mq6 mq6Var;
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
                x01 x01Var = (x01) obj3;
                s01 s01Var = (s01) obj2;
                o01 o01Var = (o01) obj;
                byte b2 = o01Var.a;
                ArrayList arrayList = x01Var.P;
                m01 m01Var = x01Var.a;
                if (i3 == x01Var.b) {
                    int i5 = s01Var.g;
                    t01 t01Var = s01Var.a;
                    if (i5 == i4 && s01Var.e != null && arrayList.contains(s01Var)) {
                        s01Var.e = null;
                        x01Var.v--;
                        if (b2 == 1) {
                            x01Var.A(s01Var.h, m01Var.h(), s01Var.i);
                            s01Var.f = m01Var.j(new x30(x01Var, s01Var, (byte) 25), 100L);
                            break;
                        } else {
                            arrayList.remove(s01Var);
                            if (b2 == 0) {
                                x01Var.x(s01Var.d, o01Var.c);
                                w01 w01Var = new w01(s01Var.b, s01Var.c, s01Var.d, o01Var.b, o01Var.c);
                                ArrayList arrayList2 = t01Var.f;
                                for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                                    if (((w01) arrayList2.get(i6)).a.equals(s01Var.b)) {
                                        arrayList2.set(i6, w01Var);
                                    }
                                }
                                t01 t01Var2 = new t01(t01Var.a, 0, null, 0, t01Var.e);
                                t01Var2.f.add(w01Var);
                                m01Var.b(t01Var2);
                                break;
                            }
                        }
                    }
                }
                break;
            case 1:
                x01 x01Var2 = (x01) obj3;
                n01 n01Var = (n01) obj2;
                o01 o01Var2 = (o01) obj;
                if (i3 == x01Var2.b) {
                    int i7 = n01Var.e;
                    long j = n01Var.a;
                    if (i7 == i4 && x01Var2.d.get(Long.valueOf(j)) == n01Var && n01Var.c != null) {
                        boolean z = x01Var2.F;
                        m01 m01Var2 = x01Var2.a;
                        long h = m01Var2.h();
                        n01Var.c = null;
                        x01Var2.v--;
                        byte b3 = o01Var2.a;
                        int i8 = o01Var2.c;
                        if (b3 != 0) {
                            if (b3 != 1) {
                                if (b3 != 2) {
                                    if (b3 == 3) {
                                        m01Var2.c("rejoin needed at " + j);
                                        x01Var2.e(false);
                                        x01Var2.c = (byte) 3;
                                        x01Var2.o = h;
                                        m01Var2.f();
                                        break;
                                    }
                                } else {
                                    x01Var2.A(n01Var.f, h, n01Var.g);
                                    m01Var2.c("resync at " + j);
                                    if (z) {
                                        x01Var2.z(o01Var2.d);
                                        break;
                                    } else {
                                        x01Var2.e(false);
                                        x01.d(x01Var2.l);
                                        x01Var2.l = null;
                                        x01Var2.y();
                                        break;
                                    }
                                }
                            } else {
                                x01Var2.A(n01Var.f, h, n01Var.g);
                                n01Var.d = m01Var2.j(new x30(x01Var2, n01Var, (byte) 24), 100L);
                                break;
                            }
                        } else {
                            n01Var.h = o01Var2.b;
                            n01Var.i = i8;
                            n01Var.j = o01Var2.e;
                            if (z) {
                                n01Var.l += i8;
                                HashMap hashMap = o01Var2.f;
                                if (hashMap != null) {
                                    x01Var2.I = hashMap;
                                    x01Var2.v(n01Var, hashMap);
                                }
                                x01Var2.i(n01Var, h);
                                break;
                            } else {
                                p64 k = x01Var2.k();
                                double max = h - Math.max(n01Var.f, x01Var2.w);
                                if (n01Var.g) {
                                    max -= k.b();
                                }
                                k.c(max, i8);
                                x01Var2.x(n01Var.b, i8);
                                x01Var2.w = h;
                                x01Var2.x = n01Var.b;
                                x01Var2.j();
                                x01Var2.w();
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
                if (mediaController.a1 == i3 && (mq6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    mq6Var.h = messages_messages.next_rate;
                    nh7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    ye7.t1(i4).k4(messages_messages.users, false);
                    ye7.t1(i4).d4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        s67 s67Var = new s67(i4, messages_messages.messages.get(i10), false, true);
                        if (!s67Var.R4() && !hashMap2.containsKey(Integer.valueOf(s67Var.e1()))) {
                            arrayList3.add(0, s67Var);
                            hashMap2.put(Integer.valueOf(s67Var.e1()), s67Var);
                            i9++;
                        }
                    }
                    mediaController.x0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (rha.J0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        op7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                vi9 vi9Var = (vi9) obj2;
                cpb cpbVar = (cpb) obj;
                ji9 ji9Var = ((gi9) obj3).a;
                if (vi9Var.length() >= i3 && vi9Var.getSelectionStart() != vi9Var.getSelectionEnd() && cpbVar.i0(ji9Var, 0, i4, i3)) {
                    ji9Var.n = true;
                    vi9Var.setSelection(i3);
                    ji9Var.n = false;
                    break;
                }
                break;
            case 4:
                vi9 vi9Var2 = (vi9) obj2;
                cpb cpbVar2 = (cpb) obj;
                ho9 ho9Var = (ho9) ((dr8) obj3).b;
                if (vi9Var2.length() >= i3 && vi9Var2.getSelectionStart() != vi9Var2.getSelectionEnd()) {
                    if (cpbVar2.w()) {
                        ho9Var.x = true;
                        vi9Var2.setSelection(i3);
                        ho9Var.x = false;
                        break;
                    } else if (cpbVar2.i0(ho9Var, 0, i4, i3)) {
                        ho9Var.x = true;
                        vi9Var2.setSelection(i3);
                        ho9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                vi9 vi9Var3 = (vi9) obj2;
                cpb cpbVar3 = (cpb) obj;
                po9 po9Var = (po9) ((ha9) obj3).b;
                if (vi9Var3.length() >= i3 && vi9Var3.getSelectionStart() != vi9Var3.getSelectionEnd() && cpbVar3.i0(po9Var, 0, i4, i3)) {
                    po9Var.H = true;
                    vi9Var3.setSelection(i3);
                    po9Var.H = false;
                    break;
                }
                break;
            case 6:
                vi9 vi9Var4 = (vi9) obj2;
                cpb cpbVar4 = (cpb) obj;
                cp9 cp9Var = ((xo9) obj3).a;
                if (vi9Var4.length() >= i3 && vi9Var4.getSelectionStart() != vi9Var4.getSelectionEnd()) {
                    if (cpbVar4.w()) {
                        cp9Var.G = true;
                        vi9Var4.setSelection(i3);
                        cp9Var.G = false;
                        break;
                    } else if (cpbVar4.i0(cp9Var, 0, i4, i3)) {
                        cp9Var.G = true;
                        vi9Var4.setSelection(i3);
                        cp9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                vi9 vi9Var5 = (vi9) obj2;
                cpb cpbVar5 = (cpb) obj;
                cp9 cp9Var2 = ((yo9) obj3).a;
                if (vi9Var5.length() >= i3 && vi9Var5.getSelectionStart() != vi9Var5.getSelectionEnd()) {
                    if (cpbVar5.w()) {
                        cp9Var2.n = true;
                        vi9Var5.setSelection(i3);
                        cp9Var2.n = false;
                        break;
                    } else if (cpbVar5.i0(cp9Var2, 1, i4, i3)) {
                        cp9Var2.n = true;
                        vi9Var5.setSelection(i3);
                        cp9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                dy9 dy9Var = (dy9) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                dy9Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    hm.c3(new o97((Object) dy9Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) dy9Var.I, (byte) 24));
                    break;
                } else {
                    String S0 = nd6.D0().S0(lowerCase, true, false);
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
                        TLRPC.User Y1 = ye7.t1(i4).Y1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (dy9Var.w || !Y1.self) {
                            String[] strArr3 = new String[i2];
                            strArr3[0] = rw2.m(0, Y1.first_name, Y1.last_name).toLowerCase();
                            strArr = strArr2;
                            String S02 = nd6.D0().S0(strArr3[0], true, false);
                            strArr3[1] = S02;
                            if (strArr3[0].equals(S02)) {
                                strArr3[1] = null;
                            }
                            if (nec.B(Y1)) {
                                strArr3[2] = nd6.M0(2131745961, null).toLowerCase();
                            } else if (Y1.self) {
                                strArr3[2] = nd6.M0(2131745597, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr3[i16];
                                        if (str2 != null && (str2.startsWith(str) || mk9.t(" ", str, str2))) {
                                            z2 = true;
                                            String p = nec.p(Y1);
                                            if (!z2 && p != null && p.startsWith(str)) {
                                                z2 = 2;
                                            }
                                            if (z2) {
                                                i15++;
                                                i12 = i;
                                            } else {
                                                if (z2) {
                                                    arrayList6.add(hm.r0(Y1.first_name, Y1.last_name, str));
                                                } else {
                                                    arrayList6.add(hm.r0("@" + nec.p(Y1), null, "@" + str));
                                                }
                                                arrayList5.add(Y1);
                                            }
                                        }
                                    }
                                    String p2 = nec.p(Y1);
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
                    if (dy9Var.H == null) {
                        dy9Var.H = new ArrayList();
                        ArrayList arrayList8 = rw2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            ow2 ow2Var = (ow2) obj4;
                            cy9 cy9Var = new cy9();
                            cy9Var.b = ow2Var;
                            cy9Var.a = (ow2Var.i + " " + ow2Var.j).toLowerCase();
                            (ow2Var.j + " " + ow2Var.i).toLowerCase();
                            dy9Var.H.add(cy9Var);
                        }
                    }
                    for (int i18 = 0; i18 < dy9Var.H.size(); i18++) {
                        cy9 cy9Var2 = (cy9) dy9Var.H.get(i18);
                        if ((S0 != null && (cy9Var2.a.toLowerCase().contains(S0) || cy9Var2.a.toLowerCase().contains(S0))) || cy9Var2.a.toLowerCase().contains(lowerCase) || cy9Var2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(cy9Var2.b);
                        }
                    }
                    hm.c3(new o97((Object) dy9Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 24));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                hfa.g(i3, (TLRPC.User) obj3, document, i4, new afa((yu0) obj, document, (byte) 0));
                break;
        }
    }

    public /* synthetic */ h01(x01 x01Var, int i, Object obj, int i2, o01 o01Var, byte b) {
        this.a = b;
        this.b = x01Var;
        this.c = i;
        this.f = obj;
        this.d = i2;
        this.e = o01Var;
    }

    public /* synthetic */ h01(Object obj, Object obj2, int i, Object obj3, int i2, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.c = i;
        this.e = obj3;
        this.d = i2;
    }

    public /* synthetic */ h01(MediaController mediaController, int i, TLRPC.TL_error tL_error, TLObject tLObject, int i2) {
        this.a = (byte) 2;
        this.b = mediaController;
        this.c = i;
        this.f = tL_error;
        this.e = tLObject;
        this.d = i2;
    }
}
