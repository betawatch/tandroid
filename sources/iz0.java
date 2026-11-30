// default package

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
        sp6 sp6Var;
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
                                u54 k = yz0Var2.k();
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
                String[] strArr2 = MediaController.W1;
                ArrayList arrayList3 = mediaController.S0;
                HashMap hashMap2 = mediaController.T0;
                if (mediaController.a1 == i3 && (sp6Var = mediaController.D0) != null && mediaController.v0 != null && tL_error == null) {
                    mediaController.Y0 = false;
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    sp6Var.h = messages_messages.next_rate;
                    rg7.a0(i4).n1(messages_messages.users, messages_messages.chats, true, true);
                    ce7.s1(i4).j4(messages_messages.users, false);
                    ce7.s1(i4).c4(messages_messages.chats, false);
                    int size = messages_messages.messages.size();
                    int i9 = 0;
                    for (int i10 = 0; i10 < size; i10++) {
                        y57 y57Var = new y57(i4, messages_messages.messages.get(i10), false, true);
                        if (!y57Var.R4() && !hashMap2.containsKey(Integer.valueOf(y57Var.e1()))) {
                            arrayList3.add(0, y57Var);
                            hashMap2.put(Integer.valueOf(y57Var.e1()), y57Var);
                            i9++;
                        }
                    }
                    mediaController.y0();
                    mediaController.Y0 = false;
                    mediaController.D0.g = arrayList3.size() == mediaController.D0.f;
                    if (kha.J0) {
                        mediaController.b();
                    }
                    if (i9 != 0) {
                        ep7.f(mediaController.v0.K1).k(75, Integer.valueOf(i9));
                        break;
                    }
                }
                break;
            case 3:
                mi9 mi9Var = (mi9) obj2;
                qob qobVar = (qob) obj;
                ai9 ai9Var = ((xh9) obj3).a;
                if (mi9Var.length() >= i3 && mi9Var.getSelectionStart() != mi9Var.getSelectionEnd() && qobVar.i0(ai9Var, 0, i4, i3)) {
                    ai9Var.n = true;
                    mi9Var.setSelection(i3);
                    ai9Var.n = false;
                    break;
                }
                break;
            case 4:
                mi9 mi9Var2 = (mi9) obj2;
                qob qobVar2 = (qob) obj;
                xn9 xn9Var = (xn9) ((gh9) obj3).b;
                if (mi9Var2.length() >= i3 && mi9Var2.getSelectionStart() != mi9Var2.getSelectionEnd()) {
                    if (qobVar2.w()) {
                        xn9Var.x = true;
                        mi9Var2.setSelection(i3);
                        xn9Var.x = false;
                        break;
                    } else if (qobVar2.i0(xn9Var, 0, i4, i3)) {
                        xn9Var.x = true;
                        mi9Var2.setSelection(i3);
                        xn9Var.x = false;
                        break;
                    }
                }
                break;
            case 5:
                mi9 mi9Var3 = (mi9) obj2;
                qob qobVar3 = (qob) obj;
                fo9 fo9Var = (fo9) ((r29) obj3).b;
                if (mi9Var3.length() >= i3 && mi9Var3.getSelectionStart() != mi9Var3.getSelectionEnd() && qobVar3.i0(fo9Var, 0, i4, i3)) {
                    fo9Var.H = true;
                    mi9Var3.setSelection(i3);
                    fo9Var.H = false;
                    break;
                }
                break;
            case 6:
                mi9 mi9Var4 = (mi9) obj2;
                qob qobVar4 = (qob) obj;
                so9 so9Var = ((no9) obj3).a;
                if (mi9Var4.length() >= i3 && mi9Var4.getSelectionStart() != mi9Var4.getSelectionEnd()) {
                    if (qobVar4.w()) {
                        so9Var.G = true;
                        mi9Var4.setSelection(i3);
                        so9Var.G = false;
                        break;
                    } else if (qobVar4.i0(so9Var, 0, i4, i3)) {
                        so9Var.G = true;
                        mi9Var4.setSelection(i3);
                        so9Var.G = false;
                        break;
                    }
                }
                break;
            case 7:
                mi9 mi9Var5 = (mi9) obj2;
                qob qobVar5 = (qob) obj;
                so9 so9Var2 = ((oo9) obj3).a;
                if (mi9Var5.length() >= i3 && mi9Var5.getSelectionStart() != mi9Var5.getSelectionEnd()) {
                    if (qobVar5.w()) {
                        so9Var2.n = true;
                        mi9Var5.setSelection(i3);
                        so9Var2.n = false;
                        break;
                    } else if (qobVar5.i0(so9Var2, 1, i4, i3)) {
                        so9Var2.n = true;
                        mi9Var5.setSelection(i3);
                        so9Var2.n = false;
                        break;
                    }
                }
                break;
            case 8:
                vx9 vx9Var = (vx9) obj3;
                ArrayList arrayList4 = (ArrayList) obj;
                vx9Var.getClass();
                String lowerCase = ((String) obj2).trim().toLowerCase();
                int length = lowerCase.length();
                int i11 = this.c;
                if (length == 0) {
                    gl.d3(new s87((Object) vx9Var, i11, (Object) new ArrayList(), (Object) new ArrayList(), (Object) vx9Var.I, (byte) 23));
                    break;
                } else {
                    String S0 = sc6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i12 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr3 = new String[i12];
                    strArr3[0] = lowerCase;
                    if (S0 != null) {
                        strArr3[1] = S0;
                    }
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    int i13 = 0;
                    while (i13 < arrayList4.size()) {
                        int i14 = i13;
                        TLRPC.User X1 = ce7.s1(i4).X1(Long.valueOf(((TLRPC.TL_contact) arrayList4.get(i13)).user_id));
                        if (vx9Var.w || !X1.self) {
                            String[] strArr4 = new String[i2];
                            strArr4[0] = uv2.m(0, X1.first_name, X1.last_name).toLowerCase();
                            strArr = strArr3;
                            String S02 = sc6.D0().S0(strArr4[0], true, false);
                            strArr4[1] = S02;
                            if (strArr4[0].equals(S02)) {
                                strArr4[1] = null;
                            }
                            if (cec.B(X1)) {
                                strArr4[2] = sc6.M0(2131745985, null).toLowerCase();
                            } else if (X1.self) {
                                strArr4[2] = sc6.M0(2131745621, null).toLowerCase();
                            }
                            boolean z2 = false;
                            int i15 = 0;
                            while (true) {
                                if (i15 < i12) {
                                    String str = strArr[i15];
                                    i = i12;
                                    for (int i16 = 0; i16 < 3; i16++) {
                                        String str2 = strArr4[i16];
                                        if (str2 != null && (str2.startsWith(str) || ck9.t(" ", str, str2))) {
                                            z2 = true;
                                            String p = cec.p(X1);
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
                                                    arrayList6.add(gl.s0("@" + cec.p(X1), null, "@" + str));
                                                }
                                                arrayList5.add(X1);
                                            }
                                        }
                                    }
                                    String p2 = cec.p(X1);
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
                            strArr = strArr3;
                        }
                        i13 = i14 + 1;
                        strArr3 = strArr;
                        i12 = i;
                        i2 = 3;
                    }
                    if (vx9Var.H == null) {
                        vx9Var.H = new ArrayList();
                        ArrayList arrayList8 = uv2.r(i4).b0;
                        int size2 = arrayList8.size();
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj4 = arrayList8.get(i17);
                            i17++;
                            rv2 rv2Var = (rv2) obj4;
                            ux9 ux9Var = new ux9();
                            ux9Var.b = rv2Var;
                            ux9Var.a = (rv2Var.i + " " + rv2Var.j).toLowerCase();
                            (rv2Var.j + " " + rv2Var.i).toLowerCase();
                            vx9Var.H.add(ux9Var);
                        }
                    }
                    for (int i18 = 0; i18 < vx9Var.H.size(); i18++) {
                        ux9 ux9Var2 = (ux9) vx9Var.H.get(i18);
                        if ((S0 != null && (ux9Var2.a.toLowerCase().contains(S0) || ux9Var2.a.toLowerCase().contains(S0))) || ux9Var2.a.toLowerCase().contains(lowerCase) || ux9Var2.a.toLowerCase().contains(lowerCase)) {
                            arrayList7.add(ux9Var2.b);
                        }
                    }
                    gl.d3(new s87((Object) vx9Var, i11, (Object) arrayList5, (Object) arrayList6, (Object) arrayList7, (byte) 23));
                    break;
                }
                break;
            default:
                TLRPC.Document document = (TLRPC.Document) obj2;
                bfa.g(i3, (TLRPC.User) obj3, document, i4, new uea((yt0) obj, document, (byte) 0));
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
