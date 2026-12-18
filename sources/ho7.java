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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ho7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ho7(bl8 bl8Var, View view, vk9 vk9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = bl8Var;
        this.d = view;
        this.e = vk9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        cu6 cu6Var;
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
        String[] split;
        byte b = 2;
        Object obj = null;
        r7 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                io7 io7Var = (io7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i6 = io7Var.a;
                ArrayList arrayList2 = io7Var.e;
                if (iArr[0] == io7Var.f) {
                    io7Var.c = false;
                    io7Var.f = -1;
                    if (tLObject instanceof TLRPC.messages_Chats) {
                        TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                        ep7.s1(i6).d4(messages_chats.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(messages_chats.chats);
                        io7Var.g = messages_chats instanceof TLRPC.TL_messages_chatsSlice ? messages_chats.count : messages_chats.chats.size();
                        io7Var.d = arrayList2.size() >= io7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        io7Var.d = true;
                    }
                    v18 f = v18.f(i6);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(io7Var.b);
                    objArr[c] = io7Var;
                    f.k(v18.S3, objArr);
                    return;
                }
                return;
            case 1:
                ((sr7) this.c).r1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((vz7) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                yvc yvcVar = (yvc) this.d;
                HashSet hashSet = (HashSet) this.e;
                cm.w1(editTextBoldCursor);
                if (!z3 || yvcVar == null) {
                    return;
                }
                yvcVar.a(hashSet);
                return;
            case 4:
                e08 e08Var = (e08) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                so1 so1Var = (so1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    e08Var.a().k4(tL_contacts_resolvedPeer.users, false);
                    e08Var.a().d4(tL_contacts_resolvedPeer.chats, false);
                    long n = gl3.n(tL_contacts_resolvedPeer.peer);
                    obj = n >= 0 ? e08Var.a().X1(Long.valueOf(n)) : e08Var.a().M0(Long.valueOf(-n));
                } else {
                    e08Var.getClass();
                }
                so1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                t38 t38Var = (t38) this.c;
                cu6 cu6Var2 = (cu6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = t38Var.b;
                cu6 cu6Var3 = t38Var.c;
                cu6 cu6Var4 = t38Var.f;
                int i7 = t38Var.M;
                t38Var.getAccountInstance().d();
                Integer num4 = 0;
                int i8 = 0;
                while (i8 < cu6Var2.m()) {
                    long j = cu6Var2.j(i8);
                    SparseArray sparseArray = (SparseArray) cu6Var3.f(j);
                    if (sparseArray == null) {
                        cu6Var = cu6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                    } else {
                        ArrayList arrayList5 = (ArrayList) cu6Var2.f(j);
                        int i9 = 0;
                        for (int size = arrayList5.size(); i9 < size; size = i3) {
                            cu6 cu6Var5 = cu6Var2;
                            int intValue = ((Integer) arrayList5.get(i9)).intValue();
                            boolean z6 = z5;
                            ug7 ug7Var = (ug7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (ug7Var == null || ug7Var.J || (z6 && !ug7Var.I)) {
                                i2 = i8;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i8;
                                long B0 = ug7.B0(ug7Var.k);
                                Integer num6 = (Integer) cu6Var4.f(B0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    t38Var.e.l(B0);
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
                                    if (!t38Var.getMessagesController().n2(B0)) {
                                        boolean v2 = t38Var.getMessagesController().v2(B0);
                                        int i10 = t38Var.M;
                                        if (v2) {
                                            int i11 = i10 - (num10.intValue() > 0 ? 1 : 0);
                                            t38Var.M = i11;
                                            t38Var.M = i11 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i10 - num10.intValue();
                                            t38Var.M = intValue3;
                                            t38Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    cu6Var4.k(B0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    cu6Var4.l(B0);
                                    t38Var.r.l(B0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(ug7Var);
                                t38Var.a.remove(ug7Var);
                                if (t38.y(ug7Var)) {
                                    t38Var.N--;
                                }
                                arrayList3.add(ug7Var);
                            }
                            i9++;
                            num4 = num5;
                            cu6Var2 = cu6Var5;
                            z5 = z6;
                            i8 = i2;
                            arrayList5 = arrayList;
                        }
                        cu6Var = cu6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                        if (sparseArray.size() == 0) {
                            cu6Var3.l(j);
                        }
                    }
                    i8 = i + 1;
                    num4 = num;
                    cu6Var2 = cu6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    cm.f3(new j38(t38Var, arrayList3, (byte) 1));
                }
                if (i7 != t38Var.M) {
                    if (t38Var.O) {
                        t38Var.Q(t38Var.P > t38Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        t38Var.Z(t38Var.O);
                    }
                    cm.f3(new n38(t38Var, cu6Var4.m(), (byte) 1));
                }
                t38Var.O = false;
                if (t38Var.V) {
                    t38Var.S(t38Var.t());
                    return;
                }
                return;
            case 6:
                sc8 sc8Var = (sc8) this.c;
                ty tyVar = (ty) this.d;
                ty tyVar2 = (ty) this.e;
                boolean z7 = this.b;
                byte b2 = 0;
                sc8Var.f.f(new qc8(sc8Var, tyVar, b2));
                sc8Var.f.f(new qc8(sc8Var, tyVar2, b2));
                sc8Var.E = z7;
                return;
            case 7:
                bg8 bg8Var = (bg8) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                lg8 lg8Var = bg8Var.e;
                lg8Var.h1 = passwordsettings.email;
                if (z8) {
                    lg8Var.i1 = lg8Var.T0;
                }
                byte[] bArr5 = lg8Var.g1;
                byte[] bArr6 = lg8Var.i1;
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
                if (lg8.a1(bArr3, Long.valueOf(lg8Var.f1)) && bArr4.length != 0 && lg8Var.f1 != 0) {
                    if (lg8Var.c != 0) {
                        bg8Var.a();
                        return;
                    }
                    TL_account.getAllSecureValues getallsecurevalues = new TL_account.getAllSecureValues();
                    i5 = ((e) lg8Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(getallsecurevalues, new xf8(bg8Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) lg8Var).currentAccount;
                    ztc.h(i4).t();
                    lg8Var.R0 = (byte) 0;
                    lg8Var.d2();
                    return;
                }
                TL_account.authorizationForm authorizationform = lg8Var.H;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    lg8Var.H.errors.clear();
                }
                byte[] bArr10 = lg8Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new yf8((Object) bg8Var, (Object) bg8Var.b, (Object) bg8Var.d, (byte) 0));
                    return;
                } else {
                    bg8Var.b();
                    return;
                }
            case 8:
                bg8 bg8Var2 = (bg8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                lg8 lg8Var2 = bg8Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    lg8Var2.N = password;
                    TwoStepVerificationActivity.m0(password);
                    lg8Var2.M1(z9);
                    return;
                }
                return;
            case 9:
                bg8 bg8Var3 = (bg8) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                TLRPC.TL_secureSecretSettings tL_secureSecretSettings = passwordsettings2.secure_settings;
                lg8 lg8Var3 = bg8Var3.e;
                if (tL_secureSecretSettings != null) {
                    lg8Var3.g1 = tL_secureSecretSettings.secure_secret;
                    lg8Var3.f1 = tL_secureSecretSettings.secure_secret_id;
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo = tL_secureSecretSettings.secure_algo;
                    if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoSHA512) {
                        bArr = ((TLRPC.TL_securePasswordKdfAlgoSHA512) securePasswordKdfAlgo).salt;
                        lg8Var3.i1 = Utilities.s(bArr, cm.j1(str), bArr);
                    } else {
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                            TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo;
                            byte[] bArr11 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt;
                            lg8Var3.i1 = Utilities.m(cm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000.salt);
                            bArr2 = bArr11;
                            cm.f3(new ho7((Object) bg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (securePasswordKdfAlgo instanceof TLRPC.TL_securePasswordKdfAlgoUnknown) {
                            cm.f3(new p88(bg8Var3, (byte) 9));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    TLRPC.SecurePasswordKdfAlgo securePasswordKdfAlgo2 = lg8Var3.N.new_secure_algo;
                    if (securePasswordKdfAlgo2 instanceof TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) {
                        TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000 tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002 = (TLRPC.TL_securePasswordKdfAlgoPBKDF2HMACSHA512iter100000) securePasswordKdfAlgo2;
                        byte[] bArr12 = tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt;
                        lg8Var3.i1 = Utilities.m(cm.j1(str), tL_securePasswordKdfAlgoPBKDF2HMACSHA512iter1000002.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    lg8Var3.g1 = null;
                    lg8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                cm.f3(new ho7((Object) bg8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                bl8 bl8Var = (bl8) this.c;
                View view = (View) this.d;
                vk9 vk9Var = (vk9) this.e;
                boolean z12 = this.b;
                xl8 xl8Var = bl8Var.a;
                ek.X(xl8Var.g2, xl8Var.f1, 1, new ay1(bl8Var, z12, vk9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                hy9 hy9Var = (hy9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                xy9.k(eVar, z13, new kk8((Object) hy9Var, (Object) trim, (byte) 25));
                return;
            case 13:
                r5a r5aVar = (r5a) this.c;
                k4a k4aVar = (k4a) this.d;
                boolean z14 = this.b;
                n5a n5aVar = (n5a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    k4aVar.g();
                    long h = k4aVar.h();
                    r5aVar.o.b("active output finalized: size=" + k4aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + r5a.h(nanoTime));
                    r5aVar.j();
                    long j2 = (long) r5aVar.t;
                    boolean z15 = h > j2;
                    if (z14 && !z15) {
                        r5aVar.d(n5aVar, k4aVar.a, h, true);
                        return;
                    }
                    File file = k4aVar.a;
                    try {
                        r5aVar.B(file, k4aVar, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                        ckf.c(file);
                        return;
                    } catch (Throwable th) {
                        ckf.c(file);
                        throw th;
                    }
                } catch (Exception e) {
                    r5aVar.i.post(new e5a(r5aVar, e, b));
                    return;
                }
            case 14:
                koa koaVar = (koa) this.c;
                k5 k5Var = (k5) this.d;
                moa moaVar = (moa) this.e;
                boolean z16 = this.b;
                koaVar.a = noa.B(k5Var.a).z(moaVar.c, moaVar.a, moaVar.x);
                if (z16 && moaVar.r) {
                    new File(moaVar.c).delete();
                }
                koaVar.c.countDown();
                return;
            case 15:
                kra kraVar = (kra) this.c;
                t33 t33Var = (t33) this.d;
                cb4 cb4Var = (cb4) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                kraVar.b.e(t33Var, cb4Var.a, z17);
                return;
            case 16:
                amb ambVar = (amb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ee eeVar = (ee) this.d;
                lmb lmbVar = ambVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    l47.d0(ztc.w0).M1(tL_messages_stickerSet, true);
                    if (z18) {
                        l47.d0(ztc.w0).i2(null, tLObject6, 0, null, false, false);
                    } else {
                        lmbVar.L1 = tL_messages_stickerSet;
                        lmbVar.G0();
                        lmbVar.O0();
                    }
                }
                eeVar.dismiss();
                return;
            case 17:
                aqb aqbVar = (aqb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                aqbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(aqbVar.Z0));
                } catch (Exception e2) {
                    pj4.g(e2, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(aqbVar.Z0));
                        } catch (Exception e3) {
                            pj4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                cm.f3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                i6c i6cVar = (i6c) this.d;
                boolean z20 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    j6c.d0 = j6c.cm.get(j6c.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (i6cVar.c != null) {
                                new File(i6cVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        i6cVar.c = null;
                        j6c.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        j6c.e0 = str2;
                        String absolutePath = pgd.d(str2).getAbsolutePath();
                        try {
                            String str3 = i6cVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(i6cVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        i6cVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(j6c.e0);
                            i6cVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i12 = 0; i12 < split.length; i12++) {
                                    if ("blur".equals(split[i12])) {
                                        i6cVar.h = true;
                                    } else if ("motion".equals(split[i12])) {
                                        i6cVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            i6cVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    i6cVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && cm.T1(queryParameter2.charAt(6))) {
                                        i6cVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && cm.T1(queryParameter2.charAt(13))) {
                                        i6cVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && cm.T1(queryParameter2.charAt(20))) {
                                        i6cVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    i6cVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            pj4.g(th2, true);
                        }
                    }
                    if (!z20 && j6c.M == null) {
                        j6c.K = i6cVar;
                        if ((j6c.I == j6c.J) != false) {
                            j6c.T = 2000;
                            j6c.U = SystemClock.elapsedRealtime();
                            cm.g3(new us6((byte) 4), 2100L);
                        }
                    }
                    j6c.I = i6cVar;
                    j6c.r1(false, false);
                } catch (Exception e4) {
                    pj4.g(e4, true);
                }
                if (j6c.M == null && !j6c.Q) {
                    ep7.s1(i6cVar.I).J4(i6cVar, i6cVar.i(false), z20, false);
                }
                b1Var.run();
                return;
            case 19:
                ((mqc) this.c).y0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ ho7(amb ambVar, TLObject tLObject, boolean z, ee eeVar) {
        this.a = (byte) 16;
        this.c = ambVar;
        this.e = tLObject;
        this.b = z;
        this.d = eeVar;
    }

    public /* synthetic */ ho7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ho7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ho7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ho7(EditTextBoldCursor editTextBoldCursor, boolean z, yvc yvcVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = yvcVar;
        this.e = hashSet;
    }
}
