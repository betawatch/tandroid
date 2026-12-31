// default package

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.AudioAttributes;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import androidx.core.graphics.drawable.IconCompat;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.Signature;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import java.util.zip.InflaterInputStream;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.net.ssl.HttpsURLConnection;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ILocationServiceProvider;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class oh2 implements v19, ILocationServiceProvider, qt5 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public oh2(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new Object();
                break;
            case 12:
                this.b = new ArrayList();
                this.c = new bm6();
                this.d = new bm6();
                break;
            case 15:
                this.b = new le0();
                this.c = null;
                this.d = null;
                break;
            case 19:
                this.d = new HashMap();
                break;
            case 20:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 26:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = si2.a;
                break;
            default:
                this.b = new HashMap();
                this.c = new HashSet();
                this.d = new ArrayList();
                break;
        }
    }

    public static sb3 j(pw6 pw6Var) {
        gk4 gk4Var = new gk4((byte) 6);
        gk4Var.e = null;
        Uri uri = pw6Var.b;
        gk4 gk4Var2 = new gk4(uri == null ? null : uri.toString(), pw6Var.f, gk4Var);
        vgf it = pw6Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) gk4Var2.e)) {
                ((HashMap) gk4Var2.e).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = w61.a;
        rfi rfiVar = new rfi();
        UUID uuid = pw6Var.a;
        uuid.getClass();
        boolean z = pw6Var.d;
        boolean z2 = pw6Var.e;
        int[] f = h1i.f(pw6Var.g);
        for (int i2 : f) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            a7i.f(z3);
        }
        sb3 sb3Var = new sb3(uuid, gk4Var2, hashMap, z, (int[]) f.clone(), z2, rfiVar);
        byte[] bArr = pw6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        a7i.q(sb3Var.x.isEmpty());
        sb3Var.O = copyOf;
        return sb3Var;
    }

    public static String k(String str, HashMap hashMap) {
        StringBuilder sb = new StringBuilder();
        Iterator it = hashMap.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String sb2 = sb.toString();
        if (sb2.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return zo6.o(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final boolean B(l07 l07Var) {
        O();
        return ((cu) this.c).get(l07Var) != null;
    }

    public final boolean C(l07 l07Var, int i) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        n17 n17Var = (n17) ((WeakReference) this.d).get();
        if (et2Var == null || !et2Var.e.a(i) || n17Var == null) {
            return false;
        }
        n17Var.t();
        return n17Var.t.q().a(i);
    }

    public final boolean D(l07 l07Var, int i) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        if (et2Var != null) {
            ada adaVar = et2Var.d;
            adaVar.getClass();
            a7i.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = adaVar.a.iterator();
            while (it.hasNext()) {
                if (((zca) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E(l07 l07Var, zca zcaVar) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        if (et2Var == null) {
            return false;
        }
        hs5 hs5Var = et2Var.d.a;
        zcaVar.getClass();
        return hs5Var.contains(zcaVar) || kn2.i(zcaVar.b);
    }

    public final String F() {
        if (!z()) {
            c85.o();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void G(fxb fxbVar, thc thcVar, z77 z77Var) {
        bm6 bm6Var = (bm6) this.d;
        long E0 = z77.E0(thcVar);
        ((ArrayList) this.b).add(fxbVar);
        bm6 bm6Var2 = (bm6) this.c;
        rnd rndVar = (rnd) bm6Var2.f(E0);
        if (rndVar == null) {
            rndVar = new rnd();
            bm6Var2.k(E0, rndVar);
        }
        rndVar.messages.add(thcVar);
        ArrayList arrayList = (ArrayList) bm6Var.f(E0);
        if (arrayList == null) {
            arrayList = zo6.s(bm6Var, E0);
        }
        arrayList.add(z77Var);
    }

    public final void H(vk vkVar) {
        sl8 sl8Var = (sl8) ((HashMap) this.b).remove(vkVar);
        sl8Var.getClass();
        ed3 ed3Var = (ed3) ((fd3) this.d).p.get(sl8Var);
        if (ed3Var != null) {
            synchronized (ed3Var) {
                ed3Var.d--;
            }
        }
    }

    public final void I(l07 l07Var) {
        ArrayList arrayList;
        O();
        et2 et2Var = (et2) ((cu) this.c).remove(l07Var);
        if (et2Var != null) {
            ((cu) this.b).remove(et2Var.a);
            a01 a01Var = et2Var.b;
            synchronized (a01Var.d) {
                a01Var.b = true;
                arrayList = new ArrayList(((cu) a01Var.e).values());
                ((cu) a01Var.e).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((cca) obj).p();
            }
            n17 n17Var = (n17) ((WeakReference) this.d).get();
            if (n17Var == null || n17Var.i()) {
                return;
            }
            pjf.c0(n17Var.l, new bt2(n17Var, l07Var, b));
        }
    }

    public final void J(zh2 zh2Var) {
        if (((wh2) this.b) != null) {
            for (int i = 0; i < zh2Var.a.size(); i++) {
                wh2 wh2Var = (wh2) this.b;
                wh2Var.h.remove(zh2Var.b(i).d);
                wh2Var.g();
            }
        }
    }

    public final void K(qc0 qc0Var, int i, boolean z) {
        char c;
        ic0 ic0Var = (ic0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = qc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        xr8 xr8Var = qc0Var.c;
        adler32.update(allocate.putInt(yr8.a(xr8Var)).array());
        byte[] bArr = qc0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                JobInfo next = it.next();
                int i2 = next.getExtras().getInt("attemptNumber");
                if (next.getId() == value) {
                    if (i2 >= i) {
                        b3i.a(qc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((cw9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(yr8.a(xr8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ic0Var.a(xr8Var, longValue, i));
            Set set = ((jc0) ic0Var.b.get(xr8Var)).c;
            Long l = valueOf;
            if (set.contains(fy9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(fy9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(fy9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", yr8.a(xr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ic0Var.a(xr8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = qc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = b3i.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final void L(th2 th2Var) {
        zh2 zh2Var;
        zh2 zh2Var2 = (zh2) this.c;
        if (zh2Var2 != null && ((th2) this.d) == null && th2Var != null) {
            h(zh2Var2);
        }
        if (((th2) this.d) != null && (zh2Var = (zh2) this.c) != null && th2Var == null) {
            J(zh2Var);
        }
        th2 th2Var2 = (th2) this.d;
        if (th2Var2 != null) {
            ie9 ie9Var = th2Var2.a;
            z6i.e("Must be called from the main thread.");
            ie9Var.i.remove(th2Var2);
        }
        if (th2Var != null) {
            th2Var.a.p(th2Var);
            zh2 zh2Var3 = (zh2) this.c;
            if (zh2Var3 != null) {
                th2Var.d = zh2Var3;
                th2Var.g = 0;
                th2Var.h = 0;
                th2Var.p();
            }
        }
        this.d = th2Var;
    }

    public final synchronized void M() {
        ((fd3) this.d).c.E();
    }

    public final void N(boolean z, float f) {
        c8[] c8VarArr = (c8[]) this.d;
        for (int i = 0; i < c8VarArr.length; i++) {
            if (!z || ((i != 0 || Math.abs(f - 0.2f) >= 0.01f) && ((i != 1 || Math.abs(f - 0.5f) >= 0.1f) && ((i != 2 || Math.abs(f - 1.0f) >= 0.1f) && ((i != 3 || Math.abs(f - 1.5f) >= 0.1f) && (i != 4 || Math.abs(f - 2.0f) >= 0.1f)))))) {
                c8VarArr[i].d(-328966, -328966);
            } else {
                c8VarArr[i].d(-9718023, -9718023);
            }
        }
        ((x7) this.c).e(true, f);
    }

    public final void O() {
        n17 n17Var = (n17) ((WeakReference) this.d).get();
        if (n17Var != null) {
            a7i.q(Looper.myLooper() == n17Var.l.getLooper());
        }
    }

    @Override // qt5
    public final Uri a() {
        return (Uri) this.b;
    }

    @Override // qt5
    public final Uri c() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(zm5 zm5Var, au2 au2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((l55) zm5Var).a);
        fd4 fd4Var = (fd4) this.c;
        nh6 nh6Var = new nh6(arrayList, false, false);
        fd4Var.getClass();
        wqe b = xqe.b();
        b.a = new ina((Object) nh6Var, (byte) 19);
        b.d = (char) 2426;
        fd4Var.e(0, b.a()).addOnCompleteListener(new i55(au2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // qt5
    public final Object d() {
        return null;
    }

    public final void f(Object obj, l07 l07Var, ada adaVar, jl8 jl8Var) {
        cu cuVar = (cu) this.c;
        O();
        l07 u = u(obj);
        if (u != null) {
            et2 et2Var = (et2) cuVar.get(u);
            et2Var.getClass();
            et2Var.d = adaVar;
            et2Var.e = jl8Var;
            return;
        }
        ((cu) this.b).put(obj, l07Var);
        zye zyeVar = zye.a;
        t8f t8fVar = t8f.b;
        n17 n17Var = (n17) ((WeakReference) this.d).get();
        if (n17Var != null) {
            n17Var.t();
            yl8 yl8Var = n17Var.t;
            zyeVar = yl8Var.T0();
            if (yl8Var.m0(30)) {
                t8fVar = yl8Var.f0();
            }
        }
        cuVar.put(l07Var, new et2(obj, new a01((byte) 5), adaVar, jl8Var, zyeVar, t8fVar));
    }

    public final void g(l07 l07Var, int i, dt2 dt2Var) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        if (et2Var != null) {
            jl8 jl8Var = et2Var.g;
            jl8Var.getClass();
            il8 il8Var = new il8(jl8Var);
            il8Var.a.c(i);
            et2Var.g = il8Var.b();
            et2Var.c.add(dt2Var);
        }
    }

    @Override // w19
    public final Object get() {
        Context context = (Context) ((v9) this.b).a;
        ux2 ux2Var = (ux2) ((v9) this.c).a;
        hda hdaVar = (hda) ((v19) this.d).get();
        context.getClass();
        ux2Var.getClass();
        hdaVar.getClass();
        return ql4.a(hdaVar, new fx6((Object) new z1((Object) hdaVar, (byte) 4), (byte) 19), arh.a(ux2Var), new pl4(context, (byte) 1));
    }

    @Override // qt5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(au2 au2Var) {
        fd4 fd4Var = (fd4) this.b;
        fd4Var.getClass();
        wqe b = xqe.b();
        b.a = rfi.e;
        b.d = (char) 2414;
        fd4Var.e(0, b.a()).addOnCompleteListener(new i55(au2Var, (byte) 0));
    }

    public final void h(zh2 zh2Var) {
        if (((wh2) this.b) == null) {
            this.b = new wh2();
        }
        for (int i = 0; i < zh2Var.a.size(); i++) {
            wh2 wh2Var = (wh2) this.b;
            yh2 b = zh2Var.b(i);
            wh2Var.h.put(b.d, b);
            wh2Var.g();
        }
    }

    public final void i() {
        f17 f17Var = (f17) this.b;
        if (f17Var != null) {
            int i = ((t45) this.d).n.d;
            s07 s07Var = (s07) f17Var.b;
            s07Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            s07Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        op opVar = mh6.a;
        op opVar2 = fd4.r;
        y45 y45Var = y45.c;
        kp kpVar = lp.g;
        this.b = new fd4(context, opVar2, kpVar, y45Var);
        this.c = new fd4(context, opVar2, kpVar, y45Var);
    }

    public final void l(Canvas canvas, RectF rectF, int i, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        Matrix matrix = (Matrix) this.d;
        if (f <= 0.0f) {
            return;
        }
        if (((LinearGradient) this.c) == null) {
            this.c = new LinearGradient(0.0f, 0.0f, 0.0f, 16.0f, new int[]{-65536, 16711680}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        }
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader((LinearGradient) this.c);
        matrix.reset();
        if (i == 0) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(-90.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 1) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postTranslate(rectF.left, rectF.top);
        } else if (i == 2) {
            matrix.postScale(1.0f, rectF.width() / 16.0f);
            matrix.postRotate(90.0f);
            matrix.postTranslate(rectF.right, rectF.top);
        } else if (i == 3) {
            matrix.postScale(1.0f, rectF.height() / 16.0f);
            matrix.postScale(1.0f, -1.0f);
            matrix.postTranslate(rectF.left, rectF.bottom);
        }
        ((LinearGradient) this.c).setLocalMatrix(matrix);
        paintArr[i].setAlpha((int) (255.0f * f));
        canvas.drawRect(rectF, paintArr[i]);
    }

    public final void m(wd9 wd9Var, t25 t25Var) {
        float[] fArr;
        oh2 oh2Var = this;
        wd9 wd9Var2 = wd9Var;
        nb0 nb0Var = (nb0) oh2Var.c;
        float[] fArr2 = (float[]) nb0Var.h;
        float[] fArr3 = (float[]) nb0Var.g;
        float[] fArr4 = (float[]) nb0Var.d;
        float[] fArr5 = (float[]) nb0Var.e;
        float[] fArr6 = (float[]) nb0Var.a;
        float[] fArr7 = (float[]) nb0Var.b;
        float[] fArr8 = (float[]) nb0Var.f;
        float[] fArr9 = (float[]) nb0Var.c;
        float[] fArr10 = (float[]) nb0Var.i;
        if (((zf0) oh2Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                zf0 zf0Var = new zf0((Context) oh2Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                oh2Var.d = zf0Var;
                zf0Var.f("aFramePosition", wng.r());
                ((zf0) oh2Var.d).h("uTexTransformationMatrix", wng.g());
            } catch (IOException e) {
                throw new kmf(e);
            }
        }
        int i = t25Var.b;
        int i2 = t25Var.d;
        int i3 = t25Var.c;
        wng.n(i, i3, i2);
        nb0Var.j = new ypa(i3, i2);
        wng.f();
        zf0 zf0Var2 = (zf0) oh2Var.d;
        zf0Var2.getClass();
        GLES20.glUseProgram(zf0Var2.a);
        wng.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        wng.d();
        int i5 = wd9Var2.d - 1;
        while (i5 >= 0) {
            k25 k25Var = (k25) wd9Var2.get(i5);
            zf0 zf0Var3 = (zf0) oh2Var.d;
            zf0Var3.getClass();
            t25 t25Var2 = k25Var.a;
            int i6 = i4;
            zf0Var3.j(t25Var2.a, 0, "uTexSampler");
            ypa ypaVar = new ypa(t25Var2.c, t25Var2.d);
            android.opengl.Matrix.setIdentityM(fArr7, 0);
            android.opengl.Matrix.setIdentityM(fArr6, 0);
            android.opengl.Matrix.setIdentityM(fArr5, 0);
            android.opengl.Matrix.setIdentityM(fArr9, 0);
            android.opengl.Matrix.setIdentityM(fArr4, 0);
            android.opengl.Matrix.setIdentityM(fArr8, 0);
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            android.opengl.Matrix.setIdentityM(fArr2, 0);
            float[] fArr11 = fArr;
            android.opengl.Matrix.setIdentityM(fArr11, 0);
            Pair pair = p08.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((ypa) nb0Var.j).getClass();
            float f = ypaVar.a;
            ypa ypaVar2 = (ypa) nb0Var.j;
            float f2 = ypaVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / ypaVar2.a, f2 / ypaVar2.b, 1.0f);
            Pair pair2 = p08.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = p08.B;
            android.opengl.Matrix.translateM(fArr5, 0, ((Float) pair3.first).floatValue() * (-1.0f), ((Float) pair3.second).floatValue() * (-1.0f), 0.0f);
            android.opengl.Matrix.rotateM(fArr8, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            float[] fArr13 = fArr8;
            android.opengl.Matrix.scaleM(fArr3, 0, f2 / f, 1.0f, 1.0f);
            android.opengl.Matrix.invertM(fArr2, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr12, 0);
            float[] fArr14 = fArr7;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr14, 0);
            float[] fArr15 = fArr9;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            float[] fArr16 = fArr5;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr16, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr4, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr3, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr13, 0);
            fArr8 = fArr13;
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr2, 0);
            android.opengl.Matrix.multiplyMM(fArr11, 0, fArr11, 0, fArr15, 0);
            zf0Var3.h("uTransformationMatrix", fArr11);
            zf0Var3.g("uAlphaScale", 1.0f);
            zf0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            wng.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            oh2Var = this;
            wd9Var2 = wd9Var;
        }
        GLES20.glDisable(i4);
        wng.d();
    }

    public final am5 n() {
        HttpsURLConnection httpsURLConnection;
        f17.s();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(k);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(k).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[TLObject.FLAG_13];
                        StringBuilder sb2 = new StringBuilder();
                        while (true) {
                            int read = bufferedReader.read(cArr);
                            if (read == -1) {
                                break;
                            }
                            sb2.append(cArr, 0, read);
                        }
                        sb = sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new am5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String o() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final zm5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(ws7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        l55 l55Var = new l55();
        l55Var.a = locationRequest;
        return l55Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final an5 onCreateLocationServicesAPI(Context context, wm5 wm5Var, final xm5 xm5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        cu cuVar = new cu(0);
        cu cuVar2 = new cu(0);
        Object obj = a55.d;
        iv5 iv5Var = igg.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        op opVar = mh6.a;
        z6i.i(opVar, "Api must not be null");
        an5 an5Var = null;
        cuVar2.put(opVar, null);
        switch (opVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new k55(wm5Var));
        arrayList2.add(new d55() { // from class: h55
            @Override // d55
            public final void onConnectionFailed(gt2 gt2Var) {
                ih6 ih6Var = (ih6) xm5.this;
                if (ih6Var.P) {
                    return;
                }
                ih6Var.O = Boolean.FALSE;
                if (ih6Var.H) {
                    ih6Var.H = false;
                    ih6Var.p();
                }
            }
        });
        boolean z2 = true;
        z6i.a("must call addApi() to add at least one API", !cuVar2.isEmpty());
        rna rnaVar = rna.a;
        op opVar2 = igg.b;
        if (cuVar2.containsKey(opVar2)) {
            rnaVar = (rna) cuVar2.get(opVar2);
        }
        xf4 xf4Var = new xf4(hashSet, cuVar, packageName, name, rnaVar);
        Map map = (Map) xf4Var.d;
        cu cuVar3 = new cu(0);
        cu cuVar4 = new cu(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((au) cuVar2.keySet()).iterator();
        op opVar3 = null;
        while (true) {
            zt ztVar = (zt) it;
            if (!ztVar.hasNext()) {
                xf4 xf4Var2 = xf4Var;
                cu cuVar5 = cuVar3;
                cu cuVar6 = cuVar4;
                op opVar4 = opVar3;
                an5 an5Var2 = an5Var;
                Looper looper = mainLooper;
                if (opVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = opVar4.c;
                    if (!equals) {
                        une.b(zo6.o("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return an5Var2;
                    }
                }
                gfg gfgVar = new gfg(context2, new ReentrantLock(), looper, xf4Var2, cuVar5, arrayList, arrayList2, cuVar6, gfg.f(cuVar6.values(), true), arrayList3);
                Set set = e55.a;
                synchronized (set) {
                    set.add(gfgVar);
                }
                lh3 lh3Var = new lh3((byte) 9, false);
                lh3Var.b = gfgVar;
                return lh3Var;
            }
            an5 an5Var3 = an5Var;
            op opVar5 = (op) ztVar.next();
            Object obj2 = cuVar2.get(opVar5);
            boolean z3 = map.get(opVar5) != null ? z2 : z;
            cuVar3.put(opVar5, Boolean.valueOf(z3));
            cu cuVar7 = cuVar4;
            chg chgVar = new chg(opVar5, z3);
            arrayList3.add(chgVar);
            Map map2 = map;
            xf4 xf4Var3 = xf4Var;
            Looper looper2 = mainLooper;
            op opVar6 = opVar3;
            cu cuVar8 = cuVar3;
            cu cuVar9 = cuVar2;
            w45 a = opVar5.a.a(context2, looper2, xf4Var3, obj2, chgVar, chgVar);
            cuVar7.put(opVar5.b, a);
            w45 w45Var = a;
            w45Var.getClass();
            if (!(w45Var instanceof uhg)) {
                an5Var = an5Var3;
                mainLooper = looper2;
                xf4Var = xf4Var3;
                cuVar4 = cuVar7;
                opVar3 = opVar6;
                map = map2;
                cuVar3 = cuVar8;
                z = false;
                z2 = true;
            } else {
                if (opVar6 != null) {
                    String str2 = opVar5.c;
                    String str3 = opVar6.c;
                    une.b(zo6.q(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return an5Var3;
                }
                mainLooper = looper2;
                xf4Var = xf4Var3;
                cuVar4 = cuVar7;
                opVar3 = opVar5;
                map = map2;
                cuVar3 = cuVar8;
                z = false;
                z2 = true;
                an5Var = an5Var3;
            }
            cuVar2 = cuVar9;
        }
    }

    public final void p(et2 et2Var) {
        ib6 ib6Var;
        n17 n17Var = (n17) ((WeakReference) this.d).get();
        if (n17Var == null) {
            return;
        }
        O();
        do {
            dt2 dt2Var = (dt2) et2Var.c.poll();
            if (dt2Var == null) {
                et2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            u(et2Var.a);
            atomicReference.set(dt2Var.run());
            ib6Var = (ib6) atomicReference.get();
        } while (ib6Var.isDone());
        ib6Var.b(new qo1((Object) this, (Object) n17Var, (Object) et2Var, (byte) 26), mq3.a);
    }

    public final void q(final l07 l07Var) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        if (et2Var != null) {
            final jl8 jl8Var = et2Var.g;
            et2Var.g = jl8.b;
            et2Var.c.add(new dt2(l07Var, jl8Var) { // from class: ct2
                public final /* synthetic */ l07 b;

                @Override // dt2
                public final ib6 run() {
                    n17 n17Var = (n17) ((WeakReference) oh2.this.d).get();
                    if (n17Var != null) {
                        n17Var.n(this.b);
                    }
                    return lr5.b;
                }
            });
            if (et2Var.f) {
                return;
            }
            et2Var.f = true;
            p(et2Var);
        }
    }

    public final pm5 r(qm5 qm5Var) {
        InputStream inputStream;
        int i = qm5Var.c;
        InputStream inputStream2 = (m79) this.b;
        if (qm5Var.d) {
            bn3 bn3Var = (bn3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((q61) bn3Var.b).read(bArr, i2, i - i2);
                if (read <= 0) {
                    throw new EOFException();
                }
                i2 += read;
            }
            int i3 = 0;
            boolean z = false;
            for (int i4 = 0; i4 < i; i4++) {
                byte b = bArr[i4];
                if (!z || b != 0) {
                    bArr[i3] = b;
                    i3++;
                }
                z = b == -1;
            }
            inputStream2 = new ByteArrayInputStream(bArr, 0, i3);
            i = i3;
        }
        if (qm5Var.f) {
            throw new nm5("Frame encryption is not supported");
        }
        if (qm5Var.e) {
            i = qm5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new pm5(inputStream, qm5Var.b, i, (sm5) this.c, qm5Var);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(ym5 ym5Var) {
        j55 j55Var = (j55) ((HashMap) this.d).remove(ym5Var);
        if (j55Var != null) {
            fd4 fd4Var = (fd4) this.b;
            fd4Var.getClass();
            String simpleName = j55.class.getSimpleName();
            z6i.g(simpleName, "Listener type must not be empty");
            fd4Var.c(new jb6(j55Var, simpleName), 2418).continueWith(nq3.c, qci.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(zm5 zm5Var, ym5 ym5Var) {
        j55 j55Var = (j55) ((HashMap) this.d).remove(ym5Var);
        if (j55Var != null) {
            fd4 fd4Var = (fd4) this.b;
            fd4Var.getClass();
            String simpleName = j55.class.getSimpleName();
            z6i.g(simpleName, "Listener type must not be empty");
            fd4Var.c(new jb6(j55Var, simpleName), 2418).continueWith(nq3.c, qci.f);
        }
        j55 j55Var2 = new j55(ym5Var);
        ((HashMap) this.d).put(ym5Var, j55Var2);
        ((fd4) this.b).j(((l55) zm5Var).a, j55Var2, Looper.getMainLooper());
    }

    public final pt3 s(ww6 ww6Var) {
        sb3 sb3Var;
        ww6Var.b.getClass();
        pw6 pw6Var = ww6Var.b.c;
        if (pw6Var == null) {
            return pt3.u;
        }
        synchronized (this.b) {
            if (!pw6Var.equals((pw6) this.c)) {
                this.c = pw6Var;
                this.d = j(pw6Var);
            }
            sb3Var = (sb3) this.d;
            sb3Var.getClass();
        }
        return sb3Var;
    }

    public final vr5 t() {
        O();
        return vr5.q(((cu) this.b).values());
    }

    public final String toString() {
        switch (this.a) {
            case 10:
                return ((io3) this.b).a + ":" + ((String) this.c);
            case 23:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                m79 m79Var = (m79) this.b;
                sb.append(m79Var.b);
                sb.append(", ");
                sb.append(m79Var.f());
                sb.append(" left]");
                return sb.toString();
            case 26:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((si2) this.d) + ')';
            default:
                return super.toString();
        }
    }

    public final l07 u(Object obj) {
        O();
        return (l07) ((cu) this.b).get(obj);
    }

    public final ByteBuffer v() {
        Bitmap bitmap = (Bitmap) this.d;
        if (bitmap == null) {
            return (ByteBuffer) this.c;
        }
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = ((Bitmap) this.d).getHeight();
        int i = width * height;
        ((Bitmap) this.d).getPixels(new int[i], 0, width, 0, 0, width, height);
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((Color.blue(r1[i2]) * 0.114f) + (Color.green(r1[i2]) * 0.587f) + (Color.red(r1[i2]) * 0.299f));
        }
        return ByteBuffer.wrap(bArr);
    }

    public final Paint w(float f, int i) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[i] == null) {
            Paint paint = new Paint(1);
            paintArr[i] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[i].setShader(null);
        paintArr[i].setColor(-65536);
        paintArr[i].setAlpha((int) (f * 255.0f));
        return paintArr[i];
    }

    public final a01 x(l07 l07Var) {
        O();
        et2 et2Var = (et2) ((cu) this.c).get(l07Var);
        if (et2Var != null) {
            return et2Var.b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y() {
        rp5 rp5Var;
        if (((gx6) this.d).a("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int myPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == myPid) {
                        if (next.importance == 100) {
                            return false;
                        }
                    }
                }
            }
        }
        String e = ((gx6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                rp5Var = new rp5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (rp5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                rp5Var.b = executorService.submit(new b85(rp5Var, taskCompletionSource, (byte) 15));
                rp5Var.c = taskCompletionSource.getTask();
            }
            e17 a = on2.a((FirebaseMessagingService) this.c, (gx6) this.d);
            jt7 jt7Var = (jt7) a.b;
            if (rp5Var != null) {
                try {
                    Task task = rp5Var.c;
                    z6i.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    jt7Var.g(bitmap);
                    dt7 dt7Var = new dt7();
                    dt7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    dt7Var.f = null;
                    dt7Var.g = true;
                    jt7Var.i(dt7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    rp5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    rp5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((jt7) a.b).b());
            return true;
        }
        rp5Var = null;
        if (rp5Var != null) {
        }
        e17 a2 = on2.a((FirebaseMessagingService) this.c, (gx6) this.d);
        jt7 jt7Var2 = (jt7) a2.b;
        if (rp5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((jt7) a2.b).b());
        return true;
    }

    public final boolean z() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.c;
        if (((String) this.d) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.d = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.b).readLine();
                this.d = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.d = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    @Override // qt5
    public final void b() {
    }

    @Override // qt5
    public final void e() {
    }

    public /* synthetic */ oh2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ oh2(byte b, boolean z) {
        this.a = b;
    }

    public oh2(InputStream inputStream, long j, int i, sm5 sm5Var) {
        this.a = (byte) 23;
        m79 m79Var = new m79(inputStream, j, i);
        this.b = m79Var;
        this.d = new bn3((Object) m79Var, (byte) 11);
        this.c = sm5Var;
    }

    public oh2(String str, HashMap hashMap) {
        this.a = (byte) 22;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public oh2(Context context) {
        this.a = (byte) 7;
        this.b = context;
        nb0 nb0Var = new nb0();
        nb0Var.b = wng.g();
        nb0Var.a = wng.g();
        nb0Var.e = wng.g();
        nb0Var.f = wng.g();
        nb0Var.c = wng.g();
        nb0Var.d = wng.g();
        nb0Var.g = wng.g();
        nb0Var.h = wng.g();
        nb0Var.i = wng.g();
        this.c = nb0Var;
    }

    public oh2(FirebaseMessagingService firebaseMessagingService, gx6 gx6Var, ExecutorService executorService) {
        this.a = (byte) 11;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = gx6Var;
    }

    public oh2(n17 n17Var) {
        this.a = (byte) 4;
        this.b = new cu(0);
        this.c = new cu(0);
        this.d = new WeakReference(n17Var);
    }

    public oh2(l40[] l40VarArr) {
        this.a = (byte) 6;
        xna xnaVar = new xna();
        xnaVar.m = 0;
        xnaVar.o = 0;
        xnaVar.p = 0;
        byte[] bArr = pjf.b;
        xnaVar.n = bArr;
        xnaVar.q = bArr;
        lra lraVar = new lra(false);
        l40[] l40VarArr2 = new l40[l40VarArr.length + 2];
        this.b = l40VarArr2;
        System.arraycopy(l40VarArr, 0, l40VarArr2, 0, l40VarArr.length);
        this.c = xnaVar;
        this.d = lraVar;
        l40VarArr2[l40VarArr.length] = xnaVar;
        l40VarArr2[l40VarArr.length + 1] = lraVar;
    }

    public oh2(Signature signature) {
        this.a = (byte) 13;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public oh2(Cipher cipher) {
        this.a = (byte) 13;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public oh2(Mac mac) {
        this.a = (byte) 13;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public oh2(fd3 fd3Var, sl8 sl8Var) {
        this.a = (byte) 9;
        this.d = fd3Var;
        this.b = new HashMap();
        this.c = sl8Var;
    }

    public oh2(t45 t45Var, f17 f17Var) {
        this.a = (byte) 18;
        this.d = t45Var;
        this.b = f17Var;
    }

    public oh2(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 21;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
