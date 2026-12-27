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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ti4 implements pt5, ie9, cv4, yr9, je9, wa5, gl0, ci9, SuccessContinuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public ti4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new k21[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            i(1, 0, jArr.length);
        }
    }

    public static ti4 l(int i, boolean z, byte[] bArr, byte[] bArr2) {
        ti4 ti4Var = new ti4((byte) 13, false);
        if (bArr == null || bArr.length == 0) {
            ti4Var.c = null;
            ti4Var.b = null;
            return ti4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return ti4Var;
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
            ti4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            ti4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return ti4Var;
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
        ti4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        ti4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return ti4Var;
    }

    public final void A(int i) {
        fm2 fm2Var = (fm2) this.b;
        fm2Var.getClass();
        try {
            iyg iygVar = (iyg) fm2Var.a;
            Parcel R = iygVar.R();
            R.writeInt(i);
            iygVar.V(R, 11);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void B(double d) {
        fm2 fm2Var = (fm2) this.b;
        fm2Var.getClass();
        try {
            iyg iygVar = (iyg) fm2Var.a;
            Parcel R = iygVar.R();
            R.writeDouble(d);
            iygVar.V(R, 5);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    @Override // yr9
    public final void B0() {
        bt8 bt8Var = (bt8) this.c;
        bt8Var.j0.a.g();
        bt8Var.P0.setViewHidden(false);
    }

    public final void C(int i) {
        fm2 fm2Var = (fm2) this.b;
        fm2Var.getClass();
        try {
            iyg iygVar = (iyg) fm2Var.a;
            Parcel R = iygVar.R();
            R.writeInt(i);
            iygVar.V(R, 9);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void D(b87 b87Var) {
        if (b87Var == null) {
            po6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(b87Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(b87Var);
            } finally {
                b87Var.f(null);
            }
        }
    }

    @Override // yr9
    public final void F() {
        ((qq8) this.b).run();
    }

    @Override // yr9
    public final void H() {
        wb wbVar = ((bt8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // yr9
    public final void J() {
        bt8 bt8Var = (bt8) this.c;
        if (bt8Var.O0) {
            bt8Var.O0 = false;
        } else {
            bt8Var.X0.b(1);
            bt8Var.s((p31) p31.a.get(0));
        }
    }

    @Override // yr9
    public final void L0() {
        bt8 bt8Var = (bt8) this.c;
        if (bt8Var.w0 != null) {
            bt8Var.o0(null, true);
        }
        bt8Var.P0.setViewHidden(true);
    }

    @Override // yr9
    public final boolean T() {
        bt8 bt8Var = (bt8) this.c;
        boolean z = bt8Var.w0 == null;
        if (!z) {
            bt8Var.o0(null, true);
        }
        return z;
    }

    @Override // ci9
    public final void a(bi9 bi9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            bi9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            bi9Var.close();
        }
    }

    @Override // gl0
    public final fl0 b(pg3 pg3Var, long j) {
        long j2 = pg3Var.d;
        int min = (int) Math.min(20000L, pg3Var.c - j2);
        te8 te8Var = (te8) this.c;
        te8Var.K(min);
        pg3Var.e(te8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (te8Var.a() >= 4) {
            if (rs4.b(te8Var.b, te8Var.a) != 442) {
                te8Var.O(1);
            } else {
                te8Var.O(4);
                long c = ef9.c(te8Var);
                if (c != -9223372036854775807L) {
                    long b = ((ywd) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new fl0(b, -1, j2) : new fl0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = te8Var.b;
                    if (j4 > j) {
                        return new fl0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = te8Var.c;
                if (te8Var.a() >= 10) {
                    te8Var.O(9);
                    int A = te8Var.A() & 7;
                    if (te8Var.a() >= A) {
                        te8Var.O(A);
                        if (te8Var.a() >= 4) {
                            if (rs4.b(te8Var.b, te8Var.a) == 443) {
                                te8Var.O(4);
                                int H = te8Var.H();
                                if (te8Var.a() < H) {
                                    te8Var.N(i4);
                                } else {
                                    te8Var.O(H);
                                }
                            }
                            while (true) {
                                if (te8Var.a() < 4) {
                                    break;
                                }
                                int b2 = rs4.b(te8Var.b, te8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                te8Var.O(4);
                                if (te8Var.a() < 2) {
                                    te8Var.N(i4);
                                    break;
                                }
                                te8Var.N(Math.min(te8Var.c, te8Var.b + te8Var.H()));
                            }
                        } else {
                            te8Var.N(i4);
                        }
                    } else {
                        te8Var.N(i4);
                    }
                } else {
                    te8Var.N(i4);
                }
                i = te8Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new fl0(j3, -2, j2 + i) : fl0.d;
    }

    @Override // gl0
    public final void c() {
        te8 te8Var = (te8) this.c;
        byte[] bArr = ghe.b;
        te8Var.L(bArr.length, bArr);
    }

    @Override // pt5
    public final xe8 d(lt5 lt5Var, ht5 ht5Var) {
        ((ju7) this.b).getClass();
        return new sl2(new ot5(lt5Var, ht5Var), (List) this.c, false, (byte) 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // cv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(dv4 dv4Var, p13 p13Var) {
        iv4 iv4Var;
        int i;
        Throwable th;
        y9a y9aVar;
        ti4 ti4Var;
        cv4 cv4Var;
        byte b = this.a;
        rde rdeVar = rde.a;
        l23 l23Var = l23.a;
        switch (b) {
            case 3:
                if (p13Var instanceof iv4) {
                    iv4Var = (iv4) p13Var;
                    int i2 = iv4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        iv4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = iv4Var.a;
                        i = iv4Var.b;
                        if (i != 0) {
                            q5h.b(obj);
                            y9a y9aVar2 = new y9a(dv4Var, iv4Var.getContext());
                            try {
                                rc3 rc3Var = (rc3) this.b;
                                try {
                                    iv4Var.d = this;
                                    iv4Var.e = dv4Var;
                                    iv4Var.f = y9aVar2;
                                    iv4Var.b = 1;
                                    if (rc3Var.invoke(y9aVar2, iv4Var) != l23Var) {
                                        ti4Var = this;
                                        y9aVar = y9aVar2;
                                    }
                                    return l23Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    y9aVar = y9aVar2;
                                    y9aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    q5h.b(obj);
                                    return rdeVar;
                                }
                                dld.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            y9aVar = iv4Var.f;
                            dv4Var = iv4Var.e;
                            ti4Var = iv4Var.d;
                            try {
                                q5h.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                y9aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        y9aVar.releaseIntercepted();
                        cv4Var = (cv4) ti4Var.c;
                        iv4Var.d = null;
                        iv4Var.e = null;
                        iv4Var.f = null;
                        iv4Var.b = 2;
                        if (cv4Var.f(dv4Var, iv4Var) != l23Var) {
                            return rdeVar;
                        }
                        return l23Var;
                    }
                }
                iv4Var = new iv4(this, p13Var);
                Object obj2 = iv4Var.a;
                i = iv4Var.b;
                if (i != 0) {
                }
                y9aVar.releaseIntercepted();
                cv4Var = (cv4) ti4Var.c;
                iv4Var.d = null;
                iv4Var.e = null;
                iv4Var.f = null;
                iv4Var.b = 2;
                if (cv4Var.f(dv4Var, iv4Var) != l23Var) {
                }
                return l23Var;
            default:
                Object f = ((us4) this.b).f(new ov4(new wp9(), dv4Var, (tc3) this.c), p13Var);
                return f == l23Var ? f : rdeVar;
        }
    }

    @Override // pt5
    public final xe8 g() {
        return new sl2(((ju7) this.b).g(), (List) this.c, false, (byte) 29);
    }

    @Override // je9
    public final Object get() {
        switch (this.a) {
            case 2:
                Context context = (Context) ((zo4) this.b).b;
                c23 c23Var = (c23) ((zo4) this.c).b;
                context.getClass();
                c23Var.getClass();
                return xr4.a(zn2.d, new kc5(new d23((byte) 1), (byte) 25), fng.a(c23Var), new wr4(context, (byte) 0));
            case 14:
                return new nt7((Context) ((v9) this.b).a, (t63) ((u63) this.c).get());
            case 26:
                kve kveVar = new kve();
                bbh bbhVar = new bbh((byte) 29);
                Object obj = ((u63) this.b).get();
                je9 je9Var = (je9) this.c;
                return new w9a(kveVar, bbhVar, kc0.f, (dca) obj, je9Var);
            default:
                return new nsa((rvd) ((ie9) this.b).get(), (whe) ((ie9) this.c).get());
        }
    }

    @Override // wa5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        z19 z19Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(ord.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            z19Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, z19Var.f);
        }
    }

    public final void i(int i, int i2, int i3) {
        k21[] k21VarArr = (k21[]) this.b;
        k21 k21Var = new k21();
        k21Var.e = null;
        k21VarArr[i] = k21Var;
        k21Var.c = i2;
        k21Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            k21Var.a = j;
            k21Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        i(i4, i2, i5);
        int i6 = i4 + 1;
        i(i6, i2 + i5, i3 - i5);
        k21 k21Var2 = k21VarArr[i];
        k21 k21Var3 = k21VarArr[i4];
        k21Var3.getClass();
        k21 k21Var4 = k21VarArr[i6];
        k21Var4.getClass();
        k21Var2.getClass();
        k21Var2.a = Math.max(k21Var3.a, k21Var4.a);
        k21VarArr[i].b = Math.min(k21VarArr[i4].b, k21VarArr[i6].b);
    }

    public final void j(k21 k21Var, int i) {
        k21Var.e = Integer.valueOf(i);
        int i2 = k21Var.c;
        long j = i;
        k21Var.a = j;
        k21Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void k() {
        this.b = null;
        this.c = null;
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((yq4) this.c).d() + ".json";
                    yq4 yq4Var = (yq4) this.c;
                    yq4Var.a();
                    File file = new File(yq4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    yq4 yq4Var2 = (yq4) this.c;
                    yq4Var2.a();
                    File file2 = new File(yq4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final h27 o() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new j27(transportControls) : i >= 24 ? new i27(transportControls) : new h27(transportControls);
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            bq9 bq9Var = (bq9) ((HashMap) this.c).get(l);
            z = (bq9Var == null || bq9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void q(ad0 ad0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ad0Var.a);
            jSONObject.put("Status", g19.F(ad0Var.b));
            jSONObject.put("AuthToken", ad0Var.c);
            jSONObject.put("RefreshToken", ad0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ad0Var.f);
            jSONObject.put("ExpiresInSecs", ad0Var.e);
            jSONObject.put("FisError", ad0Var.g);
            yq4 yq4Var = (yq4) this.c;
            yq4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", yq4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (createTempFile.renameTo(m())) {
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
        k21[] k21VarArr = (k21[]) this.b;
        k21 k21Var = k21VarArr[i];
        Integer num = (Integer) k21Var.e;
        if (num != null) {
            int i2 = i << 1;
            j(k21VarArr[i2], num.intValue());
            j(k21VarArr[i2 + 1], ((Integer) k21Var.e).intValue());
            k21Var.e = null;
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
        ff1 ff1Var = (ff1) this.c;
        JSONObject jSONObject = (JSONObject) ((y43) ((ta7) this.b).d).a.submit(new fm(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            xta r2 = ((c89) ff1Var.d).r2(jSONObject);
            xv6 xv6Var = (xv6) ff1Var.e;
            long j = r2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) xv6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        tr2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    tr2.b(closeable, "Failed to close settings writer.");
                    ff1.f("Loaded settings: ", jSONObject);
                    String str = ((rua) ff1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) ff1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) ff1Var.g).set(r2);
                    ((TaskCompletionSource) ((AtomicReference) ff1Var.h).get()).trySetResult(r2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                tr2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            tr2.b(closeable, "Failed to close settings writer.");
            ff1.f("Loaded settings: ", jSONObject);
            String str2 = ((rua) ff1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) ff1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) ff1Var.g).set(r2);
            ((TaskCompletionSource) ((AtomicReference) ff1Var.h).get()).trySetResult(r2);
        }
        return Tasks.forResult(null);
    }

    public final long u(int i, int i2, int i3) {
        k21 k21Var = ((k21[]) this.b)[i];
        if (((Integer) k21Var.e) != null) {
            int i4 = k21Var.c;
            int i5 = k21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = k21Var.c;
        int i7 = k21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return k21Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        s(i);
        int i8 = i << 1;
        return Math.max(u(i8, i2, i3), u(i8 + 1, i2, i3));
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
        k21 k21Var = ((k21[]) this.b)[i];
        if (((Integer) k21Var.e) != null) {
            int i4 = k21Var.c;
            int i5 = k21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = k21Var.c;
        int i7 = k21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return k21Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        s(i);
        int i8 = i << 1;
        return Math.min(w(i8, i2, i3), w(i8 + 1, i2, i3));
    }

    public final ad0 x() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[TLObject.FLAG_14];
        try {
            FileInputStream fileInputStream = new FileInputStream(m());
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
        int i = ad0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = g19.G(5)[optInt];
        if (i2 == 0) {
            yaf.i("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new ad0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
        dld.b(sw2.o("Missing required properties:", sb));
        return null;
    }

    public final void y(b87 b87Var) {
        if (b87Var == null) {
            po6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(b87Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        b87Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(b87Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                c27 c27Var = new c27(b87Var);
                aVar.d.put(b87Var, c27Var);
                b87Var.c = c27Var;
                try {
                    aVar.e.a().F(c27Var);
                    b87Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                b87Var.c = null;
                aVar.c.add(b87Var);
            }
        }
    }

    public final void z() {
        fm2 fm2Var = (fm2) this.b;
        fm2Var.getClass();
        try {
            iyg iygVar = (iyg) fm2Var.a;
            iygVar.V(iygVar.R(), 1);
            ((mc5) this.c).c.remove(fm2Var);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public /* synthetic */ ti4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ ti4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ ti4(byte b, boolean z) {
        this.a = b;
    }

    public ti4(byte b) {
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

    public ti4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new pu(0);
        this.b = executorService;
    }

    public ti4(ywd ywdVar) {
        this.a = (byte) 21;
        this.b = ywdVar;
        this.c = new te8();
    }

    public ti4(yq4 yq4Var) {
        this.a = (byte) 19;
        this.c = yq4Var;
    }

    public ti4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 11;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new f27(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        po6.j("sessionToken must not be null");
        throw null;
    }

    public ti4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 20;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }
}
