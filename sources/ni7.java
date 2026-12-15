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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ni7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ni7(he8 he8Var, View view, xd9 xd9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = he8Var;
        this.d = view;
        this.e = xd9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, ux9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [fy9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        to6 to6Var;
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
                oi7 oi7Var = (oi7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = oi7Var.a;
                ArrayList arrayList2 = oi7Var.e;
                if (iArr[0] == oi7Var.f) {
                    oi7Var.c = false;
                    oi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        lj7.s1(i7).d4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        oi7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        oi7Var.d = arrayList2.size() >= oi7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        oi7Var.d = true;
                    }
                    rv7 f = rv7.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(oi7Var.b);
                    objArr[c] = oi7Var;
                    f.k(rv7.S3, objArr);
                    return;
                }
                return;
            case 1:
                ((zl7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((st7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                xmc xmcVar = (xmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1(editTextBoldCursor);
                if (!z3 || xmcVar == null) {
                    return;
                }
                xmcVar.a(hashSet);
                return;
            case 4:
                bu7 bu7Var = (bu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bu7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bu7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = si3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? bu7Var.a().X1(Long.valueOf(n)) : bu7Var.a().M0(Long.valueOf(-n));
                } else {
                    bu7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                px7 px7Var = (px7) this.c;
                to6 to6Var2 = (to6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = px7Var.b;
                to6 to6Var3 = px7Var.c;
                to6 to6Var4 = px7Var.f;
                int i8 = px7Var.J;
                px7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < to6Var2.m()) {
                    long j = to6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) to6Var3.f(j);
                    if (sparseArray == null) {
                        to6Var = to6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) to6Var2.f(j);
                        int i10 = 0;
                        for (int size = arrayList5.size(); i10 < size; size = i3) {
                            to6 to6Var5 = to6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z6 = z5;
                            ab7 ab7Var = (ab7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (ab7Var == null || ab7Var.J || (z6 && !ab7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i9;
                                long B0 = ab7.B0(ab7Var.k);
                                Integer num6 = (Integer) to6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    px7Var.e.l(B0);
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
                                    if (!px7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = px7Var.getMessagesController().v2(B0);
                                        int i11 = px7Var.J;
                                        if (v2) {
                                            int i12 = i11 - (num10.intValue() > 0 ? 1 : 0);
                                            px7Var.J = i12;
                                            px7Var.J = i12 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            px7Var.J = intValue3;
                                            px7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    to6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    to6Var4.l(B0);
                                    px7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(ab7Var);
                                px7Var.a.remove(ab7Var);
                                if (px7.y(ab7Var)) {
                                    px7Var.K--;
                                }
                                arrayList3.add(ab7Var);
                            }
                            i10++;
                            num4 = num5;
                            i9 = i2;
                            to6Var2 = to6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        to6Var = to6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            to6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    to6Var2 = to6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new fx7(px7Var, arrayList3, (byte) 1));
                }
                if (i8 != px7Var.J) {
                    if (px7Var.L) {
                        px7Var.Q(px7Var.M > px7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        px7Var.Z(px7Var.L);
                    }
                    bm.f3(new jx7(px7Var, to6Var4.m(), (byte) 1));
                }
                px7Var.L = false;
                if (px7Var.S) {
                    px7Var.S(px7Var.t());
                    return;
                }
                return;
            case 6:
                b68 b68Var = (b68) this.c;
                oy oyVar = (oy) this.d;
                oy oyVar2 = (oy) this.e;
                boolean z7 = this.b;
                byte b3 = 0;
                b68Var.f.f(new z58(b68Var, oyVar, b3));
                b68Var.f.f(new z58(b68Var, oyVar2, b3));
                b68Var.E = z7;
                return;
            case 7:
                h98 h98Var = (h98) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                r98 r98Var = h98Var.e;
                r98Var.e1 = passwordsettings.email;
                if (z8) {
                    r98Var.f1 = r98Var.Q0;
                }
                byte[] bArr5 = r98Var.d1;
                byte[] bArr6 = r98Var.f1;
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
                if (r98.T0(bArr3, Long.valueOf(r98Var.c1)) && bArr4.length != 0 && r98Var.c1 != 0) {
                    if (r98Var.c != 0) {
                        h98Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i5 = ((e) r98Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(getallsecurevalues, new e98(h98Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) r98Var).currentAccount;
                    dlc.h(i4).t();
                    r98Var.O0 = (byte) 0;
                    r98Var.W1();
                    return;
                }
                TL_account.authorizationForm authorizationform = r98Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    r98Var.E.errors.clear();
                }
                byte[] bArr10 = r98Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new fj7(h98Var, h98Var.b, h98Var.d, (byte) 28));
                    return;
                } else {
                    h98Var.b();
                    return;
                }
            case 8:
                h98 h98Var2 = (h98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                r98 r98Var2 = h98Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    r98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    r98Var2.F1(z9);
                    return;
                }
                return;
            case 9:
                h98 h98Var3 = (h98) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                r98 r98Var3 = h98Var3.e;
                if (tL_secureSecretSettings != null) {
                    r98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    r98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        r98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            r98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            bm.f3(new ni7((Object) h98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            bm.f3(new i38(h98Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = r98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        r98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    r98Var3.d1 = null;
                    r98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new ni7((Object) h98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                he8 he8Var = (he8) this.c;
                View view = (View) this.d;
                xd9 xd9Var = (xd9) this.e;
                boolean z12 = this.b;
                ef8 ef8Var = he8Var.a;
                dk.X(ef8Var.d2, ef8Var.c1, 1, new ex1(he8Var, z12, xd9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                gr9 gr9Var = (gr9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                wr9.k(eVar, z13, new pe8((Object) gr9Var, (Object) trim, (byte) 24));
                return;
            case 13:
                fy9 fy9Var = (fy9) this.c;
                zw9 zw9Var = (zw9) this.d;
                boolean z14 = this.b;
                by9 by9Var = (by9) this.e;
                long j2 = fy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    zw9Var.g();
                    long h = zw9Var.h();
                    qw9 qw9Var = fy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(zw9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(fy9.f(nanoTime));
                    qw9Var.b(r12.toString());
                    fy9Var.g();
                    boolean z15 = h > j2;
                    try {
                        if (!z14 || z15) {
                            File file = zw9Var.a;
                            try {
                                synchronized (zw9Var) {
                                    try {
                                        i6 = zw9Var.t;
                                    } finally {
                                        th = th;
                                        File file2 = file;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    h9f.c(file2);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                fy9Var.u(file, i6, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                                h9f.c(file);
                                fy9Var = fy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            File file3 = zw9Var.a;
                            ?? r0 = fy9Var.k;
                            ?? ux9Var = new ux9(fy9Var, by9Var, file3, h, true);
                            r0.execute(ux9Var);
                            fy9Var = ux9Var;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new sx9(r12, e, b2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = fy9Var;
                }
            case 14:
                nga ngaVar = (nga) this.c;
                k5 k5Var = (k5) this.d;
                pga pgaVar = (pga) this.e;
                boolean z16 = this.b;
                ngaVar.a = qga.B(k5Var.a).z(pgaVar.c, pgaVar.a, pgaVar.x);
                if (z16 && pgaVar.r) {
                    new File(pgaVar.c).delete();
                }
                ngaVar.c.countDown();
                return;
            case 15:
                lja ljaVar = (lja) this.c;
                o23 o23Var = (o23) this.d;
                e84 e84Var = (e84) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ljaVar.b.e(o23Var, e84Var.a, z17);
                return;
            case 16:
                eeb eebVar = (eeb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                de deVar = (de) this.d;
                peb pebVar = eebVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    py6.d0(dlc.t0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        py6.d0(dlc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        pebVar.I1 = tL_messages_stickerSet;
                        pebVar.G0();
                        pebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                dib dibVar = (dib) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                dibVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(dibVar.Z0));
                } catch (Exception e3) {
                    bg4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(dibVar.Z0));
                        } catch (Exception e4) {
                            bg4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                byb bybVar = (byb) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    cyb.d0 = cyb.cm.get(cyb.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (bybVar.c != null) {
                                new File(bybVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        bybVar.c = null;
                        cyb.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        cyb.e0 = str2;
                        String absolutePath = d6d.d(str2).getAbsolutePath();
                        try {
                            String str3 = bybVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(bybVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        bybVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(cyb.e0);
                            bybVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        bybVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        bybVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            bybVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    bybVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                        bybVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                        bybVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                        bybVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    bybVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            bg4.g(th4, true);
                        }
                    }
                    if (!z20 && cyb.M == null) {
                        cyb.K = bybVar;
                        if (cyb.I == cyb.J) {
                            cyb.T = 2000;
                            cyb.U = SystemClock.elapsedRealtime();
                            bm.g3(new kn6((byte) 4), 2100L);
                        }
                    }
                    cyb.I = bybVar;
                    cyb.r1(false, false);
                } catch (Exception e5) {
                    bg4.g(e5, true);
                }
                if (cyb.M == null && !cyb.Q) {
                    lj7.s1(bybVar.F).J4(bybVar, bybVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 19:
                ((thc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ ni7(eeb eebVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = eebVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public /* synthetic */ ni7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ni7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ni7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ni7(EditTextBoldCursor editTextBoldCursor, boolean z, xmc xmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = xmcVar;
        this.e = hashSet;
    }
}
