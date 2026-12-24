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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ue3 implements v79, ILocationServiceProvider, ex5, cx4, gm1, ek7, f9a, atc, di8, im9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public ue3(sl4 sl4Var, nrc nrcVar, ao7 ao7Var) {
        ko7 ko7Var;
        int i;
        int i2;
        this.a = (byte) 24;
        this.d = sl4Var;
        this.b = new ArrayList();
        ao7 ao7Var2 = ao7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ko7Var = ko7.n;
            if (ao7Var2 == null) {
                break;
            }
            int i5 = ao7Var2.c;
            int i6 = i3 + ao7Var2.d;
            ao7 ao7Var3 = ao7Var2.e;
            int i7 = i4;
            ko7 ko7Var2 = ao7Var2.a;
            boolean z = (ko7Var2 == ko7.h && ao7Var3 == null && i5 != 0) || !(ao7Var3 == null || i5 == ao7Var3.c);
            i = z ? 1 : i7;
            if (ao7Var3 == null || ao7Var3.a != ko7Var2 || z) {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var2, ao7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var, ao7Var2.b, ao7Var2.c, 0));
            }
            i4 = i;
            ao7Var2 = ao7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = sl4Var.a;
        o74 o74Var = (o74) sl4Var.d;
        if (z2) {
            bo7 bo7Var = (bo7) ((ArrayList) this.b).get(0);
            if (bo7Var != null && bo7Var.a != ko7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new bo7(this, ko7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((bo7) ((ArrayList) this.b).get(0)).a == ko7Var ? 1 : 0, new bo7(this, ko7.s, 0, 0, 0));
        }
        int i9 = nrcVar.a;
        int i10 = 26;
        int F = vu8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int w = w(nrcVar);
        while (i9 < i10 && !j64.d(w, nrc.c(i9), o74Var)) {
            i9++;
        }
        while (i9 > i && j64.d(w, nrc.c(i9 - 1), o74Var)) {
            i9--;
        }
        this.c = nrc.c(i9);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static StringBuilder B(String str) {
        StringBuilder sb;
        boolean z;
        byte[] I;
        char c;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            boolean z2 = false;
            boolean z3 = false;
            ue3 ue3Var = null;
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
                            ue3Var = new ue3((byte) 22, z2);
                            ue3Var.c = new ArrayList();
                            ue3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && ue3Var != null) {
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
                        if (strArr.length < 2 || ue3Var == null) {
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
                            ue3Var.b = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.k1((String) ue3Var.b))) != null && I.length != 0) {
                                ue3Var.b = new String(I, str4);
                            }
                            ue3Var.b = ((String) ue3Var.b).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) ue3Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) ue3Var.c).add(str5);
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
                zf4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) ue3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) ue3Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(mh8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) ue3Var.c).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(mh8.g().f((String) ((ArrayList) ue3Var.c).get(i4)));
            }
            if (!TextUtils.isEmpty((String) ue3Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) ue3Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static String p(String str, HashMap hashMap) {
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
            return ho4.x(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final String A() {
        if (!y()) {
            ad5.n();
            return null;
        }
        String str = (String) this.d;
        this.d = null;
        return str;
    }

    public final void C(hk hkVar) {
        vq8 vq8Var = (vq8) ((HashMap) this.b).remove(hkVar);
        vq8Var.getClass();
        ve3 ve3Var = (ve3) ((we3) this.d).o.get(vq8Var);
        if (ve3Var != null) {
            synchronized (ve3Var) {
                ve3Var.d--;
            }
        }
    }

    public final void D(cc0 cc0Var, int i, boolean z) {
        char c;
        ub0 ub0Var = (ub0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = cc0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        fx8 fx8Var = cc0Var.c;
        adler32.update(allocate.putInt(gx8.a(fx8Var)).array());
        byte[] bArr = cc0Var.b;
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
                        g7f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((w2a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(gx8.a(fx8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(fx8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(fx8Var)).c;
            Long l = valueOf;
            if (set.contains(y4a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(y4a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(y4a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", gx8.a(fx8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ub0Var.a(fx8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = g7f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public final synchronized void E() {
        ((we3) this.d).c.E();
    }

    @Override // ek7
    public final void a() {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override // f9a
    public final void b(m88 m88Var) {
        long d;
        ((w5c) this.c).getClass();
        String str = spc.a;
        w5c w5cVar = (w5c) this.c;
        synchronized (w5cVar) {
            long j = w5cVar.c;
            d = j != -9223372036854775807L ? j + w5cVar.b : w5cVar.d();
        }
        long e = ((w5c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        is4 is4Var = (is4) this.b;
        if (e != is4Var.y) {
            hs4 a = is4Var.a();
            a.x = e;
            is4 is4Var2 = new is4(a);
            this.b = is4Var2;
            ((wec) this.d).g(is4Var2);
        }
        int a2 = m88Var.a();
        ((wec) this.d).e(a2, m88Var);
        ((wec) this.d).a(d, 1, a2, 0, null);
    }

    @Override // f9a
    public final void c(w5c w5cVar, bb4 bb4Var, ljc ljcVar) {
        this.c = w5cVar;
        ljcVar.a();
        ljcVar.b();
        wec r0 = bb4Var.r0(ljcVar.d, 5);
        this.d = r0;
        r0.g((is4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(nq5 nq5Var, dw2 dw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((z65) nq5Var).a);
        ne4 ne4Var = (ne4) this.d;
        vk6 vk6Var = new vk6(arrayList, false, false);
        ne4Var.getClass();
        kwb b = lwb.b();
        b.a = new rdd((Object) vk6Var, (byte) 7);
        b.d = (char) 2426;
        ne4Var.e(0, b.a()).addOnCompleteListener(new w65(dw2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // im9
    public final void d() {
        cqc cqcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (cqcVar = (cqc) this.c) != null) {
            zArr[0] = true;
            cqcVar.a(Boolean.TRUE);
        }
        bm.h3(new i((j41) this.d, b), 200L);
    }

    @Override // ek7
    public final void e() {
        ((fr1) this.b).c(false);
        ((e) this.c).presentFragment(new zv1((Bundle) this.d));
    }

    @Override // ex5
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override // w79
    public final Object get() {
        Context context = (Context) ((kx5) this.b).a;
        a03 a03Var = (a03) ((kx5) this.c).a;
        tka tkaVar = (tka) ((v79) this.d).get();
        context.getClass();
        a03Var.getClass();
        tkaVar.getClass();
        return cn4.a(tkaVar, new wh8((Object) new a2((Object) tkaVar, (byte) 4), (byte) 8), use.a(a03Var), new bn4(context, (byte) 1));
    }

    @Override // ex5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(dw2 dw2Var) {
        ne4 ne4Var = (ne4) this.c;
        ne4Var.getClass();
        kwb b = lwb.b();
        b.a = gpe.d;
        b.d = (char) 2414;
        ne4Var.e(0, b.a()).addOnCompleteListener(new w65(dw2Var, (byte) 0));
    }

    @Override // ex5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        ap apVar = uk6.a;
        ap apVar2 = ne4.r;
        m65 m65Var = m65.c;
        wo woVar = xo.g;
        this.c = new ne4(context, apVar2, woVar, m65Var);
        this.d = new ne4(context, apVar2, woVar, m65Var);
    }

    @Override // di8
    public final void j(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((oia) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new zz8((Object) str, this.b, this.c, this.d, (byte) 6));
    }

    @Override // ex5
    public final Object k() {
        return null;
    }

    @Override // cx4
    public final void m(Throwable th) {
        z57 z57Var = (z57) this.d;
        pt ptVar = z57Var.h;
        a67 a67Var = (a67) this.b;
        z57Var.i.remove(a67Var);
    }

    public final void o() {
        b57 b57Var = (b57) this.b;
        if (b57Var != null) {
            int i = ((h65) this.d).n.d;
            o47 o47Var = (o47) b57Var.b;
            o47Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            o47Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final nq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(xw7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        z65 z65Var = new z65();
        z65Var.a = locationRequest;
        return z65Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final oq5 onCreateLocationServicesAPI(Context context, kq5 kq5Var, final lq5 lq5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        pt ptVar = new pt(0);
        pt ptVar2 = new pt(0);
        Object obj = o65.d;
        oy5 oy5Var = rld.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = uk6.a;
        saf.i(apVar, "Api must not be null");
        oq5 oq5Var = null;
        ptVar2.put(apVar, null);
        switch (apVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new y65(kq5Var));
        arrayList2.add(new r65() { // from class: v65
            @Override // r65
            public final void onConnectionFailed(kv2 kv2Var) {
                qk6 qk6Var = (qk6) lq5.this;
                if (qk6Var.M) {
                    return;
                }
                qk6Var.L = Boolean.FALSE;
                if (qk6Var.E) {
                    qk6Var.E = false;
                    qk6Var.p();
                }
            }
        });
        boolean z2 = true;
        saf.a("must call addApi() to add at least one API", !ptVar2.isEmpty());
        ewa ewaVar = ewa.a;
        ap apVar2 = rld.b;
        if (ptVar2.containsKey(apVar2)) {
            ewaVar = (ewa) ptVar2.get(apVar2);
        }
        eh4 eh4Var = new eh4(hashSet, ptVar, packageName, name, ewaVar);
        Map map = (Map) eh4Var.d;
        pt ptVar3 = new pt(0);
        pt ptVar4 = new pt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        ap apVar3 = null;
        while (true) {
            mt mtVar = (mt) it;
            if (!mtVar.hasNext()) {
                eh4 eh4Var2 = eh4Var;
                pt ptVar5 = ptVar3;
                pt ptVar6 = ptVar4;
                ap apVar4 = apVar3;
                oq5 oq5Var2 = oq5Var;
                Looper looper = mainLooper;
                if (apVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = apVar4.c;
                    if (!equals) {
                        cub.b(ho4.x("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return oq5Var2;
                    }
                }
                qkd qkdVar = new qkd(context2, new ReentrantLock(), looper, eh4Var2, ptVar5, arrayList, arrayList2, ptVar6, qkd.g(ptVar6.values(), true), arrayList3);
                Set set = s65.a;
                synchronized (set) {
                    set.add(qkdVar);
                }
                gm3 gm3Var = new gm3((byte) 9, false);
                gm3Var.b = qkdVar;
                return gm3Var;
            }
            oq5 oq5Var3 = oq5Var;
            ap apVar5 = (ap) mtVar.next();
            Object obj2 = ptVar2.get(apVar5);
            boolean z3 = map.get(apVar5) != null ? z2 : z;
            ptVar3.put(apVar5, Boolean.valueOf(z3));
            pt ptVar7 = ptVar4;
            lmd lmdVar = new lmd(apVar5, z3);
            arrayList3.add(lmdVar);
            Map map2 = map;
            eh4 eh4Var3 = eh4Var;
            Looper looper2 = mainLooper;
            ap apVar6 = apVar3;
            pt ptVar8 = ptVar3;
            pt ptVar9 = ptVar2;
            k65 a = apVar5.a.a(context2, looper2, eh4Var3, obj2, lmdVar, lmdVar);
            ptVar7.put(apVar5.b, a);
            k65 k65Var = a;
            k65Var.getClass();
            if (!(k65Var instanceof dnd)) {
                oq5Var = oq5Var3;
                mainLooper = looper2;
                eh4Var = eh4Var3;
                ptVar4 = ptVar7;
                apVar3 = apVar6;
                map = map2;
                ptVar3 = ptVar8;
                z = false;
                z2 = true;
            } else {
                if (apVar6 != null) {
                    String str2 = apVar5.c;
                    String str3 = apVar6.c;
                    cub.b(j47.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return oq5Var3;
                }
                mainLooper = looper2;
                eh4Var = eh4Var3;
                ptVar4 = ptVar7;
                apVar3 = apVar5;
                map = map2;
                ptVar3 = ptVar8;
                z = false;
                z2 = true;
                oq5Var = oq5Var3;
            }
            ptVar2 = ptVar9;
        }
    }

    @Override // atc
    public final void onError(ctc ctcVar, Exception exc) {
        gmb gmbVar = ((cx8) this.d).O;
        if (gmbVar != null) {
            gmbVar.run();
        }
    }

    @Override // atc
    public final void onRenderedFirstFrame() {
        hkb hkbVar = (hkb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        cx8 cx8Var = (cx8) this.d;
        v10 v10Var = cx8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = cx8Var.f;
            int i2 = cx8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            ny4 ny4Var = (ny4) v10Var.c;
            if (ny4Var != null) {
                ny4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            bsc bscVar = cx8Var.n;
            if (bscVar != null) {
                if (v10Var == null || !v10Var.g) {
                    bscVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new vk8(this, hkbVar, (byte) 16)).start();
                    return;
                }
                return;
            }
            return;
        }
        cx8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = cx8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (hkbVar.M0 == cx8Var.a) {
                hkbVar.M0 = null;
            }
            cx8Var.a = null;
            cx8Var.invalidate();
        }
    }

    @Override // atc
    public final void onStateChanged(boolean z, int i) {
        cx8 cx8Var = (cx8) this.d;
        ctc ctcVar = cx8Var.e;
        if (ctcVar == null) {
            return;
        }
        boolean c0 = ctcVar.c0();
        bx8 bx8Var = cx8Var.L;
        if (c0) {
            bm.g3(bx8Var);
        } else {
            bm.r(bx8Var);
        }
    }

    @Override // cx4
    public final void onSuccess(Object obj) {
        e47 e47Var = (e47) obj;
        List list = (List) ((z57) this.d).i.remove((a67) this.b);
        if (((z57) this.d).j.i() || e47Var == null) {
            return;
        }
        b57 b57Var = ((z57) this.d).g;
        g47 g47Var = (g47) this.c;
        b57Var.a(g47Var.a, g47Var, e47Var.a, e47Var.b);
        i57 i57Var = ((z57) this.d).j;
        g47 g47Var2 = (g47) this.c;
        if (!i57Var.x || !i57.j(g47Var2)) {
            i57Var.e.getClass();
        }
        z57 z57Var = (z57) this.d;
        d1 d1Var = z57Var.m;
        g47 g47Var3 = (g47) this.c;
        long j = z57Var.t;
        d1Var.removeMessages(1001, g47Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, g47Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((y57) it.next()).a((g47) this.c);
                } catch (RemoteException e) {
                    rtd.g("MediaSessionLegacyStub", "Exception in " + ((g47) this.c), e);
                }
            }
        }
    }

    @Override // atc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // atc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((cx8) this.d).h();
    }

    @Override // atc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        cx8 cx8Var = (cx8) this.d;
        hkb hkbVar = (hkb) this.b;
        if (hkbVar != null) {
            gkb V = cx8Var.e.V(hkbVar.d1);
            hkbVar.d1 = V;
            bsc bscVar = cx8Var.n;
            if (bscVar != null) {
                bscVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        cx8Var.f = i4;
        int i5 = (int) (i2 * f);
        cx8Var.h = i5;
        if (hkbVar != null && (hkbVar.k0 != i4 || hkbVar.l0 != i5)) {
            hkbVar.k0 = i4;
            hkbVar.l0 = i5;
            hkbVar.z();
        }
        cx8Var.a();
        bsc bscVar2 = cx8Var.n;
        if (bscVar2 != null) {
            int i6 = cx8Var.f;
            int i7 = cx8Var.h;
            bscVar2.d = i6;
            bscVar2.e = i7;
            oj4 oj4Var = bscVar2.b;
            if (oj4Var != null) {
                oj4Var.postRunnable(new lj4(oj4Var, i6, i7, (byte) 0));
            }
        }
    }

    public final void q(Canvas canvas, RectF rectF, int i, float f) {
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

    public final mp5 r() {
        HttpsURLConnection httpsURLConnection;
        b57.v();
        InputStream inputStream = null;
        String sb = null;
        inputStream = null;
        try {
            String p = p((String) this.c, (HashMap) this.b);
            String concat = "GET Request URL: ".concat(p);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", concat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(p).openConnection();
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
                return new mp5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(mq5 mq5Var) {
        x65 x65Var = (x65) ((HashMap) this.b).remove(mq5Var);
        if (x65Var != null) {
            ne4 ne4Var = (ne4) this.c;
            ne4Var.getClass();
            String simpleName = x65.class.getSimpleName();
            saf.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new df6(x65Var, simpleName), 2418).continueWith(qr3.c, mo7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(nq5 nq5Var, mq5 mq5Var) {
        x65 x65Var = (x65) ((HashMap) this.b).remove(mq5Var);
        if (x65Var != null) {
            ne4 ne4Var = (ne4) this.c;
            ne4Var.getClass();
            String simpleName = x65.class.getSimpleName();
            saf.g(simpleName, "Listener type must not be empty");
            ne4Var.c(new df6(x65Var, simpleName), 2418).continueWith(qr3.c, mo7.e);
        }
        x65 x65Var2 = new x65(mq5Var);
        ((HashMap) this.b).put(mq5Var, x65Var2);
        ((ne4) this.c).j(((z65) nq5Var).a, x65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final dq5 t(eq5 eq5Var) {
        InputStream inputStream;
        int i = eq5Var.c;
        InputStream inputStream2 = (nd9) this.b;
        if (eq5Var.d) {
            gm3 gm3Var = (gm3) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((r61) gm3Var.b).read(bArr, i2, i - i2);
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
        if (eq5Var.f) {
            throw new bq5("Frame encryption is not supported");
        }
        if (eq5Var.e) {
            i = eq5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new dq5(inputStream, eq5Var.b, i, (gq5) this.c, eq5Var);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 1:
                return ((np3) this.b).a + ":" + ((String) this.c);
            case 12:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                nd9 nd9Var = (nd9) this.b;
                sb.append(nd9Var.b);
                sb.append(", ");
                sb.append(nd9Var.f());
                sb.append(" left]");
                return sb.toString();
            case 15:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.b) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.c) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 24:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                bo7 bo7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bo7 bo7Var2 = (bo7) obj;
                    if (bo7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(bo7Var2.toString());
                    bo7Var = bo7Var2;
                }
                return sb2.toString();
            case 25:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                xq4 xq4Var = (xq4) this.c;
                String str = "";
                while (true) {
                    xq4Var = (xq4) xq4Var.c;
                    if (xq4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = xq4Var.b;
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

    public final int w(nrc nrcVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bo7 bo7Var = (bo7) obj;
            int i3 = bo7Var.d;
            ko7 ko7Var = bo7Var.a;
            int a = ko7Var.a(nrcVar);
            int i4 = a + 4;
            int ordinal = ko7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += bo7Var.a() << 3;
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
    public final boolean x() {
        dt5 dt5Var;
        if (((y07) this.d).a("gcm.n.noui")) {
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
        String e = ((y07) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                dt5Var = new dt5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (dt5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                dt5Var.b = executorService.submit(new ek5(dt5Var, taskCompletionSource, (byte) 7));
                dt5Var.c = taskCompletionSource.getTask();
            }
            vj2 a = pp2.a((FirebaseMessagingService) this.c, (y07) this.d);
            kx7 kx7Var = (kx7) a.b;
            if (dt5Var != null) {
                try {
                    Task task = dt5Var.c;
                    saf.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    kx7Var.g(bitmap);
                    ex7 ex7Var = new ex7();
                    ex7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    ex7Var.f = null;
                    ex7Var.g = true;
                    kx7Var.i(ex7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    dt5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    dt5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((kx7) a.b).b());
            return true;
        }
        dt5Var = null;
        if (dt5Var != null) {
        }
        vj2 a2 = pp2.a((FirebaseMessagingService) this.c, (y07) this.d);
        kx7 kx7Var2 = (kx7) a2.b;
        if (dt5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((kx7) a2.b).b());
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

    @Override // di8
    public final void f0() {
    }

    @Override // im9
    public final void g() {
    }

    @Override // ex5
    public final void h() {
    }

    @Override // im9
    public final void l() {
    }

    @Override // ex5
    public final void n() {
    }

    @Override // atc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // atc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // atc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public /* synthetic */ ue3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ ue3(Object obj, Object obj2, Object obj3, byte b, byte b2) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ue3(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.b = obj3;
        this.c = obj;
        this.d = obj2;
    }

    public ue3(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new HashMap();
                break;
            case 9:
                this.b = new Paint[4];
                this.d = new Matrix();
                break;
            case 15:
                this.b = "    ";
                this.c = TeXSymbolParser.TYPE_ATTR;
                this.d = tk2.a;
                break;
            default:
                this.b = new ae0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public ue3(InputStream inputStream, long j, int i, gq5 gq5Var) {
        this.a = (byte) 12;
        nd9 nd9Var = new nd9(inputStream, j, i);
        this.b = nd9Var;
        this.d = new gm3((Object) nd9Var, (byte) 12);
        this.c = gq5Var;
    }

    public ue3(String str, HashMap hashMap) {
        this.a = (byte) 11;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public ue3(Runnable runnable) {
        this.a = (byte) 20;
        this.d = new CopyOnWriteArrayList();
        this.b = new HashMap();
        this.c = runnable;
    }

    public ue3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 26:
                hs4 hs4Var = new hs4();
                hs4Var.r = yn7.n("video/mp2t");
                hs4Var.s = yn7.n(str);
                this.b = new is4(hs4Var);
                break;
            default:
                xq4 xq4Var = new xq4((byte) 12);
                this.c = xq4Var;
                this.d = xq4Var;
                this.b = str;
                break;
        }
    }

    public ue3(Signature signature) {
        this.a = (byte) 3;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public ue3(Cipher cipher) {
        this.a = (byte) 3;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public ue3(Mac mac) {
        this.a = (byte) 3;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ ue3(byte b, boolean z) {
        this.a = b;
    }

    public ue3(we3 we3Var, vq8 vq8Var) {
        this.a = (byte) 0;
        this.d = we3Var;
        this.b = new HashMap();
        this.c = vq8Var;
    }

    public ue3(z57 z57Var, a67 a67Var, x57 x57Var, g47 g47Var) {
        this.a = (byte) 19;
        this.d = z57Var;
        this.b = a67Var;
        this.c = g47Var;
    }

    public ue3(h65 h65Var, b57 b57Var) {
        this.a = (byte) 7;
        this.d = h65Var;
        this.b = b57Var;
    }

    public ue3(ArrayDeque arrayDeque, BufferedReader bufferedReader) {
        this.a = (byte) 10;
        this.c = arrayDeque;
        this.b = bufferedReader;
    }
}
