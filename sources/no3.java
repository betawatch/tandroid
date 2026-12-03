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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class no3 implements c29, ILocationServiceProvider, bu5, nv4, ng7, v3a, jlc, uc8, tg9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public no3(pk4 pk4Var, xjc xjcVar, kk7 kk7Var) {
        uk7 uk7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = pk4Var;
        this.d = new ArrayList();
        kk7 kk7Var2 = kk7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            uk7Var = uk7.n;
            if (kk7Var2 == null) {
                break;
            }
            int i5 = kk7Var2.c;
            int i6 = i3 + kk7Var2.d;
            kk7 kk7Var3 = kk7Var2.e;
            int i7 = i4;
            uk7 uk7Var2 = kk7Var2.a;
            boolean z = (uk7Var2 == uk7.h && kk7Var3 == null && i5 != 0) || !(kk7Var3 == null || i5 == kk7Var3.c);
            i = z ? 1 : i7;
            if (kk7Var3 == null || kk7Var3.a != uk7Var2 || z) {
                ((ArrayList) this.d).add(0, new lk7(this, uk7Var2, kk7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new lk7(this, uk7Var, kk7Var2.b, kk7Var2.c, 0));
            }
            i4 = i;
            kk7Var2 = kk7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = pk4Var.a;
        t64 t64Var = (t64) pk4Var.d;
        if (z2) {
            lk7 lk7Var = (lk7) ((ArrayList) this.d).get(0);
            if (lk7Var != null && lk7Var.a != uk7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new lk7(this, uk7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((lk7) ((ArrayList) this.d).get(0)).a == uk7Var ? 1 : 0, new lk7(this, uk7.s, 0, 0, 0));
        }
        int i9 = xjcVar.a;
        int i10 = 26;
        int F = np8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(xjcVar);
        while (i9 < i10 && !n54.d(x, xjc.c(i9), t64Var)) {
            i9++;
        }
        while (i9 > i && n54.d(x, xjc.c(i9 - 1), t64Var)) {
            i9--;
        }
        this.b = xjc.c(i9);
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
                ue4.g(e, true);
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
                    sb2.append(ec8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) no3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ec8.g().f((String) ((ArrayList) no3Var.d).get(i4)));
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
            return ig4.y(str, "?", sb2);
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
            u95.m();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void E(tj9 tj9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(tj9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) tj9Var, (tj9) serializable);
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
        vr8 vr8Var = qb0Var.c;
        adler32.update(allocate.putInt(wr8.a(vr8Var)).array());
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
                        kze.a(qb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((mx9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(wr8.a(vr8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ib0Var.a(vr8Var, longValue, i));
            Set set = ((jb0) ib0Var.b.get(vr8Var)).c;
            Long l = valueOf;
            if (set.contains(nz9.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(nz9.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(nz9.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", wr8.a(vr8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ib0Var.a(vr8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = qb0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = kze.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // ng7
    public final void a() {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    @Override // v3a
    public final void b(c38 c38Var) {
        long d;
        ((ryb) this.c).getClass();
        String str = gic.a;
        ryb rybVar = (ryb) this.c;
        synchronized (rybVar) {
            long j = rybVar.c;
            d = j != -9223372036854775807L ? j + rybVar.b : rybVar.d();
        }
        long e = ((ryb) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        cr4 cr4Var = (cr4) this.b;
        if (e != cr4Var.y) {
            br4 a = cr4Var.a();
            a.x = e;
            cr4 cr4Var2 = new cr4(a);
            this.b = cr4Var2;
            ((u7c) this.d).g(cr4Var2);
        }
        int a2 = c38Var.a();
        ((u7c) this.d).e(a2, c38Var);
        ((u7c) this.d).a(d, 1, a2, 0, null);
    }

    @Override // v3a
    public final void c(ryb rybVar, ga4 ga4Var, icc iccVar) {
        this.c = rybVar;
        iccVar.a();
        iccVar.b();
        u7c e0 = ga4Var.e0(iccVar.d, 5);
        this.d = e0;
        e0.g((cr4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(kn5 kn5Var, lv2 lv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((c45) kn5Var).a);
        id4 id4Var = (id4) this.c;
        nh6 nh6Var = new nh6(arrayList, false, false);
        id4Var.getClass();
        spb b = tpb.b();
        b.a = new u59(nh6Var, (byte) 27);
        b.d = (char) 2426;
        id4Var.e(0, b.a()).addOnCompleteListener(new z35(lv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // uc8
    public final void d(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((bda) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.c(new uu8((Object) str, this.b, this.c, this.d, (byte) 7));
    }

    @Override // tg9
    public final void e() {
        pic picVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (picVar = (pic) this.c) != null) {
            zArr[0] = true;
            picVar.a(Boolean.TRUE);
        }
        ol.e3(new i((b41) this.d, b), 200L);
    }

    @Override // bu5
    public final Uri f() {
        return (Uri) this.b;
    }

    @Override // d29
    public final Object get() {
        Context context = (Context) ((iu5) this.b).a;
        jz2 jz2Var = (jz2) ((iu5) this.c).a;
        bfa bfaVar = (bfa) ((c29) this.d).get();
        context.getClass();
        jz2Var.getClass();
        bfaVar.getClass();
        return bm4.a(bfaVar, new fw8((Object) new a2((Object) bfaVar, (byte) 4), (byte) 5), hle.a(jz2Var), new am4(context, (byte) 1));
    }

    @Override // bu5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(lv2 lv2Var) {
        id4 id4Var = (id4) this.b;
        id4Var.getClass();
        spb b = tpb.b();
        b.a = khe.d;
        b.d = (char) 2414;
        id4Var.e(0, b.a()).addOnCompleteListener(new z35(lv2Var, (byte) 0));
    }

    @Override // bu5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        mo moVar = mh6.a;
        mo moVar2 = id4.r;
        p35 p35Var = p35.c;
        io ioVar = jo.g;
        this.b = new id4(context, moVar2, ioVar, p35Var);
        this.c = new id4(context, moVar2, ioVar, p35Var);
    }

    @Override // nv4
    public final void k(Throwable th) {
        m27 m27Var = (m27) this.d;
        bt btVar = m27Var.h;
        n27 n27Var = (n27) this.b;
        m27Var.i.remove(n27Var);
    }

    @Override // bu5
    public final Object l() {
        return null;
    }

    @Override // ng7
    public final void m(boolean z) {
        ((er1) this.b).c(false);
        ((e) this.c).presentFragment(new bw1((Bundle) this.d));
    }

    public final void o() {
        n17 n17Var = (n17) this.b;
        if (n17Var != null) {
            int i = ((j35) this.d).n.d;
            a17 a17Var = (a17) n17Var.b;
            a17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            a17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final kn5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(ds7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        c45 c45Var = new c45();
        c45Var.a = locationRequest;
        return c45Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final ln5 onCreateLocationServicesAPI(Context context, hn5 hn5Var, final in5 in5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        bt btVar = new bt(0);
        bt btVar2 = new bt(0);
        Object obj = r35.d;
        lv5 lv5Var = vdd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        mo moVar = mh6.a;
        u2f.i(moVar, "Api must not be null");
        ln5 ln5Var = null;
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
        arrayList.add(new b45(hn5Var));
        arrayList2.add(new u35() { // from class: y35
            @Override // u35
            public final void onConnectionFailed(ru2 ru2Var) {
                ih6 ih6Var = (ih6) in5.this;
                if (ih6Var.M) {
                    return;
                }
                ih6Var.L = Boolean.FALSE;
                if (ih6Var.E) {
                    ih6Var.E = false;
                    ih6Var.p();
                }
            }
        });
        boolean z2 = true;
        u2f.a("must call addApi() to add at least one API", !btVar2.isEmpty());
        pqa pqaVar = pqa.a;
        mo moVar2 = vdd.b;
        if (btVar2.containsKey(moVar2)) {
            pqaVar = (pqa) btVar2.get(moVar2);
        }
        yf4 yf4Var = new yf4(hashSet, btVar, packageName, name, pqaVar);
        Map map = (Map) yf4Var.d;
        bt btVar3 = new bt(0);
        bt btVar4 = new bt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((zs) btVar2.keySet()).iterator();
        mo moVar3 = null;
        while (true) {
            ys ysVar = (ys) it;
            if (!ysVar.hasNext()) {
                yf4 yf4Var2 = yf4Var;
                bt btVar5 = btVar3;
                bt btVar6 = btVar4;
                mo moVar4 = moVar3;
                ln5 ln5Var2 = ln5Var;
                Looper looper = mainLooper;
                if (moVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = moVar4.c;
                    if (!equals) {
                        jnb.g(ig4.y("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ln5Var2;
                    }
                }
                ucd ucdVar = new ucd(context2, new ReentrantLock(), looper, yf4Var2, btVar5, arrayList, arrayList2, btVar6, ucd.g(btVar6.values(), true), arrayList3);
                Set set = v35.a;
                synchronized (set) {
                    set.add(ucdVar);
                }
                fj4 fj4Var = new fj4((byte) 5, false);
                fj4Var.b = ucdVar;
                return fj4Var;
            }
            ln5 ln5Var3 = ln5Var;
            mo moVar5 = (mo) ysVar.next();
            Object obj2 = btVar2.get(moVar5);
            boolean z3 = map.get(moVar5) != null ? z2 : z;
            btVar3.put(moVar5, Boolean.valueOf(z3));
            bt btVar7 = btVar4;
            ped pedVar = new ped(moVar5, z3);
            arrayList3.add(pedVar);
            Map map2 = map;
            yf4 yf4Var3 = yf4Var;
            Looper looper2 = mainLooper;
            mo moVar6 = moVar3;
            bt btVar8 = btVar3;
            bt btVar9 = btVar2;
            m35 a = moVar5.a.a(context2, looper2, yf4Var3, obj2, pedVar, pedVar);
            btVar7.put(moVar5.b, a);
            m35 m35Var = a;
            m35Var.getClass();
            if (!(m35Var instanceof ifd)) {
                ln5Var = ln5Var3;
                mainLooper = looper2;
                yf4Var = yf4Var3;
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
                    jnb.g(my6.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return ln5Var3;
                }
                mainLooper = looper2;
                yf4Var = yf4Var3;
                btVar4 = btVar7;
                moVar3 = moVar5;
                map = map2;
                btVar3 = btVar8;
                z = false;
                z2 = true;
                ln5Var = ln5Var3;
            }
            btVar2 = btVar9;
        }
    }

    @Override // jlc
    public final void onError(llc llcVar, Exception exc) {
        wfb wfbVar = ((sr8) this.d).O;
        if (wfbVar != null) {
            wfbVar.run();
        }
    }

    @Override // jlc
    public final void onRenderedFirstFrame() {
        vdb vdbVar = (vdb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        sr8 sr8Var = (sr8) this.d;
        l10 l10Var = sr8Var.I;
        if (l10Var != null && l10Var.g) {
            int i = sr8Var.f;
            int i2 = sr8Var.h;
            l10Var.d = true;
            l10Var.e = i;
            l10Var.f = i2;
            yw4 yw4Var = (yw4) l10Var.c;
            if (yw4Var != null) {
                yw4Var.a(Integer.valueOf(i), Integer.valueOf(l10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            kkc kkcVar = sr8Var.n;
            if (kkcVar != null) {
                if (l10Var == null || !l10Var.g) {
                    kkcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new c78(this, vdbVar, (byte) 27)).start();
                    return;
                }
                return;
            }
            return;
        }
        sr8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = sr8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (vdbVar.M0 == sr8Var.a) {
                vdbVar.M0 = null;
            }
            sr8Var.a = null;
            sr8Var.invalidate();
        }
    }

    @Override // jlc
    public final void onStateChanged(boolean z, int i) {
        sr8 sr8Var = (sr8) this.d;
        llc llcVar = sr8Var.e;
        if (llcVar == null) {
            return;
        }
        boolean c0 = llcVar.c0();
        rr8 rr8Var = sr8Var.L;
        if (c0) {
            ol.d3(rr8Var);
        } else {
            ol.r(rr8Var);
        }
    }

    @Override // nv4
    public final void onSuccess(Object obj) {
        r07 r07Var = (r07) obj;
        List list = (List) ((m27) this.d).i.remove((n27) this.b);
        if (((m27) this.d).j.i() || r07Var == null) {
            return;
        }
        n17 n17Var = ((m27) this.d).g;
        t07 t07Var = (t07) this.c;
        n17Var.a(t07Var.a, t07Var, r07Var.a, r07Var.b);
        u17 u17Var = ((m27) this.d).j;
        t07 t07Var2 = (t07) this.c;
        if (!u17Var.x || !u17.j(t07Var2)) {
            u17Var.e.getClass();
        }
        m27 m27Var = (m27) this.d;
        d1 d1Var = m27Var.m;
        t07 t07Var3 = (t07) this.c;
        long j = m27Var.t;
        d1Var.removeMessages(1001, t07Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, t07Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((l27) it.next()).a((t07) this.c);
                } catch (RemoteException e) {
                    amd.g("MediaSessionLegacyStub", "Exception in " + ((t07) this.c), e);
                }
            }
        }
    }

    @Override // jlc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // jlc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((sr8) this.d).h();
    }

    @Override // jlc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        sr8 sr8Var = (sr8) this.d;
        vdb vdbVar = (vdb) this.b;
        if (vdbVar != null) {
            udb V = sr8Var.e.V(vdbVar.d1);
            vdbVar.d1 = V;
            kkc kkcVar = sr8Var.n;
            if (kkcVar != null) {
                kkcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        sr8Var.f = i4;
        int i5 = (int) (i2 * f);
        sr8Var.h = i5;
        if (vdbVar != null && (vdbVar.k0 != i4 || vdbVar.l0 != i5)) {
            vdbVar.k0 = i4;
            vdbVar.l0 = i5;
            vdbVar.z();
        }
        sr8Var.a();
        kkc kkcVar2 = sr8Var.n;
        if (kkcVar2 != null) {
            int i6 = sr8Var.f;
            int i7 = sr8Var.h;
            kkcVar2.d = i6;
            kkcVar2.e = i7;
            li4 li4Var = kkcVar2.b;
            if (li4Var != null) {
                li4Var.postRunnable(new hi4(li4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(jn5 jn5Var) {
        a45 a45Var = (a45) ((HashMap) this.d).remove(jn5Var);
        if (a45Var != null) {
            id4 id4Var = (id4) this.b;
            id4Var.getClass();
            String simpleName = a45.class.getSimpleName();
            u2f.g(simpleName, "Listener type must not be empty");
            id4Var.c(new vb6(a45Var, simpleName), 2418).continueWith(oq3.c, wk7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(kn5 kn5Var, jn5 jn5Var) {
        a45 a45Var = (a45) ((HashMap) this.d).remove(jn5Var);
        if (a45Var != null) {
            id4 id4Var = (id4) this.b;
            id4Var.getClass();
            String simpleName = a45.class.getSimpleName();
            u2f.g(simpleName, "Listener type must not be empty");
            id4Var.c(new vb6(a45Var, simpleName), 2418).continueWith(oq3.c, wk7.e);
        }
        a45 a45Var2 = new a45(jn5Var);
        ((HashMap) this.d).put(jn5Var, a45Var2);
        ((id4) this.b).j(((c45) kn5Var).a, a45Var2, Looper.getMainLooper());
    }

    public final jm5 s() {
        HttpsURLConnection httpsURLConnection;
        n17.z();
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
                return new jm5(responseCode, sb);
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
                v79 v79Var = (v79) this.b;
                sb.append(v79Var.b);
                sb.append(", ");
                sb.append(v79Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((yj2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                lk7 lk7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    lk7 lk7Var2 = (lk7) obj;
                    if (lk7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(lk7Var2.toString());
                    lk7Var = lk7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                sp4 sp4Var = (sp4) this.b;
                String str = "";
                while (true) {
                    sp4Var = (sp4) sp4Var.c;
                    if (sp4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = sp4Var.b;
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

    public final an5 u(bn5 bn5Var) {
        InputStream inputStream;
        int i = bn5Var.c;
        InputStream inputStream2 = (v79) this.b;
        if (bn5Var.d) {
            fj4 fj4Var = (fj4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((g61) fj4Var.b).read(bArr, i2, i - i2);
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
        if (bn5Var.f) {
            throw new ym5("Frame encryption is not supported");
        }
        if (bn5Var.e) {
            i = bn5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new an5(inputStream, bn5Var.b, i, (dn5) this.c, bn5Var);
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

    public final int x(xjc xjcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            lk7 lk7Var = (lk7) obj;
            int i3 = lk7Var.d;
            uk7 uk7Var = lk7Var.a;
            int a = uk7Var.a(xjcVar);
            int i4 = a + 4;
            int ordinal = uk7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += lk7Var.a() << 3;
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
        zp5 zp5Var;
        if (((kx6) this.d).a("gcm.n.noui")) {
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
        String e = ((kx6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                zp5Var = new zp5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (zp5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                zp5Var.b = executorService.submit(new nk5(zp5Var, taskCompletionSource, (byte) 2));
                zp5Var.c = taskCompletionSource.getTask();
            }
            m17 a = vo2.a((FirebaseMessagingService) this.c, (kx6) this.d);
            qs7 qs7Var = (qs7) a.b;
            if (zp5Var != null) {
                try {
                    Task task = zp5Var.c;
                    u2f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    qs7Var.g(bitmap);
                    ks7 ks7Var = new ks7();
                    ks7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    ks7Var.f = null;
                    ks7Var.g = true;
                    qs7Var.i(ks7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    zp5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    zp5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((qs7) a.b).b());
            return true;
        }
        zp5Var = null;
        if (zp5Var != null) {
        }
        m17 a2 = vo2.a((FirebaseMessagingService) this.c, (kx6) this.d);
        qs7 qs7Var2 = (qs7) a2.b;
        if (zp5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((qs7) a2.b).b());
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

    @Override // uc8
    public final void B() {
    }

    @Override // tg9
    public final void g() {
    }

    @Override // bu5
    public final void h() {
    }

    @Override // tg9
    public final void j() {
    }

    @Override // bu5
    public final void n() {
    }

    @Override // jlc
    public final void onSeekFinished(bk bkVar) {
    }

    @Override // jlc
    public final void onSeekStarted(bk bkVar) {
    }

    @Override // jlc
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

    public no3(InputStream inputStream, long j, int i, dn5 dn5Var) {
        this.a = (byte) 11;
        v79 v79Var = new v79(inputStream, j, i);
        this.b = v79Var;
        this.d = new fj4((Object) v79Var, (byte) 8);
        this.c = dn5Var;
    }

    public no3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public no3(String str, uj9[] uj9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = uj9VarArr;
        this.d = null;
    }

    public no3(FirebaseMessagingService firebaseMessagingService, kx6 kx6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = kx6Var;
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
                br4 br4Var = new br4();
                br4Var.r = ik7.n("video/mp2t");
                br4Var.s = ik7.n(str);
                this.b = new cr4(br4Var);
                break;
            default:
                sp4 sp4Var = new sp4((byte) 12);
                this.b = sp4Var;
                this.d = sp4Var;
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

    public no3(m27 m27Var, n27 n27Var, j27 j27Var, t07 t07Var) {
        this.a = (byte) 18;
        this.d = m27Var;
        this.b = n27Var;
        this.c = t07Var;
    }
}
