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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class uo3 implements t39, ILocationServiceProvider, ru5, cw4, fh7, o5a, gnc, ke8, ki9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public uo3(dl4 dl4Var, ulc ulcVar, cl7 cl7Var) {
        ml7 ml7Var;
        int i;
        int i2;
        this.a = (byte) 22;
        this.c = dl4Var;
        this.d = new ArrayList();
        cl7 cl7Var2 = cl7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            ml7Var = ml7.n;
            if (cl7Var2 == null) {
                break;
            }
            int i5 = cl7Var2.c;
            int i6 = i3 + cl7Var2.d;
            cl7 cl7Var3 = cl7Var2.e;
            int i7 = i4;
            ml7 ml7Var2 = cl7Var2.a;
            boolean z = (ml7Var2 == ml7.h && cl7Var3 == null && i5 != 0) || !(cl7Var3 == null || i5 == cl7Var3.c);
            i = z ? 1 : i7;
            if (cl7Var3 == null || cl7Var3.a != ml7Var2 || z) {
                ((ArrayList) this.d).add(0, new dl7(this, ml7Var2, cl7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.d).add(0, new dl7(this, ml7Var, cl7Var2.b, cl7Var2.c, 0));
            }
            i4 = i;
            cl7Var2 = cl7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = dl4Var.a;
        x64 x64Var = (x64) dl4Var.d;
        if (z2) {
            dl7 dl7Var = (dl7) ((ArrayList) this.d).get(0);
            if (dl7Var != null && dl7Var.a != ml7Var && i8 != 0) {
                ((ArrayList) this.d).add(0, new dl7(this, ml7Var, 0, 0, 0));
            }
            ((ArrayList) this.d).add(((dl7) ((ArrayList) this.d).get(0)).a == ml7Var ? 1 : 0, new dl7(this, ml7.s, 0, 0, 0));
        }
        int i9 = ulcVar.a;
        int i10 = 26;
        int F = er8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int x = x(ulcVar);
        while (i9 < i10 && !s54.d(x, ulc.c(i9), x64Var)) {
            i9++;
        }
        while (i9 > i && s54.d(x, ulc.c(i9 - 1), x64Var)) {
            i9--;
        }
        this.b = ulc.c(i9);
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
            uo3 uo3Var = null;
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
                            uo3Var = new uo3((byte) 20, z2);
                            uo3Var.d = new ArrayList();
                            uo3Var.b = new ArrayList();
                            z3 = z3;
                        } else {
                            z3 = z3;
                            z3 = z3;
                            if (readLine.startsWith("END:VCARD") && uo3Var != null) {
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
                        if (strArr.length < 2 || uo3Var == null) {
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
                            uo3Var.c = strArr[1];
                            if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = ul.I(ul.i1((String) uo3Var.c))) != null && I.length != 0) {
                                uo3Var.c = new String(I, str4);
                            }
                            uo3Var.c = ((String) uo3Var.c).replace(';', ' ');
                        } else {
                            ?? r17 = z2 ? 1 : 0;
                            if (strArr[r17].startsWith("TEL")) {
                                z = r17;
                                if (strArr[1].length() > 0) {
                                    ((ArrayList) uo3Var.b).add(strArr[1]);
                                    z = r17;
                                }
                            } else {
                                boolean startsWith = strArr[r17].startsWith("EMAIL");
                                z = r17;
                                if (startsWith) {
                                    String str5 = strArr[1];
                                    z = r17;
                                    if (str5.length() > 0) {
                                        ((ArrayList) uo3Var.d).add(str5);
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
                if4.g(e, true);
            }
            if (!z3) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = i2; i3 < ((ArrayList) uo3Var.b).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) uo3Var.b).get(i3);
                if (str6.contains("#") || str6.contains("*")) {
                    sb2.append(str6);
                } else {
                    sb2.append(ud8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) uo3Var.d).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(ud8.g().f((String) ((ArrayList) uo3Var.d).get(i4)));
            }
            if (!TextUtils.isEmpty((String) uo3Var.c)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) uo3Var.c);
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
            return xg4.y(str, "?", sb2);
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
            ka5.n();
            return null;
        }
        String str = (String) this.c;
        this.c = null;
        return str;
    }

    public final void D(ll9 ll9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(ll9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) ll9Var, (ll9) serializable);
    }

    public final void E(wb0 wb0Var, int i, boolean z) {
        char c;
        ob0 ob0Var = (ob0) this.d;
        Context context = (Context) this.b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = wb0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        mt8 mt8Var = wb0Var.c;
        adler32.update(allocate.putInt(nt8.a(mt8Var)).array());
        byte[] bArr = wb0Var.b;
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
                        f1f.a(wb0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((fz9) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(nt8.a(mt8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ob0Var.a(mt8Var, longValue, i));
            Set set = ((pb0) ob0Var.b.get(mt8Var)).c;
            Long l = valueOf;
            if (set.contains(g1a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(g1a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(g1a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", nt8.a(mt8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ob0Var.a(mt8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = wb0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = f1f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // fh7
    public final void a() {
        ((kr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    @Override // o5a
    public final void b(r48 r48Var) {
        long d;
        ((o0c) this.c).getClass();
        String str = dkc.a;
        o0c o0cVar = (o0c) this.c;
        synchronized (o0cVar) {
            long j = o0cVar.c;
            d = j != -9223372036854775807L ? j + o0cVar.b : o0cVar.d();
        }
        long e = ((o0c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        or4 or4Var = (or4) this.b;
        if (e != or4Var.y) {
            nr4 a = or4Var.a();
            a.x = e;
            or4 or4Var2 = new or4(a);
            this.b = or4Var2;
            ((p9c) this.d).g(or4Var2);
        }
        int a2 = r48Var.a();
        ((p9c) this.d).e(a2, r48Var);
        ((p9c) this.d).a(d, 1, a2, 0, null);
    }

    @Override // o5a
    public final void c(o0c o0cVar, ka4 ka4Var, eec eecVar) {
        this.c = o0cVar;
        eecVar.a();
        eecVar.b();
        p9c a0 = ka4Var.a0(eecVar.d, 5);
        this.d = a0;
        a0.g((or4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(zn5 zn5Var, pv2 pv2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((s45) zn5Var).a);
        wd4 wd4Var = (wd4) this.c;
        ei6 ei6Var = new ei6(arrayList, false, false);
        wd4Var.getClass();
        nrb b = orb.b();
        b.a = new he9(ei6Var, (byte) 27);
        b.d = (char) 2426;
        wd4Var.e(0, b.a()).addOnCompleteListener(new p45(pv2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // ki9
    public final void d() {
        mkc mkcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (mkcVar = (mkc) this.c) != null) {
            zArr[0] = true;
            mkcVar.a(Boolean.TRUE);
        }
        ul.f3(new i((h41) this.d, b), 200L);
    }

    @Override // ru5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // u39
    public final Object get() {
        Context context = (Context) ((u9) this.b).a;
        oz2 oz2Var = (oz2) ((u9) this.c).a;
        uga ugaVar = (uga) ((t39) this.d).get();
        context.getClass();
        oz2Var.getClass();
        ugaVar.getClass();
        byte b = 4;
        return nm4.a(ugaVar, new n59(new a2(ugaVar, b), b), cne.a(oz2Var), new mm4(context, (byte) 1));
    }

    @Override // ru5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(pv2 pv2Var) {
        wd4 wd4Var = (wd4) this.b;
        wd4Var.getClass();
        nrb b = orb.b();
        b.a = fje.d;
        b.d = (char) 2414;
        wd4Var.e(0, b.a()).addOnCompleteListener(new p45(pv2Var, (byte) 0));
    }

    @Override // ke8
    public final void h(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((uea) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new iw8(str, (nkc) this.b, (e) this.c, (mkc) this.d));
    }

    @Override // ru5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        so soVar = di6.a;
        so soVar2 = wd4.r;
        f45 f45Var = f45.c;
        oo ooVar = po.g;
        this.b = new wd4(context, soVar2, ooVar, f45Var);
        this.c = new wd4(context, soVar2, ooVar, f45Var);
    }

    @Override // cw4
    public final void k(Throwable th) {
        e37 e37Var = (e37) this.d;
        ht htVar = e37Var.h;
        f37 f37Var = (f37) this.b;
        e37Var.i.remove(f37Var);
    }

    @Override // ru5
    public final Object l() {
        return null;
    }

    @Override // fh7
    public final void m(boolean z) {
        ((kr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        f27 f27Var = (f27) this.b;
        if (f27Var != null) {
            int i = ((z35) this.d).n.d;
            s17 s17Var = (s17) f27Var.b;
            s17Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            s17Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final zn5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(yt7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        s45 s45Var = new s45();
        s45Var.a = locationRequest;
        return s45Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final ao5 onCreateLocationServicesAPI(Context context, wn5 wn5Var, final xn5 xn5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        ht htVar = new ht(0);
        ht htVar2 = new ht(0);
        Object obj = h45.d;
        aw5 aw5Var = qfd.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        so soVar = di6.a;
        r4f.i(soVar, "Api must not be null");
        ao5 ao5Var = null;
        htVar2.put(soVar, null);
        switch (soVar.a.a) {
            case 9:
                list = Collections.EMPTY_LIST;
                break;
            default:
                list = Collections.EMPTY_LIST;
                break;
        }
        hashSet2.addAll(list);
        hashSet.addAll(list);
        arrayList.add(new r45(wn5Var));
        arrayList2.add(new k45() { // from class: o45
            @Override // k45
            public final void onConnectionFailed(wu2 wu2Var) {
                zh6 zh6Var = (zh6) xn5.this;
                if (zh6Var.M) {
                    return;
                }
                zh6Var.L = Boolean.FALSE;
                if (zh6Var.E) {
                    zh6Var.E = false;
                    zh6Var.p();
                }
            }
        });
        boolean z2 = true;
        r4f.a("must call addApi() to add at least one API", !htVar2.isEmpty());
        jsa jsaVar = jsa.a;
        so soVar2 = qfd.b;
        if (htVar2.containsKey(soVar2)) {
            jsaVar = (jsa) htVar2.get(soVar2);
        }
        ng4 ng4Var = new ng4(hashSet, htVar, packageName, name, jsaVar);
        Map map = (Map) ng4Var.d;
        ht htVar3 = new ht(0);
        ht htVar4 = new ht(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ft) htVar2.keySet()).iterator();
        so soVar3 = null;
        while (true) {
            et etVar = (et) it;
            if (!etVar.hasNext()) {
                ng4 ng4Var2 = ng4Var;
                ht htVar5 = htVar3;
                ht htVar6 = htVar4;
                so soVar4 = soVar3;
                ao5 ao5Var2 = ao5Var;
                Looper looper = mainLooper;
                if (soVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = soVar4.c;
                    if (!equals) {
                        fpb.c(xg4.y("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return ao5Var2;
                    }
                }
                ped pedVar = new ped(context2, new ReentrantLock(), looper, ng4Var2, htVar5, arrayList, arrayList2, htVar6, ped.f(htVar6.values(), true), arrayList3);
                Set set = l45.a;
                synchronized (set) {
                    set.add(pedVar);
                }
                xu4 xu4Var = new xu4((byte) 2, false);
                xu4Var.b = pedVar;
                return xu4Var;
            }
            ao5 ao5Var3 = ao5Var;
            so soVar5 = (so) etVar.next();
            Object obj2 = htVar2.get(soVar5);
            boolean z3 = map.get(soVar5) != null ? z2 : z;
            htVar3.put(soVar5, Boolean.valueOf(z3));
            ht htVar7 = htVar4;
            kgd kgdVar = new kgd(soVar5, z3);
            arrayList3.add(kgdVar);
            Map map2 = map;
            ng4 ng4Var3 = ng4Var;
            Looper looper2 = mainLooper;
            so soVar6 = soVar3;
            ht htVar8 = htVar3;
            ht htVar9 = htVar2;
            c45 a = soVar5.a.a(context2, looper2, ng4Var3, obj2, kgdVar, kgdVar);
            htVar7.put(soVar5.b, a);
            c45 c45Var = a;
            c45Var.getClass();
            if (!(c45Var instanceof dhd)) {
                ao5Var = ao5Var3;
                mainLooper = looper2;
                ng4Var = ng4Var3;
                htVar4 = htVar7;
                soVar3 = soVar6;
                map = map2;
                htVar3 = htVar8;
                z = false;
                z2 = true;
            } else {
                if (soVar6 != null) {
                    String str2 = soVar5.c;
                    String str3 = soVar6.c;
                    fpb.c(ez6.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return ao5Var3;
                }
                mainLooper = looper2;
                ng4Var = ng4Var3;
                htVar4 = htVar7;
                soVar3 = soVar5;
                map = map2;
                htVar3 = htVar8;
                z = false;
                z2 = true;
                ao5Var = ao5Var3;
            }
            htVar2 = htVar9;
        }
    }

    @Override // gnc
    public final void onError(inc incVar, Exception exc) {
        thb thbVar = ((jt8) this.d).O;
        if (thbVar != null) {
            thbVar.run();
        }
    }

    @Override // gnc
    public final void onRenderedFirstFrame() {
        ufb ufbVar = (ufb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        jt8 jt8Var = (jt8) this.d;
        r10 r10Var = jt8Var.I;
        if (r10Var != null && r10Var.g) {
            int i = jt8Var.f;
            int i2 = jt8Var.h;
            r10Var.d = true;
            r10Var.e = i;
            r10Var.f = i2;
            ox4 ox4Var = (ox4) r10Var.c;
            if (ox4Var != null) {
                ox4Var.a(Integer.valueOf(i), Integer.valueOf(r10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            hmc hmcVar = jt8Var.n;
            if (hmcVar != null) {
                if (r10Var == null || !r10Var.g) {
                    hmcVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new yo8(this, ufbVar, (byte) 7)).start();
                    return;
                }
                return;
            }
            return;
        }
        jt8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = jt8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (ufbVar.M0 == jt8Var.a) {
                ufbVar.M0 = null;
            }
            jt8Var.a = null;
            jt8Var.invalidate();
        }
    }

    @Override // gnc
    public final void onStateChanged(boolean z, int i) {
        jt8 jt8Var = (jt8) this.d;
        inc incVar = jt8Var.e;
        if (incVar == null) {
            return;
        }
        boolean c0 = incVar.c0();
        it8 it8Var = jt8Var.L;
        if (c0) {
            ul.e3(it8Var);
        } else {
            ul.r(it8Var);
        }
    }

    @Override // cw4
    public final void onSuccess(Object obj) {
        j17 j17Var = (j17) obj;
        List list = (List) ((e37) this.d).i.remove((f37) this.b);
        if (((e37) this.d).j.i() || j17Var == null) {
            return;
        }
        f27 f27Var = ((e37) this.d).g;
        l17 l17Var = (l17) this.c;
        f27Var.a(l17Var.a, l17Var, j17Var.a, j17Var.b);
        m27 m27Var = ((e37) this.d).j;
        l17 l17Var2 = (l17) this.c;
        if (!m27Var.x || !m27.j(l17Var2)) {
            m27Var.e.getClass();
        }
        e37 e37Var = (e37) this.d;
        d1 d1Var = e37Var.m;
        l17 l17Var3 = (l17) this.c;
        long j = e37Var.t;
        d1Var.removeMessages(1001, l17Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, l17Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((d37) it.next()).a((l17) this.c);
                } catch (RemoteException e) {
                    vnd.g("MediaSessionLegacyStub", "Exception in " + ((l17) this.c), e);
                }
            }
        }
    }

    @Override // gnc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // gnc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((jt8) this.d).h();
    }

    @Override // gnc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        jt8 jt8Var = (jt8) this.d;
        ufb ufbVar = (ufb) this.b;
        if (ufbVar != null) {
            tfb V = jt8Var.e.V(ufbVar.d1);
            ufbVar.d1 = V;
            hmc hmcVar = jt8Var.n;
            if (hmcVar != null) {
                hmcVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        jt8Var.f = i4;
        int i5 = (int) (i2 * f);
        jt8Var.h = i5;
        if (ufbVar != null && (ufbVar.k0 != i4 || ufbVar.l0 != i5)) {
            ufbVar.k0 = i4;
            ufbVar.l0 = i5;
            ufbVar.z();
        }
        jt8Var.a();
        hmc hmcVar2 = jt8Var.n;
        if (hmcVar2 != null) {
            int i6 = jt8Var.f;
            int i7 = jt8Var.h;
            hmcVar2.d = i6;
            hmcVar2.e = i7;
            zi4 zi4Var = hmcVar2.b;
            if (zi4Var != null) {
                zi4Var.postRunnable(new wi4(zi4Var, i6, i7, (byte) 0));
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
    public final synchronized void removeLocationUpdates(yn5 yn5Var) {
        q45 q45Var = (q45) ((HashMap) this.d).remove(yn5Var);
        if (q45Var != null) {
            wd4 wd4Var = (wd4) this.b;
            wd4Var.getClass();
            String simpleName = q45.class.getSimpleName();
            r4f.g(simpleName, "Listener type must not be empty");
            wd4Var.c(new mc6(q45Var, simpleName), 2418).continueWith(uq3.c, ol7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(zn5 zn5Var, yn5 yn5Var) {
        q45 q45Var = (q45) ((HashMap) this.d).remove(yn5Var);
        if (q45Var != null) {
            wd4 wd4Var = (wd4) this.b;
            wd4Var.getClass();
            String simpleName = q45.class.getSimpleName();
            r4f.g(simpleName, "Listener type must not be empty");
            wd4Var.c(new mc6(q45Var, simpleName), 2418).continueWith(uq3.c, ol7.e);
        }
        q45 q45Var2 = new q45(yn5Var);
        ((HashMap) this.d).put(yn5Var, q45Var2);
        ((wd4) this.b).j(((s45) zn5Var).a, q45Var2, Looper.getMainLooper());
    }

    public final ym5 s() {
        HttpsURLConnection httpsURLConnection;
        f27.w();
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
                return new ym5(responseCode, sb);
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
                return ((so3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                o99 o99Var = (o99) this.b;
                sb.append(o99Var.b);
                sb.append(", ");
                sb.append(o99Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((dk2) this.d) + ')';
            case 22:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.d;
                int size = arrayList.size();
                dl7 dl7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    dl7 dl7Var2 = (dl7) obj;
                    if (dl7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(dl7Var2.toString());
                    dl7Var = dl7Var2;
                }
                return sb2.toString();
            case 23:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                et4 et4Var = (et4) this.b;
                String str = "";
                while (true) {
                    et4Var = (et4) et4Var.c;
                    if (et4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = et4Var.b;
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

    public final pn5 u(qn5 qn5Var) {
        InputStream inputStream;
        int i = qn5Var.c;
        InputStream inputStream2 = (o99) this.b;
        if (qn5Var.d) {
            xu4 xu4Var = (xu4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((m61) xu4Var.b).read(bArr, i2, i - i2);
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
        if (qn5Var.f) {
            throw new nn5("Frame encryption is not supported");
        }
        if (qn5Var.e) {
            i = qn5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new pn5(inputStream, qn5Var.b, i, (sn5) this.c, qn5Var);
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

    public final int x(ulc ulcVar) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dl7 dl7Var = (dl7) obj;
            int i3 = dl7Var.d;
            ml7 ml7Var = dl7Var.a;
            int a = ml7Var.a(ulcVar);
            int i4 = a + 4;
            int ordinal = ml7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += dl7Var.a() << 3;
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
        pq5 pq5Var;
        if (((cy6) this.d).a("gcm.n.noui")) {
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
        String e = ((cy6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                pq5Var = new pq5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (pq5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                pq5Var.b = executorService.submit(new uh5(pq5Var, taskCompletionSource, (byte) 4));
                pq5Var.c = taskCompletionSource.getTask();
            }
            e27 a = ap2.a((FirebaseMessagingService) this.c, (cy6) this.d);
            lu7 lu7Var = (lu7) a.b;
            if (pq5Var != null) {
                try {
                    Task task = pq5Var.c;
                    r4f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    lu7Var.g(bitmap);
                    fu7 fu7Var = new fu7();
                    fu7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    fu7Var.f = null;
                    fu7Var.g = true;
                    lu7Var.i(fu7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    pq5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    pq5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((lu7) a.b).b());
            return true;
        }
        pq5Var = null;
        if (pq5Var != null) {
        }
        e27 a2 = ap2.a((FirebaseMessagingService) this.c, (cy6) this.d);
        lu7 lu7Var2 = (lu7) a2.b;
        if (pq5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((lu7) a2.b).b());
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

    @Override // ke8
    public final void F() {
    }

    @Override // ki9
    public final void f() {
    }

    @Override // ru5
    public final void g() {
    }

    @Override // ki9
    public final void j() {
    }

    @Override // ru5
    public final void n() {
    }

    @Override // gnc
    public final void onSeekFinished(ik ikVar) {
    }

    @Override // gnc
    public final void onSeekStarted(ik ikVar) {
    }

    @Override // gnc
    public final void onRenderedFirstFrame(ik ikVar) {
    }

    public /* synthetic */ uo3(ViewGroup viewGroup, Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = viewGroup;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ uo3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
    }

    public /* synthetic */ uo3(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public uo3(byte b) {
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
                this.d = dk2.a;
                break;
            default:
                this.b = new ud0();
                this.c = null;
                this.d = null;
                break;
        }
    }

    public uo3(InputStream inputStream, long j, int i, sn5 sn5Var) {
        this.a = (byte) 11;
        o99 o99Var = new o99(inputStream, j, i);
        this.b = o99Var;
        this.d = new xu4((Object) o99Var, (byte) 5);
        this.c = sn5Var;
    }

    public uo3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public uo3(String str, ml9[] ml9VarArr) {
        this.a = (byte) 28;
        System.currentTimeMillis();
        this.c = str;
        this.b = ml9VarArr;
        this.d = null;
    }

    public uo3(FirebaseMessagingService firebaseMessagingService, cy6 cy6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = cy6Var;
    }

    public uo3(Runnable runnable) {
        this.a = (byte) 19;
        this.c = new CopyOnWriteArrayList();
        this.d = new HashMap();
        this.b = runnable;
    }

    public uo3(String str, byte b) {
        this.a = b;
        switch (b) {
            case 24:
                nr4 nr4Var = new nr4();
                nr4Var.r = al7.n("video/mp2t");
                nr4Var.s = al7.n(str);
                this.b = new or4(nr4Var);
                break;
            default:
                et4 et4Var = new et4((byte) 11, false);
                this.b = et4Var;
                this.d = et4Var;
                this.c = str;
                break;
        }
    }

    public uo3(Signature signature) {
        this.a = (byte) 2;
        this.b = signature;
        this.c = null;
        this.d = null;
    }

    public uo3(Cipher cipher) {
        this.a = (byte) 2;
        this.c = cipher;
        this.b = null;
        this.d = null;
    }

    public uo3(Mac mac) {
        this.a = (byte) 2;
        this.d = mac;
        this.c = null;
        this.b = null;
    }

    public /* synthetic */ uo3(byte b, boolean z) {
        this.a = b;
    }

    public uo3(e37 e37Var, f37 f37Var, b37 b37Var, l17 l17Var) {
        this.a = (byte) 18;
        this.d = e37Var;
        this.b = f37Var;
        this.c = l17Var;
    }
}
