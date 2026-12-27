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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class si4 implements nt5, id9, bv4, zq9, jd9, va5, gl0, dh9, SuccessContinuation {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public si4(long[] jArr) {
        this.a = (byte) 27;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new j21[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            i(1, 0, jArr.length);
        }
    }

    public static si4 l(int i, boolean z, byte[] bArr, byte[] bArr2) {
        si4 si4Var = new si4((byte) 13, false);
        if (bArr == null || bArr.length == 0) {
            si4Var.c = null;
            si4Var.b = null;
            return si4Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return si4Var;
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
            si4Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(o2, 0, 8);
            serializedData4.writeBytes(o, 8, 16);
            serializedData4.writeBytes(o2, 24, 8);
            si4Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return si4Var;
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
        si4Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        si4Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return si4Var;
    }

    public final void A(int i) {
        em2 em2Var = (em2) this.b;
        em2Var.getClass();
        try {
            twg twgVar = (twg) em2Var.a;
            Parcel R = twgVar.R();
            R.writeInt(i);
            twgVar.V(R, 11);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void B(double d) {
        em2 em2Var = (em2) this.b;
        em2Var.getClass();
        try {
            twg twgVar = (twg) em2Var.a;
            Parcel R = twgVar.R();
            R.writeDouble(d);
            twgVar.V(R, 5);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public final void C(int i) {
        em2 em2Var = (em2) this.b;
        em2Var.getClass();
        try {
            twg twgVar = (twg) em2Var.a;
            Parcel R = twgVar.R();
            R.writeInt(i);
            twgVar.V(R, 9);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    @Override // zq9
    public final void C0() {
        bs8 bs8Var = (bs8) this.c;
        bs8Var.j0.a.a();
        bs8Var.P0.setViewHidden(false);
    }

    public final void D(n77 n77Var) {
        if (n77Var == null) {
            no6.j("callback must not be null");
        } else {
            if (!((Set) this.c).remove(n77Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(n77Var);
            } finally {
                n77Var.f(null);
            }
        }
    }

    @Override // zq9
    public final void F() {
        ((qp8) this.b).run();
    }

    @Override // zq9
    public final void H() {
        wb wbVar = ((bs8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // zq9
    public final void J() {
        bs8 bs8Var = (bs8) this.c;
        if (bs8Var.O0) {
            bs8Var.O0 = false;
        } else {
            bs8Var.X0.b(1);
            bs8Var.s((o31) o31.a.get(0));
        }
    }

    @Override // zq9
    public final void L0() {
        bs8 bs8Var = (bs8) this.c;
        if (bs8Var.w0 != null) {
            bs8Var.o0(null, true);
        }
        bs8Var.P0.setViewHidden(true);
    }

    @Override // zq9
    public final boolean T() {
        bs8 bs8Var = (bs8) this.c;
        boolean z = bs8Var.w0 == null;
        if (!z) {
            bs8Var.o0(null, true);
        }
        return z;
    }

    @Override // dh9
    public final void a(ch9 ch9Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            ch9Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            ch9Var.close();
        }
    }

    @Override // gl0
    public final fl0 b(og3 og3Var, long j) {
        long j2 = og3Var.d;
        int min = (int) Math.min(20000L, og3Var.c - j2);
        td8 td8Var = (td8) this.c;
        td8Var.K(min);
        og3Var.e(td8Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (td8Var.a() >= 4) {
            if (qs4.b(td8Var.b, td8Var.a) != 442) {
                td8Var.O(1);
            } else {
                td8Var.O(4);
                long c = ee9.c(td8Var);
                if (c != -9223372036854775807L) {
                    long b = ((lvd) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new fl0(b, -1, j2) : new fl0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = td8Var.b;
                    if (j4 > j) {
                        return new fl0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = td8Var.c;
                if (td8Var.a() >= 10) {
                    td8Var.O(9);
                    int A = td8Var.A() & 7;
                    if (td8Var.a() >= A) {
                        td8Var.O(A);
                        if (td8Var.a() >= 4) {
                            if (qs4.b(td8Var.b, td8Var.a) == 443) {
                                td8Var.O(4);
                                int H = td8Var.H();
                                if (td8Var.a() < H) {
                                    td8Var.N(i4);
                                } else {
                                    td8Var.O(H);
                                }
                            }
                            while (true) {
                                if (td8Var.a() < 4) {
                                    break;
                                }
                                int b2 = qs4.b(td8Var.b, td8Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                td8Var.O(4);
                                if (td8Var.a() < 2) {
                                    td8Var.N(i4);
                                    break;
                                }
                                td8Var.N(Math.min(td8Var.c, td8Var.b + td8Var.H()));
                            }
                        } else {
                            td8Var.N(i4);
                        }
                    } else {
                        td8Var.N(i4);
                    }
                } else {
                    td8Var.N(i4);
                }
                i = td8Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new fl0(j3, -2, j2 + i) : fl0.d;
    }

    @Override // gl0
    public final void c() {
        td8 td8Var = (td8) this.c;
        byte[] bArr = ufe.b;
        td8Var.L(bArr.length, bArr);
    }

    @Override // nt5
    public final xd8 d(jt5 jt5Var, ft5 ft5Var) {
        ((vt7) this.b).getClass();
        return new rl2(new mt5(jt5Var, ft5Var), (List) this.c, false, (byte) 29);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // bv4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cv4 cv4Var, o13 o13Var) {
        hv4 hv4Var;
        int i;
        Throwable th;
        z8a z8aVar;
        si4 si4Var;
        bv4 bv4Var;
        byte b = this.a;
        fce fceVar = fce.a;
        k23 k23Var = k23.a;
        switch (b) {
            case 3:
                if (o13Var instanceof hv4) {
                    hv4Var = (hv4) o13Var;
                    int i2 = hv4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        hv4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = hv4Var.a;
                        i = hv4Var.b;
                        if (i != 0) {
                            c4h.b(obj);
                            z8a z8aVar2 = new z8a(cv4Var, hv4Var.getContext());
                            try {
                                qc3 qc3Var = (qc3) this.b;
                                try {
                                    hv4Var.d = this;
                                    hv4Var.e = cv4Var;
                                    hv4Var.f = z8aVar2;
                                    hv4Var.b = 1;
                                    if (qc3Var.invoke(z8aVar2, hv4Var) != k23Var) {
                                        si4Var = this;
                                        z8aVar = z8aVar2;
                                    }
                                    return k23Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z8aVar = z8aVar2;
                                    z8aVar.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    c4h.b(obj);
                                    return fceVar;
                                }
                                ujd.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z8aVar = hv4Var.f;
                            cv4Var = hv4Var.e;
                            si4Var = hv4Var.d;
                            try {
                                c4h.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                z8aVar.releaseIntercepted();
                                throw th;
                            }
                        }
                        z8aVar.releaseIntercepted();
                        bv4Var = (bv4) si4Var.c;
                        hv4Var.d = null;
                        hv4Var.e = null;
                        hv4Var.f = null;
                        hv4Var.b = 2;
                        if (bv4Var.f(cv4Var, hv4Var) != k23Var) {
                            return fceVar;
                        }
                        return k23Var;
                    }
                }
                hv4Var = new hv4(this, o13Var);
                Object obj2 = hv4Var.a;
                i = hv4Var.b;
                if (i != 0) {
                }
                z8aVar.releaseIntercepted();
                bv4Var = (bv4) si4Var.c;
                hv4Var.d = null;
                hv4Var.e = null;
                hv4Var.f = null;
                hv4Var.b = 2;
                if (bv4Var.f(cv4Var, hv4Var) != k23Var) {
                }
                return k23Var;
            default:
                Object f = ((ts4) this.b).f(new nv4(new xo9(), cv4Var, (sc3) this.c), o13Var);
                return f == k23Var ? f : fceVar;
        }
    }

    @Override // nt5
    public final xd8 g() {
        return new rl2(((vt7) this.b).g(), (List) this.c, false, (byte) 29);
    }

    @Override // jd9
    public final Object get() {
        switch (this.a) {
            case 2:
                Context context = (Context) ((yo4) this.b).b;
                b23 b23Var = (b23) ((yo4) this.c).b;
                context.getClass();
                b23Var.getClass();
                return wr4.a(yn2.d, new jc5(new c23((byte) 1), (byte) 25), amg.a(b23Var), new vr4(context, (byte) 0));
            case 14:
                return new zs7((Context) ((v9) this.b).a, (s63) ((t63) this.c).get());
            case 26:
                wte wteVar = new wte();
                m9h m9hVar = new m9h((byte) 29);
                Object obj = ((t63) this.b).get();
                jd9 jd9Var = (jd9) this.c;
                return new x8a(wteVar, m9hVar, kc0.f, (eba) obj, jd9Var);
            default:
                return new ora((eud) ((id9) this.b).get(), (kge) ((id9) this.c).get());
        }
    }

    @Override // va5
    public final void h(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        z09 z09Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(fqd.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            z09Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, z09Var.f);
        }
    }

    public final void i(int i, int i2, int i3) {
        j21[] j21VarArr = (j21[]) this.b;
        j21 j21Var = new j21();
        j21Var.e = null;
        j21VarArr[i] = j21Var;
        j21Var.c = i2;
        j21Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            j21Var.a = j;
            j21Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        i(i4, i2, i5);
        int i6 = i4 + 1;
        i(i6, i2 + i5, i3 - i5);
        j21 j21Var2 = j21VarArr[i];
        j21 j21Var3 = j21VarArr[i4];
        j21Var3.getClass();
        j21 j21Var4 = j21VarArr[i6];
        j21Var4.getClass();
        j21Var2.getClass();
        j21Var2.a = Math.max(j21Var3.a, j21Var4.a);
        j21VarArr[i].b = Math.min(j21VarArr[i4].b, j21VarArr[i6].b);
    }

    public final void j(j21 j21Var, int i) {
        j21Var.e = Integer.valueOf(i);
        int i2 = j21Var.c;
        long j = i;
        j21Var.a = j;
        j21Var.b = j;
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
                    String str = "PersistedInstallation." + ((xq4) this.c).d() + ".json";
                    xq4 xq4Var = (xq4) this.c;
                    xq4Var.a();
                    File file = new File(xq4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    xq4 xq4Var2 = (xq4) this.c;
                    xq4Var2.a();
                    File file2 = new File(xq4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final t17 o() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        return i >= 29 ? new v17(transportControls) : i >= 24 ? new u17(transportControls) : new t17(transportControls);
    }

    public final boolean p(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            cp9 cp9Var = (cp9) ((HashMap) this.c).get(l);
            z = (cp9Var == null || cp9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void q(ad0 ad0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ad0Var.a);
            jSONObject.put("Status", g09.F(ad0Var.b));
            jSONObject.put("AuthToken", ad0Var.c);
            jSONObject.put("RefreshToken", ad0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ad0Var.f);
            jSONObject.put("ExpiresInSecs", ad0Var.e);
            jSONObject.put("FisError", ad0Var.g);
            xq4 xq4Var = (xq4) this.c;
            xq4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", xq4Var.a.getFilesDir());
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
        j21[] j21VarArr = (j21[]) this.b;
        j21 j21Var = j21VarArr[i];
        Integer num = (Integer) j21Var.e;
        if (num != null) {
            int i2 = i << 1;
            j(j21VarArr[i2], num.intValue());
            j(j21VarArr[i2 + 1], ((Integer) j21Var.e).intValue());
            j21Var.e = null;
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
        ef1 ef1Var = (ef1) this.c;
        JSONObject jSONObject = (JSONObject) ((x43) ((fa7) this.b).d).a.submit(new fm(this, (byte) 3)).get();
        Closeable closeable2 = null;
        if (jSONObject != null) {
            xsa r2 = ((d79) ef1Var.d).r2(jSONObject);
            vv6 vv6Var = (vv6) ef1Var.e;
            long j = r2.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                r3 = new FileWriter((File) vv6Var.a);
                try {
                    try {
                        r3.write(jSONObject.toString());
                        r3.flush();
                        closeable = r3;
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = r3;
                        sr2.b(closeable2, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    closeable = r3;
                    sr2.b(closeable, "Failed to close settings writer.");
                    ef1.f("Loaded settings: ", jSONObject);
                    String str = ((rta) ef1Var.c).f;
                    SharedPreferences.Editor edit = ((Context) ef1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
                    r3 = "existing_instance_identifier";
                    edit.putString("existing_instance_identifier", str);
                    edit.apply();
                    ((AtomicReference) ef1Var.g).set(r2);
                    ((TaskCompletionSource) ((AtomicReference) ef1Var.h).get()).trySetResult(r2);
                    return Tasks.forResult(null);
                }
            } catch (Exception e2) {
                e = e2;
                r3 = 0;
            } catch (Throwable th2) {
                th = th2;
                sr2.b(closeable2, "Failed to close settings writer.");
                throw th;
            }
            sr2.b(closeable, "Failed to close settings writer.");
            ef1.f("Loaded settings: ", jSONObject);
            String str2 = ((rta) ef1Var.c).f;
            SharedPreferences.Editor edit2 = ((Context) ef1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            r3 = "existing_instance_identifier";
            edit2.putString("existing_instance_identifier", str2);
            edit2.apply();
            ((AtomicReference) ef1Var.g).set(r2);
            ((TaskCompletionSource) ((AtomicReference) ef1Var.h).get()).trySetResult(r2);
        }
        return Tasks.forResult(null);
    }

    public final long u(int i, int i2, int i3) {
        j21 j21Var = ((j21[]) this.b)[i];
        if (((Integer) j21Var.e) != null) {
            int i4 = j21Var.c;
            int i5 = j21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = j21Var.c;
        int i7 = j21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j21Var.a;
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
        j21 j21Var = ((j21[]) this.b)[i];
        if (((Integer) j21Var.e) != null) {
            int i4 = j21Var.c;
            int i5 = j21Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = j21Var.c;
        int i7 = j21Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return j21Var.b;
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
        int i2 = g09.G(5)[optInt];
        if (i2 == 0) {
            j9f.i("Null registrationStatus");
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
        ujd.b(rw2.o("Missing required properties:", sb));
        return null;
    }

    public final void y(n77 n77Var) {
        if (n77Var == null) {
            no6.j("callback must not be null");
            return;
        }
        if (!((Set) this.c).add(n77Var)) {
            Log.w("MediaControllerCompat", "the callback has already been registered");
            return;
        }
        Handler handler = new Handler();
        n77Var.f(handler);
        a aVar = (a) this.b;
        aVar.a.registerCallback(n77Var.a, handler);
        synchronized (aVar.b) {
            if (aVar.e.a() != null) {
                o17 o17Var = new o17(n77Var);
                aVar.d.put(n77Var, o17Var);
                n77Var.c = o17Var;
                try {
                    aVar.e.a().F(o17Var);
                    n77Var.e(13, null, null);
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                }
            } else {
                n77Var.c = null;
                aVar.c.add(n77Var);
            }
        }
    }

    public final void z() {
        em2 em2Var = (em2) this.b;
        em2Var.getClass();
        try {
            twg twgVar = (twg) em2Var.a;
            twgVar.V(twgVar.R(), 1);
            ((lc5) this.c).c.remove(em2Var);
        } catch (RemoteException e) {
            j9f.j(e);
        }
    }

    public /* synthetic */ si4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ si4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ si4(byte b, boolean z) {
        this.a = b;
    }

    public si4(byte b) {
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

    public si4(ExecutorService executorService) {
        this.a = (byte) 25;
        this.c = new pu(0);
        this.b = executorService;
    }

    public si4(lvd lvdVar) {
        this.a = (byte) 21;
        this.b = lvdVar;
        this.c = new td8();
    }

    public si4(xq4 xq4Var) {
        this.a = (byte) 19;
        this.c = xq4Var;
    }

    public si4(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 11;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new r17(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        no6.j("sessionToken must not be null");
        throw null;
    }

    public si4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 20;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }
}
