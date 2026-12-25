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
import org.telegram.tlgen.TLMethod_account_getAllSecureValues;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fp7(nl8 nl8Var, View view, pl9 pl9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = nl8Var;
        this.d = view;
        this.e = pl9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        byte b;
        jv6 jv6Var;
        boolean z;
        Integer num;
        int i;
        int i2;
        int i3;
        int i4;
        Integer num2;
        Integer num3;
        int i5;
        int i6;
        byte[] bArr;
        byte[] bArr2;
        String[] split;
        byte b2 = 2;
        byte b3 = 3;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                gp7 gp7Var = (gp7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i7 = gp7Var.a;
                ArrayList arrayList = gp7Var.e;
                if (iArr[0] == gp7Var.f) {
                    gp7Var.c = false;
                    gp7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        cq7.w1(i7).i4(messages_chats.chats, false);
                        if (z2) {
                            arrayList.clear();
                        }
                        arrayList.addAll(messages_chats.chats);
                        gp7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        gp7Var.d = arrayList.size() >= gp7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        gp7Var.d = true;
                    }
                    v28 f = v28.f(i7);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(gp7Var.b);
                    objArr[c] = gp7Var;
                    f.k(v28.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((qs7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((u08) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                cxc cxcVar = (cxc) this.d;
                HashSet hashSet = (HashSet) this.e;
                cn.x1(editTextBoldCursor);
                if (!z3 || cxcVar == null) {
                    return;
                }
                cxcVar.a(hashSet);
                return;
            case 4:
                d18 d18Var = (d18) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                op1 op1Var = (op1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    d18Var.a().p4(tL_contacts_resolvedPeer.users, false);
                    d18Var.a().i4(tL_contacts_resolvedPeer.chats, false);
                    long n = im3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? d18Var.a().b2(Long.valueOf(n)) : d18Var.a().O0(Long.valueOf(-n));
                } else {
                    d18Var.getClass();
                }
                op1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                t48 t48Var = (t48) this.c;
                jv6 jv6Var2 = (jv6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = t48Var.b;
                jv6 jv6Var3 = t48Var.c;
                jv6 jv6Var4 = t48Var.f;
                int i8 = t48Var.M;
                t48Var.getAccountInstance().d();
                Integer num4 = 0;
                int i9 = 0;
                while (i9 < jv6Var2.m()) {
                    long j = jv6Var2.j(i9);
                    SparseArray sparseArray = (SparseArray) jv6Var3.f(j);
                    if (sparseArray == null) {
                        jv6Var = jv6Var2;
                        z = z5;
                        num = num4;
                        b = b4;
                        i = i9;
                    } else {
                        ArrayList arrayList4 = (ArrayList) jv6Var2.f(j);
                        int size = arrayList4.size();
                        b = b4;
                        int i10 = 0;
                        while (i10 < size) {
                            jv6 jv6Var5 = jv6Var2;
                            int intValue = ((Integer) arrayList4.get(i10)).intValue();
                            boolean z6 = z5;
                            qh7 qh7Var = (qh7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (qh7Var == null || qh7Var.J || (z6 && !qh7Var.I)) {
                                i2 = i10;
                                i3 = size;
                                i4 = i9;
                            } else {
                                i2 = i10;
                                long E0 = qh7.E0(qh7Var.k);
                                Integer num6 = (Integer) jv6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    i3 = size;
                                    t48Var.e.l(E0);
                                    Integer num8 = num7;
                                    i4 = i9;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    i3 = size;
                                    Integer num9 = num7;
                                    i4 = i9;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!t48Var.getMessagesController().r2(E0)) {
                                        boolean z22 = t48Var.getMessagesController().z2(E0);
                                        int i11 = t48Var.M;
                                        if (z22) {
                                            int i12 = i11 - (num10.intValue() > 0 ? b : (byte) 0);
                                            t48Var.M = i12;
                                            t48Var.M = i12 + (num3.intValue() > 0 ? b : (byte) 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            t48Var.M = intValue3;
                                            t48Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    jv6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    jv6Var4.l(E0);
                                    t48Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList3.remove(qh7Var);
                                t48Var.a.remove(qh7Var);
                                if (t48.y(qh7Var)) {
                                    t48Var.N--;
                                }
                                arrayList2.add(qh7Var);
                            }
                            i10 = i2 + 1;
                            num4 = num5;
                            jv6Var2 = jv6Var5;
                            z5 = z6;
                            size = i3;
                            i9 = i4;
                        }
                        jv6Var = jv6Var2;
                        z = z5;
                        num = num4;
                        i = i9;
                        if (sparseArray.size() == 0) {
                            jv6Var3.l(j);
                        }
                    }
                    i9 = i + 1;
                    num4 = num;
                    b4 = b;
                    jv6Var2 = jv6Var;
                    z5 = z;
                }
                byte b5 = b4;
                if (!arrayList2.isEmpty()) {
                    cn.g3(new j48(t48Var, arrayList2, b5));
                }
                if (i8 != t48Var.M) {
                    if (t48Var.O) {
                        t48Var.Q(t48Var.P > t48Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList3.clear();
                        t48Var.Z(t48Var.O);
                    }
                    cn.g3(new n48(t48Var, jv6Var4.m(), (byte) 1));
                }
                t48Var.O = false;
                if (t48Var.V) {
                    t48Var.S(t48Var.t());
                    return;
                }
                return;
            case 6:
                hd8 hd8Var = (hd8) this.c;
                tz tzVar = (tz) this.d;
                tz tzVar2 = (tz) this.e;
                boolean z7 = this.b;
                hd8Var.f.f(new fd8(hd8Var, tzVar, r10));
                hd8Var.f.f(new fd8(hd8Var, tzVar2, r10));
                hd8Var.E = z7;
                return;
            case 7:
                mg8 mg8Var = (mg8) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                wg8 wg8Var = mg8Var.e;
                wg8Var.h1 = passwordsettings.email;
                if (z8) {
                    wg8Var.i1 = wg8Var.T0;
                }
                byte[] bArr5 = wg8Var.g1;
                byte[] bArr6 = wg8Var.i1;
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
                if (wg8.a1(bArr3, Long.valueOf(wg8Var.f1)) && bArr4.length != 0 && wg8Var.f1 != 0) {
                    if (wg8Var.c != 0) {
                        mg8Var.a();
                        return;
                    }
                    TLMethod_account_getAllSecureValues tLMethod_account_getAllSecureValues = new TLMethod_account_getAllSecureValues();
                    i6 = ((e) wg8Var).currentAccount;
                    ConnectionsManager.getInstance(i6).sendRequest(tLMethod_account_getAllSecureValues, new jg8(mg8Var, b4));
                    return;
                }
                if (z8) {
                    i5 = ((e) wg8Var).currentAccount;
                    yuc.h(i5).t();
                    wg8Var.R0 = (byte) 0;
                    wg8Var.d2();
                    return;
                }
                TL_account.authorizationForm authorizationform = wg8Var.H;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    wg8Var.H.errors.clear();
                }
                byte[] bArr10 = wg8Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new m98(mg8Var, mg8Var.b, mg8Var.d, b3));
                    return;
                } else {
                    mg8Var.b();
                    return;
                }
            case 8:
                mg8 mg8Var2 = (mg8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                wg8 wg8Var2 = mg8Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    wg8Var2.N = password;
                    TwoStepVerificationActivity.m0(password);
                    wg8Var2.M1(z9);
                    return;
                }
                return;
            case 9:
                mg8 mg8Var3 = (mg8) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                wg8 wg8Var3 = mg8Var3.e;
                if (tL_secureSecretSettings != null) {
                    wg8Var3.g1 = tL_secureSecretSettings.secure_secret;
                    wg8Var3.f1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        wg8Var3.i1 = Utilities.s(bArr, cn.k1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            wg8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            cn.g3(new fp7((Object) mg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            cn.g3(new p18(mg8Var3, (byte) 17));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = wg8Var3.N.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        wg8Var3.i1 = Utilities.m(cn.k1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    wg8Var3.g1 = null;
                    wg8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                cn.g3(new fp7((Object) mg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                return;
            case 10:
                p pVar = (p) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z11 = this.b;
                pVar.getClass();
                if (tL_error2 == null) {
                    TL_account.Password password2 = (TL_account.Password) tLObject5;
                    pVar.e0 = password2;
                    TwoStepVerificationActivity.m0(password2);
                    pVar.O0(z11);
                    return;
                }
                return;
            case 11:
                nl8 nl8Var = (nl8) this.c;
                View view = (View) this.d;
                pl9 pl9Var = (pl9) this.e;
                boolean z12 = this.b;
                jm8 jm8Var = nl8Var.a;
                el.X(jm8Var.g2, jm8Var.f1, 1, new wy1(nl8Var, z12, pl9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                xy9 xy9Var = (xy9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                nz9.k(eVar, z13, new nk8((Object) xy9Var, (Object) trim, (byte) 26));
                return;
            case 13:
                f6a f6aVar = (f6a) this.c;
                y4a y4aVar = (y4a) this.d;
                boolean z14 = this.b;
                b6a b6aVar = (b6a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    y4aVar.g();
                    long h = y4aVar.h();
                    f6aVar.o.b("active output finalized: size=" + y4aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + f6a.i(nanoTime));
                    f6aVar.k();
                    long j2 = (long) f6aVar.t;
                    r10 = h > j2 ? (byte) 1 : (byte) 0;
                    if (z14 && r10 == 0) {
                        f6aVar.d(b6aVar, y4aVar.a, h, true);
                        return;
                    }
                    File file = y4aVar.a;
                    try {
                        f6aVar.D(file, y4aVar, 0L, Math.min(j2, h), z14, r10 != 0 ? 1 : 2);
                        hlf.c(file);
                        return;
                    } catch (Throwable th) {
                        hlf.c(file);
                        throw th;
                    }
                } catch (Exception e) {
                    f6aVar.i.post(new r5a(f6aVar, e, b2));
                    return;
                }
            case 14:
                bpa bpaVar = (bpa) this.c;
                k5 k5Var = (k5) this.d;
                dpa dpaVar = (dpa) this.e;
                boolean z15 = this.b;
                bpaVar.a = epa.B(k5Var.a).z(dpaVar.c, dpaVar.a, dpaVar.x);
                if (z15 && dpaVar.r) {
                    new File(dpaVar.c).delete();
                }
                bpaVar.c.countDown();
                return;
            case 15:
                bsa bsaVar = (bsa) this.c;
                u43 u43Var = (u43) this.d;
                gc4 gc4Var = (gc4) this.e;
                boolean z16 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                bsaVar.b.e(u43Var, gc4Var.a, z16);
                return;
            case 16:
                ymb ymbVar = (ymb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z17 = this.b;
                ef efVar = (ef) this.d;
                jnb jnbVar = ymbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    i57.e0(yuc.w0).N1(tL_messages_stickerSet, true);
                    if (z17) {
                        i57.e0(yuc.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        jnbVar.L1 = tL_messages_stickerSet;
                        jnbVar.H0();
                        jnbVar.P0();
                    }
                }
                efVar.dismiss();
                return;
            case 17:
                crb crbVar = (crb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z18 = this.b;
                Runnable runnable = (Runnable) this.e;
                crbVar.getClass();
                try {
                    bitmap.compress(z18 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(crbVar.Z0));
                } catch (Exception e2) {
                    rk4.g(e2, false);
                    if (z18) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(crbVar.Z0));
                        } catch (Exception e3) {
                            rk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                cn.g3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                c7c c7cVar = (c7c) this.d;
                boolean z19 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    d7c.d0 = d7c.cm.get(d7c.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (c7cVar.c != null) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        c7cVar.c = null;
                        d7c.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        d7c.e0 = str2;
                        String absolutePath = uhd.d(str2).getAbsolutePath();
                        try {
                            String str3 = c7cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(c7cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        c7cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(d7c.e0);
                            c7cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        c7cVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        c7cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            c7cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    c7cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && cn.U1(queryParameter2.charAt(6))) {
                                        c7cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && cn.U1(queryParameter2.charAt(13))) {
                                        c7cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && cn.U1(queryParameter2.charAt(20))) {
                                        c7cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    c7cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            rk4.g(th2, true);
                        }
                    }
                    if (!z19 && d7c.M == null) {
                        d7c.K = c7cVar;
                        if ((d7c.I == d7c.J) != false) {
                            d7c.T = 2000;
                            d7c.U = SystemClock.elapsedRealtime();
                            cn.h3(new sy6(b3), 2100L);
                        }
                    }
                    d7c.I = c7cVar;
                    d7c.s1(false, false);
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                if (d7c.M == null && !d7c.Q) {
                    cq7.w1(c7cVar.I).O4(c7cVar, c7cVar.i(false), z19, false);
                }
                b1Var.run();
                return;
            case 19:
                ((lrc) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ fp7(ymb ymbVar, TLObject tLObject, boolean z, ef efVar) {
        this.a = (byte) 16;
        this.c = ymbVar;
        this.e = tLObject;
        this.b = z;
        this.d = efVar;
    }

    public /* synthetic */ fp7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ fp7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ fp7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ fp7(EditTextBoldCursor editTextBoldCursor, boolean z, cxc cxcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = cxcVar;
        this.e = hashSet;
    }
}
