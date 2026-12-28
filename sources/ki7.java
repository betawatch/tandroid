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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ki7(fe8 fe8Var, View view, id9 id9Var, boolean z, boolean z2) {
        this.a = (byte) 11;
        this.c = fe8Var;
        this.d = view;
        this.e = id9Var;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        char c;
        xo6 xo6Var;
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
        byte b3 = 3;
        Object obj = null;
        r9 = null;
        byte[] bArr3 = null;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.c;
                int[] iArr = (int[]) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z2 = this.b;
                int i6 = li7Var.a;
                ArrayList arrayList2 = li7Var.e;
                if (iArr[0] == li7Var.f) {
                    li7Var.c = false;
                    li7Var.f = -1;
                    if (tLObject instanceof uad) {
                        uad uadVar = (uad) tLObject;
                        gj7.w1(i6).j4(uadVar.chats, false);
                        if (z2) {
                            arrayList2.clear();
                        }
                        arrayList2.addAll(uadVar.chats);
                        li7Var.g = uadVar instanceof wad ? uadVar.count : uadVar.chats.size();
                        li7Var.d = arrayList2.size() >= li7Var.g;
                        c = 1;
                    } else {
                        c = 1;
                        li7Var.d = true;
                    }
                    yv7 f = yv7.f(i6);
                    Object[] objArr = new Object[2];
                    objArr[0] = Long.valueOf(li7Var.b);
                    objArr[c] = li7Var;
                    f.k(yv7.V3, objArr);
                    return;
                }
                return;
            case 1:
                ((xl7) this.c).s1((List) this.d, (List) this.e, this.b);
                return;
            case 2:
                ((yt7) this.c).l0((String) this.d, (TLObject) this.e, this.b);
                return;
            case 3:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                boolean z3 = this.b;
                d8f d8fVar = (d8f) this.d;
                HashSet hashSet = (HashSet) this.e;
                nm.x1(editTextBoldCursor);
                if (!z3 || d8fVar == null) {
                    return;
                }
                d8fVar.a(hashSet);
                return;
            case 4:
                gu7 gu7Var = (gu7) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                zn1 zn1Var = (zn1) this.d;
                boolean z4 = this.b;
                if (tLObject2 instanceof l7d) {
                    l7d l7dVar = (l7d) tLObject2;
                    gu7Var.a().q4(l7dVar.users, false);
                    gu7Var.a().j4(l7dVar.chats, false);
                    long n = fj3.n(l7dVar.peer);
                    obj = n >= 0 ? gu7Var.a().b2(Long.valueOf(n)) : gu7Var.a().O0(Long.valueOf(-n));
                } else {
                    gu7Var.getClass();
                }
                zn1Var.a(obj, Boolean.valueOf(z4));
                return;
            case 5:
                xx7 xx7Var = (xx7) this.c;
                xo6 xo6Var2 = (xo6) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                ArrayList arrayList4 = xx7Var.b;
                xo6 xo6Var3 = xx7Var.c;
                xo6 xo6Var4 = xx7Var.f;
                int i7 = xx7Var.M;
                xx7Var.getAccountInstance().d();
                Integer num4 = 0;
                int i8 = 0;
                while (i8 < xo6Var2.m()) {
                    long j = xo6Var2.j(i8);
                    SparseArray sparseArray = (SparseArray) xo6Var3.f(j);
                    if (sparseArray == null) {
                        xo6Var = xo6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                    } else {
                        ArrayList arrayList5 = (ArrayList) xo6Var2.f(j);
                        int i9 = 0;
                        for (int size = arrayList5.size(); i9 < size; size = i3) {
                            xo6 xo6Var5 = xo6Var2;
                            int intValue = ((Integer) arrayList5.get(i9)).intValue();
                            boolean z6 = z5;
                            xa7 xa7Var = (xa7) sparseArray.get(intValue);
                            Integer num5 = num4;
                            if (xa7Var == null || xa7Var.J || (z6 && !xa7Var.I)) {
                                i2 = i8;
                                arrayList = arrayList5;
                                i3 = size;
                            } else {
                                i2 = i8;
                                long E0 = xa7.E0(xa7Var.k);
                                Integer num6 = (Integer) xo6Var4.f(E0);
                                Integer num7 = num6 == null ? num5 : num6;
                                int intValue2 = num7.intValue() - 1;
                                Integer valueOf = Integer.valueOf(intValue2);
                                if (intValue2 <= 0) {
                                    arrayList = arrayList5;
                                    xx7Var.e.l(E0);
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
                                    if (!xx7Var.getMessagesController().r2(E0)) {
                                        boolean z22 = xx7Var.getMessagesController().z2(E0);
                                        int i10 = xx7Var.M;
                                        if (z22) {
                                            int i11 = i10 - (num10.intValue() > 0 ? 1 : 0);
                                            xx7Var.M = i11;
                                            xx7Var.M = i11 + (num3.intValue() > 0 ? 1 : 0);
                                        } else {
                                            int intValue3 = i10 - num10.intValue();
                                            xx7Var.M = intValue3;
                                            xx7Var.M = num3.intValue() + intValue3;
                                        }
                                    }
                                    xo6Var4.k(E0, num3);
                                }
                                if (num3.intValue() == 0) {
                                    xo6Var4.l(E0);
                                    xx7Var.r.l(E0);
                                }
                                sparseArray.remove(intValue);
                                arrayList4.remove(xa7Var);
                                xx7Var.a.remove(xa7Var);
                                if (xx7.y(xa7Var)) {
                                    xx7Var.N--;
                                }
                                arrayList3.add(xa7Var);
                            }
                            i9++;
                            num4 = num5;
                            xo6Var2 = xo6Var5;
                            z5 = z6;
                            i8 = i2;
                            arrayList5 = arrayList;
                        }
                        xo6Var = xo6Var2;
                        z = z5;
                        num = num4;
                        i = i8;
                        if (sparseArray.size() == 0) {
                            xo6Var3.l(j);
                        }
                    }
                    i8 = i + 1;
                    num4 = num;
                    xo6Var2 = xo6Var;
                    z5 = z;
                }
                if (!arrayList3.isEmpty()) {
                    nm.h3(new nx7(xx7Var, arrayList3, (byte) 1));
                }
                if (i7 != xx7Var.M) {
                    if (xx7Var.O) {
                        xx7Var.Q(xx7Var.P > xx7Var.getConnectionsManager().getCurrentTime());
                    } else {
                        arrayList4.clear();
                        xx7Var.Z(xx7Var.O);
                    }
                    nm.h3(new rx7(xx7Var, xo6Var4.m(), (byte) 1));
                }
                xx7Var.O = false;
                if (xx7Var.V) {
                    xx7Var.S(xx7Var.t());
                    return;
                }
                return;
            case 6:
                i68 i68Var = (i68) this.c;
                cz czVar = (cz) this.d;
                cz czVar2 = (cz) this.e;
                boolean z7 = this.b;
                byte b4 = 0;
                i68Var.f.f(new g68(i68Var, czVar, b4));
                i68Var.f.f(new g68(i68Var, czVar2, b4));
                i68Var.E = z7;
                return;
            case 7:
                l98 l98Var = (l98) this.c;
                r3d r3dVar = (r3d) this.d;
                boolean z8 = this.b;
                byte[] bArr4 = (byte[]) this.e;
                u98 u98Var = l98Var.e;
                u98Var.h1 = r3dVar.email;
                if (z8) {
                    u98Var.i1 = u98Var.T0;
                }
                byte[] bArr5 = u98Var.g1;
                byte[] bArr6 = u98Var.i1;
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
                if (u98.a1(bArr3, Long.valueOf(u98Var.f1)) && bArr4.length != 0 && u98Var.f1 != 0) {
                    if (u98Var.c != 0) {
                        l98Var.a();
                        return;
                    }
                    kkd kkdVar = new kkd();
                    i5 = ((e) u98Var).currentAccount;
                    ConnectionsManager.getInstance(i5).sendRequest(kkdVar, new i98(l98Var, (byte) 1));
                    return;
                }
                if (z8) {
                    i4 = ((e) u98Var).currentAccount;
                    b6f.h(i4).t();
                    u98Var.R0 = (byte) 0;
                    u98Var.d2();
                    return;
                }
                x2d x2dVar = u98Var.H;
                if (x2dVar != null) {
                    x2dVar.values.clear();
                    u98Var.H.errors.clear();
                }
                byte[] bArr10 = u98Var.g1;
                if (bArr10 == null || bArr10.length == 0) {
                    Utilities.e.b(new o28(l98Var, l98Var.b, l98Var.d, b3));
                    return;
                } else {
                    l98Var.b();
                    return;
                }
            case 8:
                l98 l98Var2 = (l98) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                boolean z9 = this.b;
                u98 u98Var2 = l98Var2.e;
                if (tL_error == null) {
                    p3d p3dVar = (p3d) tLObject3;
                    u98Var2.N = p3dVar;
                    TwoStepVerificationActivity.n0(p3dVar);
                    u98Var2.M1(z9);
                    return;
                }
                return;
            case 9:
                l98 l98Var3 = (l98) this.c;
                TLObject tLObject4 = (TLObject) this.e;
                String str = (String) this.d;
                boolean z10 = this.b;
                r3d r3dVar2 = (r3d) tLObject4;
                enc encVar = r3dVar2.secure_settings;
                u98 u98Var3 = l98Var3.e;
                if (encVar != null) {
                    u98Var3.g1 = encVar.secure_secret;
                    u98Var3.f1 = encVar.secure_secret_id;
                    umc umcVar = encVar.secure_algo;
                    if (umcVar instanceof wmc) {
                        bArr = ((wmc) umcVar).salt;
                        u98Var3.i1 = Utilities.t(bArr, nm.k1(str), bArr);
                    } else {
                        if (umcVar instanceof vmc) {
                            vmc vmcVar = (vmc) umcVar;
                            byte[] bArr11 = vmcVar.salt;
                            u98Var3.i1 = Utilities.m(nm.k1(str), vmcVar.salt);
                            bArr2 = bArr11;
                            nm.h3(new ki7((Object) l98Var3, (Object) r3dVar2, z10, (Object) bArr2, (byte) 7));
                            return;
                        }
                        if (umcVar instanceof xmc) {
                            nm.h3(new su7(l98Var3, (byte) 17));
                            return;
                        }
                        bArr = new byte[0];
                    }
                } else {
                    umc umcVar2 = u98Var3.N.new_secure_algo;
                    if (umcVar2 instanceof vmc) {
                        vmc vmcVar2 = (vmc) umcVar2;
                        byte[] bArr12 = vmcVar2.salt;
                        u98Var3.i1 = Utilities.m(nm.k1(str), vmcVar2.salt);
                        bArr = bArr12;
                    } else {
                        bArr = new byte[0];
                    }
                    u98Var3.g1 = null;
                    u98Var3.f1 = 0L;
                }
                bArr2 = bArr;
                nm.h3(new ki7((Object) l98Var3, (Object) r3dVar2, z10, (Object) bArr2, (byte) 7));
                return;
            case 10:
                m mVar = (m) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z11 = this.b;
                mVar.getClass();
                if (tL_error2 == null) {
                    p3d p3dVar2 = (p3d) tLObject5;
                    mVar.e0 = p3dVar2;
                    TwoStepVerificationActivity.n0(p3dVar2);
                    mVar.O0(z11);
                    return;
                }
                return;
            case 11:
                fe8 fe8Var = (fe8) this.c;
                View view = (View) this.d;
                id9 id9Var = (id9) this.e;
                boolean z12 = this.b;
                bf8 bf8Var = fe8Var.a;
                qk.X(bf8Var.g2, bf8Var.f1, 1, new xw1(fe8Var, z12, id9Var, view));
                return;
            case 12:
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) this.c;
                e eVar = (e) this.d;
                boolean z13 = this.b;
                jq9 jq9Var = (jq9) this.e;
                String trim = editTextBoldCursor2.getText().toString().trim();
                if (TextUtils.isEmpty(trim)) {
                    return;
                }
                zq9.k(eVar, z13, new ed8(jq9Var, trim, b));
                return;
            case 13:
                ox9 ox9Var = (ox9) this.c;
                iw9 iw9Var = (iw9) this.d;
                boolean z14 = this.b;
                lx9 lx9Var = (lx9) this.e;
                long nanoTime = System.nanoTime();
                try {
                    iw9Var.g();
                    long h = iw9Var.h();
                    ox9Var.o.b("active output finalized: size=" + iw9Var.a.length() + ", durationMs=" + h + ", elapsedMs=" + ox9.i(nanoTime));
                    ox9Var.k();
                    long j2 = (long) ox9Var.t;
                    boolean z15 = h > j2;
                    if (z14 && !z15) {
                        ox9Var.d(lx9Var, iw9Var.a, h, true);
                        return;
                    }
                    File file = iw9Var.a;
                    try {
                        ox9Var.D(file, iw9Var, 0L, Math.min(j2, h), z14, z15 ? 1 : 2);
                        owh.c(file);
                        return;
                    } catch (Throwable th) {
                        owh.c(file);
                        throw th;
                    }
                } catch (Exception e) {
                    ox9Var.i.post(new bx9(ox9Var, e, b2));
                    return;
                }
            case 14:
                sfa sfaVar = (sfa) this.c;
                j5 j5Var = (j5) this.d;
                ufa ufaVar = (ufa) this.e;
                boolean z16 = this.b;
                sfaVar.a = vfa.B(j5Var.a).z(ufaVar.c, ufaVar.a, ufaVar.x);
                if (z16 && ufaVar.r) {
                    new File(ufaVar.c).delete();
                }
                sfaVar.c.countDown();
                return;
            case 15:
                lia liaVar = (lia) this.c;
                t13 t13Var = (t13) this.d;
                m84 m84Var = (m84) this.e;
                boolean z17 = this.b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "disk worker: log non-fatal event to persistence", null);
                }
                liaVar.b.e(t13Var, m84Var.a, z17);
                return;
            case 16:
                icb icbVar = (icb) this.c;
                TLObject tLObject6 = (TLObject) this.e;
                boolean z18 = this.b;
                ze zeVar = (ze) this.d;
                tcb tcbVar = icbVar.a;
                if (tLObject6 instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject6;
                    sy6.e0(b6f.w0).N1(tL_messages_stickerSet, true);
                    if (z18) {
                        sy6.e0(b6f.w0).j2(null, tLObject6, 0, null, false, false);
                    } else {
                        tcbVar.L1 = tL_messages_stickerSet;
                        tcbVar.H0();
                        tcbVar.P0();
                    }
                }
                zeVar.dismiss();
                return;
            case 17:
                kgb kgbVar = (kgb) this.c;
                Bitmap bitmap = (Bitmap) this.d;
                boolean z19 = this.b;
                Runnable runnable = (Runnable) this.e;
                kgbVar.getClass();
                try {
                    bitmap.compress(z19 ? Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.JPEG, 90, new FileOutputStream(kgbVar.Z0));
                } catch (Exception e2) {
                    tg4.g(e2, false);
                    if (z19) {
                        try {
                            bitmap.compress(Bitmap.CompressFormat.PNG, 90, new FileOutputStream(kgbVar.Z0));
                        } catch (Exception e3) {
                            tg4.g(e3, false);
                        }
                    }
                }
                bitmap.recycle();
                nm.h3(runnable);
                return;
            case 18:
                String[] strArr = (String[]) this.c;
                zie zieVar = (zie) this.d;
                boolean z20 = this.b;
                b1 b1Var = (b1) this.e;
                try {
                    aje.d0 = aje.cm.get(aje.a5, -1);
                    if (TextUtils.isEmpty(strArr[0])) {
                        try {
                            if (zieVar.c != null) {
                                new File(zieVar.c).delete();
                            }
                        } catch (Exception unused) {
                        }
                        zieVar.c = null;
                        aje.e0 = null;
                    } else {
                        String str2 = strArr[0];
                        aje.e0 = str2;
                        String absolutePath = wsf.d(str2).getAbsolutePath();
                        try {
                            String str3 = zieVar.c;
                            if (str3 != null && !str3.equals(absolutePath)) {
                                new File(zieVar.c).delete();
                            }
                        } catch (Exception unused2) {
                        }
                        zieVar.c = absolutePath;
                        try {
                            Uri parse = Uri.parse(aje.e0);
                            zieVar.e = parse.getQueryParameter("slug");
                            String queryParameter = parse.getQueryParameter("mode");
                            if (queryParameter != null && (split = queryParameter.toLowerCase().split(" ")) != null && split.length > 0) {
                                for (int i12 = 0; i12 < split.length; i12++) {
                                    if ("blur".equals(split[i12])) {
                                        zieVar.h = true;
                                    } else if ("motion".equals(split[i12])) {
                                        zieVar.n = true;
                                    }
                                }
                            }
                            Utilities.A(parse.getQueryParameter("intensity"));
                            zieVar.y = 45;
                            try {
                                String queryParameter2 = parse.getQueryParameter("bg_color");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    zieVar.r = Integer.parseInt(queryParameter2.substring(0, 6), 16) | (-16777216);
                                    if (queryParameter2.length() >= 13 && nm.U1(queryParameter2.charAt(6))) {
                                        zieVar.s = Integer.parseInt(queryParameter2.substring(7, 13), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() >= 20 && nm.U1(queryParameter2.charAt(13))) {
                                        zieVar.w = Integer.parseInt(queryParameter2.substring(14, 20), 16) | (-16777216);
                                    }
                                    if (queryParameter2.length() == 27 && nm.U1(queryParameter2.charAt(20))) {
                                        zieVar.x = Integer.parseInt(queryParameter2.substring(21), 16) | (-16777216);
                                    }
                                }
                            } catch (Exception unused3) {
                            }
                            try {
                                String queryParameter3 = parse.getQueryParameter("rotation");
                                if (!TextUtils.isEmpty(queryParameter3)) {
                                    zieVar.y = Utilities.A(queryParameter3).intValue();
                                }
                            } catch (Exception unused4) {
                            }
                        } catch (Throwable th2) {
                            tg4.g(th2, true);
                        }
                    }
                    if (!z20 && aje.M == null) {
                        aje.K = zieVar;
                        if ((aje.I == aje.J) != false) {
                            aje.T = 2000;
                            aje.U = SystemClock.elapsedRealtime();
                            nm.i3(new yt6(b3), 2100L);
                        }
                    }
                    aje.I = zieVar;
                    aje.s1(false, false);
                } catch (Exception e4) {
                    tg4.g(e4, true);
                }
                if (aje.M == null && !aje.Q) {
                    gj7.w1(zieVar.I).P4(zieVar, zieVar.i(false), z20, false);
                }
                b1Var.run();
                return;
            case 19:
                ((q2f) this.c).z0((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
            default:
                ((VoIPService) this.c).lambda$acknowledgeCall$12((TLObject) this.e, (TLRPC.TL_error) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ ki7(icb icbVar, TLObject tLObject, boolean z, ze zeVar) {
        this.a = (byte) 16;
        this.c = icbVar;
        this.e = tLObject;
        this.b = z;
        this.d = zeVar;
    }

    public /* synthetic */ ki7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ ki7(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ ki7(Object obj, TLObject tLObject, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.e = tLObject;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ ki7(EditTextBoldCursor editTextBoldCursor, boolean z, d8f d8fVar, HashSet hashSet) {
        this.a = (byte) 3;
        this.c = editTextBoldCursor;
        this.b = z;
        this.d = d8fVar;
        this.e = hashSet;
    }
}
