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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lp3 implements b69, ILocationServiceProvider, uw5, xw4, jm1, cj7, k7a, vpc, og8, nk9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public lp3(wl4 wl4Var, koc kocVar, ym7 ym7Var) {
        in7 in7Var;
        int i;
        int i2;
        this.a = (byte) 23;
        this.d = wl4Var;
        this.b = new ArrayList();
        ym7 ym7Var2 = ym7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            in7Var = in7.n;
            if (ym7Var2 == null) {
                break;
            }
            int i5 = ym7Var2.c;
            int i6 = i3 + ym7Var2.d;
            ym7 ym7Var3 = ym7Var2.e;
            int i7 = i4;
            in7 in7Var2 = ym7Var2.a;
            boolean z = (in7Var2 == in7.h && ym7Var3 == null && i5 != 0) || !(ym7Var3 == null || i5 == ym7Var3.c);
            i = z ? 1 : i7;
            if (ym7Var3 == null || ym7Var3.a != in7Var2 || z) {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var2, ym7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var, ym7Var2.b, ym7Var2.c, 0));
            }
            i4 = i;
            ym7Var2 = ym7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = wl4Var.a;
        r74 r74Var = (r74) wl4Var.d;
        if (z2) {
            zm7 zm7Var = (zm7) ((ArrayList) this.b).get(0);
            if (zm7Var != null && zm7Var.a != in7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new zm7(this, in7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((zm7) ((ArrayList) this.b).get(0)).a == in7Var ? 1 : 0, new zm7(this, in7.s, 0, 0, 0));
        }
        int i9 = kocVar.a;
        int i10 = 26;
        int F = ft8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int w = w(kocVar);
        while (i9 < i10 && !l64.d(w, koc.c(i9), r74Var)) {
            i9++;
        }
        while (i9 > i && l64.d(w, koc.c(i9 - 1), r74Var)) {
            i9--;
        }
        this.c = koc.c(i9);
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
            lp3 lp3Var = null;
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
                            lp3Var = new lp3((byte) 21, z2);
                            lp3Var.b = new ArrayList();
                            lp3Var.d = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && lp3Var != null) {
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
                        if (strArr.length < 2 || lp3Var == null) {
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
                            lp3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = bm.I(bm.j1((String) lp3Var.c))) != null && I.length != 0) {
                                lp3Var.c = new String(I, str4);
                            }
                            lp3Var.c = ((String) lp3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) lp3Var.d).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) lp3Var.b).add(str5);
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
                cg4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) lp3Var.d).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) lp3Var.d).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(yf8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) lp3Var.b).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(yf8.g().f((String) ((ArrayList) lp3Var.b).get(i4)));
            }
            if (!TextUtils.isEmpty((String) lp3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) lp3Var.c);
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
            return jo4.x(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final String A() {
        if (!y()) {
            j95.p();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void C(cc0 cc0Var, int i, boolean z) {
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
        pv8 pv8Var = cc0Var.c;
        adler32.update(allocate.putInt(qv8.a(pv8Var)).array());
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
                        d4f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((d1a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(qv8.a(pv8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(pv8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(pv8Var)).c;
            Long l = valueOf;
            if (set.contains(e3a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(e3a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(e3a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", qv8.a(pv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ub0Var.a(pv8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = d4f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // cj7
    public final void a() {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    @Override // k7a
    public final void b(v68 v68Var) {
        long d;
        ((g3c) this.c).getClass();
        String str = smc.a;
        g3c g3cVar = (g3c) this.c;
        synchronized (g3cVar) {
            long j = g3cVar.c;
            d = j != -9223372036854775807L ? j + g3cVar.b : g3cVar.d();
        }
        long e = ((g3c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        is4 is4Var = (is4) this.b;
        if (e != is4Var.y) {
            hs4 a = is4Var.a();
            a.x = e;
            is4 is4Var2 = new is4(a);
            this.b = is4Var2;
            ((hcc) this.d).g(is4Var2);
        }
        int a2 = v68Var.a();
        ((hcc) this.d).e(a2, v68Var);
        ((hcc) this.d).a(d, 1, a2, 0, null);
    }

    @Override // k7a
    public final void c(g3c g3cVar, eb4 eb4Var, xgc xgcVar) {
        this.c = g3cVar;
        xgcVar.a();
        xgcVar.b();
        hcc m0 = eb4Var.m0(xgcVar.d, 5);
        this.d = m0;
        m0.g((is4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(cq5 cq5Var, fw2 fw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((r65) cq5Var).a);
        qe4 qe4Var = (qe4) this.c;
        jk6 jk6Var = new jk6(arrayList, false, false);
        qe4Var.getClass();
        dub b = eub.b();
        b.a = new ejd((Object) jk6Var, (byte) 4);
        b.d = (char) 2426;
        qe4Var.e(0, b.a()).addOnCompleteListener(new o65(fw2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // nk9
    public final void d() {
        cnc cncVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (cncVar = (cnc) this.c) != null) {
            zArr[0] = true;
            cncVar.a(Boolean.TRUE);
        }
        bm.g3(new i((m41) this.d, b), 200L);
    }

    @Override // uw5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // og8
    public final void f(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((sga) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new iy8((Object) str, this.b, this.c, this.d, (byte) 8));
    }

    @Override // c69
    public final Object get() {
        Context context = (Context) ((ax5) this.b).a;
        d03 d03Var = (d03) ((ax5) this.c).a;
        xia xiaVar = (xia) ((b69) this.d).get();
        context.getClass();
        d03Var.getClass();
        xiaVar.getClass();
        return in4.a(xiaVar, new nx8((Object) new a2((Object) xiaVar, (byte) 4), (byte) 7), zpe.a(d03Var), new hn4(context, (byte) 1));
    }

    @Override // uw5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(fw2 fw2Var) {
        qe4 qe4Var = (qe4) this.b;
        qe4Var.getClass();
        dub b = eub.b();
        b.a = yle.d;
        b.d = (char) 2414;
        qe4Var.e(0, b.a()).addOnCompleteListener(new o65(fw2Var, (byte) 0));
    }

    @Override // uw5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        ap apVar = ik6.a;
        ap apVar2 = qe4.r;
        e65 e65Var = e65.c;
        wo woVar = xo.g;
        this.b = new qe4(context, apVar2, woVar, e65Var);
        this.c = new qe4(context, apVar2, woVar, e65Var);
    }

    @Override // uw5
    public final Object j() {
        return null;
    }

    @Override // xw4
    public final void l(Throwable th) {
        x47 x47Var = (x47) this.d;
        pt ptVar = x47Var.h;
        y47 y47Var = (y47) this.b;
        x47Var.i.remove(y47Var);
    }

    @Override // cj7
    public final void m(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        y37 y37Var = (y37) this.b;
        if (y37Var != null) {
            int i = ((y55) this.d).n.d;
            l37 l37Var = (l37) y37Var.b;
            l37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            l37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final cq5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(uv7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        r65 r65Var = new r65();
        r65Var.a = locationRequest;
        return r65Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final dq5 onCreateLocationServicesAPI(Context context, zp5 zp5Var, final aq5 aq5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        pt ptVar = new pt(0);
        pt ptVar2 = new pt(0);
        Object obj = g65.d;
        dy5 dy5Var = hid.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = ik6.a;
        n7f.i(apVar, "Api must not be null");
        dq5 dq5Var = null;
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
        arrayList.add(new q65(zp5Var));
        arrayList2.add(new j65() { // from class: n65
            @Override // j65
            public final void onConnectionFailed(mv2 mv2Var) {
                ek6 ek6Var = (ek6) aq5.this;
                if (ek6Var.M) {
                    return;
                }
                ek6Var.L = Boolean.FALSE;
                if (ek6Var.E) {
                    ek6Var.E = false;
                    ek6Var.p();
                }
            }
        });
        boolean z2 = true;
        n7f.a("must call addApi() to add at least one API", !ptVar2.isEmpty());
        nua nuaVar = nua.a;
        ap apVar2 = hid.b;
        if (ptVar2.containsKey(apVar2)) {
            nuaVar = (nua) ptVar2.get(apVar2);
        }
        hh4 hh4Var = new hh4(hashSet, ptVar, packageName, name, nuaVar);
        Map map = (Map) hh4Var.d;
        pt ptVar3 = new pt(0);
        pt ptVar4 = new pt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        ap apVar3 = null;
        while (true) {
            mt mtVar = (mt) it;
            if (!mtVar.hasNext()) {
                hh4 hh4Var2 = hh4Var;
                pt ptVar5 = ptVar3;
                pt ptVar6 = ptVar4;
                ap apVar4 = apVar3;
                dq5 dq5Var2 = dq5Var;
                Looper looper = mainLooper;
                if (apVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = apVar4.c;
                    if (!equals) {
                        vrb.b(jo4.x("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return dq5Var2;
                    }
                }
                ghd ghdVar = new ghd(context2, new ReentrantLock(), looper, hh4Var2, ptVar5, arrayList, arrayList2, ptVar6, ghd.i(ptVar6.values(), true), arrayList3);
                Set set = k65.a;
                synchronized (set) {
                    set.add(ghdVar);
                }
                yl4 yl4Var = new yl4((byte) 6, false);
                yl4Var.b = ghdVar;
                return yl4Var;
            }
            dq5 dq5Var3 = dq5Var;
            ap apVar5 = (ap) mtVar.next();
            Object obj2 = ptVar2.get(apVar5);
            boolean z3 = map.get(apVar5) != null ? z2 : z;
            ptVar3.put(apVar5, Boolean.valueOf(z3));
            pt ptVar7 = ptVar4;
            cjd cjdVar = new cjd(apVar5, z3);
            arrayList3.add(cjdVar);
            Map map2 = map;
            hh4 hh4Var3 = hh4Var;
            Looper looper2 = mainLooper;
            ap apVar6 = apVar3;
            pt ptVar8 = ptVar3;
            pt ptVar9 = ptVar2;
            b65 a = apVar5.a.a(context2, looper2, hh4Var3, obj2, cjdVar, cjdVar);
            ptVar7.put(apVar5.b, a);
            b65 b65Var = a;
            b65Var.getClass();
            if (!(b65Var instanceof vjd)) {
                dq5Var = dq5Var3;
                mainLooper = looper2;
                hh4Var = hh4Var3;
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
                    vrb.b(g37.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return dq5Var3;
                }
                mainLooper = looper2;
                hh4Var = hh4Var3;
                ptVar4 = ptVar7;
                apVar3 = apVar5;
                map = map2;
                ptVar3 = ptVar8;
                z = false;
                z2 = true;
                dq5Var = dq5Var3;
            }
            ptVar2 = ptVar9;
        }
    }

    @Override // vpc
    public final void onError(xpc xpcVar, Exception exc) {
        ikb ikbVar = ((mv8) this.d).O;
        if (ikbVar != null) {
            ikbVar.run();
        }
    }

    @Override // vpc
    public final void onRenderedFirstFrame() {
        iib iibVar = (iib) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        mv8 mv8Var = (mv8) this.d;
        v10 v10Var = mv8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = mv8Var.f;
            int i2 = mv8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            jy4 jy4Var = (jy4) v10Var.c;
            if (jy4Var != null) {
                jy4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            xoc xocVar = mv8Var.n;
            if (xocVar != null) {
                if (v10Var == null || !v10Var.g) {
                    xocVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new hl8((Object) this, (Object) iibVar, (byte) 11)).start();
                    return;
                }
                return;
            }
            return;
        }
        mv8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = mv8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (iibVar.M0 == mv8Var.a) {
                iibVar.M0 = null;
            }
            mv8Var.a = null;
            mv8Var.invalidate();
        }
    }

    @Override // vpc
    public final void onStateChanged(boolean z, int i) {
        mv8 mv8Var = (mv8) this.d;
        xpc xpcVar = mv8Var.e;
        if (xpcVar == null) {
            return;
        }
        boolean c0 = xpcVar.c0();
        kv8 kv8Var = mv8Var.L;
        if (c0) {
            bm.f3(kv8Var);
        } else {
            bm.r(kv8Var);
        }
    }

    @Override // xw4
    public final void onSuccess(Object obj) {
        b37 b37Var = (b37) obj;
        List list = (List) ((x47) this.d).i.remove((y47) this.b);
        if (((x47) this.d).j.i() || b37Var == null) {
            return;
        }
        y37 y37Var = ((x47) this.d).g;
        d37 d37Var = (d37) this.c;
        y37Var.d(d37Var.a, d37Var, b37Var.a, b37Var.b);
        g47 g47Var = ((x47) this.d).j;
        d37 d37Var2 = (d37) this.c;
        if (!g47Var.x || !g47.j(d37Var2)) {
            g47Var.e.getClass();
        }
        x47 x47Var = (x47) this.d;
        d1 d1Var = x47Var.m;
        d37 d37Var3 = (d37) this.c;
        long j = x47Var.t;
        d1Var.removeMessages(1001, d37Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, d37Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((w47) it.next()).a((d37) this.c);
                } catch (RemoteException e) {
                    nqd.g("MediaSessionLegacyStub", "Exception in " + ((d37) this.c), e);
                }
            }
        }
    }

    @Override // vpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // vpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((mv8) this.d).h();
    }

    @Override // vpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        mv8 mv8Var = (mv8) this.d;
        iib iibVar = (iib) this.b;
        if (iibVar != null) {
            hib V = mv8Var.e.V(iibVar.d1);
            iibVar.d1 = V;
            xoc xocVar = mv8Var.n;
            if (xocVar != null) {
                xocVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        mv8Var.f = i4;
        int i5 = (int) (i2 * f);
        mv8Var.h = i5;
        if (iibVar != null && (iibVar.k0 != i4 || iibVar.l0 != i5)) {
            iibVar.k0 = i4;
            iibVar.l0 = i5;
            iibVar.z();
        }
        mv8Var.a();
        xoc xocVar2 = mv8Var.n;
        if (xocVar2 != null) {
            int i6 = mv8Var.f;
            int i7 = mv8Var.h;
            xocVar2.d = i6;
            xocVar2.e = i7;
            sj4 sj4Var = xocVar2.b;
            if (sj4Var != null) {
                sj4Var.postRunnable(new oj4(sj4Var, i6, i7, (byte) 0));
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

    public final bp5 r() {
        HttpsURLConnection httpsURLConnection;
        y37.w();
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
                return new bp5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(bq5 bq5Var) {
        p65 p65Var = (p65) ((HashMap) this.d).remove(bq5Var);
        if (p65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = p65.class.getSimpleName();
            n7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new re6(p65Var, simpleName), 2418).continueWith(nr3.c, kn7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(cq5 cq5Var, bq5 bq5Var) {
        p65 p65Var = (p65) ((HashMap) this.d).remove(bq5Var);
        if (p65Var != null) {
            qe4 qe4Var = (qe4) this.b;
            qe4Var.getClass();
            String simpleName = p65.class.getSimpleName();
            n7f.g(simpleName, "Listener type must not be empty");
            qe4Var.c(new re6(p65Var, simpleName), 2418).continueWith(nr3.c, kn7.e);
        }
        p65 p65Var2 = new p65(bq5Var);
        ((HashMap) this.d).put(bq5Var, p65Var2);
        ((qe4) this.b).j(((r65) cq5Var).a, p65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final sp5 t(tp5 tp5Var) {
        InputStream inputStream;
        int i = tp5Var.c;
        InputStream inputStream2 = (rb9) this.b;
        if (tp5Var.d) {
            yl4 yl4Var = (yl4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u61) yl4Var.b).read(bArr, i2, i - i2);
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
        if (tp5Var.f) {
            throw new qp5("Frame encryption is not supported");
        }
        if (tp5Var.e) {
            i = tp5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new sp5(inputStream, tp5Var.b, i, (vp5) this.c, tp5Var);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((jp3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                rb9 rb9Var = (rb9) this.b;
                sb.append(rb9Var.b);
                sb.append(", ");
                sb.append(rb9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 23:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                zm7 zm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    zm7 zm7Var2 = (zm7) obj;
                    if (zm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(zm7Var2.toString());
                    zm7Var = zm7Var2;
                }
                return sb2.toString();
            case 24:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                yt4 yt4Var = (yt4) this.b;
                String str = "";
                while (true) {
                    yt4Var = (yt4) yt4Var.c;
                    if (yt4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = yt4Var.b;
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

    public final int w(koc kocVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            zm7 zm7Var = (zm7) obj;
            int i3 = zm7Var.d;
            in7 in7Var = zm7Var.a;
            int a = in7Var.a(kocVar);
            int i4 = a + 4;
            int ordinal = in7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += zm7Var.a() << 3;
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
        ss5 ss5Var;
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
                ss5Var = new ss5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (ss5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ss5Var.b = executorService.submit(new uj5(ss5Var, taskCompletionSource, (byte) 6));
                ss5Var.c = taskCompletionSource.getTask();
            }
            x37 a = rp2.a((FirebaseMessagingService) this.c, (wz6) this.d);
            hw7 hw7Var = (hw7) a.b;
            if (ss5Var != null) {
                try {
                    Task task = ss5Var.c;
                    n7f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    hw7Var.g(bitmap);
                    bw7 bw7Var = new bw7();
                    bw7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    bw7Var.f = null;
                    bw7Var.g = true;
                    hw7Var.i(bw7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ss5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ss5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((hw7) a.b).b());
            return true;
        }
        ss5Var = null;
        if (ss5Var != null) {
        }
        x37 a2 = rp2.a((FirebaseMessagingService) this.c, (wz6) this.d);
        hw7 hw7Var2 = (hw7) a2.b;
        if (ss5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((hw7) a2.b).b());
        return true;
    }

    public final boolean y() {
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

    public final void z(String str, String str2) {
        ((HashMap) this.d).put(str, str2);
    }

    @Override // og8
    public final void N() {
    }

    @Override // nk9
    public final void g() {
    }

    @Override // uw5
    public final void h() {
    }

    @Override // nk9
    public final void k() {
    }

    @Override // uw5
    public final void n() {
    }

    @Override // vpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // vpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // vpc
    public final void onRenderedFirstFrame(ok okVar) {
    }

    public /* synthetic */ lp3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ lp3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public /* synthetic */ lp3(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public lp3(byte b) {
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
                this.d = tk2.a;
                break;
            default:
                this.b = new ae0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public lp3(InputStream inputStream, long j, int i, vp5 vp5Var) {
        this.a = (byte) 11;
        rb9 rb9Var = new rb9(inputStream, j, i);
        this.b = rb9Var;
        this.d = new yl4((Object) rb9Var, (byte) 9);
        this.c = vp5Var;
    }

    public lp3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public lp3(FirebaseMessagingService firebaseMessagingService, wz6 wz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = wz6Var;
    }

    public lp3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public lp3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                hs4 hs4Var = new hs4();
                hs4Var.r = wm7.n("video/mp2t");
                hs4Var.s = wm7.n(str);
                this.b = new is4(hs4Var);
                break;
            default:
                yt4 yt4Var = new yt4((byte) 11, false);
                this.b = yt4Var;
                this.d = yt4Var;
                this.c = str;
                break;
        }
    }

    public lp3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public lp3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public lp3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ lp3(byte b, boolean z) {
        this.a = b;
    }

    public lp3(x47 x47Var, y47 y47Var, v47 v47Var, d37 d37Var) {
        this.a = (byte) 18;
        this.d = x47Var;
        this.b = y47Var;
        this.c = d37Var;
    }
}
