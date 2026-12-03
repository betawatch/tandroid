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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ pf7(pa8 pa8Var, View view, ea9 ea9Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = pa8Var;
        this.d = view;
        this.e = ea9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [hu9, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [su9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        zl6 zl6Var;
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
        byte b = 2;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                yg7 yg7Var = (yg7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    yg7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                yg7Var.y5(i, -updates.chat_id, arrayList2);
                yg7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                cg7 cg7Var = (cg7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = cg7Var.a;
                ArrayList arrayList3 = cg7Var.e;
                if (iArr[0] == cg7Var.f) {
                    cg7Var.c = false;
                    cg7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        yg7.s1(i8).b4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        cg7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        cg7Var.d = arrayList3.size() >= cg7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        cg7Var.d = true;
                    }
                    ds7 f = ds7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(cg7Var.b);
                    objArr[c] = cg7Var;
                    f.k(ds7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((oj7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                fr7 fr7Var = (fr7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                qn1 qn1Var = (qn1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    fr7Var.a().i4(tL_contacts_resolvedPeer.users, false);
                    fr7Var.a().b4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? fr7Var.a().X1(Long.valueOf(n)) : fr7Var.a().M0(Long.valueOf(-n));
                } else {
                    fr7Var.getClass();
                }
                qn1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                eu7 eu7Var = (eu7) this.c;
                zl6 zl6Var2 = (zl6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = eu7Var.b;
                zl6 zl6Var3 = eu7Var.c;
                zl6 zl6Var4 = eu7Var.f;
                int i9 = eu7Var.J;
                eu7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < zl6Var2.m()) {
                    long j = zl6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) zl6Var3.f(j);
                    if (sparseArray == null) {
                        zl6Var = zl6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) zl6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            zl6 zl6Var5 = zl6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            s87 s87Var = (s87) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (s87Var == null || s87Var.J || (z7 && !s87Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = s87.B0(s87Var.k);
                                Integer num6 = (Integer) zl6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    eu7Var.e.l(B0);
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
                                    if (!eu7Var.getMessagesController().n2(B0)) {
                                        boolean u2 = eu7Var.getMessagesController().u2(B0);
                                        int i12 = eu7Var.J;
                                        if (u2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            eu7Var.J = i13;
                                            eu7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            eu7Var.J = intValue3;
                                            eu7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    zl6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    zl6Var4.l(B0);
                                    eu7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(s87Var);
                                eu7Var.a.remove(s87Var);
                                if (eu7.y(s87Var)) {
                                    eu7Var.K--;
                                }
                                arrayList4.add(s87Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            zl6Var2 = zl6Var5;
                            z6 = z7;
                            arrayList6 = arrayList;
                        }
                        zl6Var = zl6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            zl6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    zl6Var2 = zl6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    ol.d3(new tt7(eu7Var, arrayList4, (byte) 1));
                }
                if (i9 != eu7Var.J) {
                    if (eu7Var.L) {
                        eu7Var.Q(eu7Var.M > eu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        eu7Var.Z(eu7Var.L);
                    }
                    ol.d3(new xt7(eu7Var, zl6Var4.m(), (byte) 1));
                }
                eu7Var.L = false;
                if (eu7Var.S) {
                    eu7Var.S(eu7Var.t());
                    return;
                }
                return;
            case 5:
                l28 l28Var = (l28) this.c;
                dy dyVar = (dy) this.d;
                dy dyVar2 = (dy) this.e;
                boolean z8 = this.b;
                byte b2 = 0;
                l28Var.f.f(new j28(l28Var, dyVar, b2));
                l28Var.f.f(new j28(l28Var, dyVar2, b2));
                l28Var.E = z8;
                return;
            case 6:
                p58 p58Var = (p58) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                a68 a68Var = p58Var.e;
                a68Var.e1 = passwordsettings.email;
                if (z9) {
                    a68Var.f1 = a68Var.Q0;
                }
                byte[] bArr5 = a68Var.d1;
                byte[] bArr6 = a68Var.f1;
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
                if (a68.S0(bArr3, Long.valueOf(a68Var.c1)) && bArr4.length != 0 && a68Var.c1 != 0) {
                    if (a68Var.c != 0) {
                        p58Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) a68Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new m58(p58Var, (byte) 1));
                    return;
                }
                if (z9) {
                    i5 = ((e) a68Var).currentAccount;
                    xgc.h(i5).t();
                    a68Var.O0 = (byte) 0;
                    a68Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = a68Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    a68Var.E.errors.clear();
                }
                byte[] bArr10 = a68Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.c(new th7(p58Var, p58Var.b, p58Var.d, (byte) 24));
                    return;
                } else {
                    p58Var.b();
                    return;
                }
            case 7:
                p58 p58Var2 = (p58) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                a68 a68Var2 = p58Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    a68Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    a68Var2.E1(z10);
                    return;
                }
                return;
            case 8:
                p58 p58Var3 = (p58) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z11 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                a68 a68Var3 = p58Var3.e;
                if (tL_secureSecretSettings != null) {
                    a68Var3.d1 = tL_secureSecretSettings.secure_secret;
                    a68Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        a68Var3.f1 = Utilities.s(bArr, ol.h1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            a68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            ol.d3(new pf7((Object) p58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            ol.d3(new nf7(p58Var3, (byte) 28));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = a68Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        a68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    a68Var3.d1 = null;
                    a68Var3.c1 = 0L;
                }
                bArr2 = bArr;
                ol.d3(new pf7((Object) p58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                return;
            case 9:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z12 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z12);
                    return;
                }
                return;
            case 10:
                pa8 pa8Var = (pa8) this.c;
                View view = (View) this.d;
                ea9 ea9Var = (ea9) this.e;
                boolean z13 = this.b;
                nb8 nb8Var = pa8Var.a;
                qj.X(nb8Var.w2, nb8Var.v1, 1, new yw1(pa8Var, z13, ea9Var, view));
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                un9 un9Var = (un9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                ko9.k(eVar, z14, new ld8((Object) un9Var, (Object) trim, (byte) 23));
                return;
            case 12:
                su9 su9Var = (su9) this.c;
                mt9 mt9Var = (mt9) this.d;
                boolean z15 = this.b;
                ou9 ou9Var = (ou9) this.e;
                long j2 = su9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    mt9Var.g();
                    h = mt9Var.h();
                    dt9 dt9Var = su9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(mt9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(su9.f(nanoTime));
                    dt9Var.b(r12.toString());
                    su9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = su9Var;
                }
                try {
                    if (!z15 || z2) {
                        File file = mt9Var.a;
                        try {
                            synchronized (mt9Var) {
                                try {
                                    i7 = mt9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                r4f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            su9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            r4f.c(file);
                            su9Var = su9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = mt9Var.a;
                        ?? r0 = su9Var.k;
                        ?? hu9Var = new hu9(su9Var, ou9Var, file3, h, true);
                        r0.execute(hu9Var);
                        su9Var = hu9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new fu9(r12, e, b));
                    return;
                }
            case 13:
                zca zcaVar = (zca) this.c;
                k5 k5Var = (k5) this.d;
                bda bdaVar = (bda) this.e;
                boolean z16 = this.b;
                zcaVar.a = cda.B(k5Var.a).z(bdaVar.c, bdaVar.a, bdaVar.x);
                if (z16 && bdaVar.r) {
                    new File(bdaVar.c).delete();
                }
                zcaVar.c.countDown();
                return;
            case 14:
                rfa rfaVar = (rfa) this.c;
                u13 u13Var = (u13) this.d;
                h74 h74Var = (h74) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                rfaVar.b.e(u13Var, h74Var.a, z17);
                return;
            case 15:
                s2b s2bVar = (s2b) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ArrayList arrayList7 = s2bVar.l;
                int i14 = s2bVar.a;
                if (iArr2[0] == s2bVar.m) {
                    s2bVar.i = false;
                    s2bVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        yg7.s1(i14).i4(tL_payments_savedStarGifts.users, false);
                        yg7.s1(i14).b4(tL_payments_savedStarGifts.chats, false);
                        if (z18) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        s2bVar.k = tL_payments_savedStarGifts.next_offset;
                        s2bVar.n = tL_payments_savedStarGifts.count;
                        s2bVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        s2bVar.j = arrayList7.size() > s2bVar.n || s2bVar.k == null;
                    } else {
                        s2bVar.j = true;
                    }
                    ds7.f(i14).k(ds7.H3, Long.valueOf(s2bVar.b), s2bVar);
                    return;
                }
                return;
            case 16:
                bab babVar = (bab) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z19 = this.b;
                pd pdVar = (pd) this.e;
                mab mabVar = babVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    gw6.d0(xgc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        gw6.d0(xgc.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        mabVar.I1 = tL_messages_stickerSet;
                        mabVar.G0();
                        mabVar.O0();
                    }
                }
                pdVar.dismiss();
                return;
            case 17:
                vdb vdbVar = (vdb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                vdbVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(vdbVar.Z0));
                } catch (Exception e3) {
                    ue4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(vdbVar.Z0));
                        } catch (Exception e4) {
                            ue4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                ol.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                vtb vtbVar = (vtb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    wtb.f0 = wtb.km.get(wtb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (vtbVar.c != null) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        vtbVar.c = null;
                        wtb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        wtb.g0 = str2;
                        String absolutePath = r1d.d(str2).getAbsolutePath();
                        try {
                            String str3 = vtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(vtbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        vtbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(wtb.g0);
                            vtbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        vtbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        vtbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            vtbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    vtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && ol.R1(queryParameter2.charAt(6))) {
                                        vtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && ol.R1(queryParameter2.charAt(13))) {
                                        vtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && ol.R1(queryParameter2.charAt(20))) {
                                        vtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    vtbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            ue4.g(th4, true);
                        }
                    }
                    if (!z21 && wtb.M == null) {
                        wtb.K = vtbVar;
                        if (wtb.I == wtb.J) {
                            wtb.T = 2000;
                            wtb.U = SystemClock.elapsedRealtime();
                            ol.e3(new qk6((byte) 4), 2100L);
                        }
                    }
                    wtb.I = vtbVar;
                    wtb.r1(false, false);
                } catch (Exception e5) {
                    ue4.g(e5, true);
                }
                if (wtb.M == null && !wtb.Q) {
                    yg7.s1(vtbVar.F).H4(vtbVar, vtbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 19:
                ((odc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ pf7(yg7 yg7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = yg7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ pf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ pf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
