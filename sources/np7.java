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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ np7(jm8 jm8Var, View view, jm9 jm9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = jm8Var;
        this.d = view;
        this.e = jm9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        fv6 fv6Var;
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
        byte b = 27;
        byte b2 = 2;
        Object obj = null;
        r8 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                op7 op7Var = (op7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i6 = op7Var.a;
                ArrayList arrayList2 = op7Var.e;
                if (iArr[0] == op7Var.f) {
                    op7Var.c = false;
                    op7Var.f = -1;
                    if (tLObject instanceof glc) {
                        glc glcVar = (glc) tLObject;
                        kq7.w1(i6).j4(glcVar.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(glcVar.chats);
                        op7Var.g = glcVar instanceof ilc ? glcVar.count : glcVar.chats.size();
                        op7Var.d = arrayList2.size() >= op7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        op7Var.d = true;
                    }
                    e38 f = e38.f(i6);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(op7Var.b);
                    objArr[c] = op7Var;
                    f.k(e38.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((at7) this.c).s1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((e18) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                qhe qheVar = (qhe) this.d;
                HashSet hashSet = (HashSet) this.e;
                an.x1(editTextBoldCursor);
                if (!z3 || qheVar == null) {
                    return;
                }
                qheVar.a(hashSet);
                return;
            case 4:
                m18 m18Var = (m18) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                kp1 kp1Var = (kp1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof ijc) {
                    ijc ijcVar = (ijc) tLObject2;
                    m18Var.a().q4(ijcVar.users, false);
                    m18Var.a().j4(ijcVar.chats, false);
                    long n = dm3.n(ijcVar.peer);
                    obj = n >= 0 ? m18Var.a().b2(Long.valueOf(n)) : m18Var.a().O0(Long.valueOf(-n));
                } else {
                    m18Var.getClass();
                }
                kp1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                c58 c58Var = (c58) this.c;
                fv6 fv6Var2 = (fv6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = c58Var.b;
                fv6 fv6Var3 = c58Var.c;
                fv6 fv6Var4 = c58Var.f;
                int i7 = c58Var.M;
                c58Var.getAccountInstance().d();
                Integer num4 = 0;
                int i8 = 0;
                while (i8 < fv6Var2.m()) {
                    long j = fv6Var2.j(i8);
                    SparseArray sparseArray = (SparseArray) fv6Var3.f(j);
                    if (sparseArray == null) {
                        fv6Var = fv6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                    } else {
                        ArrayList arrayList5 = (ArrayList) fv6Var2.f(j);
                        int i9 = 0;
                        for (int size = arrayList5.size(); i9 < size; size = i3) {
                            fv6 fv6Var5 = fv6Var2;
                            int intValue = ((Integer) arrayList5.get(i9)).intValue();
                            boolean z6 = z5;
                            vh7 vh7Var = (vh7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (vh7Var == null || vh7Var.J || (z6 && !vh7Var.I)) {
                                i2 = i8;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i8;
                                long E0 = vh7.E0(vh7Var.k);
                                Integer num6 = (Integer) fv6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    c58Var.e.l(E0);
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
                                    if (!c58Var.getMessagesController().r2(E0)) {
                                        boolean z22 = c58Var.getMessagesController().z2(E0);
                                        int i10 = c58Var.M;
                                        if (z22) {
                                            int i11 = i10 - (num10.intValue() > 0 ? 1 : 0);
                                            c58Var.M = i11;
                                            c58Var.M = i11 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i10 - num10.intValue();
                                            c58Var.M = intValue3;
                                            c58Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    fv6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    fv6Var4.l(E0);
                                    c58Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(vh7Var);
                                c58Var.a.remove(vh7Var);
                                if (c58.y(vh7Var)) {
                                    c58Var.N--;
                                }
                                arrayList3.add(vh7Var);
                            }
                            i9++;
                            num4 = num5;
                            i8 = i2;
                            fv6Var2 = fv6Var5;
                            z5 = z6;
                            arrayList5 = arrayList;
                        }
                        fv6Var = fv6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                        if (sparseArray.size() == 0) {
                            fv6Var3.l(j);
                        }
                    }
                    i8 = i + 1;
                    num4 = num;
                    fv6Var2 = fv6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    an.h3(new s48(c58Var, arrayList3, (byte) 1));
                }
                if (i7 != c58Var.M) {
                    if (c58Var.O) {
                        c58Var.Q(c58Var.P > c58Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        c58Var.Z(c58Var.O);
                    }
                    an.h3(new w48(c58Var, fv6Var4.m(), (byte) 1));
                }
                c58Var.O = false;
                if (c58Var.V) {
                    c58Var.S(c58Var.t());
                    return;
                }
                return;
            case 6:
                ce8 ce8Var = (ce8) this.c;
                rz rzVar = (rz) this.d;
                rz rzVar2 = (rz) this.e;
                boolean z7 = this.b;
                byte b3 = 0;
                ce8Var.f.f(new ae8(ce8Var, rzVar, b3));
                ce8Var.f.f(new ae8(ce8Var, rzVar2, b3));
                ce8Var.E = z7;
                return;
            case 7:
                hh8 hh8Var = (hh8) this.c;
                TL_account.passwordSettings passwordsettings = (TL_account.passwordSettings) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                rh8 rh8Var = hh8Var.e;
                rh8Var.h1 = passwordsettings.email;
                if (z8) {
                    rh8Var.i1 = rh8Var.T0;
                }
                byte[] bArr5 = rh8Var.g1;
                byte[] bArr6 = rh8Var.i1;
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
                if (rh8.a1(bArr3, Long.valueOf(rh8Var.f1)) && bArr4.length != 0 && rh8Var.f1 != 0) {
                    if (rh8Var.c != 0) {
                        hh8Var.a();
                        return;
                    }
                    bsc bscVar = new bsc();
                    i5 = ((e) rh8Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(bscVar, new eh8(hh8Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) rh8Var).currentAccount;
                    mfe.h(i4).t();
                    rh8Var.R0 = (byte) 0;
                    rh8Var.d2();
                    return;
                }
                TL_account.authorizationForm authorizationform = rh8Var.H;
                if (authorizationform != null) {
                    authorizationform.values.clear();
                    rh8Var.H.errors.clear();
                }
                byte[] bArr10 = rh8Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new m98((Object) hh8Var, (Object) hh8Var.b, (Object) hh8Var.d, (byte) 4));
                    return;
                } else {
                    hh8Var.b();
                    return;
                }
            case 8:
                hh8 hh8Var2 = (hh8) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                rh8 rh8Var2 = hh8Var2.e;
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject3;
                    rh8Var2.N = password;
                    TwoStepVerificationActivity.n0(password);
                    rh8Var2.M1(z9);
                    return;
                }
                return;
            case 9:
                hh8 hh8Var3 = (hh8) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                TL_account.passwordSettings passwordsettings2 = (TL_account.passwordSettings) tLObject4;
                g8c g8cVar = passwordsettings2.secure_settings;
                rh8 rh8Var3 = hh8Var3.e;
                if (g8cVar != null) {
                    rh8Var3.g1 = g8cVar.secure_secret;
                    rh8Var3.f1 = g8cVar.secure_secret_id;
                    w7c w7cVar = g8cVar.secure_algo;
                    if (w7cVar instanceof y7c) {
                        bArr = ((y7c) w7cVar).salt;
                        rh8Var3.i1 = Utilities.s(bArr, an.k1(str), bArr);
                    } else {
                        if (w7cVar instanceof x7c) {
                            x7c x7cVar = (x7c) w7cVar;
                            byte[] bArr11 = x7cVar.salt;
                            rh8Var3.i1 = Utilities.m(an.k1(str), x7cVar.salt);
                            bArr2 = bArr11;
                            an.h3(new np7((Object) hh8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (w7cVar instanceof z7c) {
                            an.h3(new s28(hh8Var3, (byte) 15));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    w7c w7cVar2 = rh8Var3.N.new_secure_algo;
                    if (w7cVar2 instanceof x7c) {
                        x7c x7cVar2 = (x7c) w7cVar2;
                        byte[] bArr12 = x7cVar2.salt;
                        rh8Var3.i1 = Utilities.m(an.k1(str), x7cVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    rh8Var3.g1 = null;
                    rh8Var3.f1 = 0L;
                }
                bArr2 = bArr;
                an.h3(new np7((Object) hh8Var3, (Object) passwordsettings2, z10, (Object) bArr2, (byte) 7));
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
                    TwoStepVerificationActivity.n0(password2);
                    pVar.O0(z11);
                    return;
                }
                return;
            case 11:
                jm8 jm8Var = (jm8) this.c;
                View view = (View) this.d;
                jm9 jm9Var = (jm9) this.e;
                boolean z12 = this.b;
                fn8 fn8Var = jm8Var.a;
                dl.X(fn8Var.g2, fn8Var.f1, 1, new ry1(jm8Var, z12, jm9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                rz9 rz9Var = (rz9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                h0a.k(eVar, z13, new il8(rz9Var, trim, b));
                return;
            case 13:
                y6a y6aVar = (y6a) this.c;
                q5a q5aVar = (q5a) this.d;
                boolean z14 = this.b;
                u6a u6aVar = (u6a) this.e;
                long nanoTime = System.nanoTime();
                try {
                    q5aVar.g();
                    long h = q5aVar.h();
                    y6aVar.o.b("active output finalized: size=" + q5aVar.a.length() + ", durationMs=" + h + ", elapsedMs=" + y6a.i(nanoTime));
                    y6aVar.k();
                    long j2 = (long) y6aVar.t;
                    boolean z15 = h > j2;
                    if (z14 && !z15) {
                        y6aVar.d(u6aVar, q5aVar.a, h, true);
                        return;
                    }
                    File file = q5aVar.a;
                    try {
                        y6aVar.D(file, q5aVar, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                        z5h.c(file);
                        return;
                    } catch (Throwable th) {
                        z5h.c(file);
                        throw th;
                    }
                } catch (Exception e) {
                    y6aVar.i.post(new j6a(y6aVar, e, b2));
                    return;
                }
            case 14:
                tpa tpaVar = (tpa) this.c;
                k5 k5Var = (k5) this.d;
                vpa vpaVar = (vpa) this.e;
                boolean z16 = this.b;
                tpaVar.a = wpa.B(k5Var.a).z(vpaVar.c, vpaVar.a, vpaVar.x);
                if (z16 && vpaVar.r) {
                    new File(vpaVar.c).delete();
                }
                tpaVar.c.countDown();
                return;
            case 15:
                tsa tsaVar = (tsa) this.c;
                o43 o43Var = (o43) this.d;
                bc4 bc4Var = (bc4) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                tsaVar.b.e(o43Var, bc4Var.a, z17);
                return;
            case 16:
                qnb qnbVar = (qnb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                df dfVar = (df) this.d;
                bob bobVar = qnbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    q57.e0(mfe.w0).N1(tL_messages_stickerSet, true);
                    if (z18) {
                        q57.e0(mfe.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        bobVar.L1 = tL_messages_stickerSet;
                        bobVar.H0();
                        bobVar.P0();
                    }
                }
                dfVar.dismiss();
                return;
            case 17:
                urb urbVar = (urb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                urbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(urbVar.Z0));
                } catch (Exception e2) {
                    mk4.g(e2, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(urbVar.Z0));
                        } catch (Exception e3) {
                            mk4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                an.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                nrd nrdVar = (nrd) this.d;
                boolean z20 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    ord.d0 = ord.cm.get(ord.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (nrdVar.c != null) {
                                new File(nrdVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        nrdVar.c = null;
                        ord.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        ord.e0 = str2;
                        String absolutePath = l2f.d(str2).getAbsolutePath();
                        try {
                            String str3 = nrdVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(nrdVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        nrdVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(ord.e0);
                            nrdVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i12 = 0; i12 < split.length; i12++) {
                                    if ("blur".equals(split[i12])) {
                                        nrdVar.h = true;
                                    } else if ("motion".equals(split[i12])) {
                                        nrdVar.n = true;
                                    }
                                }
                            }
                            Utilities.z(parse.getQueryParameter("intensity"));
                            nrdVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    nrdVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && an.U1(queryParameter2.charAt(6))) {
                                        nrdVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && an.U1(queryParameter2.charAt(13))) {
                                        nrdVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && an.U1(queryParameter2.charAt(20))) {
                                        nrdVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    nrdVar.y = Utilities.z(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            mk4.g(th2, true);
                        }
                    }
                    if (!z20 && ord.M == null) {
                        ord.K = nrdVar;
                        if ((ord.I == ord.J) != false) {
                            ord.T = 2000;
                            ord.U = SystemClock.elapsedRealtime();
                            an.i3(new w07(b2), 2100L);
                        }
                    }
                    ord.I = nrdVar;
                    ord.s1(false, false);
                } catch (Exception e4) {
                    mk4.g(e4, true);
                }
                if (ord.M == null && !ord.Q) {
                    kq7.w1(nrdVar.I).P4(nrdVar, nrdVar.i(false), z20, false);
                }
                b1Var.run();
                return;
            case 19:
                ((ybe) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ np7(qnb qnbVar, TLObject tLObject, boolean z, df dfVar) {
        this.a = (byte) 16;
        this.c = qnbVar;
        this.e = tLObject;
        this.b = z;
        this.d = dfVar;
    }

    public /* synthetic */ np7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ np7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ np7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ np7(EditTextBoldCursor editTextBoldCursor, boolean z, qhe qheVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = qheVar;
        this.e = hashSet;
    }
}
