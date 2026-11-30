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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tc7(p78 p78Var, View view, e79 e79Var, boolean z, boolean z2) {
        this.a = (byte) 10;
        this.c = p78Var;
        this.d = view;
        this.e = e79Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v68, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r12v9, types: [ir9, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [tr9] */
    /* JADX WARN: Type inference failed for: r13v30, types: [long] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        ej6 ej6Var;
        boolean z;
        Integer num;
        int i2;
        int i3;
        int i4;
        ArrayList arrayList;
        Integer num2;
        Integer num3;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        ?? r13;
        long h;
        boolean z2;
        int i7;
        String[] split;
        byte b = 24;
        byte b2 = 2;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                ce7 ce7Var = (ce7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    ce7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                ce7Var.z5(i, -updates.chat_id, arrayList2);
                ce7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                gd7 gd7Var = (gd7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = gd7Var.a;
                ArrayList arrayList3 = gd7Var.e;
                if (iArr[0] == gd7Var.f) {
                    gd7Var.c = false;
                    gd7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ce7.s1(i8).c4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        gd7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        gd7Var.d = arrayList3.size() >= gd7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        gd7Var.d = true;
                    }
                    ep7 f = ep7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(gd7Var.b);
                    objArr[c] = gd7Var;
                    f.k(ep7.R3, objArr);
                    return;
                }
                return;
            case 2:
                ((rg7) this.c).o1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                go7 go7Var = (go7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                rm1 rm1Var = (rm1) this.e;
                boolean z5 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    go7Var.a().j4(tL_contacts_resolvedPeer.users, false);
                    go7Var.a().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = fg3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? go7Var.a().X1(Long.valueOf(n)) : go7Var.a().M0(Long.valueOf(-n));
                } else {
                    go7Var.getClass();
                }
                rm1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 4:
                dr7 dr7Var = (dr7) this.c;
                ej6 ej6Var2 = (ej6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = dr7Var.b;
                ej6 ej6Var3 = dr7Var.c;
                ej6 ej6Var4 = dr7Var.f;
                int i9 = dr7Var.J;
                dr7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < ej6Var2.m()) {
                    long j = ej6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) ej6Var3.f(j);
                    if (sparseArray == null) {
                        ej6Var = ej6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) ej6Var2.f(j);
                        int size = arrayList6.size();
                        int i11 = 0;
                        while (i11 < size) {
                            ej6 ej6Var5 = ej6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z7 = z6;
                            y57 y57Var = (y57) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (y57Var == null || y57Var.J || (z7 && !y57Var.I)) {
                                i3 = i10;
                                i4 = size;
                                arrayList = arrayList6;
                            } else {
                                i3 = i10;
                                long B0 = y57.B0(y57Var.k);
                                Integer num6 = (Integer) ej6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size;
                                    dr7Var.e.l(B0);
                                    Integer num8 = num7;
                                    arrayList = arrayList6;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    i4 = size;
                                    Integer num9 = num7;
                                    arrayList = arrayList6;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!dr7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = dr7Var.getMessagesController().v2(B0);
                                        int i12 = dr7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            dr7Var.J = i13;
                                            dr7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            dr7Var.J = intValue3;
                                            dr7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    ej6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    ej6Var4.l(B0);
                                    dr7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(y57Var);
                                dr7Var.a.remove(y57Var);
                                if (dr7.y(y57Var)) {
                                    dr7Var.K--;
                                }
                                arrayList4.add(y57Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            ej6Var2 = ej6Var5;
                            z6 = z7;
                            size = i4;
                            arrayList6 = arrayList;
                        }
                        ej6Var = ej6Var2;
                        z = z6;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            ej6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    ej6Var2 = ej6Var;
                    z6 = z;
                }
                if (!arrayList4.isEmpty()) {
                    gl.d3(new sq7(dr7Var, arrayList4, (byte) 1));
                }
                if (i9 != dr7Var.J) {
                    if (dr7Var.L) {
                        dr7Var.Q(dr7Var.M > dr7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        dr7Var.Z(dr7Var.L);
                    }
                    gl.d3(new wq7(dr7Var, ej6Var4.m(), (byte) 1));
                }
                dr7Var.L = false;
                if (dr7Var.S) {
                    dr7Var.S(dr7Var.t());
                    return;
                }
                return;
            case 5:
                kz7 kz7Var = (kz7) this.c;
                qx qxVar = (qx) this.d;
                qx qxVar2 = (qx) this.e;
                boolean z8 = this.b;
                byte b3 = 0;
                kz7Var.f.f(new iz7(kz7Var, qxVar, b3));
                kz7Var.f.f(new iz7(kz7Var, qxVar2, b3));
                kz7Var.E = z8;
                return;
            case 6:
                p28 p28Var = (p28) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                z28 z28Var = p28Var.e;
                z28Var.e1 = passwordsettings.email;
                if (z9) {
                    z28Var.f1 = z28Var.Q0;
                }
                byte[] bArr5 = z28Var.d1;
                byte[] bArr6 = z28Var.f1;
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
                if (z28.R0(bArr3, Long.valueOf(z28Var.c1)) && bArr4.length != 0 && z28Var.c1 != 0) {
                    if (z28Var.c != 0) {
                        p28Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) z28Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new m28(p28Var, (byte) 1));
                    return;
                }
                if (z9) {
                    i5 = ((e) z28Var).currentAccount;
                    pdc.h(i5).t();
                    z28Var.O0 = (byte) 0;
                    z28Var.U1();
                    return;
                }
                TL_account.authorizationForm authorizationform = z28Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    z28Var.E.errors.clear();
                }
                byte[] bArr10 = z28Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.c(new oe7(p28Var, p28Var.b, p28Var.d, b));
                    return;
                } else {
                    p28Var.b();
                    return;
                }
            case 7:
                p28 p28Var2 = (p28) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                z28 z28Var2 = p28Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    z28Var2.K = password;
                    TwoStepVerificationActivity.d0(password);
                    z28Var2.D1(z10);
                    return;
                }
                return;
            case 8:
                p28 p28Var3 = (p28) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z11 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                z28 z28Var3 = p28Var3.e;
                if (tL_secureSecretSettings != null) {
                    z28Var3.d1 = tL_secureSecretSettings.secure_secret;
                    z28Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        z28Var3.f1 = Utilities.s(bArr, gl.h1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            z28Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            gl.d3(new tc7((Object) p28Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            gl.d3(new vi7(p28Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = z28Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        z28Var3.f1 = Utilities.m(gl.h1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    z28Var3.d1 = null;
                    z28Var3.c1 = 0L;
                }
                bArr2 = bArr;
                gl.d3(new tc7((Object) p28Var3, (Object) passwordsettings2, z11, (Object) bArr2, (byte) 6));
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
                    TwoStepVerificationActivity.d0(password2);
                    pVar.F0(z12);
                    return;
                }
                return;
            case 10:
                p78 p78Var = (p78) this.c;
                View view = (View) this.d;
                e79 e79Var = (e79) this.e;
                boolean z13 = this.b;
                m88 m88Var = p78Var.a;
                ij.X(m88Var.m2, m88Var.l1, 1, new zv1(p78Var, z13, e79Var, view));
                return;
            case 11:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                uk9 uk9Var = (uk9) this.e;
                String trim = editTextBoldCursor.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                kl9.k(eVar, z14, new ka8((Object) uk9Var, (Object) trim, (byte) 23));
                return;
            case 12:
                tr9 tr9Var = (tr9) this.c;
                lq9 lq9Var = (lq9) this.d;
                boolean z15 = this.b;
                pr9 pr9Var = (pr9) this.e;
                long j2 = tr9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    lq9Var.g();
                    h = lq9Var.h();
                    cq9 cq9Var = tr9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = lq9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(tr9.f(nanoTime));
                    cq9Var.b(sb.toString());
                    tr9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r13 = tr9Var;
                }
                try {
                    if (!z15 || z2) {
                        File file = lq9Var.a;
                        try {
                            synchronized (lq9Var) {
                                try {
                                    i7 = lq9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                u0f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            tr9Var.u(file, i7, 0L, Math.min(j2, h), z15, z2 ? 1 : 2);
                            u0f.c(file);
                            tr9Var = tr9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = lq9Var.a;
                        ?? r0 = tr9Var.k;
                        ?? ir9Var = new ir9(tr9Var, pr9Var, file3, h, true);
                        r0.execute(ir9Var);
                        tr9Var = ir9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new gr9(r13, e, b2));
                    return;
                }
            case 13:
                baa baaVar = (baa) this.c;
                k5 k5Var = (k5) this.d;
                daa daaVar = (daa) this.e;
                boolean z16 = this.b;
                baaVar.a = eaa.B(k5Var.a).z(daaVar.c, daaVar.a, daaVar.x);
                if (z16 && daaVar.r) {
                    new File(daaVar.c).delete();
                }
                baaVar.c.countDown();
                return;
            case 14:
                sca scaVar = (sca) this.c;
                h03 h03Var = (h03) this.d;
                p54 p54Var = (p54) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                scaVar.b.e(h03Var, p54Var.a, z17);
                return;
            case 15:
                nza nzaVar = (nza) this.c;
                int[] iArr2 = (int[]) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ArrayList arrayList7 = nzaVar.l;
                int i14 = nzaVar.a;
                if (iArr2[0] == nzaVar.m) {
                    nzaVar.i = false;
                    nzaVar.m = -1;
                    if (tLObject6 instanceof TL_stars.TL_payments_savedStarGifts) {
                        TL_stars.TL_payments_savedStarGifts tL_payments_savedStarGifts = (TL_stars.TL_payments_savedStarGifts) tLObject6;
                        ce7.s1(i14).j4(tL_payments_savedStarGifts.users, false);
                        ce7.s1(i14).c4(tL_payments_savedStarGifts.chats, false);
                        if (z18) {
                            arrayList7.clear();
                        }
                        arrayList7.addAll(tL_payments_savedStarGifts.gifts);
                        nzaVar.k = tL_payments_savedStarGifts.next_offset;
                        nzaVar.n = tL_payments_savedStarGifts.count;
                        nzaVar.h = (tL_payments_savedStarGifts.flags & 2) != 0 ? Boolean.valueOf(tL_payments_savedStarGifts.chat_notifications_enabled) : null;
                        nzaVar.j = arrayList7.size() > nzaVar.n || nzaVar.k == null;
                    } else {
                        nzaVar.j = true;
                    }
                    ep7.f(i14).k(ep7.I3, Long.valueOf(nzaVar.b), nzaVar);
                    return;
                }
                return;
            case 16:
                x6b x6bVar = (x6b) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                boolean z19 = this.b;
                hd hdVar = (hd) this.e;
                i7b i7bVar = x6bVar.a;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject7;
                    ot6.d0(pdc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        ot6.d0(pdc.t0).i2(null, tLObject7, 0, null, false, false);
                    } else {
                        i7bVar.M1 = tL_messages_stickerSet;
                        i7bVar.M0();
                        i7bVar.U0();
                    }
                }
                hdVar.dismiss();
                return;
            case 17:
                rab rabVar = (rab) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                rabVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(rabVar.Z0));
                } catch (Exception e3) {
                    yc4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(rabVar.Z0));
                        } catch (Exception e4) {
                            yc4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                gl.d3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                oqb oqbVar = (oqb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    pqb.f0 = pqb.km.get(pqb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (oqbVar.c != null) {
                                new File(oqbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        oqbVar.c = null;
                        pqb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        pqb.g0 = str2;
                        String absolutePath = byc.d(str2).getAbsolutePath();
                        try {
                            String str3 = oqbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(oqbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        oqbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(pqb.g0);
                            oqbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i15 = 0; i15 < split.length; i15++) {
                                    if ("blur".equals(split[i15])) {
                                        oqbVar.h = true;
                                    } else if ("motion".equals(split[i15])) {
                                        oqbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            oqbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    oqbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && gl.R1(queryParameter2.charAt(6))) {
                                        oqbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && gl.R1(queryParameter2.charAt(13))) {
                                        oqbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && gl.R1(queryParameter2.charAt(20))) {
                                        oqbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    oqbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            yc4.g(th4, true);
                        }
                    }
                    if (!z21 && pqb.M == null) {
                        pqb.K = oqbVar;
                        if (pqb.I == pqb.J) {
                            pqb.T = 2000;
                            pqb.U = SystemClock.elapsedRealtime();
                            gl.e3(new uh6((byte) 4), 2100L);
                        }
                    }
                    pqb.I = oqbVar;
                    pqb.r1(false, false);
                } catch (Exception e5) {
                    yc4.g(e5, true);
                }
                if (pqb.M == null && !pqb.Q) {
                    ce7.s1(oqbVar.F).I4(oqbVar, oqbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 19:
                ((gac) this.c).w0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ tc7(ce7 ce7Var, boolean z, TLRPC.Updates updates, ArrayList arrayList) {
        this.a = (byte) 0;
        this.c = ce7Var;
        this.b = z;
        this.d = updates;
        this.e = arrayList;
    }

    public /* synthetic */ tc7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ tc7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }
}
