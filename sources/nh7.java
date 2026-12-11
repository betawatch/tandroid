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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nh7(cd8 cd8Var, View view, sc9 sc9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = cd8Var;
        this.d = view;
        this.e = sc9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v89, types: [java.util.concurrent.Executor, java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Runnable, kw9] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [ww9] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        vn6 vn6Var;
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
        byte b = 5;
        byte b2 = 2;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                oh7 oh7Var = (oh7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = oh7Var.a;
                ArrayList arrayList2 = oh7Var.e;
                if (iArr[0] == oh7Var.f) {
                    oh7Var.c = false;
                    oh7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        li7.s1(i7).d4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        oh7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        oh7Var.d = arrayList2.size() >= oh7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        oh7Var.d = true;
                    }
                    ru7 f = ru7.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(oh7Var.b);
                    objArr[c] = oh7Var;
                    f.k(ru7.S3, objArr);
                    return;
                }
                return;
            case 1:
                ((zk7) this.c).p1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((ss7) this.c).e0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                xkc xkcVar = (xkc) this.d;
                HashSet hashSet = (HashSet) this.e;
                am.w1(editTextBoldCursor);
                if (!z3 || xkcVar == null) {
                    return;
                }
                xkcVar.a(hashSet);
                return;
            case 4:
                bt7 bt7Var = (bt7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                yn1 yn1Var = (yn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    bt7Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    bt7Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = fi3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? bt7Var.a().X1(Long.valueOf(n)) : bt7Var.a().M0(Long.valueOf(-n));
                } else {
                    bt7Var.getClass();
                }
                yn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                pw7 pw7Var = (pw7) this.c;
                vn6 vn6Var2 = (vn6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = pw7Var.b;
                vn6 vn6Var3 = pw7Var.c;
                vn6 vn6Var4 = pw7Var.f;
                int i8 = pw7Var.J;
                pw7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < vn6Var2.m()) {
                    long j = vn6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) vn6Var3.f(j);
                    if (sparseArray == null) {
                        vn6Var = vn6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                    } else {
                        ArrayList arrayList5 = (ArrayList) vn6Var2.f(j);
                        int i10 = 0;
                        for (int size = arrayList5.size(); i10 < size; size = i3) {
                            vn6 vn6Var5 = vn6Var2;
                            int intValue = ((Integer) arrayList5.get(i10)).intValue();
                            boolean z6 = z5;
                            ca7 ca7Var = (ca7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (ca7Var == null || ca7Var.J || (z6 && !ca7Var.I)) {
                                i2 = i9;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i9;
                                long B0 = ca7.B0(ca7Var.k);
                                Integer num6 = (Integer) vn6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    pw7Var.e.l(B0);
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
                                    if (!pw7Var.getMessagesController().n2(B0)) {
                                        boolean v2 = pw7Var.getMessagesController().v2(B0);
                                        int i11 = pw7Var.J;
                                        if (v2) {
                                            int i12 = i11 - (num10.intValue() > 0 ? 1 : 0);
                                            pw7Var.J = i12;
                                            pw7Var.J = i12 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            pw7Var.J = intValue3;
                                            pw7Var.J = num3.intValue() + intValue3;
                                        }
                                    }
                                    vn6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    vn6Var4.l(B0);
                                    pw7Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(ca7Var);
                                pw7Var.a.remove(ca7Var);
                                if (pw7.y(ca7Var)) {
                                    pw7Var.K--;
                                }
                                arrayList3.add(ca7Var);
                            }
                            i10++;
                            num4 = num5;
                            i9 = i2;
                            vn6Var2 = vn6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        vn6Var = vn6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            vn6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    vn6Var2 = vn6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    am.f3(new fw7(pw7Var, arrayList3, (byte) 1));
                }
                if (i8 != pw7Var.J) {
                    if (pw7Var.L) {
                        pw7Var.Q(pw7Var.M > pw7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        pw7Var.Z(pw7Var.L);
                    }
                    am.f3(new jw7(pw7Var, vn6Var4.m(), (byte) 1));
                }
                pw7Var.L = false;
                if (pw7Var.S) {
                    pw7Var.S(pw7Var.t());
                    return;
                }
                return;
            case 6:
                x48 x48Var = (x48) this.c;
                ny nyVar = (ny) this.d;
                ny nyVar2 = (ny) this.e;
                boolean z7 = this.b;
                byte b3 = 0;
                x48Var.f.f(new u48(x48Var, nyVar, b3));
                x48Var.f.f(new u48(x48Var, nyVar2, b3));
                x48Var.E = z7;
                return;
            case 7:
                c88 c88Var = (c88) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                m88 m88Var = c88Var.e;
                m88Var.e1 = passwordsettings.email;
                if (z8) {
                    m88Var.f1 = m88Var.Q0;
                }
                byte[] bArr5 = m88Var.d1;
                byte[] bArr6 = m88Var.f1;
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
                if (m88.T0(bArr3, Long.valueOf(m88Var.c1)) && bArr4.length != 0 && m88Var.c1 != 0) {
                    if (m88Var.c != 0) {
                        c88Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i5 = ((e) m88Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(getallsecurevalues, new z78(c88Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) m88Var).currentAccount;
                    djc.h(i4).t();
                    m88Var.O0 = (byte) 0;
                    m88Var.W1();
                    return;
                }
                TL_account.authorizationForm authorizationform = m88Var.E;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    m88Var.E.errors.clear();
                }
                byte[] bArr10 = m88Var.d1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new fi7(c88Var, c88Var.b, c88Var.d, (byte) 26));
                    return;
                } else {
                    c88Var.b();
                    return;
                }
            case 8:
                c88 c88Var2 = (c88) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                m88 m88Var2 = c88Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    m88Var2.K = password;
                    TwoStepVerificationActivity.g0(password);
                    m88Var2.F1(z9);
                    return;
                }
                return;
            case 9:
                c88 c88Var3 = (c88) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                m88 m88Var3 = c88Var3.e;
                if (tL_secureSecretSettings != null) {
                    m88Var3.d1 = tL_secureSecretSettings.secure_secret;
                    m88Var3.c1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        m88Var3.f1 = Utilities.s(bArr, am.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            m88Var3.f1 = Utilities.m(am.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            am.f3(new nh7((Object) c88Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            am.f3(new w48(c88Var3, b));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = m88Var3.K.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        m88Var3.f1 = Utilities.m(am.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    m88Var3.d1 = null;
                    m88Var3.c1 = 0L;
                }
                bArr2 = bArr;
                am.f3(new nh7((Object) c88Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                cd8 cd8Var = (cd8) this.c;
                View view = (View) this.d;
                sc9 sc9Var = (sc9) this.e;
                boolean z12 = this.b;
                zd8 zd8Var = cd8Var.a;
                ck.X(zd8Var.c2, zd8Var.b1, 1, new ex1(cd8Var, z12, sc9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                zp9 zp9Var = (zp9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                pq9.k(eVar, z13, new ld8((Object) zp9Var, (Object) trim, (byte) 23));
                return;
            case 13:
                ww9 ww9Var = (ww9) this.c;
                pv9 pv9Var = (pv9) this.d;
                boolean z14 = this.b;
                sw9 sw9Var = (sw9) this.e;
                long j2 = ww9Var.r;
                long nanoTime = System.nanoTime();
                try {
                    pv9Var.g();
                    long h = pv9Var.h();
                    gv9 gv9Var = ww9Var.m;
                    r12 = new StringBuilder("active output finalized: size=");
                    r12.append(pv9Var.a.length());
                    r12.append(", durationMs=");
                    r12.append(h);
                    r12.append(", elapsedMs=");
                    r12.append(ww9.f(nanoTime));
                    gv9Var.b(r12.toString());
                    ww9Var.g();
                    boolean z15 = h > j2;
                    try {
                        if (!z14 || z15) {
                            File file = pv9Var.a;
                            try {
                                synchronized (pv9Var) {
                                    try {
                                        i6 = pv9Var.t;
                                    } finally {
                                        th = th;
                                        File file2 = file;
                                        while (true) {
                                            try {
                                                try {
                                                } catch (Throwable th) {
                                                    th = th;
                                                    b7f.c(file2);
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                            }
                                        }
                                    }
                                }
                                ww9Var.u(file, i6, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                                b7f.c(file);
                                ww9Var = ww9Var;
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            File file3 = pv9Var.a;
                            ?? r0 = ww9Var.k;
                            ?? kw9Var = new kw9(ww9Var, sw9Var, file3, h, true);
                            r0.execute(kw9Var);
                            ww9Var = kw9Var;
                        }
                        return;
                    } catch (Exception e) {
                        e = e;
                        r12.i.post(new iw9(r12, e, b2));
                        return;
                    }
                } catch (Exception e2) {
                    e = e2;
                    r12 = ww9Var;
                }
            case 14:
                ffa ffaVar = (ffa) this.c;
                k5 k5Var = (k5) this.d;
                hfa hfaVar = (hfa) this.e;
                boolean z16 = this.b;
                ffaVar.a = ifa.B(k5Var.a).z(hfaVar.c, hfaVar.a, hfaVar.x);
                if (z16 && hfaVar.r) {
                    new File(hfaVar.c).delete();
                }
                ffaVar.c.countDown();
                return;
            case 15:
                xha xhaVar = (xha) this.c;
                c23 c23Var = (c23) this.d;
                o74 o74Var = (o74) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                xhaVar.b.e(c23Var, o74Var.a, z17);
                return;
            case 16:
                pcb pcbVar = (pcb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ce ceVar = (ce) this.d;
                adb adbVar = pcbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    rx6.d0(djc.t0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        rx6.d0(djc.t0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        adbVar.I1 = tL_messages_stickerSet;
                        adbVar.G0();
                        adbVar.O0();
                    }
                }
                ceVar.dismiss();
                return;
            case 17:
                kgb kgbVar = (kgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                kgbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(kgbVar.Z0));
                } catch (Exception e3) {
                    lf4.g(e3, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(kgbVar.Z0));
                        } catch (Exception e4) {
                            lf4.g(e4, false);
                        }
                    }
                }
                bitmap.recycle();
                am.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                iwb iwbVar = (iwb) this.d;
                boolean z20 = this.b;
                c1 c1Var = (c1) this.e;
                try {
                    jwb.f0 = jwb.im.get(jwb.g5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (iwbVar.c != null) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        iwbVar.c = null;
                        jwb.g0 = null;
                    } else {
                        String str2 = strArr[0];
                        jwb.g0 = str2;
                        String absolutePath = a4d.d(str2).getAbsolutePath();
                        try {
                            String str3 = iwbVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(iwbVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        iwbVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(jwb.g0);
                            iwbVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        iwbVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        iwbVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            iwbVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    iwbVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && am.T1(queryParameter2.charAt(6))) {
                                        iwbVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && am.T1(queryParameter2.charAt(13))) {
                                        iwbVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && am.T1(queryParameter2.charAt(20))) {
                                        iwbVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    iwbVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th4) {
                            lf4.g(th4, true);
                        }
                    }
                    if (!z20 && jwb.M == null) {
                        jwb.K = iwbVar;
                        if (jwb.I == jwb.J) {
                            jwb.T = 2000;
                            jwb.U = SystemClock.elapsedRealtime();
                            am.g3(new km6(b), 2100L);
                        }
                    }
                    jwb.I = iwbVar;
                    jwb.t1(false, false);
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                if (jwb.M == null && !jwb.Q) {
                    li7.s1(iwbVar.F).J4(iwbVar, iwbVar.i(false), z20, false);
                }
                c1Var.run();
                return;
            case 19:
                ((tfc) this.c).s0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ nh7(pcb pcbVar, TLObject tLObject, boolean z, ce ceVar) {
        this.a = (byte) 16;
        this.c = pcbVar;
        this.e = tLObject;
        this.b = z;
        this.d = ceVar;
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

    public /* synthetic */ nh7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ nh7(EditTextBoldCursor editTextBoldCursor, boolean z, xkc xkcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = xkcVar;
        this.e = hashSet;
    }
}
