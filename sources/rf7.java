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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ rf7(qa8 qa8Var, View view, ga9 ga9Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = qa8Var;
        this.d = view;
        this.e = ga9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [iu9, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [tu9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        bm6 bm6Var;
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
                ah7 ah7Var = (ah7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    ah7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ah7Var.A5(i, -updates.chat_id, arrayList2);
                ah7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                eg7 eg7Var = (eg7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = eg7Var.a;
                ArrayList arrayList3 = eg7Var.e;
                if (iArr[0] == eg7Var.f) {
                    eg7Var.c = false;
                    eg7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ah7.s1(i8).d4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        eg7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        eg7Var.d = arrayList3.size() >= eg7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        eg7Var.d = true;
                    }
                    es7 f = es7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(eg7Var.b);
                    objArr[c] = eg7Var;
                    f.k(es7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((pj7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                gr7 gr7Var = (gr7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rn1 rn1Var = (rn1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    gr7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    gr7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = vh3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? gr7Var.a().X1(Long.valueOf(n)) : gr7Var.a().M0(Long.valueOf(-n));
                } else {
                    gr7Var.getClass();
                }
                rn1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                fu7 fu7Var = (fu7) this.c;
                bm6 bm6Var2 = (bm6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = fu7Var.b;
                bm6 bm6Var3 = fu7Var.c;
                bm6 bm6Var4 = fu7Var.f;
                int i9 = fu7Var.J;
                fu7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < bm6Var2.m()) {
                    long j = bm6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) bm6Var3.f(j);
                    if (sparseArray == null) {
                        bm6Var = bm6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) bm6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            bm6 bm6Var5 = bm6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            u87 u87Var = (u87) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (u87Var == null || u87Var.J || (z7 && !u87Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = u87.B0(u87Var.k);
                                Integer num6 = (Integer) bm6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList6;
                                    fu7Var.e.l(B0);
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
                                    if (!fu7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = fu7Var.getMessagesController().v2(B0);
                                        int i12 = fu7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            fu7Var.J = i13;
                                            fu7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            fu7Var.J = intValue3;
                                            fu7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    bm6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    bm6Var4.l(B0);
                                    fu7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(u87Var);
                                fu7Var.a.remove(u87Var);
                                if (fu7.y(u87Var)) {
                                    fu7Var.K--;
                                }
                                arrayList4.add(u87Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            bm6Var2 = bm6Var5;
                            z6 = z7;
                            arrayList6 = arrayList;
                        }
                        bm6Var = bm6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            bm6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    bm6Var2 = bm6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    pl.e3(new ut7(fu7Var, arrayList4, (byte) 1));
                }
                if (i9 != fu7Var.J) {
                    if (fu7Var.L) {
                        fu7Var.Q(fu7Var.M > fu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        fu7Var.Z(fu7Var.L);
                    }
                    pl.e3(new yt7(fu7Var, bm6Var4.m(), (byte) 1));
                }
                fu7Var.L = false;
                if (fu7Var.S) {
                    fu7Var.S(fu7Var.t());
                    return;
                }
                return;
            case 5:
                m28 m28Var = (m28) this.c;
                ey eyVar = (ey) this.d;
                ey eyVar2 = (ey) this.e;
                boolean z8 = this.b;
                byte b2 = 0;
                m28Var.f.f(new k28(m28Var, eyVar, b2));
                m28Var.f.f(new k28(m28Var, eyVar2, b2));
                m28Var.E = z8;
                return;
            case 6:
                q58 q58Var = (q58) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                b68 b68Var = q58Var.e;
                b68Var.e1 = passwordsettings.email;
                if (z9) {
                    b68Var.f1 = b68Var.Q0;
                }
                byte[] bArr5 = b68Var.d1;
                byte[] bArr6 = b68Var.f1;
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
                if (b68.S0(bArr3, Long.valueOf(b68Var.c1)) && bArr4.length != 0 && b68Var.c1 != 0) {
                    if (b68Var.c != 0) {
                        q58Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) b68Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new n58(q58Var, (byte) 1));
                    return;
                }
                if (z9) {
                    i5 = ((e) b68Var).currentAccount;
                    ygc.h(i5).t();
                    b68Var.O0 = (byte) 0;
                    b68Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = b68Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    b68Var.E.errors.clear();
                }
                byte[] bArr10 = b68Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new vh7(q58Var, q58Var.b, q58Var.d, (byte) 24));
                    return;
                } else {
                    q58Var.b();
                    return;
                }
            case 7:
                q58 q58Var2 = (q58) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                b68 b68Var2 = q58Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    b68Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    b68Var2.E1(z10);
                    return;
                }
                return;
            case 8:
                q58 q58Var3 = (q58) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z11 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                b68 b68Var3 = q58Var3.e;
                if (tL_secureSecretSettings != null) {
                    b68Var3.d1 = tL_secureSecretSettings.secure_secret;
                    b68Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        b68Var3.f1 = Utilities.s(bArr, pl.i1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            b68Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            pl.e3(new rf7((Object) q58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            pl.e3(new pf7(q58Var3, (byte) 28));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = b68Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        b68Var3.f1 = Utilities.m(pl.i1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    b68Var3.d1 = null;
                    b68Var3.c1 = 0L;
                }
                bArr2 = bArr;
                pl.e3(new rf7((Object) q58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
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
                qa8 qa8Var = (qa8) this.c;
                View view = (View) this.d;
                ga9 ga9Var = (ga9) this.e;
                boolean z13 = this.b;
                ob8 ob8Var = qa8Var.a;
                rj.X(ob8Var.w2, ob8Var.v1, 1, new zw1(qa8Var, z13, ga9Var, view));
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
                ko9.k(eVar, z14, new md8((Object) un9Var, (Object) trim, (byte) 23));
                return;
            case 12:
                tu9 tu9Var = (tu9) this.c;
                nt9 nt9Var = (nt9) this.d;
                boolean z15 = this.b;
                pu9 pu9Var = (pu9) this.e;
                long j2 = tu9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    nt9Var.g();
                    h = nt9Var.h();
                    et9 et9Var = tu9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(nt9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(tu9.f(nanoTime));
                    et9Var.b(r12.toString());
                    tu9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r12 = tu9Var;
                }
                try {
                    if (!z15 || z2) {
                        File file = nt9Var.a;
                        try {
                            synchronized (nt9Var) {
                                try {
                                    i7 = nt9Var.t;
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
                            tu9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            r4f.c(file);
                            tu9Var = tu9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = nt9Var.a;
                        ?? r0 = tu9Var.k;
                        ?? iu9Var = new iu9(tu9Var, pu9Var, file3, h, true);
                        r0.execute(iu9Var);
                        tu9Var = iu9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r12.i.post(new gu9(r12, e, b));
                    return;
                }
            case 13:
                ada adaVar = (ada) this.c;
                k5 k5Var = (k5) this.d;
                cda cdaVar = (cda) this.e;
                boolean z16 = this.b;
                adaVar.a = dda.B(k5Var.a).z(cdaVar.c, cdaVar.a, cdaVar.x);
                if (z16 && cdaVar.r) {
                    new File(cdaVar.c).delete();
                }
                adaVar.c.countDown();
                return;
            case 14:
                sfa sfaVar = (sfa) this.c;
                v13 v13Var = (v13) this.d;
                i74 i74Var = (i74) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                sfaVar.b.e(v13Var, i74Var.a, z17);
                return;
            case 15:
                t2b t2bVar = (t2b) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ArrayList arrayList7 = t2bVar.l;
                int i14 = t2bVar.a;
                if (iArr2[0] == t2bVar.m) {
                    t2bVar.i = false;
                    t2bVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        ah7.s1(i14).k4(tL_payments_savedStarGifts.users, false);
                        ah7.s1(i14).d4(tL_payments_savedStarGifts.chats, false);
                        if (z18) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        t2bVar.k = tL_payments_savedStarGifts.next_offset;
                        t2bVar.n = tL_payments_savedStarGifts.count;
                        t2bVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        t2bVar.j = arrayList7.size() > t2bVar.n || t2bVar.k == null;
                    } else {
                        t2bVar.j = true;
                    }
                    es7.f(i14).k(es7.H3, Long.valueOf(t2bVar.b), t2bVar);
                    return;
                }
                return;
            case 16:
                cab cabVar = (cab) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z19 = this.b;
                qd qdVar = (qd) this.e;
                nab nabVar = cabVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    iw6.d0(ygc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        iw6.d0(ygc.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        nabVar.I1 = tL_messages_stickerSet;
                        nabVar.G0();
                        nabVar.O0();
                    }
                }
                qdVar.dismiss();
                return;
            case 17:
                wdb wdbVar = (wdb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                wdbVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(wdbVar.Z0));
                } catch (Exception e3) {
                    ve4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(wdbVar.Z0));
                        } catch (Exception e4) {
                            ve4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                pl.e3(runnable);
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
                        String absolutePath = s1d.d(str2).getAbsolutePath();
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
                                    if (queryParameter2.length() >= 13 && pl.S1(queryParameter2.charAt(6))) {
                                        vtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && pl.S1(queryParameter2.charAt(13))) {
                                        vtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && pl.S1(queryParameter2.charAt(20))) {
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
                            ve4.g(th4, true);
                        }
                    }
                    if (!z21 && wtb.M == null) {
                        wtb.K = vtbVar;
                        if (wtb.I == wtb.J) {
                            wtb.T = 2000;
                            wtb.U = SystemClock.elapsedRealtime();
                            pl.f3(new sk6((byte) 4), 2100L);
                        }
                    }
                    wtb.I = vtbVar;
                    wtb.r1(false, false);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                if (wtb.M == null && !wtb.Q) {
                    ah7.s1(vtbVar.F).J4(vtbVar, vtbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 19:
                ((pdc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ rf7(ah7 ah7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ah7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ rf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ rf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
