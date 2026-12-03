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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qf7(qa8 qa8Var, View view, fa9 fa9Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = qa8Var;
        this.d = view;
        this.e = fa9Var;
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
        am6 am6Var;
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
                zg7 zg7Var = (zg7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    zg7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                zg7Var.y5(i, -updates.chat_id, arrayList2);
                zg7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                dg7 dg7Var = (dg7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = dg7Var.a;
                ArrayList arrayList3 = dg7Var.e;
                if (iArr[0] == dg7Var.f) {
                    dg7Var.c = false;
                    dg7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        zg7.s1(i8).b4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        dg7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        dg7Var.d = arrayList3.size() >= dg7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        dg7Var.d = true;
                    }
                    es7 f = es7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(dg7Var.b);
                    objArr[c] = dg7Var;
                    f.k(es7.Q3, objArr);
                    return;
                }
                return;
            case 2:
                ((pj7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                gr7 gr7Var = (gr7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                qn1 qn1Var = (qn1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    gr7Var.a().i4(tL_contacts_resolvedPeer.users, false);
                    gr7Var.a().b4(tL_contacts_resolvedPeer.chats, false);
                    long n = uh3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? gr7Var.a().X1(Long.valueOf(n)) : gr7Var.a().M0(Long.valueOf(-n));
                } else {
                    gr7Var.getClass();
                }
                qn1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                fu7 fu7Var = (fu7) this.c;
                am6 am6Var2 = (am6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = fu7Var.b;
                am6 am6Var3 = fu7Var.c;
                am6 am6Var4 = fu7Var.f;
                int i9 = fu7Var.J;
                fu7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < am6Var2.m()) {
                    long j = am6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) am6Var3.f(j);
                    if (sparseArray == null) {
                        am6Var = am6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) am6Var2.f(j);
                        int i11 = 0;
                        for (int size = arrayList6.size(); i11 < size; size = i4) {
                            am6 am6Var5 = am6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            t87 t87Var = (t87) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (t87Var == null || t87Var.J || (z7 && !t87Var.I)) {
                                i3 = i10;
                                arrayList = arrayList6;
                                i4 = size;
                            } else {
                                i3 = i10;
                                long B0 = t87.B0(t87Var.k);
                                Integer num6 = (Integer) am6Var4.f(B0);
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
                                        boolean u2 = fu7Var.getMessagesController().u2(B0);
                                        int i12 = fu7Var.J;
                                        if (u2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            fu7Var.J = i13;
                                            fu7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            fu7Var.J = intValue3;
                                            fu7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    am6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    am6Var4.l(B0);
                                    fu7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(t87Var);
                                fu7Var.a.remove(t87Var);
                                if (fu7.y(t87Var)) {
                                    fu7Var.K--;
                                }
                                arrayList4.add(t87Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            am6Var2 = am6Var5;
                            z6 = z7;
                            arrayList6 = arrayList;
                        }
                        am6Var = am6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            am6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    am6Var2 = am6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    ol.d3(new ut7(fu7Var, arrayList4, (byte) 1));
                }
                if (i9 != fu7Var.J) {
                    if (fu7Var.L) {
                        fu7Var.Q(fu7Var.M > fu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        fu7Var.Z(fu7Var.L);
                    }
                    ol.d3(new yt7(fu7Var, am6Var4.m(), (byte) 1));
                }
                fu7Var.L = false;
                if (fu7Var.S) {
                    fu7Var.S(fu7Var.t());
                    return;
                }
                return;
            case 5:
                m28 m28Var = (m28) this.c;
                dy dyVar = (dy) this.d;
                dy dyVar2 = (dy) this.e;
                boolean z8 = this.b;
                byte b2 = 0;
                m28Var.f.f(new k28(m28Var, dyVar, b2));
                m28Var.f.f(new k28(m28Var, dyVar2, b2));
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
                    Utilities.e.c(new uh7(q58Var, q58Var.b, q58Var.d, (byte) 24));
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
                        b68Var3.f1 = Utilities.s(bArr, ol.h1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            b68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            ol.d3(new qf7((Object) q58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            ol.d3(new of7(q58Var3, (byte) 28));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = b68Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        b68Var3.f1 = Utilities.m(ol.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    b68Var3.d1 = null;
                    b68Var3.c1 = 0L;
                }
                bArr2 = bArr;
                ol.d3(new qf7((Object) q58Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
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
                fa9 fa9Var = (fa9) this.e;
                boolean z13 = this.b;
                ob8 ob8Var = qa8Var.a;
                qj.X(ob8Var.w2, ob8Var.v1, 1, new yw1(qa8Var, z13, fa9Var, view));
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                vn9 vn9Var = (vn9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                lo9.k(eVar, z14, new md8((Object) vn9Var, (Object) trim, (byte) 23));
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
                                                s4f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            tu9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            s4f.c(file);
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
                u13 u13Var = (u13) this.d;
                h74 h74Var = (h74) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                sfaVar.b.e(u13Var, h74Var.a, z17);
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
                        zg7.s1(i14).i4(tL_payments_savedStarGifts.users, false);
                        zg7.s1(i14).b4(tL_payments_savedStarGifts.chats, false);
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
                pd pdVar = (pd) this.e;
                nab nabVar = cabVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    hw6.d0(ygc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        hw6.d0(ygc.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        nabVar.I1 = tL_messages_stickerSet;
                        nabVar.G0();
                        nabVar.O0();
                    }
                }
                pdVar.dismiss();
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
                ol.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                wtb wtbVar = (wtb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    xtb.f0 = xtb.km.get(xtb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (wtbVar.c != null) {
                                new File(wtbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        wtbVar.c = null;
                        xtb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        xtb.g0 = str2;
                        String absolutePath = s1d.d(str2).getAbsolutePath();
                        try {
                            String str3 = wtbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(wtbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        wtbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(xtb.g0);
                            wtbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        wtbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        wtbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            wtbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    wtbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && ol.R1(queryParameter2.charAt(6))) {
                                        wtbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && ol.R1(queryParameter2.charAt(13))) {
                                        wtbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && ol.R1(queryParameter2.charAt(20))) {
                                        wtbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    wtbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            ve4.g(th4, true);
                        }
                    }
                    if (!z21 && xtb.M == null) {
                        xtb.K = wtbVar;
                        if (xtb.I == xtb.J) {
                            xtb.T = 2000;
                            xtb.U = SystemClock.elapsedRealtime();
                            ol.e3(new rk6((byte) 4), 2100L);
                        }
                    }
                    xtb.I = wtbVar;
                    xtb.r1(false, false);
                } catch (Exception e5) {
                    ve4.g(e5, true);
                }
                if (xtb.M == null && !xtb.Q) {
                    zg7.s1(wtbVar.F).H4(wtbVar, wtbVar.i(false), z21, false);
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

    public /* synthetic */ qf7(zg7 zg7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = zg7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ qf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ qf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
