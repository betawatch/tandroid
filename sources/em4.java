// default package

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class em4 implements d29, gp4, r22, pt5, ewa, x25, nj0, y59, e29, wk0, jdb {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public em4(long[] jArr) {
        this.a = (byte) 24;
        this.c = jArr;
        if (jArr.length >= 30) {
            this.b = new q01[(int) (Math.pow(2.0d, Math.floor((Math.log(jArr.length) / 0.6931471805599453d) + 1.0d)) * 2.0d)];
            g(1, 0, jArr.length);
        }
    }

    public final void A() {
        nj2 nj2Var = (nj2) this.b;
        nj2Var.getClass();
        try {
            vxe vxeVar = (vxe) nj2Var.a;
            vxeVar.V(vxeVar.R(), 1);
            ((i45) this.c).c.remove(nj2Var);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void B(int i) {
        nj2 nj2Var = (nj2) this.b;
        nj2Var.getClass();
        try {
            vxe vxeVar = (vxe) nj2Var.a;
            Parcel R = vxeVar.R();
            R.writeInt(i);
            vxeVar.V(R, 11);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void C(double d) {
        nj2 nj2Var = (nj2) this.b;
        nj2Var.getClass();
        try {
            vxe vxeVar = (vxe) nj2Var.a;
            Parcel R = vxeVar.R();
            R.writeDouble(d);
            vxeVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void E(int i) {
        nj2 nj2Var = (nj2) this.b;
        nj2Var.getClass();
        try {
            vxe vxeVar = (vxe) nj2Var.a;
            Parcel R = vxeVar.R();
            R.writeInt(i);
            vxeVar.V(R, 9);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    @Override // wk0
    public final wb6 F(lx6 lx6Var) {
        wb6 F = ((md) this.b).F(lx6Var);
        if (F == null) {
            return null;
        }
        return e4.o(F, new wt4(this, (byte) 2));
    }

    @Override // wk0
    public final wb6 O(byte[] bArr) {
        return e4.o(((md) this.b).O(bArr), new wt4(this, (byte) 2));
    }

    @Override // y59
    public final void a(x59 x59Var, int i) {
        int[] iArr = (int[]) this.c;
        try {
            x59Var.read((byte[]) this.b, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            x59Var.close();
        }
    }

    @Override // nj0
    public final mj0 b(cd3 cd3Var, long j) {
        long j2 = cd3Var.d;
        int min = (int) Math.min(20000L, cd3Var.c - j2);
        d38 d38Var = (d38) this.c;
        d38Var.K(min);
        cd3Var.d(d38Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (d38Var.a() >= 4) {
            if (wm4.b(d38Var.b, d38Var.a) != 442) {
                d38Var.O(1);
            } else {
                d38Var.O(4);
                long c = a39.c(d38Var);
                if (c != -9223372036854775807L) {
                    long b = ((ryb) this.b).b(c);
                    if (b > j) {
                        return j3 == -9223372036854775807L ? new mj0(b, -1, j2) : new mj0(-9223372036854775807L, 0, j2 + i2);
                    }
                    long j4 = b + 100000;
                    int i3 = d38Var.b;
                    if (j4 > j) {
                        return new mj0(-9223372036854775807L, 0, j2 + i3);
                    }
                    i2 = i3;
                    j3 = b;
                }
                int i4 = d38Var.c;
                if (d38Var.a() >= 10) {
                    d38Var.O(9);
                    int A = d38Var.A() & 7;
                    if (d38Var.a() >= A) {
                        d38Var.O(A);
                        if (d38Var.a() >= 4) {
                            if (wm4.b(d38Var.b, d38Var.a) == 443) {
                                d38Var.O(4);
                                int H = d38Var.H();
                                if (d38Var.a() < H) {
                                    d38Var.N(i4);
                                } else {
                                    d38Var.O(H);
                                }
                            }
                            while (true) {
                                if (d38Var.a() < 4) {
                                    break;
                                }
                                int b2 = wm4.b(d38Var.b, d38Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                d38Var.O(4);
                                if (d38Var.a() < 2) {
                                    d38Var.N(i4);
                                    break;
                                }
                                d38Var.N(Math.min(d38Var.c, d38Var.b + d38Var.H()));
                            }
                        } else {
                            d38Var.N(i4);
                        }
                    } else {
                        d38Var.N(i4);
                    }
                } else {
                    d38Var.N(i4);
                }
                i = d38Var.b;
            }
        }
        return j3 != -9223372036854775807L ? new mj0(j3, -2, j2 + i) : mj0.d;
    }

    @Override // jdb
    public final String c() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override // nj0
    public final void d() {
        d38 d38Var = (d38) this.c;
        byte[] bArr = hic.b;
        d38Var.L(bArr.length, bArr);
    }

    @Override // x25
    public final void e(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        gq8 gq8Var = premiumPreviewFragment.n0;
        if (premiumPreviewFragment.i0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(wtb.a7));
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            gq8Var.d(0, (-premiumPreviewFragment.e0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.c0, 0, premiumPreviewFragment.e0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.e0.getMeasuredHeight());
            canvas.drawRect(f, f2, f3, f4, gq8Var.f);
        }
    }

    @Override // jdb
    public final Closeable f(MediaExtractor mediaExtractor) {
        kdb kdbVar = new kdb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(kdbVar);
        return kdbVar;
    }

    public final void g(int i, int i2, int i3) {
        q01[] q01VarArr = (q01[]) this.b;
        q01 q01Var = new q01();
        q01Var.e = null;
        q01VarArr[i] = q01Var;
        q01Var.c = i2;
        q01Var.d = (i2 + i3) - 1;
        if (i3 == 1) {
            long j = ((long[]) this.c)[i2];
            q01Var.a = j;
            q01Var.b = j;
            return;
        }
        int i4 = i << 1;
        int i5 = i3 / 2;
        g(i4, i2, i5);
        int i6 = i4 + 1;
        g(i6, i2 + i5, i3 - i5);
        q01 q01Var2 = q01VarArr[i];
        q01 q01Var3 = q01VarArr[i4];
        q01Var3.getClass();
        q01 q01Var4 = q01VarArr[i6];
        q01Var4.getClass();
        q01Var2.getClass();
        q01Var2.a = Math.max(q01Var3.a, q01Var4.a);
        q01VarArr[i].b = Math.min(q01VarArr[i4].b, q01VarArr[i6].b);
    }

    @Override // pt5
    public final ot5 g1(up4 up4Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) up4Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new gp6(up4Var, (ArrayList) this.b, arrayList);
    }

    @Override // e29
    public final Object get() {
        switch (this.a) {
            case 0:
                Context context = (Context) ((ku5) this.b).a;
                kz2 kz2Var = (kz2) ((ku5) this.c).a;
                context.getClass();
                kz2Var.getClass();
                return cm4.a(jqf.d, new gw8((Object) new lz2((byte) 1), (byte) 5), hle.a(kz2Var), new bm4(context, (byte) 0));
            case 23:
                khe kheVar = new khe();
                qdf qdfVar = new qdf((byte) 28);
                Object obj = ((yc9) this.b).get();
                e29 e29Var = (e29) this.c;
                return new nx9(kheVar, qdfVar, qa0.f, (rz9) obj, e29Var);
            default:
                return new oga((nha) ((d29) this.b).get(), (nha) ((d29) this.c).get());
        }
    }

    public final void h(q01 q01Var, int i) {
        q01Var.e = Integer.valueOf(i);
        int i2 = q01Var.c;
        long j = i;
        q01Var.a = j;
        q01Var.b = j;
        ((long[]) this.c)[i2] = j;
    }

    public final void i() {
        this.b = null;
        this.c = null;
    }

    public final void j(String str, PrintWriter printWriter) {
        ue6 ue6Var = (ue6) this.c;
        if (ue6Var.b.c <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String concat = str.concat("    ");
        int i = 0;
        while (true) {
            dua duaVar = ue6Var.b;
            if (i >= duaVar.c) {
                return;
            }
            te6 te6Var = (te6) duaVar.b[i];
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(ue6Var.b.a[i]);
            printWriter.print(": ");
            printWriter.println(te6Var.toString());
            printWriter.print(concat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(concat);
            printWriter.print("mLoader=");
            printWriter.println(te6Var.l);
            efd efdVar = te6Var.l;
            String concat2 = concat.concat("  ");
            efdVar.getClass();
            printWriter.print(concat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(efdVar.a);
            if (efdVar.b || efdVar.e) {
                printWriter.print(concat2);
                printWriter.print("mStarted=");
                printWriter.print(efdVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(efdVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (efdVar.c || efdVar.d) {
                printWriter.print(concat2);
                printWriter.print("mAbandoned=");
                printWriter.print(efdVar.c);
                printWriter.print(" mReset=");
                printWriter.println(efdVar.d);
            }
            if (efdVar.g != null) {
                printWriter.print(concat2);
                printWriter.print("mTask=");
                printWriter.print(efdVar.g);
                printWriter.print(" waiting=");
                efdVar.g.getClass();
                printWriter.println(false);
            }
            if (efdVar.h != null) {
                printWriter.print(concat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(efdVar.h);
                printWriter.print(" waiting=");
                efdVar.h.getClass();
                printWriter.println(false);
            }
            if (te6Var.n != null) {
                printWriter.print(concat);
                printWriter.print("mCallbacks=");
                printWriter.println(te6Var.n);
                m41 m41Var = te6Var.n;
                String concat3 = concat.concat("  ");
                m41Var.getClass();
                printWriter.print(concat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(m41Var.b);
            }
            printWriter.print(concat);
            printWriter.print("mData=");
            efd efdVar2 = te6Var.l;
            Object obj = te6Var.e;
            Object obj2 = obj != sn7.k ? obj : null;
            efdVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(concat);
            printWriter.print("mStarted=");
            printWriter.println(te6Var.c > 0);
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // gp4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(hp4 hp4Var, xy2 xy2Var) {
        mp4 mp4Var;
        int i;
        Throwable th;
        qx9 qx9Var;
        em4 em4Var;
        gp4 gp4Var;
        byte b = this.a;
        gfc gfcVar = gfc.a;
        tz2 tz2Var = tz2.a;
        switch (b) {
            case 1:
                if (xy2Var instanceof mp4) {
                    mp4Var = (mp4) xy2Var;
                    int i2 = mp4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        mp4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = mp4Var.a;
                        i = mp4Var.b;
                        if (i != 0) {
                            j4f.b(obj);
                            qx9 qx9Var2 = new qx9(hp4Var, mp4Var.getContext());
                            try {
                                u93 u93Var = (u93) this.b;
                                try {
                                    mp4Var.d = this;
                                    mp4Var.e = hp4Var;
                                    mp4Var.f = qx9Var2;
                                    mp4Var.b = 1;
                                    if (u93Var.invoke(qx9Var2, mp4Var) != tz2Var) {
                                        em4Var = this;
                                        qx9Var = qx9Var2;
                                    }
                                    return tz2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    qx9Var = qx9Var2;
                                    qx9Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    j4f.b(obj);
                                    return gfcVar;
                                }
                                knb.g("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            qx9Var = mp4Var.f;
                            hp4Var = mp4Var.e;
                            em4Var = mp4Var.d;
                            try {
                                j4f.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                qx9Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        qx9Var.releaseIntercepted();
                        gp4Var = (gp4) em4Var.c;
                        mp4Var.d = null;
                        mp4Var.e = null;
                        mp4Var.f = null;
                        mp4Var.b = 2;
                        if (gp4Var.k(hp4Var, mp4Var) != tz2Var) {
                            return gfcVar;
                        }
                        return tz2Var;
                    }
                }
                mp4Var = new mp4(this, xy2Var);
                Object obj2 = mp4Var.a;
                i = mp4Var.b;
                if (i != 0) {
                }
                qx9Var.releaseIntercepted();
                gp4Var = (gp4) em4Var.c;
                mp4Var.d = null;
                mp4Var.e = null;
                mp4Var.f = null;
                mp4Var.b = 2;
                if (gp4Var.k(hp4Var, mp4Var) != tz2Var) {
                }
                return tz2Var;
            default:
                Object k = ((up4) this.b).k(new sp4(new wd9(), hp4Var, (w93) this.c), xy2Var);
                return k == tz2Var ? k : gfcVar;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final CctBackendFactory l(String str) {
        Bundle bundle;
        PackageManager packageManager;
        Map map = (Map) this.c;
        if (map == null) {
            Context context = (Context) this.b;
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            if (packageManager == null) {
                Log.w("BackendRegistry", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                if (serviceInfo == null) {
                    Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                    if (bundle != null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap hashMap = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            Object obj = bundle.get(str2);
                            if ((obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String trim = str3.trim();
                                    if (!trim.isEmpty()) {
                                        hashMap.put(trim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = hashMap;
                    }
                    this.c = map;
                }
            }
            bundle = null;
            if (bundle != null) {
            }
            this.c = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final File m() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((cl4) this.c).d() + ".json";
                    cl4 cl4Var = (cl4) this.c;
                    cl4Var.a();
                    File file = new File(cl4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    cl4 cl4Var2 = (cl4) this.c;
                    cl4Var2.a();
                    File file2 = new File(cl4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    @Override // r22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // ewa
    public final StackTraceElement[] o(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        ewa[] ewaVarArr = (ewa[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            ewa ewaVar = ewaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = ewaVar.o(stackTraceElementArr);
        }
        return stackTraceElementArr2.length > 1024 ? ((xk7) this.c).o(stackTraceElementArr2) : stackTraceElementArr2;
    }

    public final String p(String str) {
        String str2 = (String) this.c;
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final boolean q(Long l) {
        boolean z;
        synchronized (((HashMap) this.c)) {
            be9 be9Var = (be9) ((HashMap) this.c).get(l);
            z = (be9Var == null || be9Var.isEmpty()) ? false : true;
        }
        return z;
    }

    public final void r(gb0 gb0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", gb0Var.a);
            jSONObject.put("Status", op8.F(gb0Var.b));
            jSONObject.put("AuthToken", gb0Var.c);
            jSONObject.put("RefreshToken", gb0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", gb0Var.f);
            jSONObject.put("ExpiresInSecs", gb0Var.e);
            jSONObject.put("FisError", gb0Var.g);
            cl4 cl4Var = (cl4) this.c;
            cl4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", cl4Var.a.getFilesDir());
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

    public final boolean s(s27 s27Var, String str) {
        int i = s27Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, s27Var.a) == 0 : context.checkPermission(str, i, s27Var.c) == 0;
    }

    public final void t(int i) {
        q01[] q01VarArr = (q01[]) this.b;
        q01 q01Var = q01VarArr[i];
        Integer num = (Integer) q01Var.e;
        if (num != null) {
            int i2 = i << 1;
            h(q01VarArr[i2], num.intValue());
            h(q01VarArr[i2 + 1], ((Integer) q01Var.e).intValue());
            q01Var.e = null;
        }
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var = (x22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = x22Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ms6 ms6Var = (ms6) selectedPhotos.values().iterator().next();
            String str = ms6Var.h;
            if (str == null) {
                str = ms6Var.I;
            }
            u26 u26Var = (u26) this.c;
            u26Var.c0(u26Var.f0(str, true));
            x22Var.dismiss();
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((g76) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public final long u(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return v(1, i, i2);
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

    public final long v(int i, int i2, int i3) {
        q01 q01Var = ((q01[]) this.b)[i];
        if (((Integer) q01Var.e) != null) {
            int i4 = q01Var.c;
            int i5 = q01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q01Var.c;
        int i7 = q01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q01Var.a;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 0L;
        }
        t(i);
        int i8 = i << 1;
        return Math.max(v(i8, i2, i3), v(i8 + 1, i2, i3));
    }

    public final long w(int i, int i2) {
        long[] jArr = (long[]) this.c;
        if (jArr.length >= 30) {
            return y(1, i, i2);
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

    @Override // r22
    public final boolean x() {
        return false;
    }

    public final long y(int i, int i2, int i3) {
        q01 q01Var = ((q01[]) this.b)[i];
        if (((Integer) q01Var.e) != null) {
            int i4 = q01Var.c;
            int i5 = q01Var.d;
            if (i2 >= i4 && i3 <= i5) {
                return r1.intValue();
            }
        }
        int i6 = q01Var.c;
        int i7 = q01Var.d;
        if (i6 >= i2 && i7 <= i3) {
            return q01Var.b;
        }
        if ((i2 > i6 || i3 < i6) && (i2 < i6 || i2 > i7)) {
            return 2147483647L;
        }
        t(i);
        int i8 = i << 1;
        return Math.min(y(i8, i2, i3), y(i8 + 1, i2, i3));
    }

    public final gb0 z() {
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
        int i = gb0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = op8.G(5)[optInt];
        if (i2 == 0) {
            h7d.j("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i2 != 0) {
            return new gb0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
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
        knb.g(zt2.n("Missing required properties:", sb));
        return null;
    }

    @Override // r22
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // r22
    public final void e0(Object obj) {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    public /* synthetic */ em4(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ em4(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ em4(byte b, boolean z) {
        this.a = b;
    }

    public em4(byte b) {
        this.a = b;
        switch (b) {
            case 21:
                this.c = new HashMap();
                break;
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
        }
    }

    public em4(ewa[] ewaVarArr) {
        this.a = (byte) 12;
        this.b = ewaVarArr;
        this.c = new xk7((byte) 22);
    }

    public em4(ExecutorService executorService) {
        this.a = (byte) 22;
        this.c = new ct(0);
        this.b = executorService;
    }

    public em4(g76 g76Var, tnc tncVar) {
        this.a = (byte) 7;
        this.b = g76Var;
        this.c = (ue6) new yc9(tncVar, ue6.d).m(ue6.class);
    }

    public em4(byte[] bArr) {
        this.a = (byte) 9;
        this.b = bArr;
    }

    public em4(ryb rybVar) {
        this.a = (byte) 18;
        this.b = rybVar;
        this.c = new d38();
    }

    public em4(cl4 cl4Var) {
        this.a = (byte) 16;
        this.c = cl4Var;
    }

    public em4(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                u2f.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
            default:
                this.c = null;
                this.b = context;
                break;
        }
    }

    public em4(int i) {
        this.a = (byte) 27;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public em4(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 17;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
