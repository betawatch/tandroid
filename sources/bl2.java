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
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextPaint;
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
import java.util.concurrent.CopyOnWriteArrayList;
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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bl2 implements l59, ILocationServiceProvider, yw5, yx4, mm1 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public bl2(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = new Object();
                break;
            case 12:
                this.b = new qe0();
                this.c = null;
                this.d = null;
                break;
            case 16:
                this.d = new HashMap();
                break;
            case 17:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 23:
                this.c = "    ";
                this.d = TeXSymbolParser.TYPE_ATTR;
                this.b = dk2.a;
                break;
            default:
                this.b = new HashMap();
                this.c = new HashSet();
                this.d = new ArrayList();
                break;
        }
    }

    public static gd3 j(fz6 fz6Var) {
        sm4 sm4Var = new sm4((byte) 6);
        sm4Var.e = null;
        Uri uri = fz6Var.b;
        sm4 sm4Var2 = new sm4(uri == null ? null : uri.toString(), fz6Var.f, sm4Var);
        b5f it = fz6Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) sm4Var2.e)) {
                ((HashMap) sm4Var2.e).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = h71.a;
        k4i k4iVar = new k4i((byte) 18);
        UUID uuid = fz6Var.a;
        uuid.getClass();
        boolean z = fz6Var.d;
        boolean z2 = fz6Var.e;
        int[] f = eph.f(fz6Var.g);
        for (int i2 : f) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            evh.f(z3);
        }
        gd3 gd3Var = new gd3(uuid, sm4Var2, hashMap, z, (int[]) f.clone(), z2, k4iVar);
        byte[] bArr = fz6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        evh.q(gd3Var.x.isEmpty());
        gd3Var.O = copyOf;
        return gd3Var;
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
            return ss6.o(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final boolean B(c37 c37Var) {
        K();
        return ((bu) this.c).get(c37Var) != null;
    }

    public final boolean C(c37 c37Var, int i) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (tu2Var == null || !tu2Var.e.a(i) || d47Var == null) {
            return false;
        }
        d47Var.t();
        return d47Var.t.q().a(i);
    }

    public final boolean D(c37 c37Var, int i) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        if (tu2Var != null) {
            oha ohaVar = tu2Var.d;
            ohaVar.getClass();
            evh.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = ohaVar.a.iterator();
            while (it.hasNext()) {
                if (((nha) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean E(c37 c37Var, nha nhaVar) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        if (tu2Var == null) {
            return false;
        }
        pv5 pv5Var = tu2Var.d.a;
        nhaVar.getClass();
        return pv5Var.contains(nhaVar) || xo2.i(nhaVar.b);
    }

    public final String F() {
        if (!z()) {
            ua5.n();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void G(tk tkVar) {
        uo8 uo8Var = (uo8) ((HashMap) this.b).remove(tkVar);
        uo8Var.getClass();
        ue3 ue3Var = (ue3) ((ve3) this.d).p.get(uo8Var);
        if (ue3Var != null) {
            synchronized (ue3Var) {
                ue3Var.d--;
            }
        }
    }

    public final void H(c37 c37Var) {
        ArrayList arrayList;
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).remove(c37Var);
        if (tu2Var != null) {
            ((bu) this.b).remove(tu2Var.a);
            l01 l01Var = tu2Var.b;
            synchronized (l01Var.d) {
                l01Var.b = true;
                arrayList = new ArrayList(((bu) l01Var.e).values());
                ((bu) l01Var.e).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((pga) obj).o();
            }
            d47 d47Var = (d47) ((WeakReference) this.d).get();
            if (d47Var == null || d47Var.i()) {
                return;
            }
            t7f.c0(d47Var.l, new qu2(d47Var, c37Var, b));
        }
    }

    public final void I(vc0 vc0Var, int i, boolean z) {
        char c;
        nc0 nc0Var = (nc0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = vc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        dv8 dv8Var = vc0Var.c;
        adler32.update(allocate.putInt(ev8.a(dv8Var)).array());
        byte[] bArr = vc0Var.b;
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
                        drh.a(vc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((h0a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ev8.a(dv8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(nc0Var.a(dv8Var, longValue, i));
            Set set = ((oc0) nc0Var.b.get(dv8Var)).c;
            Long l = valueOf;
            if (set.contains(i2a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(i2a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(i2a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ev8.a(dv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(nc0Var.a(dv8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = vc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = drh.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void J() {
        ((ve3) this.d).c.E();
    }

    public final void K() {
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var != null) {
            evh.q(Looper.myLooper() == d47Var.l.getLooper());
        }
    }

    @Override // yw5
    public final Uri a() {
        return (Uri) this.b;
    }

    @Override // yw5
    public final Uri c() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(dq5 dq5Var, ov2 ov2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((f85) dq5Var).a);
        hf4 hf4Var = (hf4) this.c;
        jk6 jk6Var = new jk6(arrayList, false, false);
        hf4Var.getClass();
        xee b = yee.b();
        b.a = new x6b((Object) jk6Var, (byte) 17);
        b.d = (char) 2426;
        hf4Var.e(0, b.a()).addOnCompleteListener(new c85(ov2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // yw5
    public final Object d() {
        return null;
    }

    public final void f(Object obj, c37 c37Var, oha ohaVar, lo8 lo8Var) {
        bu buVar = (bu) this.c;
        K();
        c37 u = u(obj);
        if (u != null) {
            tu2 tu2Var = (tu2) buVar.get(u);
            tu2Var.getClass();
            tu2Var.d = ohaVar;
            tu2Var.e = lo8Var;
            return;
        }
        ((bu) this.b).put(obj, c37Var);
        cne cneVar = cne.a;
        ixe ixeVar = ixe.b;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var != null) {
            d47Var.t();
            ap8 ap8Var = d47Var.t;
            cneVar = ap8Var.T0();
            if (ap8Var.m0(30)) {
                ixeVar = ap8Var.f0();
            }
        }
        buVar.put(c37Var, new tu2(obj, new l01((byte) 5), ohaVar, lo8Var, cneVar, ixeVar));
    }

    public final void g(c37 c37Var, int i, su2 su2Var) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        if (tu2Var != null) {
            lo8 lo8Var = tu2Var.g;
            lo8Var.getClass();
            ko8 ko8Var = new ko8(lo8Var);
            ko8Var.a.c(i);
            tu2Var.g = ko8Var.b();
            tu2Var.c.add(su2Var);
        }
    }

    @Override // m59
    public final Object get() {
        Context context = (Context) ((yd3) this.b).b;
        hz2 hz2Var = (hz2) ((yd3) this.c).b;
        vha vhaVar = (vha) ((l59) this.d).get();
        context.getClass();
        hz2Var.getClass();
        vhaVar.getClass();
        return co4.a(vhaVar, new f98((Object) new z1((Object) vhaVar, (byte) 4), (byte) 13), bfh.a(hz2Var), new bo4(context, (byte) 1));
    }

    @Override // yw5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(ov2 ov2Var) {
        hf4 hf4Var = (hf4) this.b;
        hf4Var.getClass();
        xee b = yee.b();
        b.a = k4i.f;
        b.d = (char) 2414;
        hf4Var.e(0, b.a()).addOnCompleteListener(new c85(ov2Var, (byte) 0));
    }

    @Override // yx4
    public final void h(Throwable th) {
        v47 v47Var = (v47) this.d;
        bu buVar = v47Var.h;
        w47 w47Var = (w47) this.b;
        v47Var.i.remove(w47Var);
    }

    public final void i() {
        w37 w37Var = (w37) this.b;
        if (w37Var != null) {
            int i = ((m75) this.d).n.d;
            j37 j37Var = (j37) w37Var.b;
            j37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            j37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        mp mpVar = ik6.a;
        mp mpVar2 = hf4.r;
        s75 s75Var = s75.c;
        ip ipVar = jp.g;
        this.b = new hf4(context, mpVar2, ipVar, s75Var);
        this.c = new hf4(context, mpVar2, ipVar, s75Var);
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

    public final void m(oh9 oh9Var, m55 m55Var) {
        float[] fArr;
        bl2 bl2Var = this;
        oh9 oh9Var2 = oh9Var;
        sb0 sb0Var = (sb0) bl2Var.c;
        float[] fArr2 = (float[]) sb0Var.h;
        float[] fArr3 = (float[]) sb0Var.g;
        float[] fArr4 = (float[]) sb0Var.d;
        float[] fArr5 = (float[]) sb0Var.e;
        float[] fArr6 = (float[]) sb0Var.a;
        float[] fArr7 = (float[]) sb0Var.b;
        float[] fArr8 = (float[]) sb0Var.f;
        float[] fArr9 = (float[]) sb0Var.c;
        float[] fArr10 = (float[]) sb0Var.i;
        if (((fg0) bl2Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                fg0 fg0Var = new fg0((Context) bl2Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                bl2Var.d = fg0Var;
                fg0Var.f("aFramePosition", ncg.r());
                ((fg0) bl2Var.d).h("uTexTransformationMatrix", ncg.g());
            } catch (IOException e) {
                throw new laf(e);
            }
        }
        int i = m55Var.b;
        int i2 = m55Var.d;
        int i3 = m55Var.c;
        ncg.n(i, i3, i2);
        sb0Var.j = new vua(i3, i2);
        ncg.f();
        fg0 fg0Var2 = (fg0) bl2Var.d;
        fg0Var2.getClass();
        GLES20.glUseProgram(fg0Var2.a);
        ncg.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        ncg.d();
        int i5 = oh9Var2.d - 1;
        while (i5 >= 0) {
            d55 d55Var = (d55) oh9Var2.get(i5);
            fg0 fg0Var3 = (fg0) bl2Var.d;
            fg0Var3.getClass();
            m55 m55Var2 = d55Var.a;
            int i6 = i4;
            fg0Var3.j(m55Var2.a, 0, "uTexSampler");
            vua vuaVar = new vua(m55Var2.c, m55Var2.d);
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
            Pair pair = i38.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((vua) sb0Var.j).getClass();
            float f = vuaVar.a;
            vua vuaVar2 = (vua) sb0Var.j;
            float f2 = vuaVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / vuaVar2.a, f2 / vuaVar2.b, 1.0f);
            Pair pair2 = i38.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = i38.B;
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
            fg0Var3.h("uTransformationMatrix", fArr11);
            fg0Var3.g("uAlphaScale", 1.0f);
            fg0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            ncg.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            bl2Var = this;
            oh9Var2 = oh9Var;
        }
        GLES20.glDisable(i4);
        ncg.d();
    }

    public final cp5 n() {
        HttpsURLConnection httpsURLConnection;
        w37.x();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String k = k((String) this.c, (HashMap) this.b);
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
                return new cp5(responseCode, sb);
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
    public final dq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(yv7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        f85 f85Var = new f85();
        f85Var.a = locationRequest;
        return f85Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final eq5 onCreateLocationServicesAPI(Context context, aq5 aq5Var, final bq5 bq5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        bu buVar = new bu(0);
        bu buVar2 = new bu(0);
        Object obj = u75.d;
        ry5 ry5Var = x4g.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        mp mpVar = ik6.a;
        dvh.i(mpVar, "Api must not be null");
        eq5 eq5Var = null;
        buVar2.put(mpVar, null);
        switch (mpVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new e85(aq5Var));
        arrayList2.add(new x75() { // from class: b85
            @Override // x75
            public final void onConnectionFailed(vu2 vu2Var) {
                ek6 ek6Var = (ek6) bq5.this;
                if (ek6Var.P) {
                    return;
                }
                ek6Var.O = Boolean.FALSE;
                if (ek6Var.H) {
                    ek6Var.H = false;
                    ek6Var.p();
                }
            }
        });
        boolean z2 = true;
        dvh.a("must call addApi() to add at least one API", !buVar2.isEmpty());
        psa psaVar = psa.a;
        mp mpVar2 = x4g.b;
        if (buVar2.containsKey(mpVar2)) {
            psaVar = (psa) buVar2.get(mpVar2);
        }
        ai4 ai4Var = new ai4(hashSet, buVar, packageName, name, psaVar);
        Map map = (Map) ai4Var.d;
        bu buVar3 = new bu(0);
        bu buVar4 = new bu(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((zt) buVar2.keySet()).iterator();
        mp mpVar3 = null;
        while (true) {
            yt ytVar = (yt) it;
            if (!ytVar.hasNext()) {
                ai4 ai4Var2 = ai4Var;
                bu buVar5 = buVar3;
                bu buVar6 = buVar4;
                mp mpVar4 = mpVar3;
                eq5 eq5Var2 = eq5Var;
                Looper looper = mainLooper;
                if (mpVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = mpVar4.c;
                    if (!equals) {
                        vce.b(ss6.o("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return eq5Var2;
                    }
                }
                w3g w3gVar = new w3g(context2, new ReentrantLock(), looper, ai4Var2, buVar5, arrayList, arrayList2, buVar6, w3g.f(buVar6.values(), true), arrayList3);
                Set set = y75.a;
                synchronized (set) {
                    set.add(w3gVar);
                }
                bf3 bf3Var = new bf3((byte) 10, false);
                bf3Var.b = w3gVar;
                return bf3Var;
            }
            eq5 eq5Var3 = eq5Var;
            mp mpVar5 = (mp) ytVar.next();
            Object obj2 = buVar2.get(mpVar5);
            boolean z3 = map.get(mpVar5) != null ? z2 : z;
            buVar3.put(mpVar5, Boolean.valueOf(z3));
            bu buVar7 = buVar4;
            s5g s5gVar = new s5g(mpVar5, z3);
            arrayList3.add(s5gVar);
            Map map2 = map;
            ai4 ai4Var3 = ai4Var;
            Looper looper2 = mainLooper;
            mp mpVar6 = mpVar3;
            bu buVar8 = buVar3;
            bu buVar9 = buVar2;
            p75 a = mpVar5.a.a(context2, looper2, ai4Var3, obj2, s5gVar, s5gVar);
            buVar7.put(mpVar5.b, a);
            p75 p75Var = a;
            p75Var.getClass();
            if (!(p75Var instanceof l6g)) {
                eq5Var = eq5Var3;
                mainLooper = looper2;
                ai4Var = ai4Var3;
                buVar4 = buVar7;
                mpVar3 = mpVar6;
                map = map2;
                buVar3 = buVar8;
                z = false;
                z2 = true;
            } else {
                if (mpVar6 != null) {
                    String str2 = mpVar5.c;
                    String str3 = mpVar6.c;
                    vce.b(ss6.q(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return eq5Var3;
                }
                mainLooper = looper2;
                ai4Var = ai4Var3;
                buVar4 = buVar7;
                mpVar3 = mpVar5;
                map = map2;
                buVar3 = buVar8;
                z = false;
                z2 = true;
                eq5Var = eq5Var3;
            }
            buVar2 = buVar9;
        }
    }

    @Override // yx4
    public final void onSuccess(Object obj) {
        a37 a37Var = (a37) obj;
        List list = (List) ((v47) this.d).i.remove((w47) this.b);
        if (((v47) this.d).j.i() || a37Var == null) {
            return;
        }
        bl2 bl2Var = ((v47) this.d).g;
        c37 c37Var = (c37) this.c;
        bl2Var.f(c37Var.a, c37Var, a37Var.a, a37Var.b);
        d47 d47Var = ((v47) this.d).j;
        c37 c37Var2 = (c37) this.c;
        if (!d47Var.x || !d47.j(c37Var2)) {
            d47Var.e.getClass();
        }
        v47 v47Var = (v47) this.d;
        c1 c1Var = v47Var.m;
        c37 c37Var3 = (c37) this.c;
        long j = v47Var.t;
        c1Var.removeMessages(1001, c37Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, c37Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((u47) it.next()).a((c37) this.c);
                } catch (RemoteException e) {
                    cdg.h("MediaSessionLegacyStub", "Exception in " + ((c37) this.c), e);
                }
            }
        }
    }

    public final void p(tu2 tu2Var) {
        se6 se6Var;
        d47 d47Var = (d47) ((WeakReference) this.d).get();
        if (d47Var == null) {
            return;
        }
        K();
        do {
            su2 su2Var = (su2) tu2Var.c.poll();
            if (su2Var == null) {
                tu2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            u(tu2Var.a);
            atomicReference.set(su2Var.run());
            se6Var = (se6) atomicReference.get();
        } while (se6Var.isDone());
        se6Var.b(new up1(this, d47Var, tu2Var, (byte) 25), bs3.a);
    }

    public final void q(final c37 c37Var) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        if (tu2Var != null) {
            final lo8 lo8Var = tu2Var.g;
            tu2Var.g = lo8.b;
            tu2Var.c.add(new su2(c37Var, lo8Var) { // from class: ru2
                public final /* synthetic */ c37 b;

                @Override // su2
                public final se6 run() {
                    d47 d47Var = (d47) ((WeakReference) bl2.this.d).get();
                    if (d47Var != null) {
                        d47Var.n(this.b);
                    }
                    return su5.b;
                }
            });
            if (tu2Var.f) {
                return;
            }
            tu2Var.f = true;
            p(tu2Var);
        }
    }

    public final tp5 r(up5 up5Var) {
        InputStream inputStream;
        int i = up5Var.c;
        InputStream inputStream2 = (bb9) this.b;
        if (up5Var.d) {
            mk4 mk4Var = (mk4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((b71) mk4Var.a).read(bArr, i2, i - i2);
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
        if (up5Var.f) {
            throw new rp5("Frame encryption is not supported");
        }
        if (up5Var.e) {
            i = up5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new tp5(inputStream, up5Var.b, i, (wp5) this.c, up5Var);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(cq5 cq5Var) {
        d85 d85Var = (d85) ((HashMap) this.d).remove(cq5Var);
        if (d85Var != null) {
            hf4 hf4Var = (hf4) this.b;
            hf4Var.getClass();
            String simpleName = d85.class.getSimpleName();
            dvh.g(simpleName, "Listener type must not be empty");
            hf4Var.c(new te6(d85Var, simpleName), 2418).continueWith(cs3.c, k1i.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(dq5 dq5Var, cq5 cq5Var) {
        d85 d85Var = (d85) ((HashMap) this.d).remove(cq5Var);
        if (d85Var != null) {
            hf4 hf4Var = (hf4) this.b;
            hf4Var.getClass();
            String simpleName = d85.class.getSimpleName();
            dvh.g(simpleName, "Listener type must not be empty");
            hf4Var.c(new te6(d85Var, simpleName), 2418).continueWith(cs3.c, k1i.f);
        }
        d85 d85Var2 = new d85(cq5Var);
        ((HashMap) this.d).put(cq5Var, d85Var2);
        ((hf4) this.b).j(((f85) dq5Var).a, d85Var2, Looper.getMainLooper());
    }

    public final ev3 s(nz6 nz6Var) {
        gd3 gd3Var;
        nz6Var.b.getClass();
        fz6 fz6Var = nz6Var.b.c;
        if (fz6Var == null) {
            return ev3.u;
        }
        synchronized (this.b) {
            if (!fz6Var.equals((fz6) this.c)) {
                this.c = fz6Var;
                this.d = j(fz6Var);
            }
            gd3Var = (gd3) this.d;
            gd3Var.getClass();
        }
        return gd3Var;
    }

    public final dv5 t() {
        K();
        return dv5.q(((bu) this.b).values());
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((xp3) this.b).a + ":" + ((String) this.c);
            case 20:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                bb9 bb9Var = (bb9) this.b;
                sb.append(bb9Var.b);
                sb.append(", ");
                sb.append(bb9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 23:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.d) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((dk2) this.b) + ')';
            default:
                return super.toString();
        }
    }

    public final c37 u(Object obj) {
        K();
        return (c37) ((bu) this.b).get(obj);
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

    public final l01 x(c37 c37Var) {
        K();
        tu2 tu2Var = (tu2) ((bu) this.c).get(c37Var);
        if (tu2Var != null) {
            return tu2Var.b;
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
        ws5 ws5Var;
        if (((wz6) this.d).a("gcm.n.noui")) {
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
        String e = ((wz6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                ws5Var = new ws5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (ws5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ws5Var.b = executorService.submit(new va5(ws5Var, taskCompletionSource, (byte) 15));
                ws5Var.c = taskCompletionSource.getTask();
            }
            fj2 a = bp2.a((FirebaseMessagingService) this.c, (wz6) this.d);
            lw7 lw7Var = (lw7) a.b;
            if (ws5Var != null) {
                try {
                    Task task = ws5Var.c;
                    dvh.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    lw7Var.g(bitmap);
                    fw7 fw7Var = new fw7();
                    fw7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    fw7Var.f = null;
                    fw7Var.g = true;
                    lw7Var.i(fw7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ws5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ws5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((lw7) a.b).b());
            return true;
        }
        ws5Var = null;
        if (ws5Var != null) {
        }
        fj2 a2 = bp2.a((FirebaseMessagingService) this.c, (wz6) this.d);
        lw7 lw7Var2 = (lw7) a2.b;
        if (ws5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((lw7) a2.b).b());
        return true;
    }

    public final boolean z() {
        String trim;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        if (((String) this.c) == null) {
            if (!arrayDeque.isEmpty()) {
                String str = (String) arrayDeque.poll();
                str.getClass();
                this.c = str;
                return true;
            }
            do {
                String readLine = ((BufferedReader) this.b).readLine();
                this.c = readLine;
                if (readLine == null) {
                    return false;
                }
                trim = readLine.trim();
                this.c = trim;
            } while (trim.isEmpty());
        }
        return true;
    }

    @Override // yw5
    public final void b() {
    }

    @Override // yw5
    public final void e() {
    }

    public /* synthetic */ bl2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ bl2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ bl2(byte b, boolean z) {
        this.a = b;
    }

    public bl2(InputStream inputStream, long j, int i, wp5 wp5Var) {
        this.a = (byte) 20;
        bb9 bb9Var = new bb9(inputStream, j, i);
        this.b = bb9Var;
        this.d = new mk4(bb9Var);
        this.c = wp5Var;
    }

    public bl2(String str, HashMap hashMap) {
        this.a = (byte) 19;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public bl2(Context context) {
        this.a = (byte) 5;
        this.b = context;
        sb0 sb0Var = new sb0();
        sb0Var.b = ncg.g();
        sb0Var.a = ncg.g();
        sb0Var.e = ncg.g();
        sb0Var.f = ncg.g();
        sb0Var.c = ncg.g();
        sb0Var.d = ncg.g();
        sb0Var.g = ncg.g();
        sb0Var.h = ncg.g();
        sb0Var.i = ncg.g();
        this.c = sb0Var;
    }

    public bl2(FirebaseMessagingService firebaseMessagingService, wz6 wz6Var, ExecutorService executorService) {
        this.a = (byte) 9;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = wz6Var;
    }

    public bl2(Runnable runnable) {
        this.a = (byte) 28;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public bl2(d47 d47Var) {
        this.a = (byte) 2;
        this.b = new bu(0);
        this.c = new bu(0);
        this.d = new WeakReference(d47Var);
    }

    public bl2(q40[] q40VarArr) {
        this.a = (byte) 4;
        vsa vsaVar = new vsa();
        vsaVar.m = 0;
        vsaVar.o = 0;
        vsaVar.p = 0;
        byte[] bArr = t7f.b;
        vsaVar.n = bArr;
        vsaVar.q = bArr;
        iwa iwaVar = new iwa(false);
        q40[] q40VarArr2 = new q40[q40VarArr.length + 2];
        this.b = q40VarArr2;
        System.arraycopy(q40VarArr, 0, q40VarArr2, 0, q40VarArr.length);
        this.c = vsaVar;
        this.d = iwaVar;
        q40VarArr2[q40VarArr.length] = vsaVar;
        q40VarArr2[q40VarArr.length + 1] = iwaVar;
    }

    public bl2(Signature signature) {
        this.a = (byte) 10;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public bl2(Cipher cipher) {
        this.a = (byte) 10;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public bl2(Mac mac) {
        this.a = (byte) 10;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public bl2(da7 da7Var, TextPaint textPaint, xn0 xn0Var) {
        this.a = (byte) 29;
        this.d = da7Var;
        this.b = textPaint;
        this.c = xn0Var;
    }

    public bl2(ve3 ve3Var, uo8 uo8Var) {
        this.a = (byte) 7;
        this.d = ve3Var;
        this.b = new HashMap();
        this.c = uo8Var;
    }

    public bl2(v47 v47Var, w47 w47Var, s47 s47Var, c37 c37Var) {
        this.a = (byte) 27;
        this.d = v47Var;
        this.b = w47Var;
        this.c = c37Var;
    }
}
