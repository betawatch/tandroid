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
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.LinearLayout;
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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class qg2 implements my8, ILocationServiceProvider, sr5 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public qg2(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new Object();
                break;
            case 13:
                this.b = new ArrayList();
                this.c = new xj6();
                this.d = new xj6();
                break;
            case 16:
                this.b = new ke0();
                this.c = null;
                this.d = null;
                break;
            case 20:
                this.d = new HashMap();
                break;
            case 21:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 27:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = wh2.a;
                break;
            default:
                this.b = new HashMap();
                this.c = new HashSet();
                this.d = new ArrayList();
                break;
        }
    }

    public static na3 j(hu6 hu6Var) {
        mi4 mi4Var = new mi4((byte) 7);
        mi4Var.e = null;
        Uri uri = hu6Var.b;
        mi4 mi4Var2 = new mi4(uri == null ? null : uri.toString(), hu6Var.f, mi4Var);
        ugf it = hu6Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) mi4Var2.e)) {
                ((HashMap) mi4Var2.e).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = q61.a;
        kfi kfiVar = new kfi();
        UUID uuid = hu6Var.a;
        uuid.getClass();
        boolean z = hu6Var.d;
        boolean z2 = hu6Var.e;
        int[] f = k1i.f(hu6Var.g);
        for (int i2 : f) {
            boolean z3 = true;
            if (i2 != 2 && i2 != 1) {
                z3 = false;
            }
            d7i.f(z3);
        }
        na3 na3Var = new na3(uuid, mi4Var2, hashMap, z, (int[]) f.clone(), z2, kfiVar);
        byte[] bArr = hu6Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        d7i.q(na3Var.x.isEmpty());
        na3Var.O = copyOf;
        return na3Var;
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
            return tm6.p(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final boolean A(ey6 ey6Var) {
        P();
        return ((cu) this.c).get(ey6Var) != null;
    }

    public final boolean B(ey6 ey6Var, int i) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        gz6 gz6Var = (gz6) ((WeakReference) this.d).get();
        if (is2Var == null || !is2Var.e.a(i) || gz6Var == null) {
            return false;
        }
        gz6Var.t();
        return gz6Var.t.q().a(i);
    }

    public final boolean C(ey6 ey6Var, int i) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        if (is2Var != null) {
            n8a n8aVar = is2Var.d;
            n8aVar.getClass();
            d7i.e("Use contains(Command) for custom command", i != 0);
            Iterator<E> it = n8aVar.a.iterator();
            while (it.hasNext()) {
                if (((m8a) it.next()).a == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean D(ey6 ey6Var, m8a m8aVar) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        if (is2Var == null) {
            return false;
        }
        jq5 jq5Var = is2Var.d.a;
        m8aVar.getClass();
        return jq5Var.contains(m8aVar) || om2.i(m8aVar.b);
    }

    public final String E() {
        if (!y()) {
            g65.o();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void F(xub xubVar, lgc lgcVar, n57 n57Var) {
        xj6 xj6Var = (xj6) this.d;
        long E0 = n57.E0(lgcVar);
        ((ArrayList) this.b).add(xubVar);
        xj6 xj6Var2 = (xj6) this.c;
        wnd wndVar = (wnd) xj6Var2.f(E0);
        if (wndVar == null) {
            wndVar = new wnd();
            xj6Var2.k(E0, wndVar);
        }
        wndVar.messages.add(lgcVar);
        ArrayList arrayList = (ArrayList) xj6Var.f(E0);
        if (arrayList == null) {
            arrayList = tm6.t(xj6Var, E0);
        }
        arrayList.add(n57Var);
    }

    public final String G() {
        StringBuilder sb = new StringBuilder();
        ym3 ym3Var = (ym3) this.b;
        sb.append(ym3Var.a);
        sb.append(":");
        String str = (String) this.c;
        ym3Var.getClass();
        sb.append(DictationAsr.K0(ym3Var, str));
        return sb.toString();
    }

    public final void H(vk vkVar) {
        yi8 yi8Var = (yi8) ((HashMap) this.b).remove(vkVar);
        yi8Var.getClass();
        ac3 ac3Var = (ac3) ((bc3) this.d).p.get(yi8Var);
        if (ac3Var != null) {
            synchronized (ac3Var) {
                ac3Var.d--;
            }
        }
    }

    public final void I(ey6 ey6Var) {
        ArrayList arrayList;
        P();
        is2 is2Var = (is2) ((cu) this.c).remove(ey6Var);
        if (is2Var != null) {
            ((cu) this.b).remove(is2Var.a);
            vz0 vz0Var = is2Var.b;
            synchronized (vz0Var.d) {
                vz0Var.b = true;
                arrayList = new ArrayList(((cu) vz0Var.e).values());
                ((cu) vz0Var.e).clear();
            }
            int size = arrayList.size();
            byte b = 0;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((p7a) obj).p();
            }
            gz6 gz6Var = (gz6) ((WeakReference) this.d).get();
            if (gz6Var == null || gz6Var.i()) {
                return;
            }
            ojf.c0(gz6Var.l, new fs2(gz6Var, ey6Var, b));
        }
    }

    public final void J(dh2 dh2Var) {
        if (((ah2) this.b) != null) {
            for (int i = 0; i < dh2Var.a.size(); i++) {
                ah2 ah2Var = (ah2) this.b;
                ah2Var.h.remove(dh2Var.i(i).d);
                ah2Var.g();
            }
        }
    }

    public final boolean K(qg2 qg2Var) {
        return qg2Var != null && ((ym3) qg2Var.b) == ((ym3) this.b) && ((String) qg2Var.c).equals((String) this.c);
    }

    public final void L(pc0 pc0Var, int i, boolean z) {
        char c;
        hc0 hc0Var = (hc0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = pc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        uo8 uo8Var = pc0Var.c;
        adler32.update(allocate.putInt(vo8.a(uo8Var)).array());
        byte[] bArr = pc0Var.b;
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
                        e3i.a(pc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((ur9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(vo8.a(uo8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(hc0Var.a(uo8Var, longValue, i));
            Set set = ((ic0) hc0Var.b.get(uo8Var)).c;
            Long l = valueOf;
            if (set.contains(xt9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(xt9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(xt9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", vo8.a(uo8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(hc0Var.a(uo8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = pc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = e3i.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final void M(xg2 xg2Var) {
        dh2 dh2Var;
        dh2 dh2Var2 = (dh2) this.c;
        if (dh2Var2 != null && ((xg2) this.d) == null && xg2Var != null) {
            h(dh2Var2);
        }
        if (((xg2) this.d) != null && (dh2Var = (dh2) this.c) != null && xg2Var == null) {
            J(dh2Var);
        }
        xg2 xg2Var2 = (xg2) this.d;
        if (xg2Var2 != null) {
            pa9 pa9Var = xg2Var2.a;
            c7i.e("Must be called from the main thread.");
            pa9Var.i.remove(xg2Var2);
        }
        if (xg2Var != null) {
            xg2Var.a.p(xg2Var);
            dh2 dh2Var3 = (dh2) this.c;
            if (dh2Var3 != null) {
                xg2Var.d = dh2Var3;
                xg2Var.g = 0;
                xg2Var.h = 0;
                xg2Var.p();
            }
        }
        this.d = xg2Var;
    }

    public final synchronized void N() {
        ((bc3) this.d).c.E();
    }

    public final void O(boolean z, float f) {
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

    public final void P() {
        gz6 gz6Var = (gz6) ((WeakReference) this.d).get();
        if (gz6Var != null) {
            d7i.q(Looper.myLooper() == gz6Var.l.getLooper());
        }
    }

    @Override // sr5
    public final Uri a() {
        return (Uri) this.b;
    }

    @Override // sr5
    public final Uri c() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(bl5 bl5Var, dt2 dt2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((p35) bl5Var).a);
        mb4 mb4Var = (mb4) this.c;
        if6 if6Var = new if6(arrayList, false, false);
        mb4Var.getClass();
        bre b = cre.b();
        b.a = new abb((Object) if6Var, (byte) 15);
        b.d = (char) 2426;
        mb4Var.e(0, b.a()).addOnCompleteListener(new m35(dt2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // sr5
    public final Object d() {
        return null;
    }

    public final void f(Object obj, ey6 ey6Var, n8a n8aVar, pi8 pi8Var) {
        cu cuVar = (cu) this.c;
        P();
        ey6 t = t(obj);
        if (t != null) {
            is2 is2Var = (is2) cuVar.get(t);
            is2Var.getClass();
            is2Var.d = n8aVar;
            is2Var.e = pi8Var;
            return;
        }
        ((cu) this.b).put(obj, ey6Var);
        dze dzeVar = dze.a;
        w8f w8fVar = w8f.b;
        gz6 gz6Var = (gz6) ((WeakReference) this.d).get();
        if (gz6Var != null) {
            gz6Var.t();
            ej8 ej8Var = gz6Var.t;
            dzeVar = ej8Var.T0();
            if (ej8Var.m0(30)) {
                w8fVar = ej8Var.f0();
            }
        }
        cuVar.put(ey6Var, new is2(obj, new vz0((byte) 5), n8aVar, pi8Var, dzeVar, w8fVar));
    }

    public final void g(ey6 ey6Var, int i, hs2 hs2Var) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        if (is2Var != null) {
            pi8 pi8Var = is2Var.g;
            pi8Var.getClass();
            oi8 oi8Var = new oi8(pi8Var);
            oi8Var.a.c(i);
            is2Var.g = oi8Var.b();
            is2Var.c.add(hs2Var);
        }
    }

    @Override // ny8
    public final Object get() {
        Context context = (Context) ((v9) this.b).a;
        uw2 uw2Var = (uw2) ((v9) this.c).a;
        u8a u8aVar = (u8a) ((my8) this.d).get();
        context.getClass();
        uw2Var.getClass();
        u8aVar.getClass();
        return wj4.a(u8aVar, new dk8(new z1((Object) u8aVar, (byte) 4), (byte) 8), uqh.a(uw2Var), new vj4(context, (byte) 1));
    }

    @Override // sr5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(dt2 dt2Var) {
        mb4 mb4Var = (mb4) this.b;
        mb4Var.getClass();
        bre b = cre.b();
        b.a = kfi.e;
        b.d = (char) 2414;
        mb4Var.e(0, b.a()).addOnCompleteListener(new m35(dt2Var, (byte) 0));
    }

    public final void h(dh2 dh2Var) {
        if (((ah2) this.b) == null) {
            this.b = new ah2();
        }
        for (int i = 0; i < dh2Var.a.size(); i++) {
            ah2 ah2Var = (ah2) this.b;
            ch2 i2 = dh2Var.i(i);
            ah2Var.h.put(i2.d, i2);
            ah2Var.g();
        }
    }

    public final void i() {
        yy6 yy6Var = (yy6) this.b;
        if (yy6Var != null) {
            int i = ((x25) this.d).n.d;
            ly6 ly6Var = (ly6) yy6Var.b;
            ly6Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            ly6Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        op opVar = hf6.a;
        op opVar2 = mb4.r;
        c35 c35Var = c35.c;
        kp kpVar = lp.g;
        this.b = new mb4(context, opVar2, kpVar, c35Var);
        this.c = new mb4(context, opVar2, kpVar, c35Var);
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

    public final void m(da9 da9Var, x05 x05Var) {
        float[] fArr;
        qg2 qg2Var = this;
        da9 da9Var2 = da9Var;
        mb0 mb0Var = (mb0) qg2Var.c;
        float[] fArr2 = (float[]) mb0Var.h;
        float[] fArr3 = (float[]) mb0Var.g;
        float[] fArr4 = (float[]) mb0Var.d;
        float[] fArr5 = (float[]) mb0Var.e;
        float[] fArr6 = (float[]) mb0Var.a;
        float[] fArr7 = (float[]) mb0Var.b;
        float[] fArr8 = (float[]) mb0Var.f;
        float[] fArr9 = (float[]) mb0Var.c;
        float[] fArr10 = (float[]) mb0Var.i;
        if (((yf0) qg2Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                yf0 yf0Var = new yf0((Context) qg2Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                qg2Var.d = yf0Var;
                yf0Var.f("aFramePosition", kng.r());
                ((yf0) qg2Var.d).h("uTexTransformationMatrix", kng.g());
            } catch (IOException e) {
                throw new kmf(e);
            }
        }
        int i = x05Var.b;
        int i2 = x05Var.d;
        int i3 = x05Var.c;
        kng.n(i, i3, i2);
        mb0Var.j = new bla(i3, i2);
        kng.f();
        yf0 yf0Var2 = (yf0) qg2Var.d;
        yf0Var2.getClass();
        GLES20.glUseProgram(yf0Var2.a);
        kng.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        kng.d();
        int i5 = da9Var2.d - 1;
        while (i5 >= 0) {
            o05 o05Var = (o05) da9Var2.get(i5);
            yf0 yf0Var3 = (yf0) qg2Var.d;
            yf0Var3.getClass();
            x05 x05Var2 = o05Var.a;
            int i6 = i4;
            yf0Var3.j(x05Var2.a, 0, "uTexSampler");
            bla blaVar = new bla(x05Var2.c, x05Var2.d);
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
            Pair pair = zx7.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((bla) mb0Var.j).getClass();
            float f = blaVar.a;
            bla blaVar2 = (bla) mb0Var.j;
            float f2 = blaVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / blaVar2.a, f2 / blaVar2.b, 1.0f);
            Pair pair2 = zx7.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = zx7.B;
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
            yf0Var3.h("uTransformationMatrix", fArr11);
            yf0Var3.g("uAlphaScale", 1.0f);
            yf0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            kng.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            qg2Var = this;
            da9Var2 = da9Var;
        }
        GLES20.glDisable(i4);
        kng.d();
    }

    public final ck5 n() {
        HttpsURLConnection httpsURLConnection;
        yy6.z();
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
                return new ck5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final void o(is2 is2Var) {
        f96 f96Var;
        gz6 gz6Var = (gz6) ((WeakReference) this.d).get();
        if (gz6Var == null) {
            return;
        }
        P();
        do {
            hs2 hs2Var = (hs2) is2Var.c.poll();
            if (hs2Var == null) {
                is2Var.f = false;
                return;
            }
            AtomicReference atomicReference = new AtomicReference();
            t(is2Var.a);
            atomicReference.set(hs2Var.run());
            f96Var = (f96) atomicReference.get();
        } while (f96Var.isDone());
        f96Var.b(new jo1((Object) this, (Object) gz6Var, (Object) is2Var, (byte) 26), dp3.a);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final bl5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(jq7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        p35 p35Var = new p35();
        p35Var.a = locationRequest;
        return p35Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final cl5 onCreateLocationServicesAPI(Context context, yk5 yk5Var, final zk5 zk5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        cu cuVar = new cu(0);
        cu cuVar2 = new cu(0);
        Object obj = e35.d;
        jt5 jt5Var = dgg.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        op opVar = hf6.a;
        c7i.i(opVar, "Api must not be null");
        cl5 cl5Var = null;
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
        arrayList.add(new o35(yk5Var));
        arrayList2.add(new h35() { // from class: l35
            @Override // h35
            public final void onConnectionFailed(ks2 ks2Var) {
                df6 df6Var = (df6) zk5.this;
                if (df6Var.P) {
                    return;
                }
                df6Var.O = Boolean.FALSE;
                if (df6Var.H) {
                    df6Var.H = false;
                    df6Var.p();
                }
            }
        });
        boolean z2 = true;
        c7i.a("must call addApi() to add at least one API", !cuVar2.isEmpty());
        uia uiaVar = uia.a;
        op opVar2 = dgg.b;
        if (cuVar2.containsKey(opVar2)) {
            uiaVar = (uia) cuVar2.get(opVar2);
        }
        ee4 ee4Var = new ee4(hashSet, cuVar, packageName, name, uiaVar);
        Map map = (Map) ee4Var.d;
        cu cuVar3 = new cu(0);
        cu cuVar4 = new cu(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((au) cuVar2.keySet()).iterator();
        op opVar3 = null;
        while (true) {
            zt ztVar = (zt) it;
            if (!ztVar.hasNext()) {
                ee4 ee4Var2 = ee4Var;
                cu cuVar5 = cuVar3;
                cu cuVar6 = cuVar4;
                op opVar4 = opVar3;
                cl5 cl5Var2 = cl5Var;
                Looper looper = mainLooper;
                if (opVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = opVar4.c;
                    if (!equals) {
                        fce.b(tm6.p("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return cl5Var2;
                    }
                }
                cfg cfgVar = new cfg(context2, new ReentrantLock(), looper, ee4Var2, cuVar5, arrayList, arrayList2, cuVar6, cfg.f(cuVar6.values(), true), arrayList3);
                Set set = i35.a;
                synchronized (set) {
                    set.add(cfgVar);
                }
                ya3 ya3Var = new ya3((byte) 12, false);
                ya3Var.b = cfgVar;
                return ya3Var;
            }
            cl5 cl5Var3 = cl5Var;
            op opVar5 = (op) ztVar.next();
            Object obj2 = cuVar2.get(opVar5);
            boolean z3 = map.get(opVar5) != null ? z2 : z;
            cuVar3.put(opVar5, Boolean.valueOf(z3));
            cu cuVar7 = cuVar4;
            xgg xggVar = new xgg(opVar5, z3);
            arrayList3.add(xggVar);
            Map map2 = map;
            ee4 ee4Var3 = ee4Var;
            Looper looper2 = mainLooper;
            op opVar6 = opVar3;
            cu cuVar8 = cuVar3;
            cu cuVar9 = cuVar2;
            a35 a = opVar5.a.a(context2, looper2, ee4Var3, obj2, xggVar, xggVar);
            cuVar7.put(opVar5.b, a);
            a35 a35Var = a;
            a35Var.getClass();
            if (!(a35Var instanceof phg)) {
                cl5Var = cl5Var3;
                mainLooper = looper2;
                ee4Var = ee4Var3;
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
                    fce.b(tm6.r(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return cl5Var3;
                }
                mainLooper = looper2;
                ee4Var = ee4Var3;
                cuVar4 = cuVar7;
                opVar3 = opVar5;
                map = map2;
                cuVar3 = cuVar8;
                z = false;
                z2 = true;
                cl5Var = cl5Var3;
            }
            cuVar2 = cuVar9;
        }
    }

    public final void p(final ey6 ey6Var) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        if (is2Var != null) {
            final pi8 pi8Var = is2Var.g;
            is2Var.g = pi8.b;
            is2Var.c.add(new hs2(ey6Var, pi8Var) { // from class: gs2
                public final /* synthetic */ ey6 b;

                @Override // hs2
                public final f96 run() {
                    gz6 gz6Var = (gz6) ((WeakReference) qg2.this.d).get();
                    if (gz6Var != null) {
                        gz6Var.n(this.b);
                    }
                    return np5.b;
                }
            });
            if (is2Var.f) {
                return;
            }
            is2Var.f = true;
            o(is2Var);
        }
    }

    public final rk5 q(sk5 sk5Var) {
        InputStream inputStream;
        int i = sk5Var.c;
        InputStream inputStream2 = (y39) this.b;
        if (sk5Var.d) {
            kg4 kg4Var = (kg4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((k61) kg4Var.a).read(bArr, i2, i - i2);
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
        if (sk5Var.f) {
            throw new pk5("Frame encryption is not supported");
        }
        if (sk5Var.e) {
            i = sk5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new rk5(inputStream, sk5Var.b, i, (uk5) this.c, sk5Var);
    }

    public final fs3 r(pu6 pu6Var) {
        na3 na3Var;
        pu6Var.b.getClass();
        hu6 hu6Var = pu6Var.b.c;
        if (hu6Var == null) {
            return fs3.u;
        }
        synchronized (this.b) {
            if (!hu6Var.equals((hu6) this.c)) {
                this.c = hu6Var;
                this.d = j(hu6Var);
            }
            na3Var = (na3) this.d;
            na3Var.getClass();
        }
        return na3Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(al5 al5Var) {
        n35 n35Var = (n35) ((HashMap) this.d).remove(al5Var);
        if (n35Var != null) {
            mb4 mb4Var = (mb4) this.b;
            mb4Var.getClass();
            String simpleName = n35.class.getSimpleName();
            c7i.g(simpleName, "Listener type must not be empty");
            mb4Var.c(new g96(n35Var, simpleName), 2418).continueWith(ep3.c, kci.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(bl5 bl5Var, al5 al5Var) {
        n35 n35Var = (n35) ((HashMap) this.d).remove(al5Var);
        if (n35Var != null) {
            mb4 mb4Var = (mb4) this.b;
            mb4Var.getClass();
            String simpleName = n35.class.getSimpleName();
            c7i.g(simpleName, "Listener type must not be empty");
            mb4Var.c(new g96(n35Var, simpleName), 2418).continueWith(ep3.c, kci.f);
        }
        n35 n35Var2 = new n35(al5Var);
        ((HashMap) this.d).put(al5Var, n35Var2);
        ((mb4) this.b).j(((p35) bl5Var).a, n35Var2, Looper.getMainLooper());
    }

    public final xp5 s() {
        P();
        return xp5.q(((cu) this.b).values());
    }

    public final ey6 t(Object obj) {
        P();
        return (ey6) ((cu) this.b).get(obj);
    }

    public final String toString() {
        switch (this.a) {
            case 11:
                return ((ym3) this.b).a + ":" + ((String) this.c);
            case 24:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                y39 y39Var = (y39) this.b;
                sb.append(y39Var.b);
                sb.append(", ");
                sb.append(y39Var.f());
                sb.append(" left]");
                return sb.toString();
            case 27:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((wh2) this.d) + ')';
            default:
                return super.toString();
        }
    }

    public final ByteBuffer u() {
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

    public final Paint v(float f, int i) {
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

    public final vz0 w(ey6 ey6Var) {
        P();
        is2 is2Var = (is2) ((cu) this.c).get(ey6Var);
        if (is2Var != null) {
            return is2Var.b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean x() {
        tn5 tn5Var;
        if (((yu6) this.d).a("gcm.n.noui")) {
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
        String e = ((yu6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                tn5Var = new tn5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (tn5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                tn5Var.b = executorService.submit(new f65(tn5Var, taskCompletionSource, (byte) 15));
                tn5Var.c = taskCompletionSource.getTask();
            }
            yg2 a = sm2.a((FirebaseMessagingService) this.c, (yu6) this.d);
            wq7 wq7Var = (wq7) a.b;
            if (tn5Var != null) {
                try {
                    Task task = tn5Var.c;
                    c7i.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    wq7Var.g(bitmap);
                    qq7 qq7Var = new qq7();
                    qq7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    qq7Var.f = null;
                    qq7Var.g = true;
                    wq7Var.i(qq7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    tn5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    tn5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((wq7) a.b).b());
            return true;
        }
        tn5Var = null;
        if (tn5Var != null) {
        }
        yg2 a2 = sm2.a((FirebaseMessagingService) this.c, (yu6) this.d);
        wq7 wq7Var2 = (wq7) a2.b;
        if (tn5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((wq7) a2.b).b());
        return true;
    }

    public final boolean y() {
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

    public final void z(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    @Override // sr5
    public final void b() {
    }

    @Override // sr5
    public final void e() {
    }

    public /* synthetic */ qg2(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ qg2(byte b, boolean z) {
        this.a = b;
    }

    public qg2(InputStream inputStream, long j, int i, uk5 uk5Var) {
        this.a = (byte) 24;
        y39 y39Var = new y39(inputStream, j, i);
        this.b = y39Var;
        this.d = new kg4(y39Var);
        this.c = uk5Var;
    }

    public qg2(ContextThemeWrapper contextThemeWrapper, ol8 ol8Var, sc8 sc8Var) {
        this.a = (byte) 0;
        this.d = sc8Var;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(0, 0, null, contextThemeWrapper);
        this.b = actionBarPopupWindow$ActionBarPopupWindowLayout;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, R.drawable.msg_arrow_back, md6.M0(2131753710, null), false, null);
        c.setOnClickListener(new t80(ol8Var, (byte) 2));
        c.d(-328966, -328966);
        c.setSelectorColor(268435455);
        View c6Var = new c6(contextThemeWrapper, (byte) 9);
        c6Var.setMinimumWidth(pm.M(196.0f));
        c6Var.setBackgroundColor(-15198184);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c6Var);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) c6Var.getLayoutParams();
        if (md6.a0) {
            layoutParams.gravity = 5;
        }
        layoutParams.width = -1;
        layoutParams.height = pm.M(8.0f);
        c6Var.setLayoutParams(layoutParams);
        LinearLayout linearLayout = new LinearLayout(contextThemeWrapper);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(linearLayout);
    }

    public qg2(String str, HashMap hashMap) {
        this.a = (byte) 23;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public qg2(Context context) {
        this.a = (byte) 8;
        this.b = context;
        mb0 mb0Var = new mb0();
        mb0Var.b = kng.g();
        mb0Var.a = kng.g();
        mb0Var.e = kng.g();
        mb0Var.f = kng.g();
        mb0Var.c = kng.g();
        mb0Var.d = kng.g();
        mb0Var.g = kng.g();
        mb0Var.h = kng.g();
        mb0Var.i = kng.g();
        this.c = mb0Var;
    }

    public qg2(FirebaseMessagingService firebaseMessagingService, yu6 yu6Var, ExecutorService executorService) {
        this.a = (byte) 12;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = yu6Var;
    }

    public qg2(gz6 gz6Var) {
        this.a = (byte) 5;
        this.b = new cu(0);
        this.c = new cu(0);
        this.d = new WeakReference(gz6Var);
    }

    public qg2(k40[] k40VarArr) {
        this.a = (byte) 7;
        aja ajaVar = new aja();
        ajaVar.m = 0;
        ajaVar.o = 0;
        ajaVar.p = 0;
        byte[] bArr = ojf.b;
        ajaVar.n = bArr;
        ajaVar.q = bArr;
        pma pmaVar = new pma(false);
        k40[] k40VarArr2 = new k40[k40VarArr.length + 2];
        this.b = k40VarArr2;
        System.arraycopy(k40VarArr, 0, k40VarArr2, 0, k40VarArr.length);
        this.c = ajaVar;
        this.d = pmaVar;
        k40VarArr2[k40VarArr.length] = ajaVar;
        k40VarArr2[k40VarArr.length + 1] = pmaVar;
    }

    public qg2(Signature signature) {
        this.a = (byte) 14;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public qg2(Cipher cipher) {
        this.a = (byte) 14;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public qg2(Mac mac) {
        this.a = (byte) 14;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public qg2(bc3 bc3Var, yi8 yi8Var) {
        this.a = (byte) 10;
        this.d = bc3Var;
        this.b = new HashMap();
        this.c = yi8Var;
    }

    public qg2(x25 x25Var, yy6 yy6Var) {
        this.a = (byte) 19;
        this.d = x25Var;
        this.b = yy6Var;
    }

    public qg2(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 22;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
