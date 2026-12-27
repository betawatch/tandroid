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
import android.os.Bundle;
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
import java.io.StringReader;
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
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class t63 implements ie9, ILocationServiceProvider, o26, y15, xn1, zp7 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public t63(mq4 mq4Var, bje bjeVar, xt7 xt7Var, boolean z) {
        hu7 hu7Var;
        int i;
        int i2;
        this.a = (byte) 28;
        this.d = mq4Var;
        this.b = new ArrayList();
        xt7 xt7Var2 = xt7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            hu7Var = hu7.n;
            if (xt7Var2 == null) {
                break;
            }
            int i5 = xt7Var2.c;
            int i6 = i3 + xt7Var2.d;
            xt7 xt7Var3 = xt7Var2.e;
            int i7 = i4;
            hu7 hu7Var2 = xt7Var2.a;
            boolean z2 = (hu7Var2 == hu7.h && xt7Var3 == null && i5 != 0) || !(xt7Var3 == null || i5 == xt7Var3.c);
            i = z2 ? 1 : i7;
            if (xt7Var3 == null || xt7Var3.a != hu7Var2 || z2) {
                ((ArrayList) this.b).add(0, new yt7(this, hu7Var2, xt7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z2) {
                ((ArrayList) this.b).add(0, new yt7(this, hu7Var, xt7Var2.b, xt7Var2.c, 0));
            }
            i4 = i;
            xt7Var2 = xt7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z3 = mq4Var.a;
        nb4 nb4Var = (nb4) mq4Var.d;
        if (z3) {
            yt7 yt7Var = (yt7) ((ArrayList) this.b).get(0);
            if (yt7Var != null && yt7Var.a != hu7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new yt7(this, hu7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((yt7) ((ArrayList) this.b).get(0)).a == hu7Var ? 1 : 0, new yt7(this, hu7.s, 0, 0, 0));
        }
        if (z) {
            this.c = bjeVar;
            return;
        }
        int i9 = bjeVar.a;
        int i10 = 26;
        int F = g19.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int t = t(bjeVar);
        while (i9 < i10 && !ga4.d(t, bje.c(i9), nb4Var)) {
            i9++;
        }
        while (i9 > i && ga4.d(t, bje.c(i9 - 1), nb4Var)) {
            i9--;
        }
        this.c = bje.c(i9);
    }

    public static dg3 j(d67 d67Var) {
        mq4 mq4Var = new mq4((byte) 5);
        mq4Var.d = null;
        Uri uri = d67Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = d67Var.f;
        mq4 mq4Var2 = new mq4();
        i4h.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        mq4Var2.b = mq4Var;
        mq4Var2.c = uri2;
        mq4Var2.a = z;
        mq4Var2.d = new HashMap();
        jee it = d67Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) mq4Var2.d)) {
                ((HashMap) mq4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = l81.a;
        yhg yhgVar = new yhg();
        UUID uuid = d67Var.a;
        uuid.getClass();
        boolean z2 = d67Var.d;
        boolean z3 = d67Var.e;
        int[] f = wxg.f(d67Var.g);
        int length = f.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = f[i2];
            i4h.f(i3 == 2 || i3 == 1);
        }
        dg3 dg3Var = new dg3(uuid, mq4Var2, hashMap, z2, (int[]) f.clone(), z3, yhgVar);
        byte[] bArr = d67Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        i4h.q(dg3Var.x.isEmpty());
        dg3Var.O = copyOf;
        return dg3Var;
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
            return qz6.n(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder y(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            t63 t63Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                if (!readLine.startsWith("PHOTO")) {
                    z3 = z3;
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            t63Var = new t63((byte) 26, z2);
                            t63Var.c = new ArrayList();
                            t63Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && t63Var != null) {
                                z3 = true;
                            }
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(z2 ? 1 : 0, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        String[] strArr = indexOf >= 0 ? new String[]{readLine.substring(z2 ? 1 : 0, indexOf), readLine.substring(indexOf + 1).trim()} : new String[]{readLine.trim()};
                        if (strArr.length < 2 || t63Var == null) {
                            z = z2 ? 1 : 0;
                        } else if (strArr[z2 ? 1 : 0].startsWith("ORG")) {
                            String[] split = strArr[z2 ? 1 : 0].split(";");
                            int length = split.length;
                            int i = z2 ? 1 : 0;
                            String str3 = null;
                            String str4 = null;
                            ?? r2 = z2;
                            while (i < length) {
                                String[] split2 = split[i].split("=");
                                sb = null;
                                try {
                                    if (split2.length != 2) {
                                        c = r2;
                                    } else {
                                        c = r2;
                                        if (split2[r2].equals("CHARSET")) {
                                            str4 = split2[1];
                                        } else if (split2[c].equals("ENCODING")) {
                                            str3 = split2[1];
                                        }
                                    }
                                    i++;
                                    r2 = c;
                                } catch (Throwable unused) {
                                    return sb;
                                }
                            }
                            z = r2;
                            t63Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = an.I(an.k1((String) t63Var.b))) != null && I.length != 0) {
                                t63Var.b = new String(I, str4);
                            }
                            t63Var.b = ((String) t63Var.b).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) t63Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) t63Var.c).add(str5);
                                        z = r17;
                                    }
                                }
                            }
                        }
                        z2 = z;
                    }
                }
                return sb;
            }
            int i2 = z2 ? 1 : 0;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) t63Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) t63Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(wn8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) t63Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(wn8.g().f((String) ((ArrayList) t63Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) t63Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) t63Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public final void A(ld0 ld0Var, int i, boolean z) {
        char c;
        dd0 dd0Var = (dd0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = ld0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        q39 q39Var = ld0Var.c;
        adler32.update(allocate.putInt(r39.a(q39Var)).array());
        byte[] bArr = ld0Var.b;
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
                        l0h.a(ld0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((w9a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(r39.a(q39Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(dd0Var.a(q39Var, longValue, i));
            Set set = ((ed0) dd0Var.b.get(q39Var)).c;
            Long l = valueOf;
            if (set.contains(aca.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(aca.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(aca.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", r39.a(q39Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(dd0Var.a(q39Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = ld0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = l0h.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void B() {
        ((qh3) this.d).c.E();
    }

    @Override // zp7
    public final void a() {
        ((xs1) this.b).c(false);
        ((e) this.c).presentFragment(new rx1((Bundle) this.d));
    }

    @Override // zp7
    public final void b() {
        ((xs1) this.b).c(false);
        ((e) this.c).presentFragment(new rx1((Bundle) this.d));
    }

    @Override // o26
    public final Uri c() {
        return (Uri) this.b;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(sv5 sv5Var, gy2 gy2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((hc5) sv5Var).a);
        aj4 aj4Var = (aj4) this.c;
        qq6 qq6Var = new qq6(arrayList, false, false);
        aj4Var.getClass();
        knd b = lnd.b();
        b.a = new tee((Object) qq6Var, (byte) 9);
        b.d = (char) 2426;
        aj4Var.e(0, b.a()).addOnCompleteListener(new ec5(gy2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // o26
    public final Uri e() {
        return (Uri) this.d;
    }

    @Override // o26
    public final Object f() {
        return null;
    }

    @Override // y15
    public final void g(Throwable th) {
        sb7 sb7Var = (sb7) this.d;
        pu puVar = sb7Var.h;
        tb7 tb7Var = (tb7) this.b;
        sb7Var.i.remove(tb7Var);
    }

    @Override // je9
    public final Object get() {
        Context context = (Context) ((zo4) this.b).b;
        c23 c23Var = (c23) ((zo4) this.c).b;
        dsa dsaVar = (dsa) ((ie9) this.d).get();
        context.getClass();
        c23Var.getClass();
        dsaVar.getClass();
        return xr4.a(dsaVar, new kc5(new z1((Object) dsaVar, (byte) 4), (byte) 25), fng.a(c23Var), new wr4(context, (byte) 1));
    }

    @Override // o26
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(gy2 gy2Var) {
        aj4 aj4Var = (aj4) this.b;
        aj4Var.getClass();
        knd b = lnd.b();
        b.a = ceh.f;
        b.d = (char) 2414;
        aj4Var.e(0, b.a()).addOnCompleteListener(new ec5(gy2Var, (byte) 0));
    }

    public final void i() {
        ta7 ta7Var = (ta7) this.b;
        if (ta7Var != null) {
            int i = ((pb5) this.d).n.d;
            ga7 ga7Var = (ga7) ta7Var.b;
            ga7Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            ga7Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        zp zpVar = pq6.a;
        zp zpVar2 = aj4.r;
        ub5 ub5Var = ub5.c;
        vp vpVar = wp.g;
        this.b = new aj4(context, zpVar2, vpVar, ub5Var);
        this.c = new aj4(context, zpVar2, vpVar, ub5Var);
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

    public final void m(tq9 tq9Var, o95 o95Var) {
        float[] fArr;
        t63 t63Var = this;
        tq9 tq9Var2 = tq9Var;
        ic0 ic0Var = (ic0) t63Var.c;
        float[] fArr2 = (float[]) ic0Var.h;
        float[] fArr3 = (float[]) ic0Var.g;
        float[] fArr4 = (float[]) ic0Var.d;
        float[] fArr5 = (float[]) ic0Var.e;
        float[] fArr6 = (float[]) ic0Var.a;
        float[] fArr7 = (float[]) ic0Var.b;
        float[] fArr8 = (float[]) ic0Var.f;
        float[] fArr9 = (float[]) ic0Var.c;
        float[] fArr10 = (float[]) ic0Var.i;
        if (((yg0) t63Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                yg0 yg0Var = new yg0((Context) t63Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                t63Var.d = yg0Var;
                yg0Var.f("aFramePosition", ylf.r());
                ((yg0) t63Var.d).h("uTexTransformationMatrix", ylf.g());
            } catch (IOException e) {
                throw new ake(e);
            }
        }
        int i = o95Var.b;
        int i2 = o95Var.d;
        int i3 = o95Var.c;
        ylf.n(i, i3, i2);
        ic0Var.j = new w5b(i3, i2);
        ylf.f();
        yg0 yg0Var2 = (yg0) t63Var.d;
        yg0Var2.getClass();
        GLES20.glUseProgram(yg0Var2.a);
        ylf.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        ylf.d();
        int i5 = tq9Var2.d - 1;
        while (i5 >= 0) {
            f95 f95Var = (f95) tq9Var2.get(i5);
            yg0 yg0Var3 = (yg0) t63Var.d;
            yg0Var3.getClass();
            o95 o95Var2 = f95Var.a;
            int i6 = i4;
            yg0Var3.j(o95Var2.a, 0, "uTexSampler");
            w5b w5bVar = new w5b(o95Var2.c, o95Var2.d);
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
            Pair pair = za8.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((w5b) ic0Var.j).getClass();
            float f = w5bVar.a;
            w5b w5bVar2 = (w5b) ic0Var.j;
            float f2 = w5bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / w5bVar2.a, f2 / w5bVar2.b, 1.0f);
            Pair pair2 = za8.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = za8.B;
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
            yg0Var3.h("uTransformationMatrix", fArr11);
            yg0Var3.g("uAlphaScale", 1.0f);
            yg0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            ylf.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            t63Var = this;
            tq9Var2 = tq9Var;
        }
        GLES20.glDisable(i4);
        ylf.d();
    }

    public final ru5 n() {
        HttpsURLConnection httpsURLConnection;
        ta7.w();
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
                return new ru5(responseCode, sb);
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
    public final sv5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(e38.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        hc5 hc5Var = new hc5();
        hc5Var.a = locationRequest;
        return hc5Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final tv5 onCreateLocationServicesAPI(Context context, pv5 pv5Var, final qv5 qv5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        pu puVar = new pu(0);
        pu puVar2 = new pu(0);
        Object obj = wb5.d;
        f46 f46Var = nef.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zp zpVar = pq6.a;
        g4h.i(zpVar, "Api must not be null");
        tv5 tv5Var = null;
        puVar2.put(zpVar, null);
        switch (zpVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new gc5(pv5Var));
        arrayList2.add(new zb5() { // from class: dc5
            @Override // zb5
            public final void onConnectionFailed(nx2 nx2Var) {
                lq6 lq6Var = (lq6) qv5.this;
                if (lq6Var.P) {
                    return;
                }
                lq6Var.O = Boolean.FALSE;
                if (lq6Var.H) {
                    lq6Var.H = false;
                    lq6Var.p();
                }
            }
        });
        boolean z2 = true;
        g4h.a("must call addApi() to add at least one API", !puVar2.isEmpty());
        n3b n3bVar = n3b.a;
        zp zpVar2 = nef.b;
        if (puVar2.containsKey(zpVar2)) {
            n3bVar = (n3b) puVar2.get(zpVar2);
        }
        tl4 tl4Var = new tl4(hashSet, puVar, packageName, name, n3bVar);
        Map map = (Map) tl4Var.d;
        pu puVar3 = new pu(0);
        pu puVar4 = new pu(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nu) puVar2.keySet()).iterator();
        zp zpVar3 = null;
        while (true) {
            mu muVar = (mu) it;
            if (!muVar.hasNext()) {
                tl4 tl4Var2 = tl4Var;
                pu puVar5 = puVar3;
                pu puVar6 = puVar4;
                zp zpVar4 = zpVar3;
                tv5 tv5Var2 = tv5Var;
                Looper looper = mainLooper;
                if (zpVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = zpVar4.c;
                    if (!equals) {
                        dld.b(qz6.n("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return tv5Var2;
                    }
                }
                mdf mdfVar = new mdf(context2, new ReentrantLock(), looper, tl4Var2, puVar5, arrayList, arrayList2, puVar6, mdf.g(puVar6.values(), true), arrayList3);
                Set set = ac5.a;
                synchronized (set) {
                    set.add(mdfVar);
                }
                hk3 hk3Var = new hk3((byte) 12, false);
                hk3Var.b = mdfVar;
                return hk3Var;
            }
            tv5 tv5Var3 = tv5Var;
            zp zpVar5 = (zp) muVar.next();
            Object obj2 = puVar2.get(zpVar5);
            boolean z3 = map.get(zpVar5) != null ? z2 : z;
            puVar3.put(zpVar5, Boolean.valueOf(z3));
            pu puVar7 = puVar4;
            iff iffVar = new iff(zpVar5, z3);
            arrayList3.add(iffVar);
            Map map2 = map;
            tl4 tl4Var3 = tl4Var;
            Looper looper2 = mainLooper;
            zp zpVar6 = zpVar3;
            pu puVar8 = puVar3;
            pu puVar9 = puVar2;
            sb5 a = zpVar5.a.a(context2, looper2, tl4Var3, obj2, iffVar, iffVar);
            puVar7.put(zpVar5.b, a);
            sb5 sb5Var = a;
            sb5Var.getClass();
            if (!(sb5Var instanceof dgf)) {
                tv5Var = tv5Var3;
                mainLooper = looper2;
                tl4Var = tl4Var3;
                puVar4 = puVar7;
                zpVar3 = zpVar6;
                map = map2;
                puVar3 = puVar8;
                z = false;
                z2 = true;
            } else {
                if (zpVar6 != null) {
                    String str2 = zpVar5.c;
                    String str3 = zpVar6.c;
                    dld.b(qz6.p(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return tv5Var3;
                }
                mainLooper = looper2;
                tl4Var = tl4Var3;
                puVar4 = puVar7;
                zpVar3 = zpVar5;
                map = map2;
                puVar3 = puVar8;
                z = false;
                z2 = true;
                tv5Var = tv5Var3;
            }
            puVar2 = puVar9;
        }
    }

    @Override // y15
    public final void onSuccess(Object obj) {
        x97 x97Var = (x97) obj;
        List list = (List) ((sb7) this.d).i.remove((tb7) this.b);
        if (((sb7) this.d).j.i() || x97Var == null) {
            return;
        }
        ta7 ta7Var = ((sb7) this.d).g;
        z97 z97Var = (z97) this.c;
        ta7Var.f(z97Var.a, z97Var, x97Var.a, x97Var.b);
        ab7 ab7Var = ((sb7) this.d).j;
        z97 z97Var2 = (z97) this.c;
        if (!ab7Var.x || !ab7.j(z97Var2)) {
            ab7Var.e.getClass();
        }
        sb7 sb7Var = (sb7) this.d;
        c1 c1Var = sb7Var.m;
        z97 z97Var3 = (z97) this.c;
        long j = sb7Var.t;
        c1Var.removeMessages(1001, z97Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, z97Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((rb7) it.next()).a((z97) this.c);
                } catch (RemoteException e) {
                    rmf.h("MediaSessionLegacyStub", "Exception in " + ((z97) this.c), e);
                }
            }
        }
    }

    public final iv5 p(jv5 jv5Var) {
        InputStream inputStream;
        int i = jv5Var.c;
        InputStream inputStream2 = (ck9) this.b;
        if (jv5Var.d) {
            hk3 hk3Var = (hk3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((f81) hk3Var.b).read(bArr, i2, i - i2);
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
        if (jv5Var.f) {
            throw new gv5("Frame encryption is not supported");
        }
        if (jv5Var.e) {
            i = jv5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new iv5(inputStream, jv5Var.b, i, (lv5) this.c, jv5Var);
    }

    public final fy3 q(l67 l67Var) {
        dg3 dg3Var;
        l67Var.b.getClass();
        d67 d67Var = l67Var.b.c;
        if (d67Var == null) {
            return fy3.u;
        }
        synchronized (this.b) {
            if (!d67Var.equals((d67) this.c)) {
                this.c = d67Var;
                this.d = j(d67Var);
            }
            dg3Var = (dg3) this.d;
            dg3Var.getClass();
        }
        return dg3Var;
    }

    public final ByteBuffer r() {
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

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(rv5 rv5Var) {
        fc5 fc5Var = (fc5) ((HashMap) this.d).remove(rv5Var);
        if (fc5Var != null) {
            aj4 aj4Var = (aj4) this.b;
            aj4Var.getClass();
            String simpleName = fc5.class.getSimpleName();
            g4h.g(simpleName, "Listener type must not be empty");
            aj4Var.c(new yk6(fc5Var, simpleName), 2418).continueWith(dv3.c, bbh.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(sv5 sv5Var, rv5 rv5Var) {
        fc5 fc5Var = (fc5) ((HashMap) this.d).remove(rv5Var);
        if (fc5Var != null) {
            aj4 aj4Var = (aj4) this.b;
            aj4Var.getClass();
            String simpleName = fc5.class.getSimpleName();
            g4h.g(simpleName, "Listener type must not be empty");
            aj4Var.c(new yk6(fc5Var, simpleName), 2418).continueWith(dv3.c, bbh.f);
        }
        fc5 fc5Var2 = new fc5(rv5Var);
        ((HashMap) this.d).put(rv5Var, fc5Var2);
        ((aj4) this.b).j(((hc5) sv5Var).a, fc5Var2, Looper.getMainLooper());
    }

    public final Paint s(float f, int i) {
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

    public final int t(bje bjeVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            yt7 yt7Var = (yt7) obj;
            int i3 = yt7Var.d;
            hu7 hu7Var = yt7Var.a;
            int a = hu7Var.a(bjeVar);
            int i4 = a + 4;
            int ordinal = hu7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += yt7Var.a() << 3;
                } else if (ordinal == 5) {
                    i4 = a + 12;
                } else if (ordinal == 6) {
                    i4 += i3 * 13;
                }
            } else {
                int i5 = ((i3 / 3) * 10) + i4;
                int i6 = i3 % 3;
                i4 = i5 + (i6 != 1 ? i6 == 2 ? 7 : 0 : 4);
            }
            i += i4;
        }
        return i;
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 5:
                return ((ys3) this.b).a + ":" + ((String) this.c);
            case 16:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ck9 ck9Var = (ck9) this.b;
                sb.append(ck9Var.b);
                sb.append(", ");
                sb.append(ck9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 19:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((rm2) this.d) + ')';
            case 28:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                yt7 yt7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yt7 yt7Var2 = (yt7) obj;
                    if (yt7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(yt7Var2.toString());
                    yt7Var = yt7Var2;
                }
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                ti4 ti4Var = (ti4) this.c;
                String str = "";
                while (true) {
                    ti4Var = (ti4) ti4Var.c;
                    if (ti4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = ti4Var.b;
                    sb3.append(str);
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb3.append(obj2);
                    } else {
                        String deepToString = Arrays.deepToString(new Object[]{obj2});
                        sb3.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                    }
                    str = ", ";
                }
                break;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u() {
        ly5 ly5Var;
        if (((kc5) this.d).Q0("gcm.n.noui")) {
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
        String U0 = ((kc5) this.d).U0("gcm.n.image");
        if (!TextUtils.isEmpty(U0)) {
            try {
                ly5Var = new ly5(new URL(U0));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + U0);
            }
            if (ly5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ly5Var.b = executorService.submit(new xe5(ly5Var, taskCompletionSource, (byte) 15));
                ly5Var.c = taskCompletionSource.getTask();
            }
            sa7 a = qr2.a((FirebaseMessagingService) this.c, (kc5) this.d);
            r38 r38Var = (r38) a.b;
            if (ly5Var != null) {
                try {
                    Task task = ly5Var.c;
                    g4h.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    r38Var.g(bitmap);
                    l38 l38Var = new l38();
                    l38Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    l38Var.f = null;
                    l38Var.g = true;
                    r38Var.i(l38Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ly5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ly5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((r38) a.b).b());
            return true;
        }
        ly5Var = null;
        if (ly5Var != null) {
        }
        sa7 a2 = qr2.a((FirebaseMessagingService) this.c, (kc5) this.d);
        r38 r38Var2 = (r38) a2.b;
        if (ly5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((r38) a2.b).b());
        return true;
    }

    public final boolean v() {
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

    public final void w(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String x() {
        if (!v()) {
            ye5.p();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void z(gl glVar) {
        ex8 ex8Var = (ex8) ((HashMap) this.b).remove(glVar);
        ex8Var.getClass();
        ph3 ph3Var = (ph3) ((qh3) this.d).p.get(ex8Var);
        if (ph3Var != null) {
            synchronized (ph3Var) {
                ph3Var.d--;
            }
        }
    }

    @Override // o26
    public final void d() {
    }

    @Override // o26
    public final void h() {
    }

    public /* synthetic */ t63(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public t63(InputStream inputStream, long j, int i, lv5 lv5Var) {
        this.a = (byte) 16;
        ck9 ck9Var = new ck9(inputStream, j, i);
        this.b = ck9Var;
        this.d = new hk3((Object) ck9Var, (byte) 15);
        this.c = lv5Var;
    }

    public t63(String str, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public t63(byte b) {
        this.a = b;
        switch (b) {
            case 9:
                this.b = new jf0();
                this.c = null;
                this.d = null;
                break;
            case 12:
                this.d = new HashMap();
                break;
            case 13:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 19:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = rm2.a;
                break;
            default:
                this.b = new Object();
                break;
        }
    }

    public t63(Context context) {
        this.a = (byte) 2;
        this.b = context;
        ic0 ic0Var = new ic0();
        ic0Var.b = ylf.g();
        ic0Var.a = ylf.g();
        ic0Var.e = ylf.g();
        ic0Var.f = ylf.g();
        ic0Var.c = ylf.g();
        ic0Var.d = ylf.g();
        ic0Var.g = ylf.g();
        ic0Var.h = ylf.g();
        ic0Var.i = ylf.g();
        this.c = ic0Var;
    }

    public t63(FirebaseMessagingService firebaseMessagingService, kc5 kc5Var, ExecutorService executorService) {
        this.a = (byte) 6;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = kc5Var;
    }

    public t63(Runnable runnable) {
        this.a = (byte) 24;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public t63(String str) {
        this.a = (byte) 29;
        ti4 ti4Var = new ti4((byte) 15, false);
        this.c = ti4Var;
        this.d = ti4Var;
        this.b = str;
    }

    public t63(f50[] f50VarArr) {
        this.a = (byte) 1;
        t3b t3bVar = new t3b();
        t3bVar.m = 0;
        t3bVar.o = 0;
        t3bVar.p = 0;
        byte[] bArr = ghe.b;
        t3bVar.n = bArr;
        t3bVar.q = bArr;
        k7b k7bVar = new k7b(false);
        f50[] f50VarArr2 = new f50[f50VarArr.length + 2];
        this.b = f50VarArr2;
        System.arraycopy(f50VarArr, 0, f50VarArr2, 0, f50VarArr.length);
        this.c = t3bVar;
        this.d = k7bVar;
        f50VarArr2[f50VarArr.length] = t3bVar;
        f50VarArr2[f50VarArr.length + 1] = k7bVar;
    }

    public t63(Signature signature) {
        this.a = (byte) 7;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public t63(Cipher cipher) {
        this.a = (byte) 7;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public t63(Mac mac) {
        this.a = (byte) 7;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ t63(byte b, boolean z) {
        this.a = b;
    }

    public t63(bh7 bh7Var, TextPaint textPaint, to0 to0Var) {
        this.a = (byte) 25;
        this.d = bh7Var;
        this.b = textPaint;
        this.c = to0Var;
    }

    public t63(qh3 qh3Var, ex8 ex8Var) {
        this.a = (byte) 4;
        this.d = qh3Var;
        this.b = new HashMap();
        this.c = ex8Var;
    }

    public t63(sb7 sb7Var, tb7 tb7Var, pb7 pb7Var, z97 z97Var) {
        this.a = (byte) 23;
        this.d = sb7Var;
        this.b = tb7Var;
        this.c = z97Var;
    }

    public t63(pb5 pb5Var, ta7 ta7Var) {
        this.a = (byte) 11;
        this.d = pb5Var;
        this.b = ta7Var;
    }

    public t63(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 14;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
