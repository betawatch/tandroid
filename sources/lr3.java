// default package

import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr3 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ lr3(String str, Runnable[] runnableArr, int i, String str2, int i2) {
        this.a = (byte) 3;
        this.c = str;
        this.b = runnableArr;
        this.d = i;
        this.f = str2;
        this.e = i2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        byte[] bArr;
        boolean z;
        switch (this.a) {
            case 0:
                xr3 xr3Var = (xr3) this.b;
                String str = (String) this.c;
                int i2 = this.d;
                int i3 = this.e;
                f9d f9dVar = (f9d) this.f;
                ArrayList arrayList = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    dv6 dv6Var = new dv6();
                    dv6 dv6Var2 = new dv6();
                    for (int i4 = 0; i4 < messages_messages.chats.size(); i4++) {
                        TLRPC.Chat chat = messages_messages.chats.get(i4);
                        dv6Var.k(chat.id, chat);
                    }
                    for (int i5 = 0; i5 < messages_messages.users.size(); i5++) {
                        TLRPC.User user = messages_messages.users.get(i5);
                        dv6Var2.k(user.id, user);
                    }
                    for (int i6 = 0; i6 < messages_messages.messages.size(); i6++) {
                        hh7 hh7Var = new hh7(xr3Var.w0, messages_messages.messages.get(i6), dv6Var2, dv6Var, false, true);
                        arrayList.add(hh7Var);
                        hh7Var.Y5(str, true);
                    }
                }
                an.h3(new mr3(xr3Var, i2, i3, tL_error, str, tLObject, f9dVar, arrayList, (byte) 1));
                return;
            case 1:
                boolean z2 = true;
                xr3 xr3Var2 = (xr3) this.b;
                String str2 = (String) this.c;
                int i7 = this.d;
                int i8 = this.e;
                i9d i9dVar = (i9d) this.f;
                int i9 = xr3Var2.w0;
                ArrayList arrayList2 = new ArrayList();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject;
                    dv6 dv6Var3 = new dv6();
                    dv6 dv6Var4 = new dv6();
                    int i10 = 0;
                    while (i10 < messages_messages2.chats.size()) {
                        TLRPC.Chat chat2 = messages_messages2.chats.get(i10);
                        dv6Var3.k(chat2.id, chat2);
                        i10++;
                        arrayList2 = arrayList2;
                    }
                    ArrayList arrayList3 = arrayList2;
                    for (int i11 = 0; i11 < messages_messages2.users.size(); i11++) {
                        TLRPC.User user2 = messages_messages2.users.get(i11);
                        dv6Var4.k(user2.id, user2);
                    }
                    int i12 = 0;
                    while (i12 < messages_messages2.messages.size()) {
                        dv6 dv6Var5 = dv6Var3;
                        dv6 dv6Var6 = dv6Var4;
                        hh7 hh7Var2 = new hh7(xr3Var2.w0, messages_messages2.messages.get(i12), dv6Var6, dv6Var5, false, true);
                        arrayList3.add(hh7Var2);
                        hh7Var2.Y5(str2, z2);
                        i12++;
                        dv6Var4 = dv6Var6;
                        dv6Var3 = dv6Var5;
                        z2 = true;
                    }
                    arrayList2 = arrayList3;
                }
                HashSet hashSet = new HashSet();
                if (tL_error == null) {
                    TLRPC.messages_Messages messages_messages3 = (TLRPC.messages_Messages) tLObject;
                    int i13 = 0;
                    while (i13 < messages_messages3.messages.size()) {
                        TLRPC.Message message = messages_messages3.messages.get(i13);
                        long E0 = hh7.E0(message);
                        i9d i9dVar2 = i9dVar;
                        if (((Integer) (message.out ? wp7.w1(i9).V : wp7.w1(i9).U).get(Long.valueOf(E0))) == null) {
                            hashSet.add(new Pair(Boolean.valueOf(message.out), Long.valueOf(E0)));
                        }
                        i13++;
                        i9dVar = i9dVar2;
                    }
                }
                mr3 mr3Var = new mr3(xr3Var2, i7, i8, tL_error, str2, tLObject, i9dVar, arrayList2, (byte) 0);
                if (hashSet.isEmpty()) {
                    an.h3(mr3Var);
                    return;
                } else {
                    ms7.b0(i9).a.b(new o33(xr3Var2, hashSet, mr3Var, (byte) 6));
                    return;
                }
            case 2:
                qj4 qj4Var = (qj4) this.b;
                pj4 pj4Var = (pj4) this.c;
                int i14 = this.d;
                int i15 = this.e;
                TLMethod tLMethod = (TLMethod) this.f;
                if (pj4Var.k) {
                    lk4.d("received chunk but definitely cancelled offset=" + pj4Var.e + " size=" + pj4Var.c + " token=" + pj4Var.a);
                    return;
                }
                if (pj4Var.j) {
                    lk4.d("received cancelled chunk after cancelRequests! offset=" + pj4Var.e + " size=" + pj4Var.c + " token=" + pj4Var.a);
                }
                if (!qj4Var.H0.contains(pj4Var)) {
                    if (!qj4Var.I0.contains(pj4Var)) {
                        return;
                    }
                    int i16 = 0;
                    boolean z3 = false;
                    while (i16 < qj4Var.H0.size()) {
                        pj4 pj4Var2 = (pj4) qj4Var.H0.get(i16);
                        if (pj4Var2 == null || pj4Var2 == pj4Var) {
                            z = z3;
                        } else {
                            z = z3;
                            if (pj4Var2.e == pj4Var.e && pj4Var2.c == pj4Var.c) {
                                lk4.d("received cancelled chunk faster than new one! received=" + pj4Var.a + " new=" + pj4Var2.a);
                                ArrayList arrayList4 = qj4Var.H0;
                                if (z) {
                                    arrayList4.remove(i16);
                                    i16--;
                                } else {
                                    arrayList4.set(i16, pj4Var);
                                    z3 = true;
                                    i16++;
                                }
                            }
                        }
                        z3 = z;
                        i16++;
                    }
                }
                int i17 = 0;
                while (i17 < qj4Var.I0.size()) {
                    pj4 pj4Var3 = (pj4) qj4Var.I0.get(i17);
                    if (pj4Var3 != null && pj4Var3 != pj4Var && pj4Var3.e == pj4Var.e && pj4Var3.c == pj4Var.c) {
                        lk4.d("received new chunk faster than cancelled one! received=" + pj4Var.a + " cancelled=" + pj4Var3.a);
                        qj4Var.I0.remove(i17);
                        i17 += -1;
                    }
                    i17++;
                }
                if (z31.a) {
                    StringBuilder sb = new StringBuilder("debug_loading: ");
                    sb.append(qj4Var.M0.getName());
                    sb.append(" time=");
                    sb.append(System.currentTimeMillis() - pj4Var.b);
                    sb.append(" dcId=");
                    sb.append(i14);
                    sb.append(" cdn=");
                    sb.append(qj4Var.v0);
                    sb.append(" conType=");
                    sb.append(i15);
                    sb.append(" reqId");
                    w50.q(pj4Var.a, sb);
                }
                if (pj4Var == qj4Var.g0) {
                    g09.r(qj4Var.g0.e, new StringBuilder("frame get request completed "));
                    qj4Var.g0 = null;
                }
                if (tL_error != null) {
                    Runnable runnable = pj4Var.l;
                    if (runnable != null) {
                        runnable.run();
                    }
                    if (tL_error.code == -2000) {
                        qj4Var.H0.remove(pj4Var);
                        long j = qj4Var.R;
                        long j2 = pj4Var.c;
                        qj4Var.R = j - j2;
                        ArrayList arrayList5 = qj4Var.P;
                        long j3 = pj4Var.e;
                        qj4.l(j3, j2 + j3, arrayList5);
                        return;
                    }
                    if (il4.r(tL_error.text)) {
                        qj4Var.n(pj4Var);
                        return;
                    } else if ((tLMethod instanceof aid) && tL_error.text.equals("FILE_TOKEN_INVALID")) {
                        qj4Var.v0 = false;
                        qj4Var.c(pj4Var, false, false);
                        qj4Var.q(i15);
                        return;
                    }
                }
                if (tLObject instanceof TLRPC.TL_upload_fileCdnRedirect) {
                    TLRPC.TL_upload_fileCdnRedirect tL_upload_fileCdnRedirect = (TLRPC.TL_upload_fileCdnRedirect) tLObject;
                    if (!tL_upload_fileCdnRedirect.file_hashes.isEmpty()) {
                        if (qj4Var.r0 == null) {
                            qj4Var.r0 = new HashMap();
                        }
                        for (int i18 = 0; i18 < tL_upload_fileCdnRedirect.file_hashes.size(); i18++) {
                            TLRPC.TL_fileHash tL_fileHash = tL_upload_fileCdnRedirect.file_hashes.get(i18);
                            qj4Var.r0.put(Long.valueOf(tL_fileHash.offset), tL_fileHash);
                        }
                    }
                    byte[] bArr2 = tL_upload_fileCdnRedirect.encryption_iv;
                    if (bArr2 == null || (bArr = tL_upload_fileCdnRedirect.encryption_key) == null || bArr2.length != 16 || bArr.length != 32) {
                        Runnable runnable2 = pj4Var.l;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        TLRPC.TL_error tL_error2 = new TLRPC.TL_error();
                        tL_error2.text = "bad redirect response";
                        tL_error2.code = 400;
                        qj4Var.k(pj4Var, tL_error2);
                        return;
                    }
                    qj4Var.v0 = true;
                    if (qj4Var.Q == null) {
                        ArrayList arrayList6 = new ArrayList();
                        qj4Var.Q = arrayList6;
                        arrayList6.add(new oj4(0L, qj4Var.r));
                    }
                    qj4Var.z0 = tL_upload_fileCdnRedirect.dc_id;
                    qj4Var.w0 = tL_upload_fileCdnRedirect.encryption_iv;
                    qj4Var.x0 = tL_upload_fileCdnRedirect.encryption_key;
                    qj4Var.y0 = tL_upload_fileCdnRedirect.file_token;
                    qj4Var.c(pj4Var, false, false);
                    qj4Var.q(i15);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_upload_cdnFileReuploadNeeded) {
                    if (qj4Var.A0) {
                        return;
                    }
                    qj4Var.c(pj4Var, false, false);
                    qj4Var.A0 = true;
                    eid eidVar = new eid();
                    eidVar.file_token = qj4Var.y0;
                    eidVar.request_token = ((TLRPC.TL_upload_cdnFileReuploadNeeded) tLObject).request_token;
                    ConnectionsManager.getInstance(qj4Var.S).sendRequest(eidVar, new io7((Object) qj4Var, i15, (Object) pj4Var, (byte) 6), null, null, 0, qj4Var.U, 1, true);
                    return;
                }
                if (tLObject instanceof TLRPC.TL_upload_file) {
                    pj4Var.f = (TLRPC.TL_upload_file) tLObject;
                } else if (tLObject instanceof TLRPC.TL_upload_webFile) {
                    TLRPC.TL_upload_webFile tL_upload_webFile = (TLRPC.TL_upload_webFile) tLObject;
                    pj4Var.g = tL_upload_webFile;
                    if (qj4Var.c0 == 0 && (i = tL_upload_webFile.size) != 0) {
                        qj4Var.c0 = i;
                    }
                } else {
                    pj4Var.h = (TLRPC.TL_upload_cdnFile) tLObject;
                }
                if (tLObject != null) {
                    int i19 = qj4Var.c1;
                    if (i19 == 50331648) {
                        jkb.c(qj4Var.S).f(tLObject.networkType, 3, tLObject.getObjectSize() + 4);
                    } else if (i19 == 33554432) {
                        jkb.c(qj4Var.S).f(tLObject.networkType, 2, tLObject.getObjectSize() + 4);
                    } else if (i19 == 16777216) {
                        jkb.c(qj4Var.S).f(tLObject.networkType, 4, tLObject.getObjectSize() + 4);
                    } else if (i19 == 67108864) {
                        String str3 = qj4Var.Q0;
                        if (str3 == null || !(str3.toLowerCase().endsWith("mp3") || qj4Var.Q0.toLowerCase().endsWith("m4a"))) {
                            jkb.c(qj4Var.S).f(tLObject.networkType, 5, tLObject.getObjectSize() + 4);
                        } else {
                            jkb.c(qj4Var.S).f(tLObject.networkType, 7, tLObject.getObjectSize() + 4);
                        }
                    }
                }
                if (tL_error == null && tLObject != null) {
                    int objectSize = tLObject.getObjectSize();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    long j4 = qj4Var.h1;
                    if (j4 == 0 || elapsedRealtime - qj4Var.i1 > 2000) {
                        qj4Var.h1 = elapsedRealtime;
                        qj4Var.j1 = 0L;
                        qj4Var.k1 = 0;
                    } else {
                        long j5 = qj4Var.j1 + objectSize;
                        qj4Var.j1 = j5;
                        int i20 = qj4Var.k1 + 1;
                        qj4Var.k1 = i20;
                        if (i20 >= 2 && j5 >= 131072) {
                            long j6 = elapsedRealtime - j4;
                            if (j6 >= 500) {
                                long j7 = j5 << 3;
                                synchronized (fx3.class) {
                                    if (j7 > 0 && j6 > 0) {
                                        double d = (j7 * 1000.0d) / j6;
                                        long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                        long j8 = fx3.b;
                                        if (j8 != 0 && elapsedRealtime2 - j8 <= 60000) {
                                            d = (d * 0.3d) + (fx3.a * 0.7d);
                                        }
                                        fx3.a = d;
                                        fx3.b = elapsedRealtime2;
                                    }
                                }
                                qj4Var.h1 = elapsedRealtime;
                                qj4Var.j1 = 0L;
                                qj4Var.k1 = 0;
                            }
                        }
                    }
                    qj4Var.i1 = elapsedRealtime;
                }
                qj4Var.k(pj4Var, tL_error);
                Runnable runnable3 = pj4Var.l;
                if (runnable3 != null) {
                    runnable3.run();
                    return;
                }
                return;
            default:
                an.h3(new a21((String) this.c, (Runnable[]) this.b, this.d, (String) this.f, tLObject, this.e, (byte) 4));
                return;
        }
    }

    public /* synthetic */ lr3(Object obj, Object obj2, int i, int i2, TLMethod tLMethod, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = i2;
        this.f = tLMethod;
    }
}
