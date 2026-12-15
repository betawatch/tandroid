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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oi7(ie8 ie8Var, View view, yd9 yd9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = ie8Var;
        this.d = view;
        this.e = yd9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, vx9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [gy9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        uo6 uo6Var;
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
        ?? r12;
        int i6;
        String[] split;
        byte b = 7;
        byte b2 = 2;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                pi7 pi7Var = (pi7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = pi7Var.a;
                ArrayList arrayList2 = pi7Var.e;
                if (iArr[0] == pi7Var.f) {
                    pi7Var.c = false;
                    pi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        mj7.s1(i7).d4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        pi7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        pi7Var.d = arrayList2.size() >= pi7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        pi7Var.d = true;
                    }
                    sv7 f = sv7.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(pi7Var.b);
                    objArr[c] = pi7Var;
                    f.k(sv7.S3, objArr);
                    return;
                }
                return;
            case 1:
                ((am7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((tt7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                zmc zmcVar = (zmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1(editTextBoldCursor);
                if (!z3 || zmcVar == null) {
                    return;
                }
                zmcVar.a(hashSet);
                return;
            case 4:
                cu7 cu7Var = (cu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    cu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    cu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? cu7Var.a().X1(Long.valueOf(n)) : cu7Var.a().M0(Long.valueOf(-n));
                } else {
                    cu7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                qx7 qx7Var = (qx7) this.c;
                uo6 uo6Var2 = (uo6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = qx7Var.b;
                uo6 uo6Var3 = qx7Var.c;
                uo6 uo6Var4 = qx7Var.f;
                int i8 = qx7Var.J;
                qx7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < uo6Var2.m()) {
                    long j = uo6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) uo6Var3.f(j);
                    if (sparseArray == null) {
                        uo6Var = uo6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) uo6Var2.f(j);
                        int i10 = 0;
                        for (int size = arrayList5.size(); i10 < size; size = i3) {
                            uo6 uo6Var5 = uo6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z6 = z5;
                            bb7 bb7Var = (bb7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (bb7Var == null || bb7Var.J || (z6 && !bb7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i9;
                                long B0 = bb7.B0(bb7Var.k);
                                Integer num6 = (Integer) uo6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    qx7Var.e.l(B0);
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
                                    if (!qx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = qx7Var.getMessagesController().v2(B0);
                                        int i11 = qx7Var.J;
                                        if (v2) {
                                            int i12 = i11 - (num10.intValue() > 0 ? 1 : 0);
                                            qx7Var.J = i12;
                                            qx7Var.J = i12 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            qx7Var.J = intValue3;
                                            qx7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    uo6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    uo6Var4.l(B0);
                                    qx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(bb7Var);
                                qx7Var.a.remove(bb7Var);
                                if (qx7.y(bb7Var)) {
                                    qx7Var.K--;
                                }
                                arrayList3.add(bb7Var);
                            }
                            i10++;
                            num4 = num5;
                            i9 = i2;
                            uo6Var2 = uo6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        uo6Var = uo6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            uo6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    uo6Var2 = uo6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new gx7(qx7Var, arrayList3, (byte) 1));
                }
                if (i8 != qx7Var.J) {
                    if (qx7Var.L) {
                        qx7Var.Q(qx7Var.M > qx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        qx7Var.Z(qx7Var.L);
                    }
                    bm.f3(new kx7(qx7Var, uo6Var4.m(), (byte) 1));
                }
                qx7Var.L = false;
                if (qx7Var.S) {
                    qx7Var.S(qx7Var.t());
                    return;
                }
                return;
            case 6:
                c68 c68Var = (c68) this.c;
                oy oyVar = (oy) this.d;
                oy oyVar2 = (oy) this.e;
                boolean z7 = this.b;
                byte b3 = 0;
                c68Var.f.f(new a68(c68Var, oyVar, b3));
                c68Var.f.f(new a68(c68Var, oyVar2, b3));
                c68Var.E = z7;
                return;
            case 7:
                i98 i98Var = (i98) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                s98 s98Var = i98Var.e;
                s98Var.e1 = passwordsettings.email;
                if (z8) {
                    s98Var.f1 = s98Var.Q0;
                }
                byte[] bArr5 = s98Var.d1;
                byte[] bArr6 = s98Var.f1;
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
                if (s98.T0(bArr3, Long.valueOf(s98Var.c1)) && bArr4.length != 0 && s98Var.c1 != 0) {
                    if (s98Var.c != 0) {
                        i98Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i5 = ((e) s98Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(getallsecurevalues, new f98(i98Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) s98Var).currentAccount;
                    glc.h(i4).t();
                    s98Var.O0 = (byte) 0;
                    s98Var.W1();
                    return;
                }
                TL_account.authorizationForm authorizationform = s98Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    s98Var.E.errors.clear();
                }
                byte[] bArr10 = s98Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new gj7(i98Var, i98Var.b, i98Var.d, (byte) 28));
                    return;
                } else {
                    i98Var.b();
                    return;
                }
            case 8:
                i98 i98Var2 = (i98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                s98 s98Var2 = i98Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    s98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    s98Var2.F1(z9);
                    return;
                }
                return;
            case 9:
                i98 i98Var3 = (i98) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                s98 s98Var3 = i98Var3.e;
                if (tL_secureSecretSettings != null) {
                    s98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    s98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        s98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            s98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            bm.f3(new oi7((Object) i98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            bm.f3(new j38(i98Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = s98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        s98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    s98Var3.d1 = null;
                    s98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new oi7((Object) i98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                    TwoStepVerificationActivity.g0(password2);
                    pVar.H0(z11);
                    return;
                }
                return;
            case 11:
                ie8 ie8Var = (ie8) this.c;
                View view = (View) this.d;
                yd9 yd9Var = (yd9) this.e;
                boolean z12 = this.b;
                ff8 ff8Var = ie8Var.a;
                dk.X(ff8Var.d2, ff8Var.c1, 1, new ex1(ie8Var, z12, yd9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                hr9 hr9Var = (hr9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                xr9.k(eVar, z13, new qe8((Object) hr9Var, (Object) trim, (byte) 24));
                return;
            case 13:
                gy9 gy9Var = (gy9) this.c;
                ax9 ax9Var = (ax9) this.d;
                boolean z14 = this.b;
                cy9 cy9Var = (cy9) this.e;
                long j2 = gy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ax9Var.g();
                    long h = ax9Var.h();
                    rw9 rw9Var = gy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(ax9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(gy9.f(nanoTime));
                    rw9Var.b(r12.toString());
                    gy9Var.g();
                    boolean z15 = h > j2;
                    try {
                        if (!z14 || z15) {
                            File file = ax9Var.a;
                            try {
                                synchronized (ax9Var) {
                                    try {
                                        i6 = ax9Var.t;
                                    } finally {
                                        th = th;
                                        File file2 = file;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j9f.c(file2);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                gy9Var.u(file, i6, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                                j9f.c(file);
                                gy9Var = gy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            File file3 = ax9Var.a;
                            ?? r0 = gy9Var.k;
                            ?? vx9Var = new vx9(gy9Var, cy9Var, file3, h, true);
                            r0.execute(vx9Var);
                            gy9Var = vx9Var;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new tx9(r12, e, b2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = gy9Var;
                }
            case 14:
                oga ogaVar = (oga) this.c;
                k5 k5Var = (k5) this.d;
                qga qgaVar = (qga) this.e;
                boolean z16 = this.b;
                ogaVar.a = rga.B(k5Var.a).z(qgaVar.c, qgaVar.a, qgaVar.x);
                if (z16 && qgaVar.r) {
                    new File(qgaVar.c).delete();
                }
                ogaVar.c.countDown();
                return;
            case 15:
                mja mjaVar = (mja) this.c;
                o23 o23Var = (o23) this.d;
                f84 f84Var = (f84) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                mjaVar.b.e(o23Var, f84Var.a, z17);
                return;
            case 16:
                feb febVar = (feb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                de deVar = (de) this.d;
                qeb qebVar = febVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    qy6.d0(glc.t0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        qy6.d0(glc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        qebVar.I1 = tL_messages_stickerSet;
                        qebVar.G0();
                        qebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                gib gibVar = (gib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                gibVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(gibVar.Z0));
                } catch (Exception e3) {
                    cg4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(gibVar.Z0));
                        } catch (Exception e4) {
                            cg4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                dyb dybVar = (dyb) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    eyb.d0 = eyb.cm.get(eyb.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (dybVar.c != null) {
                                new File(dybVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        dybVar.c = null;
                        eyb.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        eyb.e0 = str2;
                        String absolutePath = f6d.d(str2).getAbsolutePath();
                        try {
                            String str3 = dybVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(dybVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        dybVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(eyb.e0);
                            dybVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        dybVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        dybVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            dybVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    dybVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                        dybVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                        dybVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                        dybVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    dybVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            cg4.g(th4, true);
                        }
                    }
                    if (!z20 && eyb.M == null) {
                        eyb.K = dybVar;
                        if (eyb.I == eyb.J) {
                            eyb.T = 2000;
                            eyb.U = SystemClock.elapsedRealtime();
                            bm.g3(new ln6((byte) 4), 2100L);
                        }
                    }
                    eyb.I = dybVar;
                    eyb.r1(false, false);
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                if (eyb.M == null && !eyb.Q) {
                    mj7.s1(dybVar.F).J4(dybVar, dybVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 19:
                ((vhc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ oi7(feb febVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = febVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public /* synthetic */ oi7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ oi7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ oi7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ oi7(EditTextBoldCursor editTextBoldCursor, boolean z, zmc zmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = zmcVar;
        this.e = hashSet;
    }
}
