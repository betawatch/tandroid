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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ki7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ki7(ee8 ee8Var, View view, ud9 ud9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = ee8Var;
        this.d = view;
        this.e = ud9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, rx9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [cy9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        ro6 ro6Var;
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
                li7 li7Var = (li7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = li7Var.a;
                ArrayList arrayList2 = li7Var.e;
                if (iArr[0] == li7Var.f) {
                    li7Var.c = false;
                    li7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ij7.s1(i7).d4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        li7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        li7Var.d = arrayList2.size() >= li7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        li7Var.d = true;
                    }
                    ov7 f = ov7.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(li7Var.b);
                    objArr[c] = li7Var;
                    f.k(ov7.S3, objArr);
                    return;
                }
                return;
            case 1:
                ((wl7) this.c).q1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((pt7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                qmc qmcVar = (qmc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1(editTextBoldCursor);
                if (!z3 || qmcVar == null) {
                    return;
                }
                qmcVar.a(hashSet);
                return;
            case 4:
                yt7 yt7Var = (yt7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                xn1 xn1Var = (xn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    yt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    yt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = ri3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? yt7Var.a().X1(Long.valueOf(n)) : yt7Var.a().M0(Long.valueOf(-n));
                } else {
                    yt7Var.getClass();
                }
                xn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                mx7 mx7Var = (mx7) this.c;
                ro6 ro6Var2 = (ro6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = mx7Var.b;
                ro6 ro6Var3 = mx7Var.c;
                ro6 ro6Var4 = mx7Var.f;
                int i8 = mx7Var.J;
                mx7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < ro6Var2.m()) {
                    long j = ro6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) ro6Var3.f(j);
                    if (sparseArray == null) {
                        ro6Var = ro6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) ro6Var2.f(j);
                        int i10 = 0;
                        for (int size = arrayList5.size(); i10 < size; size = i3) {
                            ro6 ro6Var5 = ro6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z6 = z5;
                            xa7 xa7Var = (xa7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (xa7Var == null || xa7Var.J || (z6 && !xa7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i9;
                                long B0 = xa7.B0(xa7Var.k);
                                Integer num6 = (Integer) ro6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    mx7Var.e.l(B0);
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
                                    if (!mx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = mx7Var.getMessagesController().v2(B0);
                                        int i11 = mx7Var.J;
                                        if (v2) {
                                            int i12 = i11 - (num10.intValue() > 0 ? 1 : 0);
                                            mx7Var.J = i12;
                                            mx7Var.J = i12 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            mx7Var.J = intValue3;
                                            mx7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    ro6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    ro6Var4.l(B0);
                                    mx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(xa7Var);
                                mx7Var.a.remove(xa7Var);
                                if (mx7.y(xa7Var)) {
                                    mx7Var.K--;
                                }
                                arrayList3.add(xa7Var);
                            }
                            i10++;
                            num4 = num5;
                            i9 = i2;
                            ro6Var2 = ro6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        ro6Var = ro6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            ro6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    ro6Var2 = ro6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    bm.f3(new cx7(mx7Var, arrayList3, (byte) 1));
                }
                if (i8 != mx7Var.J) {
                    if (mx7Var.L) {
                        mx7Var.Q(mx7Var.M > mx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        mx7Var.Z(mx7Var.L);
                    }
                    bm.f3(new gx7(mx7Var, ro6Var4.m(), (byte) 1));
                }
                mx7Var.L = false;
                if (mx7Var.S) {
                    mx7Var.S(mx7Var.t());
                    return;
                }
                return;
            case 6:
                y58 y58Var = (y58) this.c;
                oy oyVar = (oy) this.d;
                oy oyVar2 = (oy) this.e;
                boolean z7 = this.b;
                byte b3 = 0;
                y58Var.f.f(new w58(y58Var, oyVar, b3));
                y58Var.f.f(new w58(y58Var, oyVar2, b3));
                y58Var.E = z7;
                return;
            case 7:
                e98 e98Var = (e98) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                o98 o98Var = e98Var.e;
                o98Var.e1 = passwordsettings.email;
                if (z8) {
                    o98Var.f1 = o98Var.Q0;
                }
                byte[] bArr5 = o98Var.d1;
                byte[] bArr6 = o98Var.f1;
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
                if (o98.T0(bArr3, Long.valueOf(o98Var.c1)) && bArr4.length != 0 && o98Var.c1 != 0) {
                    if (o98Var.c != 0) {
                        e98Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i5 = ((e) o98Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(getallsecurevalues, new b98(e98Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) o98Var).currentAccount;
                    wkc.h(i4).t();
                    o98Var.O0 = (byte) 0;
                    o98Var.W1();
                    return;
                }
                TL_account.authorizationForm authorizationform = o98Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    o98Var.E.errors.clear();
                }
                byte[] bArr10 = o98Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new cj7(e98Var, e98Var.b, e98Var.d, (byte) 28));
                    return;
                } else {
                    e98Var.b();
                    return;
                }
            case 8:
                e98 e98Var2 = (e98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                o98 o98Var2 = e98Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    o98Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    o98Var2.F1(z9);
                    return;
                }
                return;
            case 9:
                e98 e98Var3 = (e98) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                o98 o98Var3 = e98Var3.e;
                if (tL_secureSecretSettings != null) {
                    o98Var3.d1 = tL_secureSecretSettings.secure_secret;
                    o98Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        o98Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            o98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            bm.f3(new ki7((Object) e98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            bm.f3(new e38(e98Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = o98Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        o98Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    o98Var3.d1 = null;
                    o98Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new ki7((Object) e98Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                ee8 ee8Var = (ee8) this.c;
                View view = (View) this.d;
                ud9 ud9Var = (ud9) this.e;
                boolean z12 = this.b;
                bf8 bf8Var = ee8Var.a;
                dk.X(bf8Var.d2, bf8Var.c1, 1, new ex1(ee8Var, z12, ud9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                dr9 dr9Var = (dr9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                tr9.k(eVar, z13, new me8((Object) dr9Var, (Object) trim, (byte) 24));
                return;
            case 13:
                cy9 cy9Var = (cy9) this.c;
                ww9 ww9Var = (ww9) this.d;
                boolean z14 = this.b;
                yx9 yx9Var = (yx9) this.e;
                long j2 = cy9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    ww9Var.g();
                    long h = ww9Var.h();
                    nw9 nw9Var = cy9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(ww9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(cy9.f(nanoTime));
                    nw9Var.b(r12.toString());
                    cy9Var.g();
                    boolean z15 = h > j2;
                    try {
                        if (!z14 || z15) {
                            File file = ww9Var.a;
                            try {
                                synchronized (ww9Var) {
                                    try {
                                        i6 = ww9Var.t;
                                    } finally {
                                        th = th;
                                        File file2 = file;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    x8f.c(file2);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                cy9Var.u(file, i6, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                                x8f.c(file);
                                cy9Var = cy9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            File file3 = ww9Var.a;
                            ?? r0 = cy9Var.k;
                            ?? rx9Var = new rx9(cy9Var, yx9Var, file3, h, true);
                            r0.execute(rx9Var);
                            cy9Var = rx9Var;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new px9(r12, e, b2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = cy9Var;
                }
            case 14:
                kga kgaVar = (kga) this.c;
                k5 k5Var = (k5) this.d;
                mga mgaVar = (mga) this.e;
                boolean z16 = this.b;
                kgaVar.a = nga.B(k5Var.a).z(mgaVar.c, mgaVar.a, mgaVar.x);
                if (z16 && mgaVar.r) {
                    new File(mgaVar.c).delete();
                }
                kgaVar.c.countDown();
                return;
            case 15:
                ija ijaVar = (ija) this.c;
                o23 o23Var = (o23) this.d;
                c84 c84Var = (c84) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ijaVar.b.e(o23Var, c84Var.a, z17);
                return;
            case 16:
                beb bebVar = (beb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                de deVar = (de) this.d;
                meb mebVar = bebVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    my6.d0(wkc.t0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        my6.d0(wkc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        mebVar.I1 = tL_messages_stickerSet;
                        mebVar.G0();
                        mebVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 17:
                whb whbVar = (whb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                whbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(whbVar.Z0));
                } catch (Exception e3) {
                    zf4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(whbVar.Z0));
                        } catch (Exception e4) {
                            zf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                uxb uxbVar = (uxb) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    vxb.d0 = vxb.cm.get(vxb.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (uxbVar.c != null) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        uxbVar.c = null;
                        vxb.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        vxb.e0 = str2;
                        String absolutePath = t5d.d(str2).getAbsolutePath();
                        try {
                            String str3 = uxbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(uxbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        uxbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(vxb.e0);
                            uxbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        uxbVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        uxbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            uxbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    uxbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                        uxbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                        uxbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                        uxbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    uxbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            zf4.g(th4, true);
                        }
                    }
                    if (!z20 && vxb.M == null) {
                        vxb.K = uxbVar;
                        if (vxb.I == vxb.J) {
                            vxb.T = 2000;
                            vxb.U = SystemClock.elapsedRealtime();
                            bm.g3(new in6((byte) 4), 2100L);
                        }
                    }
                    vxb.I = uxbVar;
                    vxb.r1(false, false);
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (vxb.M == null && !vxb.Q) {
                    ij7.s1(uxbVar.F).J4(uxbVar, uxbVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 19:
                ((mhc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ ki7(beb bebVar, TLObject tLObject, boolean z, de deVar) {
        this.a = (byte) 16;
        this.c = bebVar;
        this.e = tLObject;
        this.b = z;
        this.d = deVar;
    }

    public /* synthetic */ ki7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ki7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ki7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ki7(EditTextBoldCursor editTextBoldCursor, boolean z, qmc qmcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = qmcVar;
        this.e = hashSet;
    }
}
