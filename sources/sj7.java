// default package

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getAllSecureValues;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sj7(zf8 zf8Var, View view, vf9 vf9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = zf8Var;
        this.d = view;
        this.e = vf9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r12v9, types: [java.lang.Runnable, rz9] */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15, types: [c0a] */
    /* JADX WARN: Type inference failed for: r13v16, types: [oy9] */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        kp6 kp6Var;
        boolean z;
        Integer num;
        int i;
        int i2;
        ArrayList arrayList;
        int i3;
        Integer num2;
        Integer num3;
        int i4;
        int i5;
        byte[] bArr;
        byte[] bArr2;
        ?? r13;
        int i6;
        String[] split;
        byte b = 7;
        byte b2 = 2;
        byte b3 = 3;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                tj7 tj7Var = (tj7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = tj7Var.a;
                ArrayList arrayList2 = tj7Var.e;
                if (iArr[0] == tj7Var.f) {
                    tj7Var.c = false;
                    tj7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        pk7.u1(i7).f4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        tj7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        tj7Var.d = arrayList2.size() >= tj7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        tj7Var.d = true;
                    }
                    xw7 f = xw7.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(tj7Var.b);
                    objArr[c] = tj7Var;
                    f.k(xw7.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((en7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((yu7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                cqc cqcVar = (cqc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.x1(editTextBoldCursor);
                if (!z3 || cqcVar == null) {
                    return;
                }
                cqcVar.a(hashSet);
                return;
            case 4:
                hv7 hv7Var = (hv7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                tn1 tn1Var = (tn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    hv7Var.a().m4(tL_contacts_resolvedPeer.users, false);
                    hv7Var.a().f4(tL_contacts_resolvedPeer.chats, false);
                    long n = qi3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? hv7Var.a().Z1(Long.valueOf(n)) : hv7Var.a().M0(Long.valueOf(-n));
                } else {
                    hv7Var.getClass();
                }
                tn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                vy7 vy7Var = (vy7) this.c;
                kp6 kp6Var2 = (kp6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = vy7Var.b;
                kp6 kp6Var3 = vy7Var.c;
                kp6 kp6Var4 = vy7Var.f;
                int i8 = vy7Var.J;
                vy7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < kp6Var2.m()) {
                    long j = kp6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) kp6Var3.f(j);
                    if (sparseArray == null) {
                        kp6Var = kp6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) kp6Var2.f(j);
                        int i10 = 0;
                        for (int size = arrayList5.size(); i10 < size; size = i3) {
                            kp6 kp6Var5 = kp6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z6 = z5;
                            fc7 fc7Var = (fc7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (fc7Var == null || fc7Var.J || (z6 && !fc7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i9;
                                long E0 = fc7.E0(fc7Var.k);
                                Integer num6 = (Integer) kp6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    vy7Var.e.l(E0);
                                    Integer num8 = num7;
                                    i3 = size;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    arrayList = arrayList5;
                                    Integer num9 = num7;
                                    i3 = size;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!vy7Var.getMessagesController().p2(E0)) {
                                        boolean w2 = vy7Var.getMessagesController().w2(E0);
                                        int i11 = vy7Var.J;
                                        if (w2) {
                                            int i12 = i11 - (num10.intValue() > 0 ? 1 : 0);
                                            vy7Var.J = i12;
                                            vy7Var.J = i12 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            vy7Var.J = intValue3;
                                            vy7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    kp6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    kp6Var4.l(E0);
                                    vy7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(fc7Var);
                                vy7Var.a.remove(fc7Var);
                                if (vy7.y(fc7Var)) {
                                    vy7Var.K--;
                                }
                                arrayList3.add(fc7Var);
                            }
                            i10++;
                            num4 = num5;
                            i9 = i2;
                            kp6Var2 = kp6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        kp6Var = kp6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            kp6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    kp6Var2 = kp6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    bm.g3(new ly7(vy7Var, arrayList3, (byte) 1));
                }
                if (i8 != vy7Var.J) {
                    if (vy7Var.L) {
                        vy7Var.Q(vy7Var.M > vy7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        vy7Var.Z(vy7Var.L);
                    }
                    bm.g3(new py7(vy7Var, kp6Var4.m(), (byte) 1));
                }
                vy7Var.L = false;
                if (vy7Var.S) {
                    vy7Var.S(vy7Var.t());
                    return;
                }
                return;
            case 6:
                v78 v78Var = (v78) this.c;
                oy oyVar = (oy) this.d;
                oy oyVar2 = (oy) this.e;
                boolean z7 = this.b;
                byte b4 = 0;
                v78Var.f.f(new t78(v78Var, oyVar, b4));
                v78Var.f.f(new t78(v78Var, oyVar2, b4));
                v78Var.E = z7;
                return;
            case 7:
                za8 za8Var = (za8) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                jb8 jb8Var = za8Var.e;
                jb8Var.e1 = passwordsettings.email;
                if (z8) {
                    jb8Var.f1 = jb8Var.Q0;
                }
                byte[] bArr5 = jb8Var.d1;
                byte[] bArr6 = jb8Var.f1;
                if (bArr5 != null && bArr5.length == 32) {
                    byte[] bArr7 = new byte[32];
                    System.arraycopy(bArr6, 0, bArr7, 0, 32);
                    byte[] bArr8 = new byte[16];
                    System.arraycopy(bArr6, 32, bArr8, 0, 16);
                    byte[] bArr9 = new byte[32];
                    System.arraycopy(bArr5, 0, bArr9, 0, 32);
                    Utilities.b(bArr9, bArr7, bArr8, 0, 32, 0, 0);
                    bArr3 = bArr9;
                }
                if (jb8.T0(bArr3, Long.valueOf(jb8Var.c1)) && bArr4.length != 0 && jb8Var.c1 != 0) {
                    if (jb8Var.c != 0) {
                        za8Var.a();
                        return;
                    }
                    TLMethod_account_getAllSecureValues tLMethod_account_getAllSecureValues = new TLMethod_account_getAllSecureValues();
                    i5 = ((e) jb8Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(tLMethod_account_getAllSecureValues, new wa8(za8Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) jb8Var).currentAccount;
                    znc.h(i4).t();
                    jb8Var.O0 = (byte) 0;
                    jb8Var.W1();
                    return;
                }
                TL_account.authorizationForm authorizationform = jb8Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    jb8Var.E.errors.clear();
                }
                byte[] bArr10 = jb8Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new w38(za8Var, za8Var.b, za8Var.d, b3));
                    return;
                } else {
                    za8Var.b();
                    return;
                }
            case 8:
                za8 za8Var2 = (za8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                jb8 jb8Var2 = za8Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    jb8Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    jb8Var2.F1(z9);
                    return;
                }
                return;
            case 9:
                za8 za8Var3 = (za8) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                jb8 jb8Var3 = za8Var3.e;
                if (tL_secureSecretSettings != null) {
                    jb8Var3.d1 = tL_secureSecretSettings.secure_secret;
                    jb8Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        jb8Var3.f1 = Utilities.s(bArr, bm.k1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            jb8Var3.f1 = Utilities.m(bm.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            bm.g3(new sj7((Object) za8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            bm.g3(new a58(za8Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = jb8Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        jb8Var3.f1 = Utilities.m(bm.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    jb8Var3.d1 = null;
                    jb8Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.g3(new sj7((Object) za8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                return;
            case 10:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z11 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.H0(z11);
                    return;
                }
                return;
            case 11:
                zf8 zf8Var = (zf8) this.c;
                View view = (View) this.d;
                vf9 vf9Var = (vf9) this.e;
                boolean z12 = this.b;
                vg8 vg8Var = zf8Var.a;
                dk.X(vg8Var.d2, vg8Var.c1, 1, new xw1(zf8Var, z12, vf9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                et9 et9Var = (et9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                ut9.k(eVar, z13, new if8((Object) et9Var, (Object) trim, (byte) 25));
                return;
            case 13:
                c0a c0aVar = (c0a) this.c;
                xy9 xy9Var = (xy9) this.d;
                boolean z14 = this.b;
                yz9 yz9Var = (yz9) this.e;
                long j2 = c0aVar.r;
                long nanoTime = System.nanoTime();
                try {
                    xy9Var.g();
                    long h = xy9Var.h();
                    r13 = c0aVar.m;
                    r13.b("active output finalized: size=" + xy9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + c0a.f(nanoTime));
                    c0aVar.g();
                    boolean z15 = h > j2;
                    try {
                        if (!z14 || z15) {
                            File file = xy9Var.a;
                            try {
                                synchronized (xy9Var) {
                                    try {
                                        i6 = xy9Var.t;
                                    } finally {
                                        th = th;
                                        File file2 = file;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    qcf.c(file2);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                c0aVar.u(file, i6, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                                qcf.c(file);
                                c0aVar = c0aVar;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            File file3 = xy9Var.a;
                            ?? r0 = c0aVar.k;
                            ?? rz9Var = new rz9(c0aVar, yz9Var, file3, h, true);
                            r0.execute(rz9Var);
                            c0aVar = rz9Var;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r13.i.post(new pz9(r13, e, b2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r13 = c0aVar;
                }
            case 14:
                mia miaVar = (mia) this.c;
                k5 k5Var = (k5) this.d;
                oia oiaVar = (oia) this.e;
                boolean z16 = this.b;
                miaVar.a = pia.B(k5Var.a).z(oiaVar.c, oiaVar.a, oiaVar.x);
                if (z16 && oiaVar.r) {
                    new File(oiaVar.c).delete();
                }
                miaVar.c.countDown();
                return;
            case 15:
                lla llaVar = (lla) this.c;
                m23 m23Var = (m23) this.d;
                c84 c84Var = (c84) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                llaVar.b.e(m23Var, c84Var.a, z17);
                return;
            case 16:
                cgb cgbVar = (cgb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                de deVar = (de) this.d;
                ngb ngbVar = cgbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    uz6.e0(znc.t0).N1(tL_messages_stickerSet, true);
                    if (z18) {
                        uz6.e0(znc.t0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        ngbVar.I1 = tL_messages_stickerSet;
                        ngbVar.H0();
                        ngbVar.P0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                hkb hkbVar = (hkb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                hkbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(hkbVar.Z0));
                } catch (Exception e3) {
                    zf4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(hkbVar.Z0));
                        } catch (Exception e4) {
                            zf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.g3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                o0c o0cVar = (o0c) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    p0c.d0 = p0c.cm.get(p0c.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (o0cVar.c != null) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        o0cVar.c = null;
                        p0c.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        p0c.e0 = str2;
                        String absolutePath = o9d.d(str2).getAbsolutePath();
                        try {
                            String str3 = o0cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(o0cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        o0cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(p0c.e0);
                            o0cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        o0cVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        o0cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            o0cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    o0cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.U1(queryParameter2.charAt(6))) {
                                        o0cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.U1(queryParameter2.charAt(13))) {
                                        o0cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.U1(queryParameter2.charAt(20))) {
                                        o0cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    o0cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            zf4.g(th4, true);
                        }
                    }
                    if (!z20 && p0c.M == null) {
                        p0c.K = o0cVar;
                        if (p0c.I == p0c.J) {
                            p0c.T = 2000;
                            p0c.U = SystemClock.elapsedRealtime();
                            bm.h3(new ft6(b3), 2100L);
                        }
                    }
                    p0c.I = o0cVar;
                    p0c.r1(false, false);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (p0c.M == null && !p0c.Q) {
                    pk7.u1(o0cVar.F).L4(o0cVar, o0cVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 19:
                ((lkc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ sj7(cgb cgbVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = cgbVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public /* synthetic */ sj7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ sj7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ sj7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ sj7(EditTextBoldCursor editTextBoldCursor, boolean z, cqc cqcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = cqcVar;
        this.e = hashSet;
    }
}
