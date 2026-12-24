// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.session.MediaController;
import android.os.Build;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.util.Log;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class aj4 implements yt5, le9, iv4, es9, me9, cb5, jl0, ii9, SuccessContinuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public aj4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new q21[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            i(1, 0, jArr.length);
        }
    }

    public static aj4 m(int i, boolean z, byte[] bArr, byte[] bArr2) {
        aj4 aj4Var = new aj4((byte) 13, false);
        if (bArr == null || bArr.length == 0) {
            aj4Var.c = null;
            aj4Var.b = null;
            return aj4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return aj4Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] byteArray = serializedData.toByteArray();
            Pattern pattern = Utilities.a;
            byte[] o = Utilities.o(byteArray.length, byteArray);
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] o2 = Utilities.o(r9.length, serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(o, 0, 8);
            serializedData3.writeBytes(o2, 8, 16);
            serializedData3.writeBytes(o, 24, 8);
            aj4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            aj4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return aj4Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        aj4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        aj4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return aj4Var;
    }

    public final void A(int i) {
        nm2 nm2Var = (nm2) this.b;
        nm2Var.getClass();
        try {
            cff cffVar = (cff) nm2Var.a;
            Parcel R = cffVar.R();
            R.writeInt(i);
            cffVar.V(R, 11);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // es9
    public final void B() {
        ((vq8) this.b).run();
    }

    public final void C(double d) {
        nm2 nm2Var = (nm2) this.b;
        nm2Var.getClass();
        try {
            cff cffVar = (cff) nm2Var.a;
            Parcel R = cffVar.R();
            R.writeDouble(d);
            cffVar.V(R, 5);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    @Override // es9
    public final void D() {
        wb wbVar = ((ft8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // es9
    public final void E() {
        ft8 ft8Var = (ft8) this.c;
        if (ft8Var.O0) {
            ft8Var.O0 = false;
        } else {
            ft8Var.X0.b(1);
            ft8Var.s((v31) v31.a.get(0));
        }
    }

    public final void F(int i) {
        nm2 nm2Var = (nm2) this.b;
        nm2Var.getClass();
        try {
            cff cffVar = (cff) nm2Var.a;
            Parcel R = cffVar.R();
            R.writeInt(i);
            cffVar.V(R, 9);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void G(i87 i87Var) {
        if (i87Var == null) {
            wo6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(i87Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(i87Var);
            } finally {
                i87Var.f(null);
            }
        }
    }

    @Override // es9
    public final boolean N() {
        ft8 ft8Var = (ft8) this.c;
        boolean z = ft8Var.w0 == null;
        if (!z) {
            ft8Var.n0(null, true);
        }
        return z;
    }

    @Override // ii9
    public final void a(hi9 hi9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            hi9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            hi9Var.close();
        }
    }

    @Override // jl0
    public final il0 b(xg3 xg3Var, long j) {
        long j2 = xg3Var.d;
        int min = (int) Math.min(20000L, xg3Var.c - j2);
        ye8 ye8Var = (ye8) this.c;
        ye8Var.K(min);
        xg3Var.h(ye8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (ye8Var.a() >= 4) {
            if (zs4.b(ye8Var.b, ye8Var.a) != 442) {
                ye8Var.O(1);
            } else {
                ye8Var.O(4);
                long c = hf9.c(ye8Var);
                if (c != -9223372036854775807L) {
                    long b = ((udc) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new il0(b, -1, j2) : new il0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = ye8Var.b;
                    if (j4 > j) {
                        return new il0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = ye8Var.c;
                if (ye8Var.a() >= 10) {
                    ye8Var.O(9);
                    int A = ye8Var.A() & 7;
                    if (ye8Var.a() >= A) {
                        ye8Var.O(A);
                        if (ye8Var.a() >= 4) {
                            if (zs4.b(ye8Var.b, ye8Var.a) == 443) {
                                ye8Var.O(4);
                                int H = ye8Var.H();
                                if (ye8Var.a() < H) {
                                    ye8Var.N(i4);
                                } else {
                                    ye8Var.O(H);
                                }
                            }
                            while (true) {
                                if (ye8Var.a() < 4) {
                                    break;
                                }
                                int b2 = zs4.b(ye8Var.b, ye8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                ye8Var.O(4);
                                if (ye8Var.a() < 2) {
                                    ye8Var.N(i4);
                                    break;
                                }
                                ye8Var.N(Math.min(ye8Var.c, ye8Var.b + ye8Var.H()));
                            }
                        } else {
                            ye8Var.N(i4);
                        }
                    } else {
                        ye8Var.N(i4);
                    }
                } else {
                    ye8Var.N(i4);
                }
                i = ye8Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new il0(j3, -2, j2 + i) : il0.d;
    }

    @Override // jl0
    public final void c() {
        ye8 ye8Var = (ye8) this.c;
        byte[] bArr = ayc.b;
        ye8Var.L(bArr.length, bArr);
    }

    @Override // yt5
    public final cf8 d(ut5 ut5Var, qt5 qt5Var) {
        ((nu7) this.b).getClass();
        return new bm2(new xt5(ut5Var, qt5Var), (List) this.c, false, (byte) 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // iv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(jv4 jv4Var, x13 x13Var) {
        ov4 ov4Var;
        int i;
        Throwable th;
        gaa gaaVar;
        aj4 aj4Var;
        iv4 iv4Var;
        byte b = this.a;
        nuc nucVar = nuc.a;
        t23 t23Var = t23.a;
        switch (b) {
            case 3:
                if (x13Var instanceof ov4) {
                    ov4Var = (ov4) x13Var;
                    int i2 = ov4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        ov4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = ov4Var.a;
                        i = ov4Var.b;
                        if (i != 0) {
                            jmf.b(obj);
                            gaa gaaVar2 = new gaa(jv4Var, ov4Var.getContext());
                            try {
                                zc3 zc3Var = (zc3) this.b;
                                try {
                                    ov4Var.d = this;
                                    ov4Var.e = jv4Var;
                                    ov4Var.f = gaaVar2;
                                    ov4Var.b = 1;
                                    if (zc3Var.invoke(gaaVar2, ov4Var) != t23Var) {
                                        aj4Var = this;
                                        gaaVar = gaaVar2;
                                    }
                                    return t23Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    gaaVar = gaaVar2;
                                    gaaVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    jmf.b(obj);
                                    return nucVar;
                                }
                                w5c.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            gaaVar = ov4Var.f;
                            jv4Var = ov4Var.e;
                            aj4Var = ov4Var.d;
                            try {
                                jmf.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                gaaVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        gaaVar.releaseIntercepted();
                        iv4Var = (iv4) aj4Var.c;
                        ov4Var.d = null;
                        ov4Var.e = null;
                        ov4Var.f = null;
                        ov4Var.b = 2;
                        if (iv4Var.e(jv4Var, ov4Var) != t23Var) {
                            return nucVar;
                        }
                        return t23Var;
                    }
                }
                ov4Var = new ov4(this, x13Var);
                Object obj2 = ov4Var.a;
                i = ov4Var.b;
                if (i != 0) {
                }
                gaaVar.releaseIntercepted();
                iv4Var = (iv4) aj4Var.c;
                ov4Var.d = null;
                ov4Var.e = null;
                ov4Var.f = null;
                ov4Var.b = 2;
                if (iv4Var.e(jv4Var, ov4Var) != t23Var) {
                }
                return t23Var;
            default:
                Object e = ((ct4) this.b).e(new uv4(new cq9(), jv4Var, (bd3) this.c), x13Var);
                return e == t23Var ? e : nucVar;
        }
    }

    @Override // yt5
    public final cf8 g() {
        return new bm2(((nu7) this.b).g(), (List) this.c, false, (byte) 29);
    }

    @Override // me9
    public final Object get() {
        switch (this.a) {
            case 2:
                Context context = (Context) ((up4) this.b).b;
                k23 k23Var = (k23) ((up4) this.c).b;
                context.getClass();
                k23Var.getClass();
                return gs4.a(ho2.d, new eg9(new l23((byte) 1), (byte) 4), v3f.a(k23Var), new fs4(context, (byte) 0));
            case 14:
                return new rt7((Context) ((v9) this.b).a, (b73) ((c73) this.c).get());
            case 26:
                dcd dcdVar = new dcd();
                vrf vrfVar = new vrf((byte) 29);
                Object obj = ((zp8) this.b).get();
                me9 me9Var = (me9) this.c;
                return new daa(dcdVar, vrfVar, mc0.f, (lca) obj, me9Var);
            default:
                return new vsa((ncc) ((le9) this.b).get(), (qyc) ((le9) this.c).get());
        }
    }

    @Override // cb5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        c29 c29Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(l8c.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            c29Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, c29Var.f);
        }
    }

    public final void i(int i, int i2, int i3) {
        q21[] q21VarArr = (q21[]) this.b;
        q21 q21Var = new q21();
        q21Var.e = null;
        q21VarArr[i] = q21Var;
        q21Var.c = i2;
        q21Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            q21Var.a = j;
            q21Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        i(i4, i2, i5);
        int i6 = i4 + 1;
        i(i6, i2 + i5, i3 - i5);
        q21 q21Var2 = q21VarArr[i];
        q21 q21Var3 = q21VarArr[i4];
        q21Var3.getClass();
        q21 q21Var4 = q21VarArr[i6];
        q21Var4.getClass();
        q21Var2.getClass();
        q21Var2.a = Math.max(q21Var3.a, q21Var4.a);
        q21VarArr[i].b = Math.min(q21VarArr[i4].b, q21VarArr[i6].b);
    }

    public final void j(q21 q21Var, int i) {
        q21Var.e = Integer.valueOf(i);
        int i2 = q21Var.c;
        long j = i;
        q21Var.a = j;
        q21Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    @Override // es9
    public final void j0() {
        ft8 ft8Var = (ft8) this.c;
        ft8Var.j0.a.g();
        ft8Var.P0.setViewHidden(false);
    }

    public final void k() {
        this.b = null;
        this.c = null;
    }

    public final File n() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((hr4) this.c).d() + ".json";
                    hr4 hr4Var = (hr4) this.c;
                    hr4Var.a();
                    File file = new File(hr4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    hr4 hr4Var2 = (hr4) this.c;
                    hr4Var2.a();
                    File file2 = new File(hr4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final o27 o() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new q27(transportControls) : i >= 24 ? new p27(transportControls) : new o27(transportControls);
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            hq9 hq9Var = (hq9) ((HashMap) this.c).get(l);
            z = (hq9Var == null || hq9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void q(cd0 cd0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", cd0Var.a);
            jSONObject.put("Status", j19.F(cd0Var.b));
            jSONObject.put("AuthToken", cd0Var.c);
            jSONObject.put("RefreshToken", cd0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", cd0Var.f);
            jSONObject.put("ExpiresInSecs", cd0Var.e);
            jSONObject.put("FisError", cd0Var.g);
            hr4 hr4Var = (hr4) this.c;
            hr4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", hr4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(n())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void r(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void s(int i) {
        q21[] q21VarArr = (q21[]) this.b;
        q21 q21Var = q21VarArr[i];
        Integer num = (Integer) q21Var.e;
        if (num != null) {
            int i2 = i << 1;
            j(q21VarArr[i2], num.intValue());
            j(q21VarArr[i2 + 1], ((Integer) q21Var.e).intValue());
            q21Var.e = null;
        }
    }

    public final long t(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return u(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MIN_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 > j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task then(Object obj) {
        ?? r3;
        Closeable closeable;
        lf1 lf1Var = (lf1) this.c;
        JSONObject jSONObject = (JSONObject) ((g53) ((bb7) this.b).d).a.submit(new hm(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            eua A2 = ((dw8) lf1Var.d).A2(jSONObject);
            ew6 ew6Var = (ew6) lf1Var.e;
            long j = A2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) ew6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        bs2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    bs2.b(closeable, "Failed to close settings writer.");
                    lf1.f("Loaded settings: ", jSONObject);
                    String str = ((zua) lf1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) lf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) lf1Var.g).set(A2);
                    ((TaskCompletionSource) ((AtomicReference) lf1Var.h).get()).trySetResult(A2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                bs2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            bs2.b(closeable, "Failed to close settings writer.");
            lf1.f("Loaded settings: ", jSONObject);
            String str2 = ((zua) lf1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) lf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) lf1Var.g).set(A2);
            ((TaskCompletionSource) ((AtomicReference) lf1Var.h).get()).trySetResult(A2);
        }
        return Tasks.forResult(null);
    }

    public final long u(int i, int i2, int i3) {
        q21 q21Var = ((q21[]) this.b)[i];
        if (((Integer) q21Var.e) != null) {
            int i4 = q21Var.c;
            int i5 = q21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q21Var.c;
        int i7 = q21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q21Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        s(i);
        int i8 = i << 1;
        return Math.max(u(i8, i2, i3), u(i8 + 1, i2, i3));
    }

    @Override // es9
    public final void u0() {
        ft8 ft8Var = (ft8) this.c;
        if (ft8Var.w0 != null) {
            ft8Var.n0(null, true);
        }
        ft8Var.P0.setViewHidden(true);
    }

    public final long v(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return w(1, i, i2);
        }
        if (i < 0) {
            i = 0;
        }
        if (i2 > jArr.length - 1) {
            i2 = jArr.length - 1;
        }
        long j = Long.MAX_VALUE;
        while (i <= i2) {
            long j2 = jArr[i];
            if (j2 < j) {
                j = j2;
            }
            i++;
        }
        return j;
    }

    public final long w(int i, int i2, int i3) {
        q21 q21Var = ((q21[]) this.b)[i];
        if (((Integer) q21Var.e) != null) {
            int i4 = q21Var.c;
            int i5 = q21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q21Var.c;
        int i7 = q21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q21Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        s(i);
        int i8 = i << 1;
        return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
    }

    public final cd0 x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(n());
            while (true) {
                try {
                    int read = fileInputStream.read(bArr, 0, TLObject.FLAG_14);
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } finally {
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = cd0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = j19.G(5)[optInt];
        if (i2 == 0) {
            uod.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new cd0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i2 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        w5c.h(ax2.o("Missing required properties:", sb));
        return null;
    }

    public final void y(i87 i87Var) {
        if (i87Var == null) {
            wo6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(i87Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        i87Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(i87Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                j27 j27Var = new j27(i87Var);
                aVar.d.put(i87Var, j27Var);
                i87Var.c = j27Var;
                try {
                    aVar.e.a().F(j27Var);
                    i87Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                i87Var.c = null;
                aVar.c.add(i87Var);
            }
        }
    }

    public final void z() {
        nm2 nm2Var = (nm2) this.b;
        nm2Var.getClass();
        try {
            cff cffVar = (cff) nm2Var.a;
            cffVar.V(cffVar.R(), 1);
            ((sc5) this.c).c.remove(nm2Var);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public /* synthetic */ aj4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ aj4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ aj4(byte b, boolean z) {
        this.a = b;
    }

    public aj4(byte b) {
        this.a = b;
        switch (b) {
            case 24:
                this.c = new HashMap();
                break;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
        }
    }

    public aj4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new ru(0);
        this.b = executorService;
    }

    public aj4(udc udcVar) {
        this.a = (byte) 21;
        this.b = udcVar;
        this.c = new ye8();
    }

    public aj4(hr4 hr4Var) {
        this.a = (byte) 19;
        this.c = hr4Var;
    }

    public aj4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 11;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new m27(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        wo6.j("sessionToken must not be null");
        throw null;
    }

    public aj4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 20;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }
}
