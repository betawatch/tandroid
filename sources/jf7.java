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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jf7(bb8 bb8Var, View view, p99 p99Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = bb8Var;
        this.d = view;
        this.e = p99Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        bm6 bm6Var;
        boolean z;
        Integer num;
        int i;
        int i2;
        ArrayList arrayList;
        boolean z2;
        Integer num2;
        Integer num3;
        int i3;
        int i4;
        byte[] bArr;
        byte[] bArr2;
        String[] split;
        byte b = 27;
        byte b2 = 6;
        byte b3 = 2;
        byte b4 = 16;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                kf7 kf7Var = (kf7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z3 = this.b;
                int i5 = kf7Var.a;
                ArrayList arrayList2 = kf7Var.e;
                if (iArr[0] == kf7Var.f) {
                    kf7Var.c = false;
                    kf7Var.f = -1;
                    if (tLObject instanceof vld) {
                        vld vldVar = (vld) tLObject;
                        gg7.w1(i5).h4(vldVar.chats, false);
                        if (z3) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(vldVar.chats);
                        kf7Var.g = vldVar instanceof xld ? vldVar.count : vldVar.chats.size();
                        kf7Var.d = arrayList2.size() >= kf7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        kf7Var.d = true;
                    }
                    ws7 f = ws7.f(i5);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(kf7Var.b);
                    objArr[c] = kf7Var;
                    f.k(ws7.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((wi7) this.c).t1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((wq7) this.c).k0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z4 = this.b;
                yjf yjfVar = (yjf) this.d;
                HashSet hashSet = (HashSet) this.e;
                pm.x1(editTextBoldCursor);
                if (!z4 || yjfVar == null) {
                    return;
                }
                yjfVar.a(hashSet);
                return;
            case 4:
                sca scaVar = (sca) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                bn1 bn1Var = (bn1) this.d;
                boolean z5 = this.b;
                if (tLObject2 instanceof hid) {
                    hid hidVar = (hid) tLObject2;
                    scaVar.j().o4(hidVar.users, false);
                    scaVar.j().h4(hidVar.chats, false);
                    long n = nth.n(hidVar.peer);
                    obj = n >= 0 ? scaVar.j().b2(Long.valueOf(n)) : scaVar.j().O0(Long.valueOf(-n));
                } else {
                    scaVar.getClass();
                }
                bn1Var.a(obj, Boolean.valueOf(z5));
                return;
            case 5:
                vu7 vu7Var = (vu7) this.c;
                bm6 bm6Var2 = (bm6) this.d;
                boolean z6 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = vu7Var.b;
                bm6 bm6Var3 = vu7Var.c;
                bm6 bm6Var4 = vu7Var.f;
                int i6 = vu7Var.M;
                Integer num4 = 0;
                vu7Var.getAccountInstance().d();
                int i7 = 0;
                boolean z7 = false;
                while (i7 < bm6Var2.m()) {
                    long j = bm6Var2.j(i7);
                    SparseArray sparseArray = (SparseArray) bm6Var3.f(j);
                    if (sparseArray == null) {
                        bm6Var = bm6Var2;
                        z = z6;
                        num = num4;
                        i = i7;
                    } else {
                        ArrayList arrayList5 = (ArrayList) bm6Var2.f(j);
                        int size = arrayList5.size();
                        bm6Var = bm6Var2;
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8;
                            int intValue = ((Integer) arrayList5.get(i8)).intValue();
                            boolean z8 = z6;
                            z77 z77Var = (z77) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (z77Var == null || z77Var.J || (z8 && !z77Var.I)) {
                                i2 = i7;
                                arrayList = arrayList5;
                                z7 = z7;
                            } else {
                                i2 = i7;
                                long E0 = z77.E0(z77Var.k);
                                Integer num6 = (Integer) bm6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    z2 = z7;
                                    vu7Var.e.l(E0);
                                    Integer num8 = num7;
                                    arrayList = arrayList5;
                                    num2 = num8;
                                    num3 = num5;
                                } else {
                                    z2 = z7;
                                    Integer num9 = num7;
                                    arrayList = arrayList5;
                                    num2 = num9;
                                    num3 = valueOf;
                                }
                                if (!num3.equals(num2)) {
                                    Integer num10 = num2;
                                    if (!vu7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = vu7Var.getMessagesController().z2(E0);
                                        int i10 = vu7Var.M;
                                        if (z22) {
                                            int i11 = i10 - (num10.intValue() > 0 ? 1 : 0);
                                            vu7Var.M = i11;
                                            vu7Var.M = i11 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i10 - num10.intValue();
                                            vu7Var.M = intValue3;
                                            vu7Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    bm6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    bm6Var4.l(E0);
                                    vu7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(z77Var);
                                vu7Var.a.remove(z77Var);
                                z7 = z2 | vu7Var.getMessagesController().z2(E0);
                                if (vu7.B(z77Var)) {
                                    vu7Var.N--;
                                }
                                arrayList3.add(z77Var);
                            }
                            i8 = i9 + 1;
                            num4 = num5;
                            z6 = z8;
                            i7 = i2;
                            arrayList5 = arrayList;
                        }
                        z = z6;
                        num = num4;
                        i = i7;
                        boolean z9 = z7;
                        if (sparseArray.size() == 0) {
                            bm6Var3.l(j);
                        }
                        z7 = z9;
                    }
                    i7 = i + 1;
                    bm6Var2 = bm6Var;
                    num4 = num;
                    z6 = z;
                }
                if (!arrayList3.isEmpty()) {
                    pm.h3(new lu7(vu7Var, arrayList3, (byte) 1));
                }
                if (i6 != vu7Var.M || z7) {
                    if (vu7Var.O) {
                        vu7Var.T(vu7Var.P > vu7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        vu7Var.c0(vu7Var.O);
                    }
                    pm.h3(new pu7(vu7Var, bm6Var4.m(), (byte) 1));
                }
                vu7Var.O = false;
                if (vu7Var.V) {
                    vu7Var.V(vu7Var.v());
                    return;
                }
                return;
            case 6:
                q38 q38Var = (q38) this.c;
                yy yyVar = (yy) this.d;
                yy yyVar2 = (yy) this.e;
                boolean z10 = this.b;
                byte b5 = 0;
                q38Var.f.f(new o38(q38Var, yyVar, b5));
                q38Var.f.f(new o38(q38Var, yyVar2, b5));
                q38Var.E = z10;
                return;
            case 7:
                o68 o68Var = (o68) this.c;
                ned nedVar = (ned) this.d;
                boolean z11 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                x68 x68Var = o68Var.e;
                x68Var.h1 = nedVar.email;
                if (z11) {
                    x68Var.i1 = x68Var.T0;
                }
                byte[] bArr5 = x68Var.g1;
                byte[] bArr6 = x68Var.i1;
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
                if (x68.a1(bArr3, Long.valueOf(x68Var.f1)) && bArr4.length != 0 && x68Var.f1 != 0) {
                    if (x68Var.c != 0) {
                        o68Var.a();
                        return;
                    }
                    hwd hwdVar = new hwd();
                    i4 = ((e) x68Var).currentAccount;
                    ConnectionsManager.getInstance(i4).sendRequest(hwdVar, new l68(o68Var, (byte) 1));
                    return;
                }
                if (z11) {
                    i3 = ((e) x68Var).currentAccount;
                    zhf.h(i3).t();
                    x68Var.R0 = (byte) 0;
                    x68Var.d2();
                    return;
                }
                tdd tddVar = x68Var.H;
                if (tddVar != null) {
                    tddVar.values.clear();
                    x68Var.H.errors.clear();
                }
                byte[] bArr10 = x68Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new ky7(o68Var, o68Var.b, o68Var.d, b2));
                    return;
                } else {
                    o68Var.b();
                    return;
                }
            case 8:
                o68 o68Var2 = (o68) this.c;
                jxb jxbVar = (jxb) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z12 = this.b;
                x68 x68Var2 = o68Var2.e;
                if (jxbVar == null) {
                    led ledVar = (led) tLObject3;
                    x68Var2.N = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    x68Var2.M1(z12);
                    return;
                }
                return;
            case 9:
                o68 o68Var3 = (o68) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z13 = this.b;
                ned nedVar2 = (ned) tLObject4;
                fuc fucVar = nedVar2.secure_settings;
                x68 x68Var3 = o68Var3.e;
                if (fucVar != null) {
                    x68Var3.g1 = fucVar.secure_secret;
                    x68Var3.f1 = fucVar.secure_secret_id;
                    vtc vtcVar = fucVar.secure_algo;
                    if (vtcVar instanceof xtc) {
                        bArr = ((xtc) vtcVar).salt;
                        x68Var3.i1 = Utilities.t(bArr, pm.k1(str), bArr);
                    } else {
                        if (vtcVar instanceof wtc) {
                            wtc wtcVar = (wtc) vtcVar;
                            byte[] bArr11 = wtcVar.salt;
                            x68Var3.i1 = Utilities.m(pm.k1(str), wtcVar.salt);
                            bArr2 = bArr11;
                            pm.h3(new jf7((Object) o68Var3, (Object) nedVar2, z13, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (vtcVar instanceof ytc) {
                            pm.h3(new sr7(o68Var3, b4));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    vtc vtcVar2 = x68Var3.N.new_secure_algo;
                    if (vtcVar2 instanceof wtc) {
                        wtc wtcVar2 = (wtc) vtcVar2;
                        byte[] bArr12 = wtcVar2.salt;
                        x68Var3.i1 = Utilities.m(pm.k1(str), wtcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    x68Var3.g1 = null;
                    x68Var3.f1 = 0L;
                }
                bArr2 = bArr;
                pm.h3(new jf7((Object) o68Var3, (Object) nedVar2, z13, (Object) bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                jxb jxbVar2 = (jxb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z14 = this.b;
                mVar.getClass();
                if (jxbVar2 == null) {
                    led ledVar2 = (led) tLObject5;
                    mVar.e0 = ledVar2;
                    TwoStepVerificationActivity.m0(ledVar2);
                    mVar.O0(z14);
                    return;
                }
                return;
            case 11:
                bb8 bb8Var = (bb8) this.c;
                View view = (View) this.d;
                p99 p99Var = (p99) this.e;
                boolean z15 = this.b;
                xb8 xb8Var = bb8Var.a;
                sk.X(xb8Var.g2, xb8Var.f1, 1, new vv1(bb8Var, z15, p99Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z16 = this.b;
                lm9 lm9Var = (lm9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                bn9.k(eVar, z16, new ga8(lm9Var, trim, b));
                return;
            case 13:
                kt9 kt9Var = (kt9) this.c;
                ds9 ds9Var = (ds9) this.d;
                boolean z17 = this.b;
                ht9 ht9Var = (ht9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    ds9Var.g();
                    long h = ds9Var.h();
                    kt9Var.o.b("active output finalized: size=" + ds9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + kt9.i(nanoTime));
                    kt9Var.k();
                    long j2 = (long) kt9Var.t;
                    boolean z18 = h > j2;
                    if (z17 && !z18) {
                        kt9Var.d(ht9Var, ds9Var.a, h, true);
                        return;
                    }
                    File file = ds9Var.a;
                    try {
                        kt9Var.D(file, ds9Var, 0L, Math.min(j2, h), z17, z18 ? 1 : 2);
                        i8i.c(file);
                        return;
                    } catch (Throwable th) {
                        i8i.c(file);
                        throw th;
                    }
                } catch (Exception e) {
                    kt9Var.i.post(new ws9(kt9Var, e, b3));
                    return;
                }
            case 14:
                eba ebaVar = (eba) this.c;
                l5 l5Var = (l5) this.d;
                gba gbaVar = (gba) this.e;
                boolean z19 = this.b;
                ebaVar.a = hba.B(l5Var.a).z(gbaVar.c, gbaVar.a, gbaVar.x);
                if (z19 && gbaVar.r) {
                    new File(gbaVar.c).delete();
                }
                ebaVar.c.countDown();
                return;
            case 15:
                xda xdaVar = (xda) this.c;
                f03 f03Var = (f03) this.d;
                m64 m64Var = (m64) this.e;
                boolean z20 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                xdaVar.b.e(f03Var, m64Var.a, z20);
                return;
            case 16:
                a7b a7bVar = (a7b) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z21 = this.b;
                bf bfVar = (bf) this.d;
                l7b l7bVar = a7bVar.a;
                if (tLObject6 instanceof dpd) {
                    dpd dpdVar = (dpd) tLObject6;
                    cw6.e0(zhf.w0).N1(dpdVar, true);
                    if (z21) {
                        cw6.e0(zhf.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        l7bVar.L1 = dpdVar;
                        l7bVar.H0();
                        l7bVar.P0();
                    }
                }
                bfVar.dismiss();
                return;
            case 17:
                bbb bbbVar = (bbb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z23 = this.b;
                Runnable runnable = (Runnable) this.e;
                bbbVar.getClass();
                try {
                    bitmap.compress(z23 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(bbbVar.Z0));
                } catch (Exception e2) {
                    qe4.g(e2, false);
                    if (z23) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(bbbVar.Z0));
                        } catch (Exception e3) {
                            qe4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                pm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                zue zueVar = (zue) this.d;
                boolean z24 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    ave.d0 = ave.cm.get(ave.a5, -1);
                    byte b6 = 7;
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (zueVar.c != null) {
                                new File(zueVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        zueVar.c = null;
                        ave.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        ave.e0 = str2;
                        String absolutePath = k4g.d(str2).getAbsolutePath();
                        try {
                            String str3 = zueVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(zueVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        zueVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(ave.e0);
                            zueVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i12 = 0; i12 < split.length; i12++) {
                                    if ("blur".equals(split[i12])) {
                                        zueVar.h = true;
                                    } else if ("motion".equals(split[i12])) {
                                        zueVar.n = true;
                                    }
                                }
                            }
                            Utilities.A(parse.getQueryParameter("intensity"));
                            zueVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    zueVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && pm.U1(queryParameter2.charAt(6))) {
                                        zueVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && pm.U1(queryParameter2.charAt(13))) {
                                        zueVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && pm.U1(queryParameter2.charAt(20))) {
                                        zueVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    zueVar.y = Utilities.A(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            qe4.g(th2, true);
                        }
                    }
                    if (!z24 && ave.M == null) {
                        ave.K = zueVar;
                        if ((ave.I == ave.J) != false) {
                            ave.T = 2000;
                            ave.U = SystemClock.elapsedRealtime();
                            pm.i3(new uj6(b6), 2100L);
                        }
                    }
                    ave.I = zueVar;
                    ave.s1(false, false);
                } catch (Exception e4) {
                    qe4.g(e4, true);
                }
                if (ave.M == null && !ave.Q) {
                    gg7.w1(zueVar.I).N4(zueVar, zueVar.i(false), z24, false);
                }
                b1Var.run();
                return;
            case 19:
                ((nef) this.c).y0((TLObject) this.e, (jxb) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (jxb) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ jf7(a7b a7bVar, TLObject tLObject, boolean z, bf bfVar) {
        this.a = (byte) 16;
        this.c = a7bVar;
        this.e = tLObject;
        this.b = z;
        this.d = bfVar;
    }

    public /* synthetic */ jf7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ jf7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ jf7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ jf7(EditTextBoldCursor editTextBoldCursor, boolean z, yjf yjfVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = yjfVar;
        this.e = hashSet;
    }
}
