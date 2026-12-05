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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class oo3 implements k39, ILocationServiceProvider, ku5, xv4, zg7, e5a, zmc, de8, zh9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public oo3(bl4 bl4Var, nlc nlcVar, wk7 wk7Var) {
        gl7 gl7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = bl4Var;
        this.d = new ArrayList();
        wk7 wk7Var2 = wk7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            gl7Var = gl7.n;
            if (wk7Var2 == null) {
                break;
            }
            int i5 = wk7Var2.c;
            int i6 = i3 + wk7Var2.d;
            wk7 wk7Var3 = wk7Var2.e;
            int i7 = i4;
            gl7 gl7Var2 = wk7Var2.a;
            boolean z = (gl7Var2 == gl7.h && wk7Var3 == null && i5 != 0) || !(wk7Var3 == null || i5 == wk7Var3.c);
            i = z ? 1 : i7;
            if (wk7Var3 == null || wk7Var3.a != gl7Var2 || z) {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var2, wk7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var, wk7Var2.b, wk7Var2.c, 0));
            }
            i4 = i;
            wk7Var2 = wk7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = bl4Var.a;
        t64 t64Var = (t64) bl4Var.d;
        if (z2) {
            xk7 xk7Var = (xk7) ((ArrayList) this.d).get(0);
            if (xk7Var != null && xk7Var.a != gl7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new xk7(this, gl7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((xk7) ((ArrayList) this.d).get(0)).a == gl7Var ? 1 : 0, new xk7(this, gl7.s, 0, 0, 0));
        }
        int i9 = nlcVar.a;
        int i10 = 26;
        int F = xq8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(nlcVar);
        while (i9 < i10 && !o54.d(x, nlc.c(i9), t64Var)) {
            i9++;
        }
        while (i9 > i && o54.d(x, nlc.c(i9 - 1), t64Var)) {
            i9--;
        }
        this.b = nlc.c(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder C(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            oo3 oo3Var = null;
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
                            oo3Var = new oo3((byte) 20, z2);
                            oo3Var.d = new ArrayList();
                            oo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && oo3Var != null) {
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
                        if (strArr.length < 2 || oo3Var == null) {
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
                            oo3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = pl.I(pl.i1((String) oo3Var.c))) != null && I.length != 0) {
                                oo3Var.c = new String(I, str4);
                            }
                            oo3Var.c = ((String) oo3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) oo3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) oo3Var.d).add(str5);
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
                ef4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) oo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) oo3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(nd8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) oo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(nd8.g().f((String) ((ArrayList) oo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) oo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) oo3Var.c);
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
            return wx6.o(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final void A(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    public final String B() {
        if (!z()) {
            ea5.o();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void D(al9 al9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(al9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) al9Var, (al9) serializable);
    }

    public final void E(rb0 rb0Var, int i, boolean z) {
        char c;
        jb0 jb0Var = (jb0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = rb0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        gt8 gt8Var = rb0Var.c;
        adler32.update(allocate.putInt(ht8.a(gt8Var)).array());
        byte[] bArr = rb0Var.b;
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
                        b1f.a(rb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((uy9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ht8.a(gt8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(jb0Var.a(gt8Var, longValue, i));
            Set set = ((kb0) jb0Var.b.get(gt8Var)).c;
            Long l = valueOf;
            if (set.contains(v0a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(v0a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(v0a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ht8.a(gt8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(jb0Var.a(gt8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = rb0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = b1f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // zg7
    public final void a() {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    @Override // e5a
    public final void b(l48 l48Var) {
        long d;
        ((h0c) this.c).getClass();
        String str = wjc.a;
        h0c h0cVar = (h0c) this.c;
        synchronized (h0cVar) {
            long j = h0cVar.c;
            d = j != -9223372036854775807L ? j + h0cVar.b : h0cVar.d();
        }
        long e = ((h0c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        mr4 mr4Var = (mr4) this.b;
        if (e != mr4Var.y) {
            lr4 a = mr4Var.a();
            a.x = e;
            mr4 mr4Var2 = new mr4(a);
            this.b = mr4Var2;
            ((j9c) this.d).g(mr4Var2);
        }
        int a2 = l48Var.a();
        ((j9c) this.d).e(a2, l48Var);
        ((j9c) this.d).a(d, 1, a2, 0, null);
    }

    @Override // e5a
    public final void c(h0c h0cVar, ga4 ga4Var, ydc ydcVar) {
        this.c = h0cVar;
        ydcVar.a();
        ydcVar.b();
        j9c e0 = ga4Var.e0(ydcVar.d, 5);
        this.d = e0;
        e0.g((mr4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(tn5 tn5Var, lv2 lv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((m45) tn5Var).a);
        sd4 sd4Var = (sd4) this.c;
        zh6 zh6Var = new zh6(arrayList, false, false);
        sd4Var.getClass();
        grb b = hrb.b();
        b.a = new hkd((Object) zh6Var, (byte) 2);
        b.d = (char) 2426;
        sd4Var.e(0, b.a()).addOnCompleteListener(new j45(lv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // zh9
    public final void d() {
        fkc fkcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (fkcVar = (fkc) this.c) != null) {
            zArr[0] = true;
            fkcVar.a(Boolean.TRUE);
        }
        pl.f3(new i((c41) this.d, b), 200L);
    }

    @Override // ku5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // l39
    public final Object get() {
        Context context = (Context) ((ru5) this.b).a;
        jz2 jz2Var = (jz2) ((ru5) this.c).a;
        jga jgaVar = (jga) ((k39) this.d).get();
        context.getClass();
        jz2Var.getClass();
        jgaVar.getClass();
        byte b = 4;
        return lm4.a(jgaVar, new e59(new a2(jgaVar, b), b), wme.a(jz2Var), new km4(context, (byte) 1));
    }

    @Override // ku5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(lv2 lv2Var) {
        sd4 sd4Var = (sd4) this.b;
        sd4Var.getClass();
        grb b = hrb.b();
        b.a = aje.d;
        b.d = (char) 2414;
        sd4Var.e(0, b.a()).addOnCompleteListener(new j45(lv2Var, (byte) 0));
    }

    @Override // ku5
    public final Uri h() {
        return (Uri) this.d;
    }

    @Override // de8
    public final void i(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((jea) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new bw8((Object) str, this.b, this.c, this.d, (byte) 7));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        no noVar = yh6.a;
        no noVar2 = sd4.r;
        z35 z35Var = z35.c;
        jo joVar = ko.g;
        this.b = new sd4(context, noVar2, joVar, z35Var);
        this.c = new sd4(context, noVar2, joVar, z35Var);
    }

    @Override // xv4
    public final void j(Throwable th) {
        y27 y27Var = (y27) this.d;
        ct ctVar = y27Var.h;
        z27 z27Var = (z27) this.b;
        y27Var.i.remove(z27Var);
    }

    @Override // ku5
    public final Object k() {
        return null;
    }

    @Override // zg7
    public final void l(boolean z) {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    public final void o() {
        z17 z17Var = (z17) this.b;
        if (z17Var != null) {
            int i = ((t35) this.d).n.d;
            m17 m17Var = (m17) z17Var.b;
            m17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            m17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final tn5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(rt7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        m45 m45Var = new m45();
        m45Var.a = locationRequest;
        return m45Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final un5 onCreateLocationServicesAPI(Context context, qn5 qn5Var, final rn5 rn5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        ct ctVar = new ct(0);
        ct ctVar2 = new ct(0);
        Object obj = b45.d;
        vv5 vv5Var = kfd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        no noVar = yh6.a;
        n4f.i(noVar, "Api must not be null");
        un5 un5Var = null;
        ctVar2.put(noVar, null);
        switch (noVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new l45(qn5Var));
        arrayList2.add(new e45() { // from class: i45
            @Override // e45
            public final void onConnectionFailed(su2 su2Var) {
                uh6 uh6Var = (uh6) rn5.this;
                if (uh6Var.M) {
                    return;
                }
                uh6Var.L = Boolean.FALSE;
                if (uh6Var.E) {
                    uh6Var.E = false;
                    uh6Var.p();
                }
            }
        });
        boolean z2 = true;
        n4f.a("must call addApi() to add at least one API", !ctVar2.isEmpty());
        wra wraVar = wra.a;
        no noVar2 = kfd.b;
        if (ctVar2.containsKey(noVar2)) {
            wraVar = (wra) ctVar2.get(noVar2);
        }
        jg4 jg4Var = new jg4(hashSet, ctVar, packageName, name, wraVar);
        Map map = (Map) jg4Var.d;
        ct ctVar3 = new ct(0);
        ct ctVar4 = new ct(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((at) ctVar2.keySet()).iterator();
        no noVar3 = null;
        while (true) {
            zs zsVar = (zs) it;
            if (!zsVar.hasNext()) {
                jg4 jg4Var2 = jg4Var;
                ct ctVar5 = ctVar3;
                ct ctVar6 = ctVar4;
                no noVar4 = noVar3;
                un5 un5Var2 = un5Var;
                Looper looper = mainLooper;
                if (noVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = noVar4.c;
                    if (!equals) {
                        xob.c(wx6.o("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return un5Var2;
                    }
                }
                jed jedVar = new jed(context2, new ReentrantLock(), looper, jg4Var2, ctVar5, arrayList, arrayList2, ctVar6, jed.f(ctVar6.values(), true), arrayList3);
                Set set = f45.a;
                synchronized (set) {
                    set.add(jedVar);
                }
                qj4 qj4Var = new qj4((byte) 5, false);
                qj4Var.b = jedVar;
                return qj4Var;
            }
            un5 un5Var3 = un5Var;
            no noVar5 = (no) zsVar.next();
            Object obj2 = ctVar2.get(noVar5);
            boolean z3 = map.get(noVar5) != null ? z2 : z;
            ctVar3.put(noVar5, Boolean.valueOf(z3));
            ct ctVar7 = ctVar4;
            fgd fgdVar = new fgd(noVar5, z3);
            arrayList3.add(fgdVar);
            Map map2 = map;
            jg4 jg4Var3 = jg4Var;
            Looper looper2 = mainLooper;
            no noVar6 = noVar3;
            ct ctVar8 = ctVar3;
            ct ctVar9 = ctVar2;
            w35 a = noVar5.a.a(context2, looper2, jg4Var3, obj2, fgdVar, fgdVar);
            ctVar7.put(noVar5.b, a);
            w35 w35Var = a;
            w35Var.getClass();
            if (!(w35Var instanceof xgd)) {
                un5Var = un5Var3;
                mainLooper = looper2;
                jg4Var = jg4Var3;
                ctVar4 = ctVar7;
                noVar3 = noVar6;
                map = map2;
                ctVar3 = ctVar8;
                z = false;
                z2 = true;
            } else {
                if (noVar6 != null) {
                    String str2 = noVar5.c;
                    String str3 = noVar6.c;
                    xob.c(wx6.p(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return un5Var3;
                }
                mainLooper = looper2;
                jg4Var = jg4Var3;
                ctVar4 = ctVar7;
                noVar3 = noVar5;
                map = map2;
                ctVar3 = ctVar8;
                z = false;
                z2 = true;
                un5Var = un5Var3;
            }
            ctVar2 = ctVar9;
        }
    }

    @Override // zmc
    public final void onError(bnc bncVar, Exception exc) {
        khb khbVar = ((dt8) this.d).O;
        if (khbVar != null) {
            khbVar.run();
        }
    }

    @Override // zmc
    public final void onRenderedFirstFrame() {
        lfb lfbVar = (lfb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        dt8 dt8Var = (dt8) this.d;
        m10 m10Var = dt8Var.I;
        if (m10Var != null && m10Var.g) {
            int i = dt8Var.f;
            int i2 = dt8Var.h;
            m10Var.d = true;
            m10Var.e = i;
            m10Var.f = i2;
            ix4 ix4Var = (ix4) m10Var.c;
            if (ix4Var != null) {
                ix4Var.a(Integer.valueOf(i), Integer.valueOf(m10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            amc amcVar = dt8Var.n;
            if (amcVar != null) {
                if (m10Var == null || !m10Var.g) {
                    amcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new ro8(this, lfbVar, (byte) 7)).start();
                    return;
                }
                return;
            }
            return;
        }
        dt8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = dt8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (lfbVar.M0 == dt8Var.a) {
                lfbVar.M0 = null;
            }
            dt8Var.a = null;
            dt8Var.invalidate();
        }
    }

    @Override // zmc
    public final void onStateChanged(boolean z, int i) {
        dt8 dt8Var = (dt8) this.d;
        bnc bncVar = dt8Var.e;
        if (bncVar == null) {
            return;
        }
        boolean c0 = bncVar.c0();
        bt8 bt8Var = dt8Var.L;
        if (c0) {
            pl.e3(bt8Var);
        } else {
            pl.r(bt8Var);
        }
    }

    @Override // xv4
    public final void onSuccess(Object obj) {
        d17 d17Var = (d17) obj;
        List list = (List) ((y27) this.d).i.remove((z27) this.b);
        if (((y27) this.d).j.i() || d17Var == null) {
            return;
        }
        z17 z17Var = ((y27) this.d).g;
        f17 f17Var = (f17) this.c;
        z17Var.e(f17Var.a, f17Var, d17Var.a, d17Var.b);
        g27 g27Var = ((y27) this.d).j;
        f17 f17Var2 = (f17) this.c;
        if (!g27Var.x || !g27.j(f17Var2)) {
            g27Var.e.getClass();
        }
        y27 y27Var = (y27) this.d;
        d1 d1Var = y27Var.m;
        f17 f17Var3 = (f17) this.c;
        long j = y27Var.t;
        d1Var.removeMessages(1001, f17Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, f17Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((x27) it.next()).a((f17) this.c);
                } catch (RemoteException e) {
                    qnd.g("MediaSessionLegacyStub", "Exception in " + ((f17) this.c), e);
                }
            }
        }
    }

    @Override // zmc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // zmc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((dt8) this.d).h();
    }

    @Override // zmc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        dt8 dt8Var = (dt8) this.d;
        lfb lfbVar = (lfb) this.b;
        if (lfbVar != null) {
            kfb V = dt8Var.e.V(lfbVar.d1);
            lfbVar.d1 = V;
            amc amcVar = dt8Var.n;
            if (amcVar != null) {
                amcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        dt8Var.f = i4;
        int i5 = (int) (i2 * f);
        dt8Var.h = i5;
        if (lfbVar != null && (lfbVar.k0 != i4 || lfbVar.l0 != i5)) {
            lfbVar.k0 = i4;
            lfbVar.l0 = i5;
            lfbVar.z();
        }
        dt8Var.a();
        amc amcVar2 = dt8Var.n;
        if (amcVar2 != null) {
            int i6 = dt8Var.f;
            int i7 = dt8Var.h;
            amcVar2.d = i6;
            amcVar2.e = i7;
            vi4 vi4Var = amcVar2.b;
            if (vi4Var != null) {
                vi4Var.postRunnable(new si4(vi4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(sn5 sn5Var) {
        k45 k45Var = (k45) ((HashMap) this.d).remove(sn5Var);
        if (k45Var != null) {
            sd4 sd4Var = (sd4) this.b;
            sd4Var.getClass();
            String simpleName = k45.class.getSimpleName();
            n4f.g(simpleName, "Listener type must not be empty");
            sd4Var.c(new hc6(k45Var, simpleName), 2418).continueWith(pq3.c, il7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(tn5 tn5Var, sn5 sn5Var) {
        k45 k45Var = (k45) ((HashMap) this.d).remove(sn5Var);
        if (k45Var != null) {
            sd4 sd4Var = (sd4) this.b;
            sd4Var.getClass();
            String simpleName = k45.class.getSimpleName();
            n4f.g(simpleName, "Listener type must not be empty");
            sd4Var.c(new hc6(k45Var, simpleName), 2418).continueWith(pq3.c, il7.e);
        }
        k45 k45Var2 = new k45(sn5Var);
        ((HashMap) this.d).put(sn5Var, k45Var2);
        ((sd4) this.b).j(((m45) tn5Var).a, k45Var2, Looper.getMainLooper());
    }

    public final sm5 s() {
        HttpsURLConnection httpsURLConnection;
        z17.z();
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
                return new sm5(responseCode, sb);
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
                return ((mo3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                f99 f99Var = (f99) this.b;
                sb.append(f99Var.b);
                sb.append(", ");
                sb.append(f99Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((yj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                xk7 xk7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xk7 xk7Var2 = (xk7) obj;
                    if (xk7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(xk7Var2.toString());
                    xk7Var = xk7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                cq4 cq4Var = (cq4) this.b;
                String str = "";
                while (true) {
                    cq4Var = (cq4) cq4Var.c;
                    if (cq4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = cq4Var.b;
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

    public final jn5 u(kn5 kn5Var) {
        InputStream inputStream;
        int i = kn5Var.c;
        InputStream inputStream2 = (f99) this.b;
        if (kn5Var.d) {
            qj4 qj4Var = (qj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((h61) qj4Var.b).read(bArr, i2, i - i2);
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
        if (kn5Var.f) {
            throw new hn5("Frame encryption is not supported");
        }
        if (kn5Var.e) {
            i = kn5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new jn5(inputStream, kn5Var.b, i, (mn5) this.c, kn5Var);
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

    public final int x(nlc nlcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xk7 xk7Var = (xk7) obj;
            int i3 = xk7Var.d;
            gl7 gl7Var = xk7Var.a;
            int a = gl7Var.a(nlcVar);
            int i4 = a + 4;
            int ordinal = gl7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += xk7Var.a() << 3;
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
        iq5 iq5Var;
        if (((xx6) this.d).a("gcm.n.noui")) {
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
        String e = ((xx6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                iq5Var = new iq5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (iq5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                iq5Var.b = executorService.submit(new oh5(iq5Var, taskCompletionSource, (byte) 4));
                iq5Var.c = taskCompletionSource.getTask();
            }
            y17 a = wo2.a((FirebaseMessagingService) this.c, (xx6) this.d);
            eu7 eu7Var = (eu7) a.b;
            if (iq5Var != null) {
                try {
                    Task task = iq5Var.c;
                    n4f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    eu7Var.g(bitmap);
                    yt7 yt7Var = new yt7();
                    yt7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    yt7Var.f = null;
                    yt7Var.g = true;
                    eu7Var.i(yt7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    iq5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    iq5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((eu7) a.b).b());
            return true;
        }
        iq5Var = null;
        if (iq5Var != null) {
        }
        y17 a2 = wo2.a((FirebaseMessagingService) this.c, (xx6) this.d);
        eu7 eu7Var2 = (eu7) a2.b;
        if (iq5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((eu7) a2.b).b());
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

    @Override // de8
    public final void G() {
    }

    @Override // zh9
    public final void f() {
    }

    @Override // ku5
    public final void g() {
    }

    @Override // ku5
    public final void m() {
    }

    @Override // zh9
    public final void n() {
    }

    @Override // zmc
    public final void onSeekFinished(ck ckVar) {
    }

    @Override // zmc
    public final void onSeekStarted(ck ckVar) {
    }

    @Override // zmc
    public final void onRenderedFirstFrame(ck ckVar) {
    }

    public /* synthetic */ oo3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ oo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ oo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public oo3(byte b) {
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
                this.b = new pd0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public oo3(InputStream inputStream, long j, int i, mn5 mn5Var) {
        this.a = (byte) 11;
        f99 f99Var = new f99(inputStream, j, i);
        this.b = f99Var;
        this.d = new qj4((Object) f99Var, (byte) 8);
        this.c = mn5Var;
    }

    public oo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public oo3(String str, bl9[] bl9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = bl9VarArr;
        this.d = null;
    }

    public oo3(FirebaseMessagingService firebaseMessagingService, xx6 xx6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = xx6Var;
    }

    public oo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public oo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                lr4 lr4Var = new lr4();
                lr4Var.r = uk7.n("video/mp2t");
                lr4Var.s = uk7.n(str);
                this.b = new mr4(lr4Var);
                break;
            default:
                cq4 cq4Var = new cq4((byte) 12);
                this.b = cq4Var;
                this.d = cq4Var;
                this.c = str;
                break;
        }
    }

    public oo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public oo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public oo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ oo3(byte b, boolean z) {
        this.a = b;
    }

    public oo3(y27 y27Var, z27 z27Var, v27 v27Var, f17 f17Var) {
        this.a = (byte) 18;
        this.d = y27Var;
        this.b = z27Var;
        this.c = f17Var;
    }
}
