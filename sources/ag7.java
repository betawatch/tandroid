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
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ag7(zb8 zb8Var, View view, nb9 nb9Var, boolean z, boolean z2) {
        this.a = (byte) 12;
        this.c = zb8Var;
        this.d = view;
        this.e = nb9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, nv9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [yv9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        lm6 lm6Var;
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
        Object obj = null;
        r7 = null;
        byte[] bArr3 = null;
        byte b = 2;
        switch (this.a) {
            case 0:
                kh7 kh7Var = (kh7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    kh7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                kh7Var.A5(i, -updates.chat_id, arrayList2);
                kh7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                og7 og7Var = (og7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = og7Var.a;
                ArrayList arrayList3 = og7Var.e;
                if (iArr[0] == og7Var.f) {
                    og7Var.c = false;
                    og7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        kh7.s1(i8).d4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        og7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        og7Var.d = arrayList3.size() >= og7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        og7Var.d = true;
                    }
                    rt7 f = rt7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(og7Var.b);
                    objArr[c] = og7Var;
                    f.k(rt7.S3, objArr);
                    return;
                }
                return;
            case 2:
                ((ak7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                ((sr7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 4:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z5 = this.b;
                fkc fkcVar = (fkc) this.d;
                HashSet hashSet = (HashSet) this.e;
                pl.v1(editTextBoldCursor);
                if (!z5 || fkcVar == null) {
                    return;
                }
                fkcVar.a(hashSet);
                return;
            case 5:
                bs7 bs7Var = (bs7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                qn1 qn1Var = (qn1) this.e;
                boolean z6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bs7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bs7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? bs7Var.a().X1(Long.valueOf(n)) : bs7Var.a().M0(Long.valueOf(-n));
                } else {
                    bs7Var.getClass();
                }
                qn1Var.a(obj, Boolean.valueOf(z6));
                return;
            case 6:
                qv7 qv7Var = (qv7) this.c;
                lm6 lm6Var2 = (lm6) this.d;
                boolean z7 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = qv7Var.b;
                lm6 lm6Var3 = qv7Var.c;
                lm6 lm6Var4 = qv7Var.f;
                int i9 = qv7Var.J;
                qv7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < lm6Var2.m()) {
                    long j = lm6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) lm6Var3.f(j);
                    if (sparseArray == null) {
                        lm6Var = lm6Var2;
                        z = z7;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) lm6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            lm6 lm6Var5 = lm6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z8 = z7;
                            e97 e97Var = (e97) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (e97Var == null || e97Var.J || (z8 && !e97Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = e97.B0(e97Var.k);
                                Integer num6 = (Integer) lm6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    qv7Var.e.l(B0);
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
                                    if (!qv7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = qv7Var.getMessagesController().v2(B0);
                                        int i12 = qv7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            qv7Var.J = i13;
                                            qv7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            qv7Var.J = intValue3;
                                            qv7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    lm6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    lm6Var4.l(B0);
                                    qv7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(e97Var);
                                qv7Var.a.remove(e97Var);
                                if (qv7.y(e97Var)) {
                                    qv7Var.K--;
                                }
                                arrayList4.add(e97Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            lm6Var2 = lm6Var5;
                            z7 = z8;
                            arrayList6 = arrayList;
                        }
                        lm6Var = lm6Var2;
                        z = z7;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            lm6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    lm6Var2 = lm6Var;
                    z7 = z;
                }
                if (!arrayList4.isEmpty()) {
                    pl.e3(new fv7(qv7Var, arrayList4, (byte) 1));
                }
                if (i9 != qv7Var.J) {
                    if (qv7Var.L) {
                        qv7Var.Q(qv7Var.M > qv7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        qv7Var.Z(qv7Var.L);
                    }
                    pl.e3(new jv7(qv7Var, lm6Var4.m(), (byte) 1));
                }
                qv7Var.L = false;
                if (qv7Var.S) {
                    qv7Var.S(qv7Var.t());
                    return;
                }
                return;
            case 7:
                u38 u38Var = (u38) this.c;
                ey eyVar = (ey) this.d;
                ey eyVar2 = (ey) this.e;
                boolean z9 = this.b;
                byte b2 = 0;
                u38Var.f.f(new r38(u38Var, eyVar, b2));
                u38Var.f.f(new r38(u38Var, eyVar2, b2));
                u38Var.E = z9;
                return;
            case 8:
                a78 a78Var = (a78) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z10 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                k78 k78Var = a78Var.e;
                k78Var.e1 = passwordsettings.email;
                if (z10) {
                    k78Var.f1 = k78Var.Q0;
                }
                byte[] bArr5 = k78Var.d1;
                byte[] bArr6 = k78Var.f1;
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
                if (k78.S0(bArr3, Long.valueOf(k78Var.c1)) && bArr4.length != 0 && k78Var.c1 != 0) {
                    if (k78Var.c != 0) {
                        a78Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) k78Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new x68(a78Var, (byte) 1));
                    return;
                }
                if (z10) {
                    i5 = ((e) k78Var).currentAccount;
                    nic.h(i5).t();
                    k78Var.O0 = (byte) 0;
                    k78Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = k78Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    k78Var.E.errors.clear();
                }
                byte[] bArr10 = k78Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new wh7((Object) a78Var, (Object) a78Var.b, (Object) a78Var.d, (byte) 25));
                    return;
                } else {
                    a78Var.b();
                    return;
                }
            case 9:
                a78 a78Var2 = (a78) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z11 = this.b;
                k78 k78Var2 = a78Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    k78Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    k78Var2.E1(z11);
                    return;
                }
                return;
            case 10:
                a78 a78Var3 = (a78) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z12 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                k78 k78Var3 = a78Var3.e;
                if (tL_secureSecretSettings != null) {
                    k78Var3.d1 = tL_secureSecretSettings.secure_secret;
                    k78Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        k78Var3.f1 = Utilities.s(bArr, pl.i1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            k78Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            pl.e3(new ag7((Object) a78Var3, (Object) passwordsettings2, z12, (Object) bArr2, (byte) 8));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            pl.e3(new s58(a78Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = k78Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        k78Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    k78Var3.d1 = null;
                    k78Var3.c1 = 0L;
                }
                bArr2 = bArr;
                pl.e3(new ag7((Object) a78Var3, (Object) passwordsettings2, z12, (Object) bArr2, (byte) 8));
                return;
            case 11:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z13 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.b0 = password2;
                    TwoStepVerificationActivity.f0(password2);
                    pVar.G0(z13);
                    return;
                }
                return;
            case 12:
                zb8 zb8Var = (zb8) this.c;
                View view = (View) this.d;
                nb9 nb9Var = (nb9) this.e;
                boolean z14 = this.b;
                wc8 wc8Var = zb8Var.a;
                rj.X(wc8Var.w2, wc8Var.v1, 1, new yw1(zb8Var, z14, nb9Var, view));
                return;
            case 13:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z15 = this.b;
                ap9 ap9Var = (ap9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                qp9.k(eVar, z15, new ue8((Object) ap9Var, (Object) trim, (byte) 23));
                return;
            case 14:
                yv9 yv9Var = (yv9) this.c;
                su9 su9Var = (su9) this.d;
                boolean z16 = this.b;
                uv9 uv9Var = (uv9) this.e;
                long j2 = yv9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    su9Var.g();
                    h = su9Var.h();
                    ju9 ju9Var = yv9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(su9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(yv9.f(nanoTime));
                    ju9Var.b(r12.toString());
                    yv9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = yv9Var;
                }
                try {
                    if (!z16 || z2) {
                        File file = su9Var.a;
                        try {
                            synchronized (su9Var) {
                                try {
                                    i7 = su9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                l6f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            yv9Var.u(file, i7, 0L, Math.min(j2, h), z16, z2 ? 1 : 2);
                            l6f.c(file);
                            yv9Var = yv9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = su9Var.a;
                        ?? r0 = yv9Var.k;
                        ?? nv9Var = new nv9(yv9Var, uv9Var, file3, h, true);
                        r0.execute(nv9Var);
                        yv9Var = nv9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new lv9(r12, e, b));
                    return;
                }
            case 15:
                hea heaVar = (hea) this.c;
                k5 k5Var = (k5) this.d;
                jea jeaVar = (jea) this.e;
                boolean z17 = this.b;
                heaVar.a = kea.B(k5Var.a).z(jeaVar.c, jeaVar.a, jeaVar.x);
                if (z17 && jeaVar.r) {
                    new File(jeaVar.c).delete();
                }
                heaVar.c.countDown();
                return;
            case 16:
                zga zgaVar = (zga) this.c;
                u13 u13Var = (u13) this.d;
                h74 h74Var = (h74) this.e;
                boolean z18 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                zgaVar.b.e(u13Var, h74Var.a, z18);
                return;
            case 17:
                f4b f4bVar = (f4b) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z19 = this.b;
                ArrayList arrayList7 = f4bVar.l;
                int i14 = f4bVar.a;
                if (iArr2[0] == f4bVar.m) {
                    f4bVar.i = false;
                    f4bVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        kh7.s1(i14).k4(tL_payments_savedStarGifts.users, false);
                        kh7.s1(i14).d4(tL_payments_savedStarGifts.chats, false);
                        if (z19) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        f4bVar.k = tL_payments_savedStarGifts.next_offset;
                        f4bVar.n = tL_payments_savedStarGifts.count;
                        f4bVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        f4bVar.j = arrayList7.size() > f4bVar.n || f4bVar.k == null;
                    } else {
                        f4bVar.j = true;
                    }
                    rt7.f(i14).k(rt7.J3, Long.valueOf(f4bVar.b), f4bVar);
                    return;
                }
                return;
            case 18:
                obb obbVar = (obb) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z20 = this.b;
                qd qdVar = (qd) this.e;
                zbb zbbVar = obbVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    sw6.d0(nic.t0).M1(tL_messages_stickerSet, true);
                    if (z20) {
                        sw6.d0(nic.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        zbbVar.I1 = tL_messages_stickerSet;
                        zbbVar.G0();
                        zbbVar.O0();
                    }
                }
                qdVar.dismiss();
                return;
            case 19:
                lfb lfbVar = (lfb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z21 = this.b;
                Runnable runnable = (Runnable) this.e;
                lfbVar.getClass();
                try {
                    bitmap.compress(z21 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(lfbVar.Z0));
                } catch (Exception e3) {
                    ef4.g(e3, false);
                    if (z21) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(lfbVar.Z0));
                        } catch (Exception e4) {
                            ef4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                pl.e3(runnable);
                return;
            case 20:
                String[] strArr = (String[]) this.c;
                kvb kvbVar = (kvb) this.d;
                boolean z22 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    lvb.f0 = lvb.km.get(lvb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (kvbVar.c != null) {
                                new File(kvbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        kvbVar.c = null;
                        lvb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        lvb.g0 = str2;
                        String absolutePath = i3d.d(str2).getAbsolutePath();
                        try {
                            String str3 = kvbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(kvbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        kvbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(lvb.g0);
                            kvbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        kvbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        kvbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            kvbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    kvbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && pl.S1(queryParameter2.charAt(6))) {
                                        kvbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && pl.S1(queryParameter2.charAt(13))) {
                                        kvbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && pl.S1(queryParameter2.charAt(20))) {
                                        kvbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    kvbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            ef4.g(th4, true);
                        }
                    }
                    if (!z22 && lvb.M == null) {
                        lvb.K = kvbVar;
                        if (lvb.I == lvb.J) {
                            lvb.T = 2000;
                            lvb.U = SystemClock.elapsedRealtime();
                            pl.f3(new cl6((byte) 4), 2100L);
                        }
                    }
                    lvb.I = kvbVar;
                    lvb.r1(false, false);
                } catch (Exception e5) {
                    ef4.g(e5, true);
                }
                if (lvb.M == null && !lvb.Q) {
                    kh7.s1(kvbVar.F).J4(kvbVar, kvbVar.i(false), z22, false);
                }
                c1Var.run();
                return;
            case 21:
                ((efc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ ag7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ag7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ag7(Object obj, boolean z, Object obj2, AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = abstractCollection;
    }
}
