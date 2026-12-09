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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nh7(ld8 ld8Var, View view, bd9 bd9Var, boolean z, boolean z2) {
        this.a = (byte) 12;
        this.c = ld8Var;
        this.d = view;
        this.e = bd9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v71, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Runnable, uw9] */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [fx9] */
    /* JADX WARN: Type inference failed for: r13v30, types: [long] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        char c;
        wn6 wn6Var;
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
        byte b = 7;
        byte b2 = 2;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                xi7 xi7Var = (xi7) this.c;
                boolean z3 = this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                if (z3) {
                    i = 0;
                    xi7Var.getNotificationCenter().k(2, 64);
                } else {
                    i = 0;
                }
                xi7Var.A5(i, -updates.chat_id, arrayList2);
                xi7Var.getNotificationCenter().k(3, new Object[i]);
                return;
            case 1:
                bi7 bi7Var = (bi7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z4 = this.b;
                int i8 = bi7Var.a;
                ArrayList arrayList3 = bi7Var.e;
                if (iArr[0] == bi7Var.f) {
                    bi7Var.c = false;
                    bi7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        xi7.s1(i8).d4(messages_chats.chats, false);
                        if (z4) {
                            arrayList3.clear();
                        }
                        arrayList3.addAll(messages_chats.chats);
                        bi7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        bi7Var.d = arrayList3.size() >= bi7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        bi7Var.d = true;
                    }
                    dv7 f = dv7.f(i8);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(bi7Var.b);
                    objArr[c] = bi7Var;
                    f.k(dv7.S3, objArr);
                    return;
                }
                return;
            case 2:
                ((ml7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 3:
                ((ft7) this.c).d0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 4:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z5 = this.b;
                glc glcVar = (glc) this.d;
                HashSet hashSet = (HashSet) this.e;
                bm.w1(editTextBoldCursor);
                if (!z5 || glcVar == null) {
                    return;
                }
                glcVar.a(hashSet);
                return;
            case 5:
                nt7 nt7Var = (nt7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                bo1 bo1Var = (bo1) this.e;
                boolean z6 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    nt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    nt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gi3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? nt7Var.a().X1(Long.valueOf(n)) : nt7Var.a().M0(Long.valueOf(-n));
                } else {
                    nt7Var.getClass();
                }
                bo1Var.a(obj, Boolean.valueOf(z6));
                return;
            case 6:
                cx7 cx7Var = (cx7) this.c;
                wn6 wn6Var2 = (wn6) this.d;
                boolean z7 = this.b;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = cx7Var.b;
                wn6 wn6Var3 = cx7Var.c;
                wn6 wn6Var4 = cx7Var.f;
                int i9 = cx7Var.J;
                cx7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i10 = 0;
                while (i10 < wn6Var2.m()) {
                    long j = wn6Var2.j(i10);
                    SparseArray sparseArray = (SparseArray) wn6Var3.f(j);
                    if (sparseArray == null) {
                        wn6Var = wn6Var2;
                        z = z7;
                        num = num4;
                        i2 = i10;
                    } else {
                        ArrayList arrayList6 = (ArrayList) wn6Var2.f(j);
                        int size = arrayList6.size();
                        int i11 = 0;
                        while (i11 < size) {
                            wn6 wn6Var5 = wn6Var2;
                            int intValue = ((Integer) arrayList6.get(i11)).intValue();
                            boolean z8 = z7;
                            pa7 pa7Var = (pa7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (pa7Var == null || pa7Var.J || (z8 && !pa7Var.I)) {
                                i3 = i10;
                                i4 = size;
                                arrayList = arrayList6;
                            } else {
                                i3 = i10;
                                long B0 = pa7.B0(pa7Var.k);
                                Integer num6 = (Integer) wn6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i4 = size;
                                    cx7Var.e.l(B0);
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
                                    if (!cx7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = cx7Var.getMessagesController().v2(B0);
                                        int i12 = cx7Var.J;
                                        if (v2) {
                                            int i13 = i12 - (num10.intValue() > 0 ? 1 : 0);
                                            cx7Var.J = i13;
                                            cx7Var.J = i13 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i12 - num10.intValue();
                                            cx7Var.J = intValue3;
                                            cx7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    wn6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    wn6Var4.l(B0);
                                    cx7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList5.remove(pa7Var);
                                cx7Var.a.remove(pa7Var);
                                if (cx7.y(pa7Var)) {
                                    cx7Var.K--;
                                }
                                arrayList4.add(pa7Var);
                            }
                            i11++;
                            num4 = num5;
                            i10 = i3;
                            wn6Var2 = wn6Var5;
                            z7 = z8;
                            size = i4;
                            arrayList6 = arrayList;
                        }
                        wn6Var = wn6Var2;
                        z = z7;
                        num = num4;
                        i2 = i10;
                        if (sparseArray.size() == 0) {
                            wn6Var3.l(j);
                        }
                    }
                    i10 = i2 + 1;
                    num4 = num;
                    wn6Var2 = wn6Var;
                    z7 = z;
                }
                if (!arrayList4.isEmpty()) {
                    bm.f3(new rw7(cx7Var, arrayList4, (byte) 1));
                }
                if (i9 != cx7Var.J) {
                    if (cx7Var.L) {
                        cx7Var.Q(cx7Var.M > cx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList5.clear();
                        cx7Var.Z(cx7Var.L);
                    }
                    bm.f3(new vw7(cx7Var, wn6Var4.m(), (byte) 1));
                }
                cx7Var.L = false;
                if (cx7Var.S) {
                    cx7Var.S(cx7Var.t());
                    return;
                }
                return;
            case 7:
                i58 i58Var = (i58) this.c;
                oy oyVar = (oy) this.d;
                oy oyVar2 = (oy) this.e;
                boolean z9 = this.b;
                byte b3 = 0;
                i58Var.f.f(new g58(i58Var, oyVar, b3));
                i58Var.f.f(new g58(i58Var, oyVar2, b3));
                i58Var.E = z9;
                return;
            case 8:
                m88 m88Var = (m88) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z10 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                w88 w88Var = m88Var.e;
                w88Var.e1 = passwordsettings.email;
                if (z10) {
                    w88Var.f1 = w88Var.Q0;
                }
                byte[] bArr5 = w88Var.d1;
                byte[] bArr6 = w88Var.f1;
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
                if (w88.S0(bArr3, Long.valueOf(w88Var.c1)) && bArr4.length != 0 && w88Var.c1 != 0) {
                    if (w88Var.c != 0) {
                        m88Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i6 = ((e) w88Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(getallsecurevalues, new j88(m88Var, (byte) 1));
                    return;
                }
                if (z10) {
                    i5 = ((e) w88Var).currentAccount;
                    njc.h(i5).t();
                    w88Var.O0 = (byte) 0;
                    w88Var.V1();
                    return;
                }
                TL_account.authorizationForm authorizationform = w88Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    w88Var.E.errors.clear();
                }
                byte[] bArr10 = w88Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new sj7(m88Var, m88Var.b, m88Var.d, (byte) 24));
                    return;
                } else {
                    m88Var.b();
                    return;
                }
            case 9:
                m88 m88Var2 = (m88) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z11 = this.b;
                w88 w88Var2 = m88Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    w88Var2.K = password;
                    TwoStepVerificationActivity.f0(password);
                    w88Var2.E1(z11);
                    return;
                }
                return;
            case 10:
                m88 m88Var3 = (m88) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                String str = (String) this.e;
                boolean z12 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                w88 w88Var3 = m88Var3.e;
                if (tL_secureSecretSettings != null) {
                    w88Var3.d1 = tL_secureSecretSettings.secure_secret;
                    w88Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        w88Var3.f1 = Utilities.s(bArr, bm.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            w88Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            bm.f3(new nh7((Object) m88Var3, (Object) passwordsettings2, z12, (Object) bArr2, (byte) 8));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            bm.f3(new o28(m88Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = w88Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        w88Var3.f1 = Utilities.m(bm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    w88Var3.d1 = null;
                    w88Var3.c1 = 0L;
                }
                bArr2 = bArr;
                bm.f3(new nh7((Object) m88Var3, (Object) passwordsettings2, z12, (Object) bArr2, (byte) 8));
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
                ld8 ld8Var = (ld8) this.c;
                View view = (View) this.d;
                bd9 bd9Var = (bd9) this.e;
                boolean z14 = this.b;
                ie8 ie8Var = ld8Var.a;
                dk.X(ie8Var.c2, ie8Var.b1, 1, new hx1(ld8Var, z14, bd9Var, view));
                return;
            case 13:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z15 = this.b;
                gq9 gq9Var = (gq9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                wq9.k(eVar, z15, new gg8((Object) gq9Var, (Object) trim, (byte) 22));
                return;
            case 14:
                fx9 fx9Var = (fx9) this.c;
                zv9 zv9Var = (zv9) this.d;
                boolean z16 = this.b;
                bx9 bx9Var = (bx9) this.e;
                long j2 = fx9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    zv9Var.g();
                    h = zv9Var.h();
                    qv9 qv9Var = fx9Var.m;
                    ?? sb = new StringBuilder("active output finalized: size=");
                    r13 = zv9Var.a.length();
                    sb.append(r13);
                    sb.append(", durationMs=");
                    sb.append(h);
                    sb.append(", elapsedMs=");
                    sb.append(fx9.f(nanoTime));
                    qv9Var.b(sb.toString());
                    fx9Var.g();
                    z2 = h > j2;
                } catch (Exception e) {
                    e = e;
                    r13 = fx9Var;
                }
                try {
                    if (!z16 || z2) {
                        File file = zv9Var.a;
                        try {
                            synchronized (zv9Var) {
                                try {
                                    i7 = zv9Var.t;
                                } finally {
                                    th = th;
                                    File file2 = file;
                                    while (true) {
                                        try {
                                            try {
                                            } catch (Throwable th) {
                                                th = th;
                                                k7f.c(file2);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                }
                            }
                            fx9Var.u(file, i7, 0L, Math.min(j2, h), z16, z2 ? 1 : 2);
                            k7f.c(file);
                            fx9Var = fx9Var;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        File file3 = zv9Var.a;
                        ?? r0 = fx9Var.k;
                        ?? uw9Var = new uw9(fx9Var, bx9Var, file3, h, true);
                        r0.execute(uw9Var);
                        fx9Var = uw9Var;
                    }
                    return;
                } catch (Exception e2) {
                    e = e2;
                    r13.i.post(new sw9(r13, e, b2));
                    return;
                }
            case 15:
                nfa nfaVar = (nfa) this.c;
                k5 k5Var = (k5) this.d;
                pfa pfaVar = (pfa) this.e;
                boolean z17 = this.b;
                nfaVar.a = qfa.B(k5Var.a).z(pfaVar.c, pfaVar.a, pfaVar.x);
                if (z17 && pfaVar.r) {
                    new File(pfaVar.c).delete();
                }
                nfaVar.c.countDown();
                return;
            case 16:
                fia fiaVar = (fia) this.c;
                e23 e23Var = (e23) this.d;
                p74 p74Var = (p74) this.e;
                boolean z18 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                fiaVar.b.e(e23Var, p74Var.a, z18);
                return;
            case 17:
                ucb ucbVar = (ucb) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                boolean z19 = this.b;
                de deVar = (de) this.e;
                fdb fdbVar = ucbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    dy6.d0(njc.t0).M1(tL_messages_stickerSet, true);
                    if (z19) {
                        dy6.d0(njc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        fdbVar.I1 = tL_messages_stickerSet;
                        fdbVar.G0();
                        fdbVar.O0();
                    }
                }
                deVar.dismiss();
                return;
            case 18:
                pgb pgbVar = (pgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                pgbVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(pgbVar.Z0));
                } catch (Exception e3) {
                    mf4.g(e3, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(pgbVar.Z0));
                        } catch (Exception e4) {
                            mf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                bm.f3(runnable);
                return;
            case 19:
                String[] strArr = (String[]) this.c;
                mwb mwbVar = (mwb) this.d;
                boolean z21 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    nwb.f0 = nwb.im.get(nwb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (mwbVar.c != null) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        mwbVar.c = null;
                        nwb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        nwb.g0 = str2;
                        String absolutePath = k4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = mwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(mwbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        mwbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(nwb.g0);
                            mwbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i14 = 0; i14 < split.length; i14++) {
                                    if ("blur".equals(split[i14])) {
                                        mwbVar.h = true;
                                    } else if ("motion".equals(split[i14])) {
                                        mwbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            mwbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    mwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && bm.T1(queryParameter2.charAt(6))) {
                                        mwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && bm.T1(queryParameter2.charAt(13))) {
                                        mwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && bm.T1(queryParameter2.charAt(20))) {
                                        mwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    mwbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            mf4.g(th4, true);
                        }
                    }
                    if (!z21 && nwb.M == null) {
                        nwb.K = mwbVar;
                        if (nwb.I == nwb.J) {
                            nwb.T = 2000;
                            nwb.U = SystemClock.elapsedRealtime();
                            bm.g3(new lm6((byte) 5), 2100L);
                        }
                    }
                    nwb.I = mwbVar;
                    nwb.t1(false, false);
                } catch (Exception e5) {
                    mf4.g(e5, true);
                }
                if (nwb.M == null && !nwb.Q) {
                    xi7.s1(mwbVar.F).J4(mwbVar, mwbVar.i(false), z21, false);
                }
                c1Var.run();
                return;
            case 20:
                ((fgc) this.c).x0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.d, (TLRPC.TL_error) this.e, this.b);
                return;
        }
    }

    public /* synthetic */ nh7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ nh7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ nh7(Object obj, boolean z, Object obj2, AbstractCollection abstractCollection, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = abstractCollection;
    }
}
