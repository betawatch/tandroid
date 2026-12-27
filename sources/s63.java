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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s63 implements id9, ILocationServiceProvider, m26, x15, wn1, lp7 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public s63(lq4 lq4Var, mhe mheVar, jt7 jt7Var, boolean z) {
        tt7 tt7Var;
        int i;
        int i2;
        this.a = (byte) 28;
        this.d = lq4Var;
        this.b = new ArrayList();
        jt7 jt7Var2 = jt7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            tt7Var = tt7.n;
            if (jt7Var2 == null) {
                break;
            }
            int i5 = jt7Var2.c;
            int i6 = i3 + jt7Var2.d;
            jt7 jt7Var3 = jt7Var2.e;
            int i7 = i4;
            tt7 tt7Var2 = jt7Var2.a;
            boolean z2 = (tt7Var2 == tt7.h && jt7Var3 == null && i5 != 0) || !(jt7Var3 == null || i5 == jt7Var3.c);
            i = z2 ? 1 : i7;
            if (jt7Var3 == null || jt7Var3.a != tt7Var2 || z2) {
                ((ArrayList) this.b).add(0, new kt7(this, tt7Var2, jt7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z2) {
                ((ArrayList) this.b).add(0, new kt7(this, tt7Var, jt7Var2.b, jt7Var2.c, 0));
            }
            i4 = i;
            jt7Var2 = jt7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z3 = lq4Var.a;
        mb4 mb4Var = (mb4) lq4Var.d;
        if (z3) {
            kt7 kt7Var = (kt7) ((ArrayList) this.b).get(0);
            if (kt7Var != null && kt7Var.a != tt7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new kt7(this, tt7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((kt7) ((ArrayList) this.b).get(0)).a == tt7Var ? 1 : 0, new kt7(this, tt7.s, 0, 0, 0));
        }
        if (z) {
            this.c = mheVar;
            return;
        }
        int i9 = mheVar.a;
        int i10 = 26;
        int F = g09.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int t = t(mheVar);
        while (i9 < i10 && !fa4.d(t, mhe.c(i9), mb4Var)) {
            i9++;
        }
        while (i9 > i && fa4.d(t, mhe.c(i9 - 1), mb4Var)) {
            i9--;
        }
        this.c = mhe.c(i9);
    }

    public static cg3 j(p57 p57Var) {
        lq4 lq4Var = new lq4((byte) 5);
        lq4Var.d = null;
        Uri uri = p57Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = p57Var.f;
        lq4 lq4Var2 = new lq4();
        v2h.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        lq4Var2.b = lq4Var;
        lq4Var2.c = uri2;
        lq4Var2.a = z;
        lq4Var2.d = new HashMap();
        xce it = p57Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) lq4Var2.d)) {
                ((HashMap) lq4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = k81.a;
        jgg jggVar = new jgg();
        UUID uuid = p57Var.a;
        uuid.getClass();
        boolean z2 = p57Var.d;
        boolean z3 = p57Var.e;
        int[] f = lwg.f(p57Var.g);
        int length = f.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = f[i2];
            v2h.f(i3 == 2 || i3 == 1);
        }
        cg3 cg3Var = new cg3(uuid, lq4Var2, hashMap, z2, (int[]) f.clone(), z3, jggVar);
        byte[] bArr = p57Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        v2h.q(cg3Var.x.isEmpty());
        cg3Var.O = copyOf;
        return cg3Var;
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
            return cz6.n(str, "?", sb2);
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
            s63 s63Var = null;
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
                            s63Var = new s63((byte) 26, z2);
                            s63Var.c = new ArrayList();
                            s63Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && s63Var != null) {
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
                        if (strArr.length < 2 || s63Var == null) {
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
                            s63Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = an.I(an.k1((String) s63Var.b))) != null && I.length != 0) {
                                s63Var.b = new String(I, str4);
                            }
                            s63Var.b = ((String) s63Var.b).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) s63Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) s63Var.c).add(str5);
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
                lk4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) s63Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) s63Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(wm8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) s63Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(wm8.g().f((String) ((ArrayList) s63Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) s63Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) s63Var.b);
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
        q29 q29Var = ld0Var.c;
        adler32.update(allocate.putInt(r29.a(q29Var)).array());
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
                        xyg.a(ld0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((x8a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(r29.a(q29Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(dd0Var.a(q29Var, longValue, i));
            Set set = ((ed0) dd0Var.b.get(q29Var)).c;
            Long l = valueOf;
            if (set.contains(bba.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(bba.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(bba.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", r29.a(q29Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(dd0Var.a(q29Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = ld0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = xyg.c("JobInfoScheduler");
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
        ((ph3) this.d).c.E();
    }

    @Override // lp7
    public final void a() {
        ((ws1) this.b).c(false);
        ((e) this.c).presentFragment(new qx1((Bundle) this.d));
    }

    @Override // lp7
    public final void b() {
        ((ws1) this.b).c(false);
        ((e) this.c).presentFragment(new qx1((Bundle) this.d));
    }

    @Override // m26
    public final Uri c() {
        return (Uri) this.b;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(qv5 qv5Var, fy2 fy2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((gc5) qv5Var).a);
        zi4 zi4Var = (zi4) this.c;
        oq6 oq6Var = new oq6(arrayList, false, false);
        zi4Var.getClass();
        bmd b = cmd.b();
        b.a = new hde((Object) oq6Var, (byte) 9);
        b.d = (char) 2426;
        zi4Var.e(0, b.a()).addOnCompleteListener(new dc5(fy2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // m26
    public final Uri e() {
        return (Uri) this.d;
    }

    @Override // m26
    public final Object f() {
        return null;
    }

    @Override // x15
    public final void g(Throwable th) {
        eb7 eb7Var = (eb7) this.d;
        pu puVar = eb7Var.h;
        fb7 fb7Var = (fb7) this.b;
        eb7Var.i.remove(fb7Var);
    }

    @Override // jd9
    public final Object get() {
        Context context = (Context) ((yo4) this.b).b;
        b23 b23Var = (b23) ((yo4) this.c).b;
        era eraVar = (era) ((id9) this.d).get();
        context.getClass();
        b23Var.getClass();
        eraVar.getClass();
        return wr4.a(eraVar, new jc5(new z1((Object) eraVar, (byte) 4), (byte) 25), amg.a(b23Var), new vr4(context, (byte) 1));
    }

    @Override // m26
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(fy2 fy2Var) {
        zi4 zi4Var = (zi4) this.b;
        zi4Var.getClass();
        bmd b = cmd.b();
        b.a = nch.f;
        b.d = (char) 2414;
        zi4Var.e(0, b.a()).addOnCompleteListener(new dc5(fy2Var, (byte) 0));
    }

    public final void i() {
        fa7 fa7Var = (fa7) this.b;
        if (fa7Var != null) {
            int i = ((ob5) this.d).n.d;
            s97 s97Var = (s97) fa7Var.b;
            s97Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            s97Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        zp zpVar = nq6.a;
        zp zpVar2 = zi4.r;
        tb5 tb5Var = tb5.c;
        vp vpVar = wp.g;
        this.b = new zi4(context, zpVar2, vpVar, tb5Var);
        this.c = new zi4(context, zpVar2, vpVar, tb5Var);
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

    public final void m(up9 up9Var, n95 n95Var) {
        float[] fArr;
        s63 s63Var = this;
        up9 up9Var2 = up9Var;
        ic0 ic0Var = (ic0) s63Var.c;
        float[] fArr2 = (float[]) ic0Var.h;
        float[] fArr3 = (float[]) ic0Var.g;
        float[] fArr4 = (float[]) ic0Var.d;
        float[] fArr5 = (float[]) ic0Var.e;
        float[] fArr6 = (float[]) ic0Var.a;
        float[] fArr7 = (float[]) ic0Var.b;
        float[] fArr8 = (float[]) ic0Var.f;
        float[] fArr9 = (float[]) ic0Var.c;
        float[] fArr10 = (float[]) ic0Var.i;
        if (((yg0) s63Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                yg0 yg0Var = new yg0((Context) s63Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                s63Var.d = yg0Var;
                yg0Var.f("aFramePosition", qkf.r());
                ((yg0) s63Var.d).h("uTexTransformationMatrix", qkf.g());
            } catch (IOException e) {
                throw new lie(e);
            }
        }
        int i = n95Var.b;
        int i2 = n95Var.d;
        int i3 = n95Var.c;
        qkf.n(i, i3, i2);
        ic0Var.j = new x4b(i3, i2);
        qkf.f();
        yg0 yg0Var2 = (yg0) s63Var.d;
        yg0Var2.getClass();
        GLES20.glUseProgram(yg0Var2.a);
        qkf.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        qkf.d();
        int i5 = up9Var2.d - 1;
        while (i5 >= 0) {
            e95 e95Var = (e95) up9Var2.get(i5);
            yg0 yg0Var3 = (yg0) s63Var.d;
            yg0Var3.getClass();
            n95 n95Var2 = e95Var.a;
            int i6 = i4;
            yg0Var3.j(n95Var2.a, 0, "uTexSampler");
            x4b x4bVar = new x4b(n95Var2.c, n95Var2.d);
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
            Pair pair = ba8.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((x4b) ic0Var.j).getClass();
            float f = x4bVar.a;
            x4b x4bVar2 = (x4b) ic0Var.j;
            float f2 = x4bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / x4bVar2.a, f2 / x4bVar2.b, 1.0f);
            Pair pair2 = ba8.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = ba8.B;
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
            qkf.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            s63Var = this;
            up9Var2 = up9Var;
        }
        GLES20.glDisable(i4);
        qkf.d();
    }

    public final pu5 n() {
        HttpsURLConnection httpsURLConnection;
        fa7.w();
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
                return new pu5(responseCode, sb);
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
    public final qv5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(q28.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        gc5 gc5Var = new gc5();
        gc5Var.a = locationRequest;
        return gc5Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final rv5 onCreateLocationServicesAPI(Context context, nv5 nv5Var, final ov5 ov5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        pu puVar = new pu(0);
        pu puVar2 = new pu(0);
        Object obj = vb5.d;
        d46 d46Var = ycf.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        zp zpVar = nq6.a;
        t2h.i(zpVar, "Api must not be null");
        rv5 rv5Var = null;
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
        arrayList.add(new fc5(nv5Var));
        arrayList2.add(new yb5() { // from class: cc5
            @Override // yb5
            public final void onConnectionFailed(mx2 mx2Var) {
                jq6 jq6Var = (jq6) ov5.this;
                if (jq6Var.P) {
                    return;
                }
                jq6Var.O = Boolean.FALSE;
                if (jq6Var.H) {
                    jq6Var.H = false;
                    jq6Var.p();
                }
            }
        });
        boolean z2 = true;
        t2h.a("must call addApi() to add at least one API", !puVar2.isEmpty());
        o2b o2bVar = o2b.a;
        zp zpVar2 = ycf.b;
        if (puVar2.containsKey(zpVar2)) {
            o2bVar = (o2b) puVar2.get(zpVar2);
        }
        sl4 sl4Var = new sl4(hashSet, puVar, packageName, name, o2bVar);
        Map map = (Map) sl4Var.d;
        pu puVar3 = new pu(0);
        pu puVar4 = new pu(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nu) puVar2.keySet()).iterator();
        zp zpVar3 = null;
        while (true) {
            mu muVar = (mu) it;
            if (!muVar.hasNext()) {
                sl4 sl4Var2 = sl4Var;
                pu puVar5 = puVar3;
                pu puVar6 = puVar4;
                zp zpVar4 = zpVar3;
                rv5 rv5Var2 = rv5Var;
                Looper looper = mainLooper;
                if (zpVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = zpVar4.c;
                    if (!equals) {
                        ujd.b(cz6.n("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return rv5Var2;
                    }
                }
                xbf xbfVar = new xbf(context2, new ReentrantLock(), looper, sl4Var2, puVar5, arrayList, arrayList2, puVar6, xbf.g(puVar6.values(), true), arrayList3);
                Set set = zb5.a;
                synchronized (set) {
                    set.add(xbfVar);
                }
                gk3 gk3Var = new gk3((byte) 12, false);
                gk3Var.b = xbfVar;
                return gk3Var;
            }
            rv5 rv5Var3 = rv5Var;
            zp zpVar5 = (zp) muVar.next();
            Object obj2 = puVar2.get(zpVar5);
            boolean z3 = map.get(zpVar5) != null ? z2 : z;
            puVar3.put(zpVar5, Boolean.valueOf(z3));
            pu puVar7 = puVar4;
            tdf tdfVar = new tdf(zpVar5, z3);
            arrayList3.add(tdfVar);
            Map map2 = map;
            sl4 sl4Var3 = sl4Var;
            Looper looper2 = mainLooper;
            zp zpVar6 = zpVar3;
            pu puVar8 = puVar3;
            pu puVar9 = puVar2;
            rb5 a = zpVar5.a.a(context2, looper2, sl4Var3, obj2, tdfVar, tdfVar);
            puVar7.put(zpVar5.b, a);
            rb5 rb5Var = a;
            rb5Var.getClass();
            if (!(rb5Var instanceof oef)) {
                rv5Var = rv5Var3;
                mainLooper = looper2;
                sl4Var = sl4Var3;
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
                    ujd.b(cz6.p(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return rv5Var3;
                }
                mainLooper = looper2;
                sl4Var = sl4Var3;
                puVar4 = puVar7;
                zpVar3 = zpVar5;
                map = map2;
                puVar3 = puVar8;
                z = false;
                z2 = true;
                rv5Var = rv5Var3;
            }
            puVar2 = puVar9;
        }
    }

    @Override // x15
    public final void onSuccess(Object obj) {
        j97 j97Var = (j97) obj;
        List list = (List) ((eb7) this.d).i.remove((fb7) this.b);
        if (((eb7) this.d).j.i() || j97Var == null) {
            return;
        }
        fa7 fa7Var = ((eb7) this.d).g;
        l97 l97Var = (l97) this.c;
        fa7Var.f(l97Var.a, l97Var, j97Var.a, j97Var.b);
        ma7 ma7Var = ((eb7) this.d).j;
        l97 l97Var2 = (l97) this.c;
        if (!ma7Var.x || !ma7.j(l97Var2)) {
            ma7Var.e.getClass();
        }
        eb7 eb7Var = (eb7) this.d;
        c1 c1Var = eb7Var.m;
        l97 l97Var3 = (l97) this.c;
        long j = eb7Var.t;
        c1Var.removeMessages(1001, l97Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, l97Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((db7) it.next()).a((l97) this.c);
                } catch (RemoteException e) {
                    flf.h("MediaSessionLegacyStub", "Exception in " + ((l97) this.c), e);
                }
            }
        }
    }

    public final gv5 p(hv5 hv5Var) {
        InputStream inputStream;
        int i = hv5Var.c;
        InputStream inputStream2 = (cj9) this.b;
        if (hv5Var.d) {
            gk3 gk3Var = (gk3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((e81) gk3Var.b).read(bArr, i2, i - i2);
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
        if (hv5Var.f) {
            throw new ev5("Frame encryption is not supported");
        }
        if (hv5Var.e) {
            i = hv5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new gv5(inputStream, hv5Var.b, i, (jv5) this.c, hv5Var);
    }

    public final ey3 q(x57 x57Var) {
        cg3 cg3Var;
        x57Var.b.getClass();
        p57 p57Var = x57Var.b.c;
        if (p57Var == null) {
            return ey3.u;
        }
        synchronized (this.b) {
            if (!p57Var.equals((p57) this.c)) {
                this.c = p57Var;
                this.d = j(p57Var);
            }
            cg3Var = (cg3) this.d;
            cg3Var.getClass();
        }
        return cg3Var;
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
    public final synchronized void removeLocationUpdates(pv5 pv5Var) {
        ec5 ec5Var = (ec5) ((HashMap) this.d).remove(pv5Var);
        if (ec5Var != null) {
            zi4 zi4Var = (zi4) this.b;
            zi4Var.getClass();
            String simpleName = ec5.class.getSimpleName();
            t2h.g(simpleName, "Listener type must not be empty");
            zi4Var.c(new wk6(ec5Var, simpleName), 2418).continueWith(cv3.c, m9h.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(qv5 qv5Var, pv5 pv5Var) {
        ec5 ec5Var = (ec5) ((HashMap) this.d).remove(pv5Var);
        if (ec5Var != null) {
            zi4 zi4Var = (zi4) this.b;
            zi4Var.getClass();
            String simpleName = ec5.class.getSimpleName();
            t2h.g(simpleName, "Listener type must not be empty");
            zi4Var.c(new wk6(ec5Var, simpleName), 2418).continueWith(cv3.c, m9h.f);
        }
        ec5 ec5Var2 = new ec5(pv5Var);
        ((HashMap) this.d).put(pv5Var, ec5Var2);
        ((zi4) this.b).j(((gc5) qv5Var).a, ec5Var2, Looper.getMainLooper());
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

    public final int t(mhe mheVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            kt7 kt7Var = (kt7) obj;
            int i3 = kt7Var.d;
            tt7 tt7Var = kt7Var.a;
            int a = tt7Var.a(mheVar);
            int i4 = a + 4;
            int ordinal = tt7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += kt7Var.a() << 3;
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
                return ((xs3) this.b).a + ":" + ((String) this.c);
            case 16:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                cj9 cj9Var = (cj9) this.b;
                sb.append(cj9Var.b);
                sb.append(", ");
                sb.append(cj9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 19:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((qm2) this.d) + ')';
            case 28:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                kt7 kt7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    kt7 kt7Var2 = (kt7) obj;
                    if (kt7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(kt7Var2.toString());
                    kt7Var = kt7Var2;
                }
                return sb2.toString();
            case 29:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                si4 si4Var = (si4) this.c;
                String str = "";
                while (true) {
                    si4Var = (si4) si4Var.c;
                    if (si4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = si4Var.b;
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
        jy5 jy5Var;
        if (((jc5) this.d).Q0("gcm.n.noui")) {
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
        String V0 = ((jc5) this.d).V0("gcm.n.image");
        if (!TextUtils.isEmpty(V0)) {
            try {
                jy5Var = new jy5(new URL(V0));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + V0);
            }
            if (jy5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                jy5Var.b = executorService.submit(new xe5(jy5Var, taskCompletionSource, (byte) 15));
                jy5Var.c = taskCompletionSource.getTask();
            }
            ea7 a = pr2.a((FirebaseMessagingService) this.c, (jc5) this.d);
            d38 d38Var = (d38) a.b;
            if (jy5Var != null) {
                try {
                    Task task = jy5Var.c;
                    t2h.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    d38Var.g(bitmap);
                    x28 x28Var = new x28();
                    x28Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    x28Var.f = null;
                    x28Var.g = true;
                    d38Var.i(x28Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    jy5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    jy5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((d38) a.b).b());
            return true;
        }
        jy5Var = null;
        if (jy5Var != null) {
        }
        ea7 a2 = pr2.a((FirebaseMessagingService) this.c, (jc5) this.d);
        d38 d38Var2 = (d38) a2.b;
        if (jy5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((d38) a2.b).b());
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
            we5.n();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void z(gl glVar) {
        ew8 ew8Var = (ew8) ((HashMap) this.b).remove(glVar);
        ew8Var.getClass();
        oh3 oh3Var = (oh3) ((ph3) this.d).p.get(ew8Var);
        if (oh3Var != null) {
            synchronized (oh3Var) {
                oh3Var.d--;
            }
        }
    }

    @Override // m26
    public final void d() {
    }

    @Override // m26
    public final void h() {
    }

    public /* synthetic */ s63(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public s63(InputStream inputStream, long j, int i, jv5 jv5Var) {
        this.a = (byte) 16;
        cj9 cj9Var = new cj9(inputStream, j, i);
        this.b = cj9Var;
        this.d = new gk3((Object) cj9Var, (byte) 15);
        this.c = jv5Var;
    }

    public s63(String str, HashMap hashMap) {
        this.a = (byte) 15;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public s63(byte b) {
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
                this.d = qm2.a;
                break;
            default:
                this.b = new Object();
                break;
        }
    }

    public s63(Context context) {
        this.a = (byte) 2;
        this.b = context;
        ic0 ic0Var = new ic0();
        ic0Var.b = qkf.g();
        ic0Var.a = qkf.g();
        ic0Var.e = qkf.g();
        ic0Var.f = qkf.g();
        ic0Var.c = qkf.g();
        ic0Var.d = qkf.g();
        ic0Var.g = qkf.g();
        ic0Var.h = qkf.g();
        ic0Var.i = qkf.g();
        this.c = ic0Var;
    }

    public s63(FirebaseMessagingService firebaseMessagingService, jc5 jc5Var, ExecutorService executorService) {
        this.a = (byte) 6;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = jc5Var;
    }

    public s63(Runnable runnable) {
        this.a = (byte) 24;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public s63(String str) {
        this.a = (byte) 29;
        si4 si4Var = new si4((byte) 15, false);
        this.c = si4Var;
        this.d = si4Var;
        this.b = str;
    }

    public s63(f50[] f50VarArr) {
        this.a = (byte) 1;
        u2b u2bVar = new u2b();
        u2bVar.m = 0;
        u2bVar.o = 0;
        u2bVar.p = 0;
        byte[] bArr = ufe.b;
        u2bVar.n = bArr;
        u2bVar.q = bArr;
        l6b l6bVar = new l6b(false);
        f50[] f50VarArr2 = new f50[f50VarArr.length + 2];
        this.b = f50VarArr2;
        System.arraycopy(f50VarArr, 0, f50VarArr2, 0, f50VarArr.length);
        this.c = u2bVar;
        this.d = l6bVar;
        f50VarArr2[f50VarArr.length] = u2bVar;
        f50VarArr2[f50VarArr.length + 1] = l6bVar;
    }

    public s63(Signature signature) {
        this.a = (byte) 7;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public s63(Cipher cipher) {
        this.a = (byte) 7;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public s63(Mac mac) {
        this.a = (byte) 7;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ s63(byte b, boolean z) {
        this.a = b;
    }

    public s63(ng7 ng7Var, TextPaint textPaint, to0 to0Var) {
        this.a = (byte) 25;
        this.d = ng7Var;
        this.b = textPaint;
        this.c = to0Var;
    }

    public s63(ph3 ph3Var, ew8 ew8Var) {
        this.a = (byte) 4;
        this.d = ph3Var;
        this.b = new HashMap();
        this.c = ew8Var;
    }

    public s63(eb7 eb7Var, fb7 fb7Var, bb7 bb7Var, l97 l97Var) {
        this.a = (byte) 23;
        this.d = eb7Var;
        this.b = fb7Var;
        this.c = l97Var;
    }

    public s63(ob5 ob5Var, fa7 fa7Var) {
        this.a = (byte) 11;
        this.d = ob5Var;
        this.b = fa7Var;
    }

    public s63(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 14;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
