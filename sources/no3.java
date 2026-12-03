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
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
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
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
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
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class no3 implements d29, ILocationServiceProvider, cu5, ov4, og7, w3a, klc, vc8, ug9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public no3(qk4 qk4Var, yjc yjcVar, lk7 lk7Var) {
        vk7 vk7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = qk4Var;
        this.d = new ArrayList();
        lk7 lk7Var2 = lk7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            vk7Var = vk7.n;
            if (lk7Var2 == null) {
                break;
            }
            int i5 = lk7Var2.c;
            int i6 = i3 + lk7Var2.d;
            lk7 lk7Var3 = lk7Var2.e;
            int i7 = i4;
            vk7 vk7Var2 = lk7Var2.a;
            boolean z = (vk7Var2 == vk7.h && lk7Var3 == null && i5 != 0) || !(lk7Var3 == null || i5 == lk7Var3.c);
            i = z ? 1 : i7;
            if (lk7Var3 == null || lk7Var3.a != vk7Var2 || z) {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var2, lk7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var, lk7Var2.b, lk7Var2.c, 0));
            }
            i4 = i;
            lk7Var2 = lk7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = qk4Var.a;
        t64 t64Var = (t64) qk4Var.d;
        if (z2) {
            mk7 mk7Var = (mk7) ((ArrayList) this.d).get(0);
            if (mk7Var != null && mk7Var.a != vk7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new mk7(this, vk7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((mk7) ((ArrayList) this.d).get(0)).a == vk7Var ? 1 : 0, new mk7(this, vk7.s, 0, 0, 0));
        }
        int i9 = yjcVar.a;
        int i10 = 26;
        int F = op8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(yjcVar);
        while (i9 < i10 && !n54.d(x, yjc.c(i9), t64Var)) {
            i9++;
        }
        while (i9 > i && n54.d(x, yjc.c(i9 - 1), t64Var)) {
            i9--;
        }
        this.b = yjc.c(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder D(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            no3 no3Var = null;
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
                            no3Var = new no3((byte) 20, z2);
                            no3Var.d = new ArrayList();
                            no3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && no3Var != null) {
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
                        if (strArr.length < 2 || no3Var == null) {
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
                            no3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = ol.I(ol.h1((String) no3Var.c))) != null && I.length != 0) {
                                no3Var.c = new String(I, str4);
                            }
                            no3Var.c = ((String) no3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) no3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) no3Var.d).add(str5);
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
                ve4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) no3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) no3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(fc8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) no3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(fc8.g().f((String) ((ArrayList) no3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) no3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) no3Var.c);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String q(String str, HashMap hashMap) {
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
            return jg4.y(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String C() {
        if (!z()) {
            v95.m();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void E(uj9 uj9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(uj9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) uj9Var, (uj9) serializable);
    }

    public final void F(qb0 qb0Var, int i, boolean z) {
        char c;
        ib0 ib0Var = (ib0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = qb0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        wr8 wr8Var = qb0Var.c;
        adler32.update(allocate.putInt(xr8.a(wr8Var)).array());
        byte[] bArr = qb0Var.b;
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
                        lze.a(qb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((nx9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(xr8.a(wr8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ib0Var.a(wr8Var, longValue, i));
            Set set = ((jb0) ib0Var.b.get(wr8Var)).c;
            Long l = valueOf;
            if (set.contains(oz9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(oz9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(oz9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", xr8.a(wr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ib0Var.a(wr8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = qb0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = lze.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // og7
    public final void a() {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    @Override // w3a
    public final void b(d38 d38Var) {
        long d;
        ((syb) this.c).getClass();
        String str = hic.a;
        syb sybVar = (syb) this.c;
        synchronized (sybVar) {
            long j = sybVar.c;
            d = j != -9223372036854775807L ? j + sybVar.b : sybVar.d();
        }
        long e = ((syb) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        dr4 dr4Var = (dr4) this.b;
        if (e != dr4Var.y) {
            cr4 a = dr4Var.a();
            a.x = e;
            dr4 dr4Var2 = new dr4(a);
            this.b = dr4Var2;
            ((v7c) this.d).g(dr4Var2);
        }
        int a2 = d38Var.a();
        ((v7c) this.d).e(a2, d38Var);
        ((v7c) this.d).a(d, 1, a2, 0, null);
    }

    @Override // w3a
    public final void c(syb sybVar, ha4 ha4Var, jcc jccVar) {
        this.c = sybVar;
        jccVar.a();
        jccVar.b();
        v7c e0 = ha4Var.e0(jccVar.d, 5);
        this.d = e0;
        e0.g((dr4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(ln5 ln5Var, lv2 lv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((d45) ln5Var).a);
        jd4 jd4Var = (jd4) this.c;
        oh6 oh6Var = new oh6(arrayList, false, false);
        jd4Var.getClass();
        tpb b = upb.b();
        b.a = new v59(oh6Var, (byte) 27);
        b.d = (char) 2426;
        jd4Var.e(0, b.a()).addOnCompleteListener(new a45(lv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // vc8
    public final void d(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((cda) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.c(new vu8((Object) str, this.b, this.c, this.d, (byte) 7));
    }

    @Override // ug9
    public final void e() {
        qic qicVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (qicVar = (qic) this.c) != null) {
            zArr[0] = true;
            qicVar.a(Boolean.TRUE);
        }
        ol.e3(new i((b41) this.d, b), 200L);
    }

    @Override // cu5
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override // e29
    public final Object get() {
        Context context = (Context) ((ju5) this.b).a;
        jz2 jz2Var = (jz2) ((ju5) this.c).a;
        cfa cfaVar = (cfa) ((d29) this.d).get();
        context.getClass();
        jz2Var.getClass();
        cfaVar.getClass();
        return cm4.a(cfaVar, new gw8((Object) new a2((Object) cfaVar, (byte) 4), (byte) 5), ile.a(jz2Var), new bm4(context, (byte) 1));
    }

    @Override // cu5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(lv2 lv2Var) {
        jd4 jd4Var = (jd4) this.b;
        jd4Var.getClass();
        tpb b = upb.b();
        b.a = lhe.d;
        b.d = (char) 2414;
        jd4Var.e(0, b.a()).addOnCompleteListener(new a45(lv2Var, (byte) 0));
    }

    @Override // cu5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        mo moVar = nh6.a;
        mo moVar2 = jd4.r;
        q35 q35Var = q35.c;
        io ioVar = jo.g;
        this.b = new jd4(context, moVar2, ioVar, q35Var);
        this.c = new jd4(context, moVar2, ioVar, q35Var);
    }

    @Override // ov4
    public final void k(Throwable th) {
        n27 n27Var = (n27) this.d;
        bt btVar = n27Var.h;
        o27 o27Var = (o27) this.b;
        n27Var.i.remove(o27Var);
    }

    @Override // cu5
    public final Object l() {
        return null;
    }

    @Override // og7
    public final void m(boolean z) {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    public final void o() {
        o17 o17Var = (o17) this.b;
        if (o17Var != null) {
            int i = ((k35) this.d).n.d;
            b17 b17Var = (b17) o17Var.b;
            b17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            b17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final ln5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(es7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        d45 d45Var = new d45();
        d45Var.a = locationRequest;
        return d45Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final mn5 onCreateLocationServicesAPI(Context context, in5 in5Var, final jn5 jn5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        bt btVar = new bt(0);
        bt btVar2 = new bt(0);
        Object obj = s35.d;
        mv5 mv5Var = wdd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        mo moVar = nh6.a;
        v2f.i(moVar, "Api must not be null");
        mn5 mn5Var = null;
        btVar2.put(moVar, null);
        switch (moVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new c45(in5Var));
        arrayList2.add(new v35() { // from class: z35
            @Override // v35
            public final void onConnectionFailed(ru2 ru2Var) {
                jh6 jh6Var = (jh6) jn5.this;
                if (jh6Var.M) {
                    return;
                }
                jh6Var.L = Boolean.FALSE;
                if (jh6Var.E) {
                    jh6Var.E = false;
                    jh6Var.p();
                }
            }
        });
        boolean z2 = true;
        v2f.a("must call addApi() to add at least one API", !btVar2.isEmpty());
        qqa qqaVar = qqa.a;
        mo moVar2 = wdd.b;
        if (btVar2.containsKey(moVar2)) {
            qqaVar = (qqa) btVar2.get(moVar2);
        }
        zf4 zf4Var = new zf4(hashSet, btVar, packageName, name, qqaVar);
        Map map = (Map) zf4Var.d;
        bt btVar3 = new bt(0);
        bt btVar4 = new bt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((zs) btVar2.keySet()).iterator();
        mo moVar3 = null;
        while (true) {
            ys ysVar = (ys) it;
            if (!ysVar.hasNext()) {
                zf4 zf4Var2 = zf4Var;
                bt btVar5 = btVar3;
                bt btVar6 = btVar4;
                mo moVar4 = moVar3;
                mn5 mn5Var2 = mn5Var;
                Looper looper = mainLooper;
                if (moVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = moVar4.c;
                    if (!equals) {
                        knb.g(jg4.y("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return mn5Var2;
                    }
                }
                vcd vcdVar = new vcd(context2, new ReentrantLock(), looper, zf4Var2, btVar5, arrayList, arrayList2, btVar6, vcd.g(btVar6.values(), true), arrayList3);
                Set set = w35.a;
                synchronized (set) {
                    set.add(vcdVar);
                }
                gj4 gj4Var = new gj4((byte) 5, false);
                gj4Var.b = vcdVar;
                return gj4Var;
            }
            mn5 mn5Var3 = mn5Var;
            mo moVar5 = (mo) ysVar.next();
            Object obj2 = btVar2.get(moVar5);
            boolean z3 = map.get(moVar5) != null ? z2 : z;
            btVar3.put(moVar5, Boolean.valueOf(z3));
            bt btVar7 = btVar4;
            qed qedVar = new qed(moVar5, z3);
            arrayList3.add(qedVar);
            Map map2 = map;
            zf4 zf4Var3 = zf4Var;
            Looper looper2 = mainLooper;
            mo moVar6 = moVar3;
            bt btVar8 = btVar3;
            bt btVar9 = btVar2;
            n35 a = moVar5.a.a(context2, looper2, zf4Var3, obj2, qedVar, qedVar);
            btVar7.put(moVar5.b, a);
            n35 n35Var = a;
            n35Var.getClass();
            if (!(n35Var instanceof jfd)) {
                mn5Var = mn5Var3;
                mainLooper = looper2;
                zf4Var = zf4Var3;
                btVar4 = btVar7;
                moVar3 = moVar6;
                map = map2;
                btVar3 = btVar8;
                z = false;
                z2 = true;
            } else {
                if (moVar6 != null) {
                    String str2 = moVar5.c;
                    String str3 = moVar6.c;
                    knb.g(ny6.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return mn5Var3;
                }
                mainLooper = looper2;
                zf4Var = zf4Var3;
                btVar4 = btVar7;
                moVar3 = moVar5;
                map = map2;
                btVar3 = btVar8;
                z = false;
                z2 = true;
                mn5Var = mn5Var3;
            }
            btVar2 = btVar9;
        }
    }

    @Override // klc
    public final void onError(mlc mlcVar, Exception exc) {
        xfb xfbVar = ((tr8) this.d).O;
        if (xfbVar != null) {
            xfbVar.run();
        }
    }

    @Override // klc
    public final void onRenderedFirstFrame() {
        wdb wdbVar = (wdb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        tr8 tr8Var = (tr8) this.d;
        l10 l10Var = tr8Var.I;
        if (l10Var != null && l10Var.g) {
            int i = tr8Var.f;
            int i2 = tr8Var.h;
            l10Var.d = true;
            l10Var.e = i;
            l10Var.f = i2;
            zw4 zw4Var = (zw4) l10Var.c;
            if (zw4Var != null) {
                zw4Var.a(Integer.valueOf(i), Integer.valueOf(l10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            lkc lkcVar = tr8Var.n;
            if (lkcVar != null) {
                if (l10Var == null || !l10Var.g) {
                    lkcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new d78(this, wdbVar, (byte) 27)).start();
                    return;
                }
                return;
            }
            return;
        }
        tr8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = tr8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (wdbVar.M0 == tr8Var.a) {
                wdbVar.M0 = null;
            }
            tr8Var.a = null;
            tr8Var.invalidate();
        }
    }

    @Override // klc
    public final void onStateChanged(boolean z, int i) {
        tr8 tr8Var = (tr8) this.d;
        mlc mlcVar = tr8Var.e;
        if (mlcVar == null) {
            return;
        }
        boolean c0 = mlcVar.c0();
        sr8 sr8Var = tr8Var.L;
        if (c0) {
            ol.d3(sr8Var);
        } else {
            ol.r(sr8Var);
        }
    }

    @Override // ov4
    public final void onSuccess(Object obj) {
        s07 s07Var = (s07) obj;
        List list = (List) ((n27) this.d).i.remove((o27) this.b);
        if (((n27) this.d).j.i() || s07Var == null) {
            return;
        }
        o17 o17Var = ((n27) this.d).g;
        u07 u07Var = (u07) this.c;
        o17Var.a(u07Var.a, u07Var, s07Var.a, s07Var.b);
        v17 v17Var = ((n27) this.d).j;
        u07 u07Var2 = (u07) this.c;
        if (!v17Var.x || !v17.j(u07Var2)) {
            v17Var.e.getClass();
        }
        n27 n27Var = (n27) this.d;
        d1 d1Var = n27Var.m;
        u07 u07Var3 = (u07) this.c;
        long j = n27Var.t;
        d1Var.removeMessages(1001, u07Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, u07Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((m27) it.next()).a((u07) this.c);
                } catch (RemoteException e) {
                    bmd.g("MediaSessionLegacyStub", "Exception in " + ((u07) this.c), e);
                }
            }
        }
    }

    @Override // klc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // klc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((tr8) this.d).h();
    }

    @Override // klc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        tr8 tr8Var = (tr8) this.d;
        wdb wdbVar = (wdb) this.b;
        if (wdbVar != null) {
            vdb V = tr8Var.e.V(wdbVar.d1);
            wdbVar.d1 = V;
            lkc lkcVar = tr8Var.n;
            if (lkcVar != null) {
                lkcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        tr8Var.f = i4;
        int i5 = (int) (i2 * f);
        tr8Var.h = i5;
        if (wdbVar != null && (wdbVar.k0 != i4 || wdbVar.l0 != i5)) {
            wdbVar.k0 = i4;
            wdbVar.l0 = i5;
            wdbVar.z();
        }
        tr8Var.a();
        lkc lkcVar2 = tr8Var.n;
        if (lkcVar2 != null) {
            int i6 = tr8Var.f;
            int i7 = tr8Var.h;
            lkcVar2.d = i6;
            lkcVar2.e = i7;
            mi4 mi4Var = lkcVar2.b;
            if (mi4Var != null) {
                mi4Var.postRunnable(new ii4(mi4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void p(Canvas canvas, RectF rectF, float f) {
        Paint[] paintArr = (Paint[]) this.b;
        if (paintArr[0] == null) {
            Paint paint = new Paint(1);
            paintArr[0] = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        paintArr[0].setShader((LinearGradient) this.c);
        paintArr[0].setAlpha((int) (f * 255.0f));
        canvas.drawRect(rectF, paintArr[0]);
    }

    public final void r(Canvas canvas, RectF rectF, int i, float f) {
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

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(kn5 kn5Var) {
        b45 b45Var = (b45) ((HashMap) this.d).remove(kn5Var);
        if (b45Var != null) {
            jd4 jd4Var = (jd4) this.b;
            jd4Var.getClass();
            String simpleName = b45.class.getSimpleName();
            v2f.g(simpleName, "Listener type must not be empty");
            jd4Var.c(new wb6(b45Var, simpleName), 2418).continueWith(oq3.c, xk7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(ln5 ln5Var, kn5 kn5Var) {
        b45 b45Var = (b45) ((HashMap) this.d).remove(kn5Var);
        if (b45Var != null) {
            jd4 jd4Var = (jd4) this.b;
            jd4Var.getClass();
            String simpleName = b45.class.getSimpleName();
            v2f.g(simpleName, "Listener type must not be empty");
            jd4Var.c(new wb6(b45Var, simpleName), 2418).continueWith(oq3.c, xk7.e);
        }
        b45 b45Var2 = new b45(kn5Var);
        ((HashMap) this.d).put(kn5Var, b45Var2);
        ((jd4) this.b).j(((d45) ln5Var).a, b45Var2, Looper.getMainLooper());
    }

    public final km5 s() {
        HttpsURLConnection httpsURLConnection;
        o17.z();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String q = q((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(q);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(q).openConnection();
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
                return new km5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    public final String t() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((lo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                w79 w79Var = (w79) this.b;
                sb.append(w79Var.b);
                sb.append(", ");
                sb.append(w79Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((yj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                mk7 mk7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mk7 mk7Var2 = (mk7) obj;
                    if (mk7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(mk7Var2.toString());
                    mk7Var = mk7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                tp4 tp4Var = (tp4) this.b;
                String str = "";
                while (true) {
                    tp4Var = (tp4) tp4Var.c;
                    if (tp4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = tp4Var.b;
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
            case 28:
                return (String) this.c;
            default:
                return super.toString();
        }
    }

    public final bn5 u(cn5 cn5Var) {
        InputStream inputStream;
        int i = cn5Var.c;
        InputStream inputStream2 = (w79) this.b;
        if (cn5Var.d) {
            gj4 gj4Var = (gj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((g61) gj4Var.b).read(bArr, i2, i - i2);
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
        if (cn5Var.f) {
            throw new zm5("Frame encryption is not supported");
        }
        if (cn5Var.e) {
            i = cn5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new bn5(inputStream, cn5Var.b, i, (en5) this.c, cn5Var);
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

    public final int x(yjc yjcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mk7 mk7Var = (mk7) obj;
            int i3 = mk7Var.d;
            vk7 vk7Var = mk7Var.a;
            int a = vk7Var.a(yjcVar);
            int i4 = a + 4;
            int ordinal = vk7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += mk7Var.a() << 3;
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
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean y() {
        aq5 aq5Var;
        if (((lx6) this.d).a("gcm.n.noui")) {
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
        String e = ((lx6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                aq5Var = new aq5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (aq5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                aq5Var.b = executorService.submit(new ok5(aq5Var, taskCompletionSource, (byte) 2));
                aq5Var.c = taskCompletionSource.getTask();
            }
            n17 a = vo2.a((FirebaseMessagingService) this.c, (lx6) this.d);
            rs7 rs7Var = (rs7) a.b;
            if (aq5Var != null) {
                try {
                    Task task = aq5Var.c;
                    v2f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    rs7Var.g(bitmap);
                    ls7 ls7Var = new ls7();
                    ls7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    ls7Var.f = null;
                    ls7Var.g = true;
                    rs7Var.i(ls7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    aq5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    aq5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((rs7) a.b).b());
            return true;
        }
        aq5Var = null;
        if (aq5Var != null) {
        }
        n17 a2 = vo2.a((FirebaseMessagingService) this.c, (lx6) this.d);
        rs7 rs7Var2 = (rs7) a2.b;
        if (aq5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((rs7) a2.b).b());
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

    @Override // vc8
    public final void B() {
    }

    @Override // ug9
    public final void g() {
    }

    @Override // cu5
    public final void h() {
    }

    @Override // ug9
    public final void j() {
    }

    @Override // cu5
    public final void n() {
    }

    @Override // klc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // klc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // klc
    public final void onRenderedFirstFrame(bk bkVar) {
    }

    public /* synthetic */ no3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ no3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ no3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public no3(byte b) {
        this.a = b;
        switch (b) {
            case 7:
                this.d = new HashMap();
                break;
            case 8:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 14:
                this.c = "    ";
                this.b = TeXSymbolParser.TYPE_ATTR;
                this.d = yj2.a;
                break;
            default:
                this.b = new od0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public no3(InputStream inputStream, long j, int i, en5 en5Var) {
        this.a = (byte) 11;
        w79 w79Var = new w79(inputStream, j, i);
        this.b = w79Var;
        this.d = new gj4((Object) w79Var, (byte) 8);
        this.c = en5Var;
    }

    public no3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public no3(String str, vj9[] vj9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = vj9VarArr;
        this.d = null;
    }

    public no3(FirebaseMessagingService firebaseMessagingService, lx6 lx6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = lx6Var;
    }

    public no3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public no3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                cr4 cr4Var = new cr4();
                cr4Var.r = jk7.n("video/mp2t");
                cr4Var.s = jk7.n(str);
                this.b = new dr4(cr4Var);
                break;
            default:
                tp4 tp4Var = new tp4((byte) 12);
                this.b = tp4Var;
                this.d = tp4Var;
                this.c = str;
                break;
        }
    }

    public no3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public no3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public no3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ no3(byte b, boolean z) {
        this.a = b;
    }

    public no3(n27 n27Var, o27 o27Var, k27 k27Var, u07 u07Var) {
        this.a = (byte) 18;
        this.d = n27Var;
        this.b = o27Var;
        this.c = u07Var;
    }
}
