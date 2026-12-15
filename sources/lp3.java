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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lp3 implements y59, ILocationServiceProvider, rw5, uw4, jm1, zi7, h7a, rpc, lg8, kk9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public lp3(vl4 vl4Var, foc focVar, vm7 vm7Var) {
        fn7 fn7Var;
        int i;
        int i2;
        this.a = (byte) 23;
        this.d = vl4Var;
        this.b = new ArrayList();
        vm7 vm7Var2 = vm7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            fn7Var = fn7.n;
            if (vm7Var2 == null) {
                break;
            }
            int i5 = vm7Var2.c;
            int i6 = i3 + vm7Var2.d;
            vm7 vm7Var3 = vm7Var2.e;
            int i7 = i4;
            fn7 fn7Var2 = vm7Var2.a;
            boolean z = (fn7Var2 == fn7.h && vm7Var3 == null && i5 != 0) || !(vm7Var3 == null || i5 == vm7Var3.c);
            i = z ? 1 : i7;
            if (vm7Var3 == null || vm7Var3.a != fn7Var2 || z) {
                ((ArrayList) this.b).add(0, new wm7(this, fn7Var2, vm7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.b).add(0, new wm7(this, fn7Var, vm7Var2.b, vm7Var2.c, 0));
            }
            i4 = i;
            vm7Var2 = vm7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = vl4Var.a;
        q74 q74Var = (q74) vl4Var.d;
        if (z2) {
            wm7 wm7Var = (wm7) ((ArrayList) this.b).get(0);
            if (wm7Var != null && wm7Var.a != fn7Var && i8 != 0) {
                ((ArrayList) this.b).add(0, new wm7(this, fn7Var, 0, 0, 0));
            }
            ((ArrayList) this.b).add(((wm7) ((ArrayList) this.b).get(0)).a == fn7Var ? 1 : 0, new wm7(this, fn7.s, 0, 0, 0));
        }
        int i9 = focVar.a;
        int i10 = 26;
        int F = ct8.F(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (F == 0) {
            i10 = 9;
        } else if (F != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int w = w(focVar);
        while (i9 < i10 && !k64.d(w, foc.c(i9), q74Var)) {
            i9++;
        }
        while (i9 > i && k64.d(w, foc.c(i9 - 1), q74Var)) {
            i9--;
        }
        this.c = foc.c(i9);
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
                bg4.g(e, true);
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
                    sb2.append(vf8.g().f(str6));
                }
            }
            for (int i4 = i2; i4 < ((ArrayList) lp3Var.b).size(); i4++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(vf8.g().f((String) ((ArrayList) lp3Var.b).get(i4)));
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
            return io4.x(str, "?", sb2);
        }
        if (!str.endsWith("&")) {
            sb2 = "&".concat(sb2);
        }
        return str.concat(sb2);
    }

    public final String A() {
        if (!y()) {
            g95.p();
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
        mv8 mv8Var = cc0Var.c;
        adler32.update(allocate.putInt(nv8.a(mv8Var)).array());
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
                        z3f.a(cc0Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                        return;
                    }
                }
            }
        }
        Cursor rawQuery = ((a1a) this.c).a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(nv8.a(mv8Var))});
        try {
            Long valueOf = rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
            rawQuery.close();
            long longValue = valueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(ub0Var.a(mv8Var, longValue, i));
            Set set = ((vb0) ub0Var.b.get(mv8Var)).c;
            Long l = valueOf;
            if (set.contains(b3a.a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(b3a.c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(b3a.b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", nv8.a(mv8Var));
            if (bArr != null) {
                c = 0;
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            } else {
                c = 0;
            }
            builder.setExtras(persistableBundle);
            Integer valueOf2 = Integer.valueOf(value);
            Long valueOf3 = Long.valueOf(ub0Var.a(mv8Var, longValue, i));
            Integer valueOf4 = Integer.valueOf(i);
            Object[] objArr = new Object[5];
            objArr[c] = cc0Var;
            objArr[1] = valueOf2;
            objArr[2] = valueOf3;
            objArr[3] = l;
            objArr[4] = valueOf4;
            String c2 = z3f.c("JobInfoScheduler");
            if (Log.isLoggable(c2, 3)) {
                Log.d(c2, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    @Override // zi7
    public final void a() {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    @Override // h7a
    public final void b(s68 s68Var) {
        long d;
        ((c3c) this.c).getClass();
        String str = nmc.a;
        c3c c3cVar = (c3c) this.c;
        synchronized (c3cVar) {
            long j = c3cVar.c;
            d = j != -9223372036854775807L ? j + c3cVar.b : c3cVar.d();
        }
        long e = ((c3c) this.c).e();
        if (d == -9223372036854775807L || e == -9223372036854775807L) {
            return;
        }
        hs4 hs4Var = (hs4) this.b;
        if (e != hs4Var.y) {
            gs4 a = hs4Var.a();
            a.x = e;
            hs4 hs4Var2 = new hs4(a);
            this.b = hs4Var2;
            ((dcc) this.d).g(hs4Var2);
        }
        int a2 = s68Var.a();
        ((dcc) this.d).e(a2, s68Var);
        ((dcc) this.d).a(d, 1, a2, 0, null);
    }

    @Override // h7a
    public final void c(c3c c3cVar, db4 db4Var, tgc tgcVar) {
        this.c = c3cVar;
        tgcVar.a();
        tgcVar.b();
        dcc m0 = db4Var.m0(tgcVar.d, 5);
        this.d = m0;
        m0.g((hs4) this.b);
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void checkLocationSettings(zp5 zp5Var, fw2 fw2Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(((o65) zp5Var).a);
        pe4 pe4Var = (pe4) this.c;
        gk6 gk6Var = new gk6(arrayList, false, false);
        pe4Var.getClass();
        xtb b = ytb.b();
        b.a = new ajd((Object) gk6Var, (byte) 4);
        b.d = (char) 2426;
        pe4Var.e(0, b.a()).addOnCompleteListener(new l65(fw2Var, (byte) 1));
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final boolean checkServices() {
        return b.b.hasServices();
    }

    @Override // kk9
    public final void d() {
        xmc xmcVar;
        boolean[] zArr = (boolean[]) this.b;
        byte b = 1;
        if (!zArr[0] && (xmcVar = (xmc) this.c) != null) {
            zArr[0] = true;
            xmcVar.a(Boolean.TRUE);
        }
        bm.g3(new i((m41) this.d, b), 200L);
    }

    @Override // rw5
    public final Uri e() {
        return (Uri) this.b;
    }

    @Override // lg8
    public final void f(ArrayList arrayList) {
        String str = !arrayList.isEmpty() ? ((pga) arrayList.get(0)).c : null;
        if (str == null) {
            return;
        }
        Utilities.e.b(new fy8((Object) str, this.b, this.c, this.d, (byte) 8));
    }

    @Override // z59
    public final Object get() {
        Context context = (Context) ((xw5) this.b).a;
        d03 d03Var = (d03) ((xw5) this.c).a;
        uia uiaVar = (uia) ((y59) this.d).get();
        context.getClass();
        d03Var.getClass();
        uiaVar.getClass();
        return hn4.a(uiaVar, new kx8((Object) new a2((Object) uiaVar, (byte) 4), (byte) 7), vpe.a(d03Var), new gn4(context, (byte) 1));
    }

    @Override // rw5
    public final ClipDescription getDescription() {
        return (ClipDescription) this.c;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void getLastLocation(fw2 fw2Var) {
        pe4 pe4Var = (pe4) this.b;
        pe4Var.getClass();
        xtb b = ytb.b();
        b.a = ule.d;
        b.d = (char) 2414;
        pe4Var.e(0, b.a()).addOnCompleteListener(new l65(fw2Var, (byte) 0));
    }

    @Override // rw5
    public final Uri i() {
        return (Uri) this.d;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final void init(Context context) {
        ap apVar = fk6.a;
        ap apVar2 = pe4.r;
        b65 b65Var = b65.c;
        wo woVar = xo.g;
        this.b = new pe4(context, apVar2, woVar, b65Var);
        this.c = new pe4(context, apVar2, woVar, b65Var);
    }

    @Override // rw5
    public final Object j() {
        return null;
    }

    @Override // uw4
    public final void l(Throwable th) {
        u47 u47Var = (u47) this.d;
        pt ptVar = u47Var.h;
        v47 v47Var = (v47) this.b;
        u47Var.i.remove(v47Var);
    }

    @Override // zi7
    public final void m(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new gw1((Bundle) this.d));
    }

    public final void o() {
        v37 v37Var = (v37) this.b;
        if (v37Var != null) {
            int i = ((v55) this.d).n.d;
            i37 i37Var = (i37) v37Var.b;
            i37Var.getClass();
            AudioAttributes.Builder builder = new AudioAttributes.Builder();
            builder.setLegacyStreamType(i);
            i37Var.a.setPlaybackToLocal(builder.build());
            this.c = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final zp5 onCreateLocationRequest() {
        LocationRequest locationRequest = new LocationRequest(rv7.m1, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, ConnectionsManager.DEFAULT_DATACENTER_ID, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
        o65 o65Var = new o65();
        o65Var.a = locationRequest;
        return o65Var;
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final aq5 onCreateLocationServicesAPI(Context context, wp5 wp5Var, final xp5 xp5Var) {
        List list;
        Context context2 = a.b;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        boolean z = false;
        pt ptVar = new pt(0);
        pt ptVar2 = new pt(0);
        Object obj = d65.d;
        ay5 ay5Var = did.a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Looper mainLooper = context2.getMainLooper();
        String packageName = context2.getPackageName();
        String name = context2.getClass().getName();
        ap apVar = fk6.a;
        j7f.i(apVar, "Api must not be null");
        aq5 aq5Var = null;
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
        arrayList.add(new n65(wp5Var));
        arrayList2.add(new g65() { // from class: k65
            @Override // g65
            public final void onConnectionFailed(mv2 mv2Var) {
                bk6 bk6Var = (bk6) xp5.this;
                if (bk6Var.M) {
                    return;
                }
                bk6Var.L = Boolean.FALSE;
                if (bk6Var.E) {
                    bk6Var.E = false;
                    bk6Var.p();
                }
            }
        });
        boolean z2 = true;
        j7f.a("must call addApi() to add at least one API", !ptVar2.isEmpty());
        kua kuaVar = kua.a;
        ap apVar2 = did.b;
        if (ptVar2.containsKey(apVar2)) {
            kuaVar = (kua) ptVar2.get(apVar2);
        }
        gh4 gh4Var = new gh4(hashSet, ptVar, packageName, name, kuaVar);
        Map map = (Map) gh4Var.d;
        pt ptVar3 = new pt(0);
        pt ptVar4 = new pt(0);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((nt) ptVar2.keySet()).iterator();
        ap apVar3 = null;
        while (true) {
            mt mtVar = (mt) it;
            if (!mtVar.hasNext()) {
                gh4 gh4Var2 = gh4Var;
                pt ptVar5 = ptVar3;
                pt ptVar6 = ptVar4;
                ap apVar4 = apVar3;
                aq5 aq5Var2 = aq5Var;
                Looper looper = mainLooper;
                if (apVar4 != null) {
                    boolean equals = hashSet.equals(hashSet2);
                    String str = apVar4.c;
                    if (!equals) {
                        prb.b(io4.x("Must not set scopes in GoogleApiClient.Builder when using ", str, ". Set account in GoogleSignInOptions.Builder instead."));
                        return aq5Var2;
                    }
                }
                chd chdVar = new chd(context2, new ReentrantLock(), looper, gh4Var2, ptVar5, arrayList, arrayList2, ptVar6, chd.i(ptVar6.values(), true), arrayList3);
                Set set = h65.a;
                synchronized (set) {
                    set.add(chdVar);
                }
                xl4 xl4Var = new xl4((byte) 6, false);
                xl4Var.b = chdVar;
                return xl4Var;
            }
            aq5 aq5Var3 = aq5Var;
            ap apVar5 = (ap) mtVar.next();
            Object obj2 = ptVar2.get(apVar5);
            boolean z3 = map.get(apVar5) != null ? z2 : z;
            ptVar3.put(apVar5, Boolean.valueOf(z3));
            pt ptVar7 = ptVar4;
            yid yidVar = new yid(apVar5, z3);
            arrayList3.add(yidVar);
            Map map2 = map;
            gh4 gh4Var3 = gh4Var;
            Looper looper2 = mainLooper;
            ap apVar6 = apVar3;
            pt ptVar8 = ptVar3;
            pt ptVar9 = ptVar2;
            y55 a = apVar5.a.a(context2, looper2, gh4Var3, obj2, yidVar, yidVar);
            ptVar7.put(apVar5.b, a);
            y55 y55Var = a;
            y55Var.getClass();
            if (!(y55Var instanceof rjd)) {
                aq5Var = aq5Var3;
                mainLooper = looper2;
                gh4Var = gh4Var3;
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
                    prb.b(d37.o(str2, " cannot be used with ", str3, new StringBuilder(str2.length() + 21 + str3.length())));
                    return aq5Var3;
                }
                mainLooper = looper2;
                gh4Var = gh4Var3;
                ptVar4 = ptVar7;
                apVar3 = apVar5;
                map = map2;
                ptVar3 = ptVar8;
                z = false;
                z2 = true;
                aq5Var = aq5Var3;
            }
            ptVar2 = ptVar9;
        }
    }

    @Override // rpc
    public final void onError(tpc tpcVar, Exception exc) {
        dkb dkbVar = ((jv8) this.d).O;
        if (dkbVar != null) {
            dkbVar.run();
        }
    }

    @Override // rpc
    public final void onRenderedFirstFrame() {
        dib dibVar = (dib) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        jv8 jv8Var = (jv8) this.d;
        v10 v10Var = jv8Var.I;
        if (v10Var != null && v10Var.g) {
            int i = jv8Var.f;
            int i2 = jv8Var.h;
            v10Var.d = true;
            v10Var.e = i;
            v10Var.f = i2;
            gy4 gy4Var = (gy4) v10Var.c;
            if (gy4Var != null) {
                gy4Var.a(Integer.valueOf(i), Integer.valueOf(v10Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable == null) {
            toc tocVar = jv8Var.n;
            if (tocVar != null) {
                if (v10Var == null || !v10Var.g) {
                    tocVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new el8((Object) this, (Object) dibVar, (byte) 11)).start();
                    return;
                }
                return;
            }
            return;
        }
        jv8Var.post(runnable);
        runnableArr[0] = null;
        Bitmap bitmap = jv8Var.a;
        if (bitmap != null) {
            bitmap.recycle();
            if (dibVar.M0 == jv8Var.a) {
                dibVar.M0 = null;
            }
            jv8Var.a = null;
            jv8Var.invalidate();
        }
    }

    @Override // rpc
    public final void onStateChanged(boolean z, int i) {
        jv8 jv8Var = (jv8) this.d;
        tpc tpcVar = jv8Var.e;
        if (tpcVar == null) {
            return;
        }
        boolean c0 = tpcVar.c0();
        hv8 hv8Var = jv8Var.L;
        if (c0) {
            bm.f3(hv8Var);
        } else {
            bm.r(hv8Var);
        }
    }

    @Override // uw4
    public final void onSuccess(Object obj) {
        y27 y27Var = (y27) obj;
        List list = (List) ((u47) this.d).i.remove((v47) this.b);
        if (((u47) this.d).j.i() || y27Var == null) {
            return;
        }
        v37 v37Var = ((u47) this.d).g;
        a37 a37Var = (a37) this.c;
        v37Var.d(a37Var.a, a37Var, y27Var.a, y27Var.b);
        d47 d47Var = ((u47) this.d).j;
        a37 a37Var2 = (a37) this.c;
        if (!d47Var.x || !d47.j(a37Var2)) {
            d47Var.e.getClass();
        }
        u47 u47Var = (u47) this.d;
        d1 d1Var = u47Var.m;
        a37 a37Var3 = (a37) this.c;
        long j = u47Var.t;
        d1Var.removeMessages(1001, a37Var3);
        d1Var.sendMessageDelayed(d1Var.obtainMessage(1001, a37Var3), j);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((t47) it.next()).a((a37) this.c);
                } catch (RemoteException e) {
                    jqd.g("MediaSessionLegacyStub", "Exception in " + ((a37) this.c), e);
                }
            }
        }
    }

    @Override // rpc
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // rpc
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((jv8) this.d).h();
    }

    @Override // rpc
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        jv8 jv8Var = (jv8) this.d;
        dib dibVar = (dib) this.b;
        if (dibVar != null) {
            cib V = jv8Var.e.V(dibVar.d1);
            dibVar.d1 = V;
            toc tocVar = jv8Var.n;
            if (tocVar != null) {
                tocVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        jv8Var.f = i4;
        int i5 = (int) (i2 * f);
        jv8Var.h = i5;
        if (dibVar != null && (dibVar.k0 != i4 || dibVar.l0 != i5)) {
            dibVar.k0 = i4;
            dibVar.l0 = i5;
            dibVar.z();
        }
        jv8Var.a();
        toc tocVar2 = jv8Var.n;
        if (tocVar2 != null) {
            int i6 = jv8Var.f;
            int i7 = jv8Var.h;
            tocVar2.d = i6;
            tocVar2.e = i7;
            rj4 rj4Var = tocVar2.b;
            if (rj4Var != null) {
                rj4Var.postRunnable(new nj4(rj4Var, i6, i7, (byte) 0));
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

    public final yo5 r() {
        HttpsURLConnection httpsURLConnection;
        v37.w();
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
                return new yo5(responseCode, sb);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void removeLocationUpdates(yp5 yp5Var) {
        m65 m65Var = (m65) ((HashMap) this.d).remove(yp5Var);
        if (m65Var != null) {
            pe4 pe4Var = (pe4) this.b;
            pe4Var.getClass();
            String simpleName = m65.class.getSimpleName();
            j7f.g(simpleName, "Listener type must not be empty");
            pe4Var.c(new oe6(m65Var, simpleName), 2418).continueWith(mr3.c, hn7.e);
        }
    }

    @Override // org.telegram.messenger.ILocationServiceProvider
    public final synchronized void requestLocationUpdates(zp5 zp5Var, yp5 yp5Var) {
        m65 m65Var = (m65) ((HashMap) this.d).remove(yp5Var);
        if (m65Var != null) {
            pe4 pe4Var = (pe4) this.b;
            pe4Var.getClass();
            String simpleName = m65.class.getSimpleName();
            j7f.g(simpleName, "Listener type must not be empty");
            pe4Var.c(new oe6(m65Var, simpleName), 2418).continueWith(mr3.c, hn7.e);
        }
        m65 m65Var2 = new m65(yp5Var);
        ((HashMap) this.d).put(yp5Var, m65Var2);
        ((pe4) this.b).j(((o65) zp5Var).a, m65Var2, Looper.getMainLooper());
    }

    public final String s() {
        String str = (String) this.c;
        int indexOf = str.indexOf(44);
        return indexOf < 0 ? str : str.substring(0, indexOf);
    }

    public final pp5 t(qp5 qp5Var) {
        InputStream inputStream;
        int i = qp5Var.c;
        InputStream inputStream2 = (ob9) this.b;
        if (qp5Var.d) {
            xl4 xl4Var = (xl4) this.d;
            byte[] bArr = new byte[i];
            int i2 = 0;
            while (i2 < i) {
                int read = ((u61) xl4Var.b).read(bArr, i2, i - i2);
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
        if (qp5Var.f) {
            throw new np5("Frame encryption is not supported");
        }
        if (qp5Var.e) {
            i = qp5Var.g;
            inputStream = new InflaterInputStream(inputStream2);
        } else {
            inputStream = inputStream2;
        }
        return new pp5(inputStream, qp5Var.b, i, (sp5) this.c, qp5Var);
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 0:
                return ((jp3) this.b).a + ":" + ((String) this.c);
            case 11:
                StringBuilder sb = new StringBuilder("id3v2tag[pos=");
                ob9 ob9Var = (ob9) this.b;
                sb.append(ob9Var.b);
                sb.append(", ");
                sb.append(ob9Var.e());
                sb.append(" left]");
                return sb.toString();
            case 14:
                return "JsonConfiguration(encodeDefaults=false, ignoreUnknownKeys=false, isLenient=false, allowStructuredMapKeys=false, prettyPrint=false, explicitNulls=true, prettyPrintIndent='" + ((String) this.c) + "', coerceInputValues=false, useArrayPolymorphism=false, classDiscriminator='" + ((String) this.b) + "', allowSpecialFloatingPointValues=false, useAlternativeNames=true, namingStrategy=null, decodeEnumsCaseInsensitive=false, allowTrailingComma=false, allowComments=false, classDiscriminatorMode=" + ((tk2) this.d) + ')';
            case 23:
                StringBuilder sb2 = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                wm7 wm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    wm7 wm7Var2 = (wm7) obj;
                    if (wm7Var != null) {
                        sb2.append(",");
                    }
                    sb2.append(wm7Var2.toString());
                    wm7Var = wm7Var2;
                }
                return sb2.toString();
            case 24:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.c);
                sb3.append('{');
                xt4 xt4Var = (xt4) this.b;
                String str = "";
                while (true) {
                    xt4Var = (xt4) xt4Var.c;
                    if (xt4Var == null) {
                        sb3.append('}');
                        return sb3.toString();
                    }
                    Object obj2 = xt4Var.b;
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

    public final int w(foc focVar) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wm7 wm7Var = (wm7) obj;
            int i3 = wm7Var.d;
            fn7 fn7Var = wm7Var.a;
            int a = fn7Var.a(focVar);
            int i4 = a + 4;
            int ordinal = fn7Var.ordinal();
            if (ordinal != 1) {
                if (ordinal == 2) {
                    i4 = ((i3 / 2) * 11) + i4 + (i3 % 2 != 1 ? 0 : 6);
                } else if (ordinal == 4) {
                    i4 += wm7Var.a() << 3;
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
        ps5 ps5Var;
        if (((tz6) this.d).a("gcm.n.noui")) {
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
        String e = ((tz6) this.d).e("gcm.n.image");
        if (!TextUtils.isEmpty(e)) {
            try {
                ps5Var = new ps5(new URL(e));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + e);
            }
            if (ps5Var != null) {
                ExecutorService executorService = (ExecutorService) this.b;
                TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                ps5Var.b = executorService.submit(new rj5(ps5Var, taskCompletionSource, (byte) 6));
                ps5Var.c = taskCompletionSource.getTask();
            }
            u37 a = rp2.a((FirebaseMessagingService) this.c, (tz6) this.d);
            ew7 ew7Var = (ew7) a.b;
            if (ps5Var != null) {
                try {
                    Task task = ps5Var.c;
                    j7f.h(task);
                    Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                    ew7Var.g(bitmap);
                    yv7 yv7Var = new yv7();
                    yv7Var.e = bitmap == null ? null : IconCompat.c(bitmap);
                    yv7Var.f = null;
                    yv7Var.g = true;
                    ew7Var.i(yv7Var);
                } catch (InterruptedException unused2) {
                    Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                    ps5Var.close();
                    Thread.currentThread().interrupt();
                } catch (ExecutionException e2) {
                    Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
                } catch (TimeoutException unused3) {
                    Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                    ps5Var.close();
                }
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Showing notification");
            }
            ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a.c, 0, ((ew7) a.b).b());
            return true;
        }
        ps5Var = null;
        if (ps5Var != null) {
        }
        u37 a2 = rp2.a((FirebaseMessagingService) this.c, (tz6) this.d);
        ew7 ew7Var2 = (ew7) a2.b;
        if (ps5Var != null) {
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
        }
        ((NotificationManager) ((FirebaseMessagingService) this.c).getSystemService("notification")).notify((String) a2.c, 0, ((ew7) a2.b).b());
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

    @Override // lg8
    public final void N() {
    }

    @Override // kk9
    public final void g() {
    }

    @Override // rw5
    public final void h() {
    }

    @Override // kk9
    public final void k() {
    }

    @Override // rw5
    public final void n() {
    }

    @Override // rpc
    public final void onSeekFinished(ok okVar) {
    }

    @Override // rpc
    public final void onSeekStarted(ok okVar) {
    }

    @Override // rpc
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

    public lp3(InputStream inputStream, long j, int i, sp5 sp5Var) {
        this.a = (byte) 11;
        ob9 ob9Var = new ob9(inputStream, j, i);
        this.b = ob9Var;
        this.d = new xl4((Object) ob9Var, (byte) 9);
        this.c = sp5Var;
    }

    public lp3(String str, HashMap hashMap) {
        this.a = (byte) 10;
        this.c = str;
        this.b = hashMap;
        this.d = new HashMap();
    }

    public lp3(FirebaseMessagingService firebaseMessagingService, tz6 tz6Var, ExecutorService executorService) {
        this.a = (byte) 1;
        this.b = executorService;
        this.c = firebaseMessagingService;
        this.d = tz6Var;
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
                gs4 gs4Var = new gs4();
                gs4Var.r = tm7.n("video/mp2t");
                gs4Var.s = tm7.n(str);
                this.b = new hs4(gs4Var);
                break;
            default:
                xt4 xt4Var = new xt4((byte) 11, false);
                this.b = xt4Var;
                this.d = xt4Var;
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

    public lp3(u47 u47Var, v47 v47Var, s47 s47Var, a37 a37Var) {
        this.a = (byte) 18;
        this.d = u47Var;
        this.b = v47Var;
        this.c = a37Var;
    }
}
