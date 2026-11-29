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
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pd7(z78 z78Var, View view, l79 l79Var, boolean z, boolean z2) {
        this.a = (byte) 9;
        this.c = z78Var;
        this.d = view;
        this.e = l79Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v87, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Runnable, qr9] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [bs9] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        zj6 zj6Var;
        boolean z;
        Integer num;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        Integer num2;
        Integer num3;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r12;
        long h;
        boolean z2;
        int i7;
        String[] split;
        byte[] bArr3 = null;
        bArr3 = null;
        byte b = 2;
        switch (this.a) {
            case 0:
                ye7 ye7Var = (ye7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    ye7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ye7Var.A5(i, -updates.chat_id, arrayList2);
                ye7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                ce7 ce7Var = (ce7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = ce7Var.a;
                ArrayList arrayList3 = ce7Var.e;
                if (iArr[0] == ce7Var.f) {
                    ce7Var.c = false;
                    ce7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ye7.t1(i8).d4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        ce7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        ce7Var.d = arrayList3.size() >= ce7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        ce7Var.d = true;
                    }
                    op7 f = op7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(ce7Var.b);
                    objArr[c] = ce7Var;
                    f.k(op7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((nh7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                nr7 nr7Var = (nr7) this.c;
                zj6 zj6Var2 = (zj6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = nr7Var.b;
                zj6 zj6Var3 = nr7Var.c;
                zj6 zj6Var4 = nr7Var.f;
                int i9 = nr7Var.J;
                nr7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < zj6Var2.m()) {
                    long j = zj6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) zj6Var3.f(j);
                    if (sparseArray == null) {
                        zj6Var = zj6Var2;
                        z = z5;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) zj6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            zj6 zj6Var5 = zj6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z6 = z5;
                            s67 s67Var = (s67) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (s67Var == null || s67Var.J || (z6 && !s67Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = s67.B0(s67Var.k);
                                Integer num6 = (Integer) zj6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    nr7Var.e.l(B0);
                                    Integer num8 = num7;
                                    i4 = size;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    arrayList = arrayList6;
                                    Integer num9 = num7;
                                    i4 = size;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!nr7Var.getMessagesController().o2(B0)) {
                                        boolean w2 = nr7Var.getMessagesController().w2(B0);
                                        int i12 = nr7Var.J;
                                        if (w2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            nr7Var.J = i13;
                                            nr7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            nr7Var.J = intValue3;
                                            nr7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    zj6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    zj6Var4.l(B0);
                                    nr7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(s67Var);
                                nr7Var.a.remove(s67Var);
                                if (nr7.y(s67Var)) {
                                    nr7Var.K--;
                                }
                                arrayList4.add(s67Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            zj6Var2 = zj6Var5;
                            z5 = z6;
                            arrayList6 = arrayList;
                        }
                        zj6Var = zj6Var2;
                        z = z5;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            zj6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    zj6Var2 = zj6Var;
                    z5 = z;
                }
                if (!arrayList4.isEmpty()) {
                    hm.c3(new cr7(nr7Var, arrayList4, (byte) 1));
                }
                if (i9 != nr7Var.J) {
                    if (nr7Var.L) {
                        nr7Var.Q(nr7Var.M > nr7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        nr7Var.Z(nr7Var.L);
                    }
                    hm.c3(new gr7(nr7Var, zj6Var4.m(), (byte) 1));
                }
                nr7Var.L = false;
                if (nr7Var.S) {
                    nr7Var.S(nr7Var.t());
                    return;
                }
                return;
            case 4:
                wz7 wz7Var = (wz7) this.c;
                ry ryVar = (ry) this.d;
                ry ryVar2 = (ry) this.e;
                boolean z7 = this.b;
                byte b2 = 0;
                wz7Var.f.f(new uz7(wz7Var, ryVar, b2));
                wz7Var.f.f(new uz7(wz7Var, ryVar2, b2));
                wz7Var.E = z7;
                return;
            case 5:
                z28 z28Var = (z28) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                j38 j38Var = z28Var.e;
                j38Var.e1 = passwordsettings.email;
                if (z8) {
                    j38Var.f1 = j38Var.Q0;
                }
                byte[] bArr5 = j38Var.d1;
                byte[] bArr6 = j38Var.f1;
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
                if (j38.S0(bArr3, Long.valueOf(j38Var.c1)) && bArr4.length != 0 && j38Var.c1 != 0) {
                    if (j38Var.c != 0) {
                        z28Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) j38Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new w28(z28Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i5 = ((e) j38Var).currentAccount;
                    aec.h(i5).t();
                    j38Var.O0 = (byte) 0;
                    j38Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = j38Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    j38Var.E.errors.clear();
                }
                byte[] bArr10 = j38Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.c(new kf7((Object) z28Var, (Object) z28Var.b, (Object) z28Var.d, (byte) 19));
                    return;
                } else {
                    z28Var.b();
                    return;
                }
            case 6:
                z28 z28Var2 = (z28) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject2 = (TLObject) this.e;
                boolean z9 = this.b;
                j38 j38Var2 = z28Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject2;
                    j38Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    j38Var2.E1(z9);
                    return;
                }
                return;
            case 7:
                z28 z28Var3 = (z28) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject3;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                j38 j38Var3 = z28Var3.e;
                if (tL_secureSecretSettings != null) {
                    j38Var3.d1 = tL_secureSecretSettings.secure_secret;
                    j38Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        j38Var3.f1 = Utilities.s(bArr, hm.g1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            j38Var3.f1 = Utilities.m(hm.g1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            hm.c3(new pd7((Object) z28Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 5));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            hm.c3(new c97(z28Var3, (byte) 26));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = j38Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        j38Var3.f1 = Utilities.m(hm.g1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    j38Var3.d1 = null;
                    j38Var3.c1 = 0L;
                }
                bArr2 = bArr;
                hm.c3(new pd7((Object) z28Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 5));
                return;
            case 8:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject4 = (TLObject) this.e;
                boolean z11 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject4;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z11);
                    return;
                }
                return;
            case 9:
                z78 z78Var = (z78) this.c;
                View view = (View) this.d;
                l79 l79Var = (l79) this.e;
                boolean z12 = this.b;
                x88 x88Var = z78Var.a;
                jk.X(x88Var.s2, x88Var.r1, 1, new xw1(z78Var, z12, l79Var, view));
                return;
            case 10:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                el9 el9Var = (el9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                ul9.k(eVar, z13, new va8((Object) el9Var, (Object) trim, (byte) 23));
                return;
            case 11:
                bs9 bs9Var = (bs9) this.c;
                vq9 vq9Var = (vq9) this.d;
                boolean z14 = this.b;
                xr9 xr9Var = (xr9) this.e;
                long j2 = bs9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    vq9Var.g();
                    h = vq9Var.h();
                    mq9 mq9Var = bs9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(vq9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(bs9.f(nanoTime));
                    mq9Var.b(r12.toString());
                    bs9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = bs9Var;
                }
                try {
                    if (!z14 || z2) {
                        File file = vq9Var.a;
                        try {
                            synchronized (vq9Var) {
                                try {
                                    i7 = vq9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                g1f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            bs9Var.u(file, i7, 0L, Math.min(j2, h), z14, z2 ? 1 : 2);
                            g1f.c(file);
                            bs9Var = bs9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = vq9Var.a;
                        ?? r0 = bs9Var.k;
                        ?? qr9Var = new qr9(bs9Var, xr9Var, file3, h, true);
                        r0.execute(qr9Var);
                        bs9Var = qr9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new or9(r12, e, b));
                    return;
                }
            case 12:
                gaa gaaVar = (gaa) this.c;
                k5 k5Var = (k5) this.d;
                iaa iaaVar = (iaa) this.e;
                boolean z15 = this.b;
                gaaVar.a = jaa.B(k5Var.a).z(iaaVar.c, iaaVar.a, iaaVar.x);
                if (z15 && iaaVar.r) {
                    new File(iaaVar.c).delete();
                }
                gaaVar.c.countDown();
                return;
            case 13:
                yca ycaVar = (yca) this.c;
                d13 d13Var = (d13) this.d;
                k64 k64Var = (k64) this.e;
                boolean z16 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                ycaVar.b.e(d13Var, k64Var.a, z16);
                return;
            case 14:
                vza vzaVar = (vza) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z17 = this.b;
                ArrayList arrayList7 = vzaVar.l;
                int i14 = vzaVar.a;
                if (iArr2[0] == vzaVar.m) {
                    vzaVar.i = false;
                    vzaVar.m = -1;
                    if (tLObject5 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject5;
                        ye7.t1(i14).k4(tL_payments_savedStarGifts.users, false);
                        ye7.t1(i14).d4(tL_payments_savedStarGifts.chats, false);
                        if (z17) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        vzaVar.k = tL_payments_savedStarGifts.next_offset;
                        vzaVar.n = tL_payments_savedStarGifts.count;
                        vzaVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        vzaVar.j = arrayList7.size() > vzaVar.n || vzaVar.k == null;
                    } else {
                        vzaVar.j = true;
                    }
                    op7.f(i14).k(op7.H3, Long.valueOf(vzaVar.b), vzaVar);
                    return;
                }
                return;
            case 15:
                e7b e7bVar = (e7b) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                boolean z18 = this.b;
                ie ieVar = (ie) this.e;
                p7b p7bVar = e7bVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    iu6.d0(aec.t0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        iu6.d0(aec.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        p7bVar.M1 = tL_messages_stickerSet;
                        p7bVar.M0();
                        p7bVar.U0();
                    }
                }
                ieVar.dismiss();
                return;
            case 16:
                zab zabVar = (zab) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                zabVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(zabVar.Z0));
                } catch (Exception e3) {
                    fd4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(zabVar.Z0));
                        } catch (Exception e4) {
                            fd4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                hm.c3(runnable);
                return;
            case 17:
                String[] strArr = (String[]) this.c;
                arb arbVar = (arb) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    brb.f0 = brb.km.get(brb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (arbVar.c != null) {
                                new File(arbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        arbVar.c = null;
                        brb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        brb.g0 = str2;
                        String absolutePath = lyc.d(str2).getAbsolutePath();
                        try {
                            String str3 = arbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(arbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        arbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(brb.g0);
                            arbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        arbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        arbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            arbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    arbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && hm.Q1(queryParameter2.charAt(6))) {
                                        arbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && hm.Q1(queryParameter2.charAt(13))) {
                                        arbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && hm.Q1(queryParameter2.charAt(20))) {
                                        arbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    arbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            fd4.g(th4, true);
                        }
                    }
                    if (!z20 && brb.M == null) {
                        brb.K = arbVar;
                        if (brb.I == brb.J) {
                            brb.T = 2000;
                            brb.U = SystemClock.elapsedRealtime();
                            hm.d3(new qi6((byte) 4), 2100L);
                        }
                    }
                    brb.I = arbVar;
                    brb.r1(false, false);
                } catch (Exception e5) {
                    fd4.g(e5, true);
                }
                if (brb.M == null && !brb.Q) {
                    ye7.t1(arbVar.F).J4(arbVar, arbVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 18:
                ((rac) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ pd7(ye7 ye7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ye7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ pd7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ pd7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
