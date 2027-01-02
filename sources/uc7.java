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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ uc7(f88 f88Var, View view, a69 a69Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = f88Var;
        this.d = view;
        this.e = a69Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        byte b;
        xj6 xj6Var;
        boolean z;
        Integer num;
        int i;
        Integer num2;
        ArrayList arrayList;
        int i2;
        Integer num3;
        Integer num4;
        int i3;
        int i4;
        byte[] bArr;
        byte[] bArr2;
        String[] split;
        byte b2 = 27;
        byte b3 = 6;
        byte b4 = 2;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        byte b5 = 1;
        switch (this.a) {
            case 0:
                vc7 vc7Var = (vc7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i5 = vc7Var.a;
                ArrayList arrayList2 = vc7Var.e;
                if (iArr[0] == vc7Var.f) {
                    vc7Var.c = false;
                    vc7Var.f = -1;
                    if (tLObject instanceof zld) {
                        zld zldVar = (zld) tLObject;
                        rd7.w1(i5).h4(zldVar.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(zldVar.chats);
                        vc7Var.g = zldVar instanceof bmd ? ((bmd) zldVar).count : zldVar.chats.size();
                        vc7Var.d = arrayList2.size() >= vc7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        vc7Var.d = true;
                    }
                    jq7 f = jq7.f(i5);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(vc7Var.b);
                    objArr[c] = vc7Var;
                    f.k(jq7.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((hg7) this.c).t1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((jo7) this.c).j0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                xjf xjfVar = (xjf) this.d;
                HashSet hashSet = (HashSet) this.e;
                pm.x1(editTextBoldCursor);
                if (!z3 || xjfVar == null) {
                    return;
                }
                xjfVar.a(hashSet);
                return;
            case 4:
                m7g m7gVar = (m7g) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                um1 um1Var = (um1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof mid) {
                    mid midVar = (mid) tLObject2;
                    m7gVar.s().o4(midVar.users, false);
                    m7gVar.s().h4(midVar.chats, false);
                    long n = pth.n(midVar.peer);
                    obj = n >= 0 ? m7gVar.s().b2(Long.valueOf(n)) : m7gVar.s().O0(Long.valueOf(-n));
                } else {
                    m7gVar.getClass();
                }
                um1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                is7 is7Var = (is7) this.c;
                xj6 xj6Var2 = (xj6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = is7Var.b;
                xj6 xj6Var3 = is7Var.c;
                xj6 xj6Var4 = is7Var.f;
                int i6 = is7Var.M;
                Integer num5 = 0;
                is7Var.getAccountInstance().d();
                int i7 = 0;
                boolean z6 = false;
                while (i7 < xj6Var2.m()) {
                    long j = xj6Var2.j(i7);
                    SparseArray sparseArray = (SparseArray) xj6Var3.f(j);
                    if (sparseArray == null) {
                        xj6Var = xj6Var2;
                        z = z5;
                        num = num5;
                        b = b5;
                        i = i7;
                    } else {
                        b = b5;
                        ArrayList arrayList5 = (ArrayList) xj6Var2.f(j);
                        int size = arrayList5.size();
                        xj6Var = xj6Var2;
                        int i8 = 0;
                        while (i8 < size) {
                            int i9 = i8;
                            int intValue = ((Integer) arrayList5.get(i8)).intValue();
                            boolean z7 = z5;
                            n57 n57Var = (n57) sparseArray.get(intValue);
                            int i10 = size;
                            if (n57Var == null || n57Var.J || (z7 && !n57Var.I)) {
                                num2 = num5;
                                arrayList = arrayList5;
                                i2 = i7;
                            } else {
                                num2 = num5;
                                long E0 = n57.E0(n57Var.k);
                                Integer num6 = (Integer) xj6Var4.f(E0);
                                Integer num7 = num6 == null ? num2 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    is7Var.e.l(E0);
                                    Integer num8 = num7;
                                    i2 = i7;
                                    num3 = num8;
                                    num4 = num2;
                                } else {
                                    arrayList = arrayList5;
                                    Integer num9 = num7;
                                    i2 = i7;
                                    num3 = num9;
                                    num4 = valueOf;
                                }
                                if (!num4.equals(num3)) {
                                    Integer num10 = num3;
                                    if (!is7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = is7Var.getMessagesController().z2(E0);
                                        int i11 = is7Var.M;
                                        if (z22) {
                                            int i12 = i11 - (num10.intValue() > 0 ? b : (byte) 0);
                                            is7Var.M = i12;
                                            is7Var.M = i12 + (num4.intValue() > 0 ? b : (byte) 0);
                                        } else {
                                            int intValue3 = i11 - num10.intValue();
                                            is7Var.M = intValue3;
                                            is7Var.M = num4.intValue() + intValue3;
                                        }
                                    }
                                    xj6Var4.k(E0, num4);
                                }
                                if (num4.intValue() == 0) {
                                    xj6Var4.l(E0);
                                    is7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(n57Var);
                                is7Var.a.remove(n57Var);
                                z6 |= is7Var.getMessagesController().z2(E0);
                                if (is7.B(n57Var)) {
                                    is7Var.N--;
                                }
                                arrayList3.add(n57Var);
                            }
                            i8 = i9 + 1;
                            size = i10;
                            z5 = z7;
                            num5 = num2;
                            arrayList5 = arrayList;
                            i7 = i2;
                        }
                        z = z5;
                        num = num5;
                        i = i7;
                        if (sparseArray.size() == 0) {
                            xj6Var3.l(j);
                        }
                    }
                    i7 = i + 1;
                    b5 = b;
                    xj6Var2 = xj6Var;
                    z5 = z;
                    num5 = num;
                }
                byte b6 = b5;
                if (!arrayList3.isEmpty()) {
                    pm.h3(new yr7(is7Var, arrayList3, (byte) 2));
                }
                if (i6 != is7Var.M || z6) {
                    if (is7Var.O) {
                        is7Var.V(is7Var.P > is7Var.getConnectionsManager().getCurrentTime() ? b6 : 0);
                    } else {
                        arrayList4.clear();
                        is7Var.e0(is7Var.O);
                    }
                    pm.h3(new cs7(is7Var, xj6Var4.m(), b6));
                }
                is7Var.O = false;
                if (is7Var.V) {
                    is7Var.X(is7Var.v());
                    return;
                }
                return;
            case 6:
                a18 a18Var = (a18) this.c;
                xy xyVar = (xy) this.d;
                xy xyVar2 = (xy) this.e;
                boolean z8 = this.b;
                byte b7 = 0;
                a18Var.f.f(new y08(a18Var, xyVar, b7));
                a18Var.f.f(new y08(a18Var, xyVar2, b7));
                a18Var.E = z8;
                return;
            case 7:
                z38 z38Var = (z38) this.c;
                qed qedVar = (qed) this.d;
                boolean z9 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                i48 i48Var = z38Var.e;
                i48Var.h1 = qedVar.email;
                if (z9) {
                    i48Var.i1 = i48Var.T0;
                }
                byte[] bArr5 = i48Var.g1;
                byte[] bArr6 = i48Var.i1;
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
                if (i48.a1(bArr3, Long.valueOf(i48Var.f1)) && bArr4.length != 0 && i48Var.f1 != 0) {
                    if (i48Var.c != 0) {
                        z38Var.a();
                        return;
                    }
                    mwd mwdVar = new mwd();
                    i4 = ((e) i48Var).currentAccount;
                    ConnectionsManager.getInstance(i4).sendRequest(mwdVar, new w38(z38Var, b5));
                    return;
                }
                if (z9) {
                    i3 = ((e) i48Var).currentAccount;
                    yhf.h(i3).t();
                    i48Var.R0 = (byte) 0;
                    i48Var.d2();
                    return;
                }
                wdd wddVar = i48Var.H;
                if (wddVar != null) {
                    wddVar.values.clear();
                    i48Var.H.errors.clear();
                }
                byte[] bArr10 = i48Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new uv7(z38Var, z38Var.b, z38Var.d, b3));
                    return;
                } else {
                    z38Var.b();
                    return;
                }
            case 8:
                z38 z38Var2 = (z38) this.c;
                bvb bvbVar = (bvb) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z10 = this.b;
                i48 i48Var2 = z38Var2.e;
                if (bvbVar == null) {
                    oed oedVar = (oed) tLObject3;
                    i48Var2.N = oedVar;
                    TwoStepVerificationActivity.l0(oedVar);
                    i48Var2.M1(z10);
                    return;
                }
                return;
            case 9:
                z38 z38Var3 = (z38) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z11 = this.b;
                qed qedVar2 = (qed) tLObject4;
                xtc xtcVar = qedVar2.secure_settings;
                i48 i48Var3 = z38Var3.e;
                if (xtcVar != null) {
                    i48Var3.g1 = xtcVar.secure_secret;
                    i48Var3.f1 = xtcVar.secure_secret_id;
                    ntc ntcVar = xtcVar.secure_algo;
                    if (ntcVar instanceof ptc) {
                        bArr = ((ptc) ntcVar).salt;
                        i48Var3.i1 = Utilities.t(bArr, pm.k1(str), bArr);
                    } else {
                        if (ntcVar instanceof otc) {
                            otc otcVar = (otc) ntcVar;
                            byte[] bArr11 = otcVar.salt;
                            i48Var3.i1 = Utilities.m(pm.k1(str), otcVar.salt);
                            bArr2 = bArr11;
                            pm.h3(new uc7((Object) z38Var3, (Object) qedVar2, z11, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (ntcVar instanceof qtc) {
                            pm.h3(new xp7(z38Var3, (byte) 15));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    ntc ntcVar2 = i48Var3.N.new_secure_algo;
                    if (ntcVar2 instanceof otc) {
                        otc otcVar2 = (otc) ntcVar2;
                        byte[] bArr12 = otcVar2.salt;
                        i48Var3.i1 = Utilities.m(pm.k1(str), otcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    i48Var3.g1 = null;
                    i48Var3.f1 = 0L;
                }
                bArr2 = bArr;
                pm.h3(new uc7((Object) z38Var3, (Object) qedVar2, z11, (Object) bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                bvb bvbVar2 = (bvb) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z12 = this.b;
                mVar.getClass();
                if (bvbVar2 == null) {
                    oed oedVar2 = (oed) tLObject5;
                    mVar.e0 = oedVar2;
                    TwoStepVerificationActivity.l0(oedVar2);
                    mVar.O0(z12);
                    return;
                }
                return;
            case 11:
                f88 f88Var = (f88) this.c;
                View view = (View) this.d;
                a69 a69Var = (a69) this.e;
                boolean z13 = this.b;
                f98 f98Var = f88Var.a;
                sk.X(f98Var.g2, f98Var.f1, 1, new jv1(f88Var, z13, a69Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z14 = this.b;
                yq yqVar = (yq) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                k8i.k(eVar, z14, new n78(yqVar, trim, b2));
                return;
            case 13:
                bp9 bp9Var = (bp9) this.c;
                vn9 vn9Var = (vn9) this.d;
                boolean z15 = this.b;
                yo9 yo9Var = (yo9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    vn9Var.g();
                    long h = vn9Var.h();
                    bp9Var.o.b("active output finalized: size=" + vn9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + bp9.i(nanoTime));
                    bp9Var.k();
                    long j2 = (long) bp9Var.t;
                    boolean z16 = h > j2;
                    if (z15 && !z16) {
                        bp9Var.d(yo9Var, vn9Var.a, h, true);
                        return;
                    }
                    File file = vn9Var.a;
                    try {
                        try {
                            bp9Var.D(file, vn9Var, 0L, Math.min(j2, h), z15, z16 ? 1 : 2);
                            t8i.c(file);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            t8i.c(file);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e) {
                    bp9Var.i.post(new no9(bp9Var, e, b4));
                    return;
                }
            case 14:
                r6a r6aVar = (r6a) this.c;
                l5 l5Var = (l5) this.d;
                t6a t6aVar = (t6a) this.e;
                boolean z17 = this.b;
                r6aVar.a = u6a.B(l5Var.a).z(t6aVar.c, t6aVar.a, t6aVar.x);
                if (z17 && t6aVar.r) {
                    new File(t6aVar.c).delete();
                }
                r6aVar.c.countDown();
                return;
            case 15:
                k9a k9aVar = (k9a) this.c;
                fz2 fz2Var = (fz2) this.d;
                u44 u44Var = (u44) this.e;
                boolean z18 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                k9aVar.b.e(fz2Var, u44Var.a, z18);
                return;
            case 16:
                cla claVar = (cla) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z19 = this.b;
                bf bfVar = (bf) this.d;
                i2b i2bVar = (i2b) claVar.b;
                if (tLObject6 instanceof jpd) {
                    jpd jpdVar = (jpd) tLObject6;
                    ut6.e0(yhf.w0).N1(jpdVar, true);
                    if (z19) {
                        ut6.e0(yhf.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        i2bVar.L1 = jpdVar;
                        i2bVar.H0();
                        i2bVar.P0();
                    }
                }
                bfVar.dismiss();
                return;
            case 17:
                s5b s5bVar = (s5b) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z20 = this.b;
                Runnable runnable = (Runnable) this.e;
                s5bVar.getClass();
                try {
                    bitmap.compress(z20 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(s5bVar.Z0));
                } catch (Exception e2) {
                    xc4.g(e2, false);
                    if (z20) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(s5bVar.Z0));
                        } catch (Exception e3) {
                            xc4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                pm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                dve dveVar = (dve) this.d;
                boolean z21 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    eve.d0 = eve.cm.get(eve.a5, -1);
                    byte b8 = 7;
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (dveVar.c != null) {
                                new File(dveVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        dveVar.c = null;
                        eve.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        eve.e0 = str2;
                        String absolutePath = h4g.d(str2).getAbsolutePath();
                        try {
                            String str3 = dveVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(dveVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        dveVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(eve.e0);
                            dveVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i13 = 0; i13 < split.length; i13++) {
                                    if ("blur".equals(split[i13])) {
                                        dveVar.h = true;
                                    } else if ("motion".equals(split[i13])) {
                                        dveVar.n = true;
                                    }
                                }
                            }
                            Utilities.A(parse.getQueryParameter("intensity"));
                            dveVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    dveVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && pm.U1(queryParameter2.charAt(6))) {
                                        dveVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && pm.U1(queryParameter2.charAt(13))) {
                                        dveVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && pm.U1(queryParameter2.charAt(20))) {
                                        dveVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    dveVar.y = Utilities.A(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th3) {
                            xc4.g(th3, true);
                        }
                    }
                    if (!z21 && eve.M == null) {
                        eve.K = dveVar;
                        if ((eve.I == eve.J) != false) {
                            eve.T = 2000;
                            eve.U = SystemClock.elapsedRealtime();
                            pm.i3(new ph6(b8), 2100L);
                        }
                    }
                    eve.I = dveVar;
                    eve.s1(false, false);
                } catch (Exception e4) {
                    xc4.g(e4, true);
                }
                if (eve.M == null && !eve.Q) {
                    rd7.w1(dveVar.I).N4(dveVar, dveVar.i(false), z21, false);
                }
                b1Var.run();
                return;
            case 19:
                ((mef) this.c).z0((TLObject) this.e, (bvb) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (bvb) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ uc7(cla claVar, TLObject tLObject, boolean z, bf bfVar) {
        this.a = (byte) 16;
        this.c = claVar;
        this.e = tLObject;
        this.b = z;
        this.d = bfVar;
    }

    public /* synthetic */ uc7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ uc7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ uc7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ uc7(EditTextBoldCursor editTextBoldCursor, boolean z, xjf xjfVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = xjfVar;
        this.e = hashSet;
    }
}
