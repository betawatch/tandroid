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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class re3 implements tc9, ILocationServiceProvider, p16, z05, fn1, to7, afa {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public re3(pp4 pp4Var, jxc jxcVar, ps7 ps7Var) {
        zs7 zs7Var;
        int i;
        int i2 = 27;
        this.a = (byte) 27;
        this.d = pp4Var;
        this.b = new ArrayList();
        ps7 ps7Var2 = ps7Var;
        int i3 = 0;
        boolean z = false;
        while (true) {
            zs7Var = zs7.n;
            if (ps7Var2 == null) {
                break;
            }
            int i4 = ps7Var2.c;
            int i5 = i3 + ps7Var2.d;
            ps7 ps7Var3 = ps7Var2.e;
            boolean z2 = z;
            zs7 zs7Var2 = ps7Var2.a;
            boolean z3 = (zs7Var2 == zs7.h && ps7Var3 == null && i4 != 0) || !(ps7Var3 == null || i4 == ps7Var3.c);
            boolean z4 = z3 ? true : z2;
            if (ps7Var3 == null || ps7Var3.a != zs7Var2 || z3) {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var2, ps7Var2.b, i4, i5));
                i = 0;
            } else {
                i = i5;
            }
            if (z3) {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var, ps7Var2.b, ps7Var2.c, 0));
            }
            z = z4;
            ps7Var2 = ps7Var3;
            i3 = i;
        }
        boolean z5 = z;
        boolean z6 = pp4Var.a;
        ma4 ma4Var = (ma4) pp4Var.d;
        if (z6) {
            qs7 qs7Var = (qs7) ((ArrayList) this.b).get(0);
            if (qs7Var != null && qs7Var.a != zs7Var && z5) {
                ((ArrayList) this.b).add(0, new qs7(this, zs7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((qs7) ((ArrayList) this.b).get(0)).a == zs7Var ? 1 : 0, new qs7(this, zs7.s, 0, 0, 0));
        }
        int i6 = jxcVar.a;
        int i7 = 26;
        int F = wz8.F(i6 <= 9 ? 1 : i6 <= 26 ? 2 : 3);
        if (F == 0) {
            i7 = 9;
            i2 = 1;
        } else if (F != 1) {
            i7 = 40;
        } else {
            i2 = 10;
        }
        int v = v(jxcVar);
        while (i6 < i7 && !f94.d(v, jxc.c(i6), ma4Var)) {
            i6++;
        }
        while (i6 > i2 && f94.d(v, jxc.c(i6 - 1), ma4Var)) {
            i6--;
        }
        this.c = jxc.c(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder A(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            re3 re3Var = null;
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
                            re3Var = new re3((byte) 25, z2);
                            re3Var.c = new ArrayList();
                            re3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && re3Var != null) {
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
                        if (strArr.length < 2 || re3Var == null) {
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
                            re3Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = cm.I(cm.j1((String) re3Var.b))) != null && I.length != 0) {
                                re3Var.b = new String(I, str4);
                            }
                            re3Var.b = ((String) re3Var.b).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) re3Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) re3Var.c).add(str5);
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
                pj4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) re3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) re3Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(om8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) re3Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(om8.g().f((String) ((ArrayList) re3Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) re3Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) re3Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static hf3 l(y47 y47Var) {
        pp4 pp4Var = new pp4((byte) 5);
        pp4Var.d = null;
        Uri uri = y47Var.b;
        String uri2 = uri == null ? null : uri.toString();
        boolean z = y47Var.f;
        pp4 pp4Var2 = new pp4();
        nif.f((z && TextUtils.isEmpty(uri2)) ? false : true);
        pp4Var2.b = pp4Var;
        pp4Var2.c = uri2;
        pp4Var2.a = z;
        pp4Var2.d = new HashMap();
        xsc it = y47Var.c.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            synchronized (((HashMap) pp4Var2.d)) {
                ((HashMap) pp4Var2.d).put(str, str2);
            }
        }
        HashMap hashMap = new HashMap();
        int i = r71.a;
        ewe eweVar = new ewe();
        UUID uuid = y47Var.a;
        uuid.getClass();
        boolean z2 = y47Var.d;
        boolean z3 = y47Var.e;
        int[] f = bcf.f(y47Var.g);
        int length = f.length;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = f[i2];
            nif.f(i3 == 2 || i3 == 1);
        }
        hf3 hf3Var = new hf3(uuid, pp4Var2, hashMap, z2, (int[]) f.clone(), z3, eweVar);
        byte[] bArr = y47Var.h;
        byte[] copyOf = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        nif.q(hf3Var.x.isEmpty());
        hf3Var.O = copyOf;
        return hf3Var;
    }

    public static String m(String str, HashMap hashMap) {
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
            return ny6.m(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void B(ik ikVar) {
        wv8 wv8Var = (wv8) ((HashMap) this.b).remove(ikVar);
        wv8Var.getClass();
        tg3 tg3Var = (tg3) ((ug3) this.d).p.get(wv8Var);
        if (tg3Var != null) {
            synchronized (tg3Var) {
                tg3Var.d--;
            }
        }
    }

    public final void C(nc0 nc0Var, int i, boolean z) {
        char c;
        fc0 fc0Var = (fc0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = nc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        i29 i29Var = nc0Var.c;
        adler32.update(allocate.putInt(j29.a(i29Var)).array());
        byte[] bArr = nc0Var.b;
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
                        qef.a(nc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((p8a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(j29.a(i29Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(fc0Var.a(i29Var, longValue, i));
            Set set = ((gc0) fc0Var.b.get(i29Var)).c;
            Long l = valueOf;
            if (set.contains(uaa.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(uaa.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(uaa.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", j29.a(i29Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(fc0Var.a(i29Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = nc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = qef.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void D() {
        ((ug3) this.d).c.E();
    }

    @Override // to7
    public final void a() {
        ((fs1) this.b).c(false);
        ((e) this.c).presentFragment(new zw1((Bundle) this.d));
    }

    @Override // afa
    public final void b(jd8 jd8Var) {
        long d;
        ((pbc) this.c).getClass();
        String str = ovc.a;
        pbc pbcVar = (pbc) this.c;
        synchronized (pbcVar) {
            long j = pbcVar.c;
            d = j != -9223372036854775807L ? j + pbcVar.b : pbcVar.d();
        }
        long e = ((pbc) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        ew4 ew4Var = (ew4) this.b;
        if (e != ew4Var.y) {
            dw4 a = ew4Var.a();
            a.x = e;
            ew4 ew4Var2 = new ew4(a);
            this.b = ew4Var2;
            ((rkc) this.d).g(ew4Var2);
        }
        int a2 = jd8Var.a();
        ((rkc) this.d).e(a2, jd8Var);
        ((rkc) this.d).a(d, 1, a2, 0, null);
    }

    @Override // afa
    public final void c(pbc pbcVar, re4 re4Var, mpc mpcVar) {
        this.c = pbcVar;
        mpcVar.a();
        mpcVar.b();
        rkc I1 = re4Var.I1(mpcVar.d, 5);
        this.d = I1;
        I1.g((ew4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(uu5 uu5Var, lx2 lx2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((fb5) uu5Var).a);
        di4 di4Var = (di4) this.c;
        op6 op6Var = new op6(arrayList, false, false);
        di4Var.getClass();
        e2c b = f2c.b();
        b.a = new zzb((Object) op6Var, (byte) 13);
        b.d = (char) 2426;
        di4Var.e(0, b.a()).addOnCompleteListener(new cb5(lx2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // p16
    public final Uri d() {
        return (Uri) this.b;
    }

    @Override // p16
    public final Uri f() {
        return (Uri) this.d;
    }

    @Override // z05
    public final void g(Throwable th) {
        na7 na7Var = (na7) this.d;
        rt rtVar = na7Var.h;
        oa7 oa7Var = (oa7) this.b;
        na7Var.i.remove(oa7Var);
    }

    @Override // uc9
    public final Object get() {
        Context context = (Context) ((x16) this.b).a;
        i13 i13Var = (i13) ((x16) this.c).a;
        uqa uqaVar = (uqa) ((tc9) this.d).get();
        context.getClass();
        i13Var.getClass();
        uqaVar.getClass();
        return zq4.a(uqaVar, new kf8(new z1((Object) uqaVar, (byte) 4), (byte) 14), h1f.a(i13Var), new yq4(context, (byte) 1));
    }

    @Override // p16
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(lx2 lx2Var) {
        di4 di4Var = (di4) this.b;
        di4Var.getClass();
        e2c b = f2c.b();
        b.a = jsf.f;
        b.d = (char) 2414;
        di4Var.e(0, b.a()).addOnCompleteListener(new cb5(lx2Var, (byte) 0));
    }

    @Override // p16
    public final Object h() {
        return null;
    }

    @Override // to7
    public final void i(boolean z) {
        ((fs1) this.b).c(false);
        ((e) this.c).presentFragment(new zw1((Bundle) this.d));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        bp bpVar = np6.a;
        bp bpVar2 = di4.r;
        sa5 sa5Var = sa5.c;
        xo xoVar = yo.g;
        this.b = new di4(context, bpVar2, xoVar, sa5Var);
        this.c = new di4(context, bpVar2, xoVar, sa5Var);
    }

    public final void k() {
        p97 p97Var = (p97) this.b;
        if (p97Var != null) {
            int i = ((la5) this.d).n.d;
            c97 c97Var = (c97) p97Var.b;
            c97Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            c97Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    public final void n(Canvas canvas, RectF rectF, int i, float f) {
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

    public final void o(hp9 hp9Var, l85 l85Var) {
        float[] fArr;
        re3 re3Var = this;
        hp9 hp9Var2 = hp9Var;
        kb0 kb0Var = (kb0) re3Var.c;
        float[] fArr2 = (float[]) kb0Var.h;
        float[] fArr3 = (float[]) kb0Var.g;
        float[] fArr4 = (float[]) kb0Var.d;
        float[] fArr5 = (float[]) kb0Var.e;
        float[] fArr6 = (float[]) kb0Var.a;
        float[] fArr7 = (float[]) kb0Var.b;
        float[] fArr8 = (float[]) kb0Var.f;
        float[] fArr9 = (float[]) kb0Var.c;
        float[] fArr10 = (float[]) kb0Var.i;
        if (((ag0) re3Var.d) != null) {
            fArr = fArr10;
        } else {
            try {
                fArr = fArr10;
                ag0 ag0Var = new ag0((Context) re3Var.b, R.raw.vertex_shader_transformation_es2, R.raw.fragment_shader_alpha_scale_es2);
                re3Var.d = ag0Var;
                ag0Var.f("aFramePosition", c0e.r());
                ((ag0) re3Var.d).h("uTexTransformationMatrix", c0e.g());
            } catch (IOException e) {
                throw new kyc(e);
            }
        }
        int i = l85Var.b;
        int i2 = l85Var.d;
        int i3 = l85Var.c;
        c0e.n(i, i3, i2);
        kb0Var.j = new h4b(i3, i2);
        c0e.f();
        ag0 ag0Var2 = (ag0) re3Var.d;
        ag0Var2.getClass();
        GLES20.glUseProgram(ag0Var2.a);
        c0e.d();
        int i4 = 3042;
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        c0e.d();
        int i5 = hp9Var2.d - 1;
        while (i5 >= 0) {
            c85 c85Var = (c85) hp9Var2.get(i5);
            ag0 ag0Var3 = (ag0) re3Var.d;
            ag0Var3.getClass();
            l85 l85Var2 = c85Var.a;
            int i6 = i4;
            ag0Var3.j(l85Var2.a, 0, "uTexSampler");
            h4b h4bVar = new h4b(l85Var2.c, l85Var2.d);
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
            Pair pair = o98.A;
            int i7 = i5;
            android.opengl.Matrix.translateM(fArr6, 0, ((Float) pair.first).floatValue(), ((Float) pair.second).floatValue(), 0.0f);
            ((h4b) kb0Var.j).getClass();
            float f = h4bVar.a;
            h4b h4bVar2 = (h4b) kb0Var.j;
            float f2 = h4bVar.b;
            float[] fArr12 = fArr6;
            android.opengl.Matrix.scaleM(fArr7, 0, f / h4bVar2.a, f2 / h4bVar2.b, 1.0f);
            Pair pair2 = o98.C;
            android.opengl.Matrix.scaleM(fArr9, 0, ((Float) pair2.first).floatValue(), ((Float) pair2.second).floatValue(), 1.0f);
            android.opengl.Matrix.invertM(fArr4, 0, fArr9, 0);
            Pair pair3 = o98.B;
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
            ag0Var3.h("uTransformationMatrix", fArr11);
            ag0Var3.g("uAlphaScale", 1.0f);
            ag0Var3.b();
            GLES20.glDrawArrays(5, 0, 4);
            c0e.d();
            i5 = i7 - 1;
            i4 = i6;
            fArr6 = fArr12;
            fArr7 = fArr14;
            fArr = fArr11;
            fArr9 = fArr15;
            fArr5 = fArr16;
            re3Var = this;
            hp9Var2 = hp9Var;
        }
        GLES20.glDisable(i4);
        c0e.d();
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final uu5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(v18.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        fb5 fb5Var = new fb5();
        fb5Var.a = locationRequest;
        return fb5Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final vu5 onCreateLocationServicesAPI(Context context, ru5 ru5Var, final su5 su5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        rt rtVar = new rt(0);
        rt rtVar2 = new rt(0);
        Object obj = ua5.d;
        g36 g36Var = usd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        bp bpVar = np6.a;
        mif.i(bpVar, "Api must not be null");
        vu5 vu5Var = null;
        rtVar2.put(bpVar, null);
        switch (bpVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new eb5(ru5Var));
        arrayList2.add(new xa5() { // from class: bb5
            @Override // xa5
            public final void onConnectionFailed(sw2 sw2Var) {
                jp6 jp6Var = (jp6) su5.this;
                if (jp6Var.P) {
                    return;
                }
                jp6Var.O = Boolean.FALSE;
                if (jp6Var.H) {
                    jp6Var.H = false;
                    jp6Var.p();
                }
            }
        });
        boolean z = true;
        mif.a("must call addApi() to add at least one API", !rtVar2.isEmpty());
        h2b h2bVar = h2b.a;
        bp bpVar2 = usd.b;
        if (rtVar2.containsKey(bpVar2)) {
            h2bVar = (h2b) rtVar2.get(bpVar2);
        }
        wk4 wk4Var = new wk4(hashSet, rtVar, packageName, name, h2bVar);
        Map map = (Map) wk4Var.d;
        rt rtVar3 = new rt(0);
        rt rtVar4 = new rt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((pt) rtVar2.keySet()).iterator();
        bp bpVar3 = null;
        while (true) {
            ot otVar = (ot) it;
            if (!otVar.hasNext()) {
                wk4 wk4Var2 = wk4Var;
                rt rtVar5 = rtVar3;
                rt rtVar6 = rtVar4;
                ArrayList arrayList4 = arrayList3;
                vu5 vu5Var2 = vu5Var;
                Looper looper = mainLooper;
                if (bpVar3 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = bpVar3.c;
                    if (!equals) {
                        wzb.b(ny6.m("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return vu5Var2;
                    }
                }
                trd trdVar = new trd(context2, new ReentrantLock(), looper, wk4Var2, rtVar5, arrayList, arrayList2, rtVar6, trd.h(rtVar6.values(), true), arrayList4);
                Set set = ya5.a;
                synchronized (set) {
                    set.add(trdVar);
                }
                kn4 kn4Var = new kn4();
                kn4Var.a = trdVar;
                return kn4Var;
            }
            vu5 vu5Var3 = vu5Var;
            bp bpVar4 = (bp) otVar.next();
            Object obj2 = rtVar2.get(bpVar4);
            boolean z2 = map.get(bpVar4) != null ? z : false;
            rtVar3.put(bpVar4, Boolean.valueOf(z2));
            rt rtVar7 = rtVar4;
            Looper looper2 = mainLooper;
            ptd ptdVar = new ptd(bpVar4, z2);
            arrayList3.add(ptdVar);
            ArrayList arrayList5 = arrayList3;
            Map map2 = map;
            wk4 wk4Var3 = wk4Var;
            rt rtVar8 = rtVar2;
            rt rtVar9 = rtVar3;
            oa5 a = bpVar4.a.a(context2, looper2, wk4Var3, obj2, ptdVar, ptdVar);
            rtVar7.put(bpVar4.b, a);
            oa5 oa5Var = a;
            oa5Var.getClass();
            if (!(oa5Var instanceof jud)) {
                vu5Var = vu5Var3;
                mainLooper = looper2;
                wk4Var = wk4Var3;
                rtVar4 = rtVar7;
                map = map2;
                rtVar3 = rtVar9;
                rtVar2 = rtVar8;
                arrayList3 = arrayList5;
                z = true;
            } else {
                if (bpVar3 != null) {
                    String str2 = bpVar4.c;
                    String str3 = bpVar3.c;
                    wzb.b(ny6.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return vu5Var3;
                }
                mainLooper = looper2;
                wk4Var = wk4Var3;
                rtVar4 = rtVar7;
                bpVar3 = bpVar4;
                map = map2;
                rtVar3 = rtVar9;
                rtVar2 = rtVar8;
                arrayList3 = arrayList5;
                z = true;
                vu5Var = vu5Var3;
            }
        }
    }

    @Override // z05
    public final void onSuccess(Object obj) {
        t87 t87Var = (t87) obj;
        List list = (List) ((na7) this.d).i.remove((oa7) this.b);
        if (((na7) this.d).j.i() || t87Var == null) {
            return;
        }
        p97 p97Var = ((na7) this.d).g;
        v87 v87Var = (v87) this.c;
        p97Var.e(v87Var.a, v87Var, t87Var.a, t87Var.b);
        w97 w97Var = ((na7) this.d).j;
        v87 v87Var2 = (v87) this.c;
        if (!w97Var.x || !w97.j(v87Var2)) {
            w97Var.e.getClass();
        }
        na7 na7Var = (na7) this.d;
        c1 c1Var = na7Var.m;
        v87 v87Var3 = (v87) this.c;
        long j = na7Var.t;
        c1Var.removeMessages(1001, v87Var3);
        c1Var.sendMessageDelayed(c1Var.obtainMessage(1001, v87Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((ma7) it.next()).a((v87) this.c);
                } catch (RemoteException e) {
                    v0e.h("MediaSessionLegacyStub", "Exception in " + ((v87) this.c), e);
                }
            }
        }
    }

    public final tt5 p() {
        HttpsURLConnection httpsURLConnection;
        p97.v();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String m = m((String) this.b, (HashMap) this.c);
            String concat = "GET Request URL: ".concat(m);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(m).openConnection();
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
                return new tt5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String q() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final ku5 r(lu5 lu5Var) {
        InputStream inputStream;
        int i = lu5Var.c;
        InputStream inputStream2 = (ni9) this.b;
        if (lu5Var.d) {
            kn4 kn4Var = (kn4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((l71) kn4Var.a).read(bArr, i2, i - i2);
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
        if (lu5Var.f) {
            throw new iu5("Frame encryption is not supported");
        }
        if (lu5Var.e) {
            i = lu5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new ku5(inputStream, lu5Var.b, i, (nu5) this.c, lu5Var);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(tu5 tu5Var) {
        db5 db5Var = (db5) ((HashMap) this.d).remove(tu5Var);
        if (db5Var != null) {
            di4 di4Var = (di4) this.b;
            di4Var.getClass();
            String simpleName = db5.class.getSimpleName();
            mif.g(simpleName, "Listener type must not be empty");
            di4Var.c(new vj6(db5Var, simpleName), 2418).continueWith(cu3.c, ipf.f);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(uu5 uu5Var, tu5 tu5Var) {
        db5 db5Var = (db5) ((HashMap) this.d).remove(tu5Var);
        if (db5Var != null) {
            di4 di4Var = (di4) this.b;
            di4Var.getClass();
            String simpleName = db5.class.getSimpleName();
            mif.g(simpleName, "Listener type must not be empty");
            di4Var.c(new vj6(db5Var, simpleName), 2418).continueWith(cu3.c, ipf.f);
        }
        db5 db5Var2 = new db5(tu5Var);
        ((HashMap) this.d).put(tu5Var, db5Var2);
        ((di4) this.b).j(((fb5) uu5Var).a, db5Var2, Looper.getMainLooper());
    }

    public final dx3 s(g57 g57Var) {
        hf3 hf3Var;
        g57Var.b.getClass();
        y47 y47Var = g57Var.b.c;
        if (y47Var == null) {
            return dx3.u;
        }
        synchronized (this.b) {
            if (!y47Var.equals((y47) this.c)) {
                this.c = y47Var;
                this.d = l(y47Var);
            }
            hf3Var = (hf3) this.d;
            hf3Var.getClass();
        }
        return hf3Var;
    }

    public final ByteBuffer t() {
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

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 4:
                return ((yr3) this.b).a + ":" + ((String) this.c);
            case 15:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ni9 ni9Var = (ni9) this.b;
                sb.append(ni9Var.b);
                sb.append(", ");
                sb.append(ni9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 18:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((wl2) this.d) + ')';
            case 27:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                qs7 qs7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    qs7 qs7Var2 = (qs7) obj;
                    if (qs7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(qs7Var2.toString());
                    qs7Var = qs7Var2;
                }
                return sb2.toString();
            case 28:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                bb4 bb4Var = (bb4) this.c;
                String str = "";
                while (true) {
                    bb4Var = (bb4) bb4Var.c;
                    if (bb4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = bb4Var.b;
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

    public final Paint u(float f, int i) {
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

    public final int v(jxc jxcVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            qs7 qs7Var = (qs7) obj;
            int i3 = qs7Var.d;
            zs7 zs7Var = qs7Var.a;
            int a = zs7Var.a(jxcVar);
            int i4 = a + 4;
            int ordinal = zs7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += qs7Var.a() << 3;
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

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean w() {
        nx5 nx5Var;
        if (((hn4) this.d).J0("gcm.n.noui")) {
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
        String O0 = ((hn4) this.d).O0("gcm.n.image");
        if (!TextUtils.isEmpty(O0)) {
            try {
                nx5Var = new nx5(new URL(O0));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + O0);
            }
            if (nx5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                nx5Var.b = executorService.submit(new dg5(nx5Var, taskCompletionSource, (byte) 13));
                nx5Var.c = taskCompletionSource.getTask();
            }
            yk2 a = vq2.a((FirebaseMessagingService) this.c, (hn4) this.d);
            i28 i28Var = (i28) a.b;
            if (nx5Var != null) {
                try {
                    Task task = nx5Var.c;
                    mif.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    i28Var.g(bitmap);
                    c28 c28Var = new c28();
                    c28Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    c28Var.f = null;
                    c28Var.g = true;
                    i28Var.i(c28Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    nx5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    nx5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((i28) a.b).b());
            return true;
        }
        nx5Var = null;
        if (nx5Var != null) {
        }
        yk2 a2 = vq2.a((FirebaseMessagingService) this.c, (hn4) this.d);
        i28 i28Var2 = (i28) a2.b;
        if (nx5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((i28) a2.b).b());
        return true;
    }

    public final boolean x() {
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

    public final void y(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String z() {
        if (!x()) {
            wd5.o();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    @Override // p16
    public final void e() {
    }

    @Override // p16
    public final void j() {
    }

    public /* synthetic */ re3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public re3(InputStream inputStream, long j, int i, nu5 nu5Var) {
        this.a = (byte) 15;
        ni9 ni9Var = new ni9(inputStream, j, i);
        this.b = ni9Var;
        this.d = new kn4(ni9Var);
        this.c = nu5Var;
    }

    public re3(String str, HashMap hashMap) {
        this.a = (byte) 14;
        this.b = str;
        this.c = hashMap;
        this.d = new HashMap();
    }

    public re3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new le0();
                this.c = null;
                this.d = null;
                break;
            case 11:
                this.d = new HashMap();
                break;
            case 12:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 18:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = wl2.a;
                break;
            default:
                this.b = new Object();
                break;
        }
    }

    public re3(Context context) {
        this.a = (byte) 1;
        this.b = context;
        kb0 kb0Var = new kb0();
        kb0Var.b = c0e.g();
        kb0Var.a = c0e.g();
        kb0Var.e = c0e.g();
        kb0Var.f = c0e.g();
        kb0Var.c = c0e.g();
        kb0Var.d = c0e.g();
        kb0Var.g = c0e.g();
        kb0Var.h = c0e.g();
        kb0Var.i = c0e.g();
        this.c = kb0Var;
    }

    public re3(FirebaseMessagingService firebaseMessagingService, hn4 hn4Var, ExecutorService executorService) {
        this.a = (byte) 5;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = hn4Var;
    }

    public re3(Runnable runnable) {
        this.a = (byte) 23;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public re3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 29:
                dw4 dw4Var = new dw4();
                dw4Var.r = ns7.n("video/mp2t");
                dw4Var.s = ns7.n(str);
                this.b = new ew4(dw4Var);
                break;
            default:
                bb4 bb4Var = new bb4((byte) 16, false);
                this.c = bb4Var;
                this.d = bb4Var;
                this.b = str;
                break;
        }
    }

    public re3(g40[] g40VarArr) {
        this.a = (byte) 0;
        n2b n2bVar = new n2b();
        n2bVar.m = 0;
        n2bVar.o = 0;
        n2bVar.p = 0;
        byte[] bArr = ovc.b;
        n2bVar.n = bArr;
        n2bVar.q = bArr;
        v5b v5bVar = new v5b(false);
        g40[] g40VarArr2 = new g40[g40VarArr.length + 2];
        this.b = g40VarArr2;
        System.arraycopy(g40VarArr, 0, g40VarArr2, 0, g40VarArr.length);
        this.c = n2bVar;
        this.d = v5bVar;
        g40VarArr2[g40VarArr.length] = n2bVar;
        g40VarArr2[g40VarArr.length + 1] = v5bVar;
    }

    public re3(Signature signature) {
        this.a = (byte) 6;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public re3(Cipher cipher) {
        this.a = (byte) 6;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public re3(Mac mac) {
        this.a = (byte) 6;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ re3(byte b, boolean z) {
        this.a = b;
    }

    public re3(zf7 zf7Var, TextPaint textPaint, xn0 xn0Var) {
        this.a = (byte) 24;
        this.d = zf7Var;
        this.b = textPaint;
        this.c = xn0Var;
    }

    public re3(ug3 ug3Var, wv8 wv8Var) {
        this.a = (byte) 3;
        this.d = ug3Var;
        this.b = new HashMap();
        this.c = wv8Var;
    }

    public re3(na7 na7Var, oa7 oa7Var, la7 la7Var, v87 v87Var) {
        this.a = (byte) 22;
        this.d = na7Var;
        this.b = oa7Var;
        this.c = v87Var;
    }

    public re3(la5 la5Var, p97 p97Var) {
        this.a = (byte) 10;
        this.d = la5Var;
        this.b = p97Var;
    }

    public re3(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 13;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
