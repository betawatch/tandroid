// default package

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Collection;
import j$.util.DesugarCollections;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.stream.Collectors;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Supplier;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b13 {
    public static final w03 r = new w03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final w83 b;
    public final w27 c;
    public final ws2 d;
    public final x27 e;
    public final lr5 f;
    public final qg4 g;
    public final cs h;
    public final jj2 i;
    public final e13 j;
    public final lk k;
    public final x03 l;
    public final xha m;
    public l23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public b13(Context context, lr5 lr5Var, w83 w83Var, qg4 qg4Var, w27 w27Var, cs csVar, ws2 ws2Var, jj2 jj2Var, xha xhaVar, e13 e13Var, lk lkVar, x03 x03Var, x27 x27Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = lr5Var;
        this.b = w83Var;
        this.g = qg4Var;
        this.c = w27Var;
        this.h = csVar;
        this.d = ws2Var;
        this.i = jj2Var;
        this.j = e13Var;
        this.k = lkVar;
        this.l = x03Var;
        this.m = xhaVar;
        this.e = x27Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x013f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22, types: [int] */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r32v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z, rd1 rd1Var, boolean z2) {
        ArrayList arrayList;
        int i;
        byte b;
        boolean z3;
        String str;
        boolean z4;
        String[] list;
        List list2;
        String str2;
        String processName;
        int i2;
        List list3;
        InputStream traceInputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        x27.x();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && rd1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    qg4 qg4Var = this.g;
                    jj2 jj2Var = new jj2(qg4Var);
                    jj2Var.c = jj2.f;
                    if (str3 != null) {
                        jj2Var.c = new o89(qg4Var.b(str3, "userlog"));
                    }
                    qg4 qg4Var2 = this.g;
                    x27 x27Var = this.e;
                    gl7 gl7Var = new gl7(qg4Var2);
                    i = 8;
                    ws2 ws2Var = new ws2(str3, qg4Var2, x27Var);
                    b = 4;
                    ((j36) ((AtomicMarkableReference) ((hl4) ws2Var.d).b).getReference()).d(gl7Var.c(str3, false));
                    ((j36) ((AtomicMarkableReference) ((hl4) ws2Var.e).b).getReference()).d(gl7Var.c(str3, true));
                    ((AtomicMarkableReference) ws2Var.h).set(gl7Var.d(str3), false);
                    xp7 xp7Var = (xp7) ws2Var.f;
                    File b2 = qg4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        gl7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = gl7.b(ip2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    ip2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    gl7.f(b2);
                                    ip2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (xp7Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                ip2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            ip2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (xp7Var) {
                        xp7Var.b.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            xp7Var.b.addAll(list2.subList(0, 128));
                        } else {
                            xp7Var.b.addAll(list2);
                        }
                    }
                    xha xhaVar = this.m;
                    ApplicationExitInfo e3 = xhaVar.e(str3, historicalProcessExitReasons, new xh((byte) 6));
                    if (e3 == null) {
                        String i4 = j10.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        h23 h23Var = xhaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = xha.c(traceInputStream);
                            m90 m90Var = new m90();
                            m90Var.d = e3.getImportance();
                            m90Var.j = (byte) (m90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                t8d.i("Null processName");
                                return;
                            }
                            m90Var.b = processName;
                            m90Var.c = e3.getReason();
                            m90Var.j = (byte) (m90Var.j | 2);
                            m90Var.g = e3.getTimestamp();
                            m90Var.j = (byte) (m90Var.j | 32);
                            m90Var.a = e3.getPid();
                            m90Var.j = (byte) (m90Var.j | 1);
                            m90Var.e = e3.getPss();
                            m90Var.j = (byte) (m90Var.j | 8);
                            m90Var.f = e3.getRss();
                            m90Var.j = (byte) (m90Var.j | 16);
                            m90Var.h = str2;
                            n90 a = m90Var.a();
                            int i5 = h23Var.a.getResources().getConfiguration().orientation;
                            aa0 aa0Var = new aa0();
                            aa0Var.b = "anr";
                            long j = a.g;
                            aa0Var.a = j;
                            aa0Var.g = (byte) (aa0Var.g | 1);
                            cs csVar = h23Var.c;
                            if (!h23Var.e.c().b.c || csVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = csVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    m21 m21Var = (m21) obj;
                                    String str5 = m21Var.a;
                                    if (str5 == null) {
                                        t8d.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = m21Var.b;
                                    if (str6 == null) {
                                        t8d.i("Null arch");
                                        return;
                                    }
                                    String str7 = m21Var.c;
                                    if (str7 == null) {
                                        t8d.i("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new o90(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            m90 m90Var2 = new m90();
                            m90Var2.d = a.d;
                            byte b3 = (byte) (m90Var2.j | 4);
                            m90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                t8d.i("Null processName");
                                return;
                            }
                            m90Var2.b = str8;
                            m90Var2.c = a.c;
                            m90Var2.g = j;
                            m90Var2.a = a.a;
                            m90Var2.e = a.e;
                            m90Var2.f = a.f;
                            m90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            m90Var2.h = a.h;
                            m90Var2.i = list3;
                            n90 a2 = m90Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            mj5 mj5Var = new mj5();
                            mj5Var.e = str9;
                            mj5Var.a = i10;
                            byte b4 = (byte) (mj5Var.d | 1);
                            mj5Var.b = i9;
                            mj5Var.c = false;
                            mj5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            la0 a3 = mj5Var.a();
                            ha0 e5 = h23.e();
                            List a4 = h23Var.a();
                            if (a4 == null) {
                                t8d.i("Null binaries");
                                return;
                            }
                            aa0Var.c = new da0(new ea0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            aa0Var.d = h23Var.b(i2);
                            ba0 a5 = aa0Var.a();
                            String i11 = j10.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            xhaVar.b.e(xha.b(xha.a(a5, jj2Var, ws2Var, Collections.EMPTY_MAP), ws2Var), str3, true);
                        }
                        str2 = null;
                        m90 m90Var3 = new m90();
                        m90Var3.d = e3.getImportance();
                        m90Var3.j = (byte) (m90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = j10.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String k = gp9.k(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", k, null);
                }
            }
        } else {
            arrayList = arrayList2;
            i = 8;
            b = 4;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z2 && this.j.c()) {
            String i13 = j10.i("Finalizing native report for session ", str3);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i13, null);
            }
            this.j.a().getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, null);
            Log.w("FirebaseCrashlytics", "No native core present", null);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
            qg4 qg4Var3 = this.g;
            w03 w03Var = new w03((byte) 2);
            File file = new File((File) qg4Var3.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(qg4.g(file.listFiles(w03Var))).map(new g10(b)).filter(new xh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final xha xhaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: wha
                @Override // java.util.function.Supplier
                public final Object get() {
                    return xha.this.e(str3, historicalProcessExitReasons2, new xh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new y03(xhaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        xha xhaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        k23 k23Var = xhaVar3.b;
        qg4 qg4Var4 = k23Var.b;
        qg4Var4.a(".com.google.firebase.crashlytics");
        qg4Var4.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) qg4Var4.a).isEmpty()) {
            qg4Var4.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) qg4Var4.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: pg4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    qg4Var4.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = k23Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = j10.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                qg4.f(new File((File) qg4Var4.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = j10.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            i23 i23Var = k23.g;
            w03 w03Var2 = k23.i;
            File file3 = new File((File) qg4Var4.d, str12);
            file3.mkdirs();
            List<File> g = qg4.g(file3.listFiles(w03Var2));
            if (g.isEmpty()) {
                String y = ah4.y("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", y, null);
                }
            } else {
                Collections.sort(g);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : g) {
                    try {
                        String f = k23.f(file4);
                        i23Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                ba0 d2 = i23.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(k23Var.a(str12, d2));
                            } finally {
                            }
                        } catch (IllegalStateException e6) {
                            throw new IOException(e6);
                        }
                    } catch (IOException e7) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e7);
                    }
                    if (!z5) {
                        String name = file4.getName();
                        if (!name.startsWith("event") || !name.endsWith("_")) {
                            z4 = z3;
                            z5 = z4;
                        }
                    }
                    z4 = true;
                    z5 = z4;
                }
                if (arrayList6.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str12, null);
                } else {
                    String d3 = new gl7(qg4Var4).d(str12);
                    String a6 = k23Var.d.a(str12);
                    File b5 = qg4Var4.b(str12, "report");
                    try {
                        String f2 = k23.f(b5);
                        i23Var.getClass();
                        k90 j2 = i23.j(f2);
                        j90 a7 = j2.a();
                        v90 v90Var = j2.k;
                        if (v90Var != null) {
                            u90 a8 = v90Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new va0(d3);
                            }
                            a7.j = a8.a();
                        }
                        k90 a9 = a7.a();
                        j90 a10 = a9.a();
                        a10.g = a6;
                        v90 v90Var2 = a9.k;
                        if (v90Var2 != null) {
                            u90 a11 = v90Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        k90 a12 = a10.a();
                        v90 v90Var3 = a12.k;
                        if (v90Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        j90 a13 = a12.a();
                        u90 a14 = v90Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        k90 a15 = a13.a();
                        v90 v90Var4 = a15.k;
                        if (v90Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            k23.g(z5 ? new File((File) qg4Var4.f, v90Var4.b) : new File((File) qg4Var4.e, v90Var4.b), i23.a.k(a15));
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e8);
                    }
                }
            }
            qg4.f(new File((File) qg4Var4.d, str12));
            z3 = false;
        }
        o40 o40Var = k23Var.c.c().a;
        ArrayList c = k23Var.c();
        int size2 = c.size();
        if (size2 > 4) {
            Iterator it = c.subList(4, size2).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    public final void b(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        Integer num;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String i2 = j10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        lr5 lr5Var = this.f;
        cs csVar = this.h;
        xb0 xb0Var = new xb0(lr5Var.c, csVar.f, csVar.g, lr5Var.c().a, ku2.f(csVar.d != null ? 4 : 1), csVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        zb0 zb0Var = new zb0(ip2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        gp2 gp2Var = gp2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            gp2 gp2Var2 = (gp2) gp2.b.get(str8.toLowerCase(locale));
            if (gp2Var2 != null) {
                gp2Var = gp2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = gp2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = ip2.a(context);
        boolean h = ip2.h();
        int d = ip2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new wb0(xb0Var, zb0Var, new yb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            ws2 ws2Var = this.d;
            synchronized (((String) ws2Var.c)) {
                ws2Var.c = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((m23) ((x27) ws2Var.b).c).a(new p0b((Object) ws2Var, (Object) str, (Object) ((j36) ((AtomicMarkableReference) ((hl4) ws2Var.d).b).getReference()).a(), (Object) ((xp7) ws2Var.f).g(), (byte) 21));
            }
        }
        jj2 jj2Var = this.i;
        ((mf4) jj2Var.c).a();
        jj2Var.c = jj2.f;
        if (str != null) {
            jj2Var.c = new o89(((qg4) jj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        xha xhaVar = this.m;
        h23 h23Var = xhaVar.a;
        Charset charset = g23.a;
        j90 j90Var = new j90();
        j90Var.a = "20.1.1";
        cs csVar2 = h23Var.c;
        String str12 = csVar2.a;
        if (str12 == null) {
            t8d.i("Null gmpAppId");
            return;
        }
        j90Var.b = str12;
        lr5 lr5Var2 = h23Var.b;
        String str13 = lr5Var2.c().a;
        if (str13 == null) {
            t8d.i("Null installationUuid");
            return;
        }
        j90Var.d = str13;
        j90Var.e = lr5Var2.c().b;
        j90Var.f = lr5Var2.c().c;
        String str14 = csVar2.f;
        if (str14 == null) {
            t8d.i("Null buildVersion");
            return;
        }
        j90Var.h = str14;
        String str15 = csVar2.g;
        if (str15 == null) {
            t8d.i("Null displayVersion");
            return;
        }
        j90Var.i = str15;
        j90Var.c = i;
        j90Var.m = (byte) (j90Var.m | 1);
        u90 u90Var = new u90();
        u90Var.f = false;
        byte b = (byte) (u90Var.m | 2);
        u90Var.d = currentTimeMillis;
        u90Var.m = (byte) (b | 1);
        if (str == null) {
            t8d.i("Null identifier");
            return;
        }
        u90Var.b = str;
        String str16 = h23.g;
        if (str16 == null) {
            t8d.i("Null generator");
            return;
        }
        u90Var.a = str16;
        String str17 = lr5Var2.c;
        if (str17 == null) {
            t8d.i("Null identifier");
            return;
        }
        jj2 jj2Var2 = csVar2.h;
        String str18 = lr5Var2.c().a;
        j5 j5Var = (j5) jj2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(jj2Var2);
            jj2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.b;
        if (j5Var2 == null) {
            j5Var2 = new j5(jj2Var2);
            jj2Var2.c = j5Var2;
        }
        u90Var.g = new w90(str17, str14, str15, str18, str19, j5Var2.c);
        ta0 ta0Var = new ta0();
        ta0Var.a = 3;
        ta0Var.e = (byte) (ta0Var.e | 1);
        if (str6 == null) {
            t8d.i("Null version");
            return;
        }
        ta0Var.b = str6;
        if (str2 == null) {
            t8d.i("Null buildVersion");
            return;
        }
        ta0Var.c = str2;
        ta0Var.d = ip2.i();
        ta0Var.e = (byte) (ta0Var.e | 2);
        u90Var.i = ta0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) h23.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = ip2.a(h23Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = ip2.h();
        int d2 = ip2.d();
        y90 y90Var = new y90();
        y90Var.a = i3;
        byte b2 = (byte) (y90Var.j | 1);
        y90Var.j = b2;
        if (str5 == null) {
            t8d.i("Null model");
            return;
        }
        y90Var.b = str5;
        y90Var.c = availableProcessors2;
        y90Var.d = a2;
        y90Var.e = blockCount2;
        y90Var.f = h2;
        y90Var.g = d2;
        y90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            t8d.i("Null manufacturer");
            return;
        }
        y90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            t8d.i("Null modelClass");
            return;
        }
        y90Var.i = str21;
        u90Var.j = y90Var.a();
        u90Var.l = 3;
        u90Var.m = (byte) (u90Var.m | 4);
        j90Var.j = u90Var.a();
        k90 a3 = j90Var.a();
        qg4 qg4Var = xhaVar.b.b;
        v90 v90Var = a3.k;
        if (v90Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = v90Var.b;
        try {
            k23.g.getClass();
            k23.g(qg4Var.b(str22, "report"), i23.a.k(a3));
            File b3 = qg4Var.b(str22, "start-time");
            long j = v90Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), k23.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = j10.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((m23) this.e.c).a;
        ProfilingManager profilingManager = (ProfilingManager) this.a.getSystemService(ProfilingManager.class);
        byte b = 0;
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(DesugarCollections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new y03(this, str, b));
    }

    public final boolean d(rd1 rd1Var) {
        x27.x();
        l23 l23Var = this.n;
        boolean z = l23Var != null && l23Var.e.get();
        rje rjeVar = rje.b;
        if (z) {
            rjeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        rjeVar.k("Finalizing previously open sessions.");
        try {
            a(true, rd1Var, true);
            rjeVar.k("Closed all previously open sessions.");
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    public final String e() {
        NavigableSet d = this.m.b.d();
        if (d.isEmpty()) {
            return null;
        }
        return (String) d.first();
    }

    public final String f() {
        InputStream resourceAsStream;
        Context context = this.a;
        int e = ip2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = b13.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                resourceAsStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final void g(String str, ProfilingResult profilingResult) {
        int triggerType = profilingResult.getTriggerType();
        String str2 = triggerType == 8 ? "trigger-type-anomaly" : triggerType == 7 ? "trigger-type-oom" : "trigger-type-unknown";
        try {
            if (this.g.b(str, str2).createNewFile()) {
                return;
            }
            String str3 = "Trigger file " + str2 + " exists for session: " + str;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        } catch (IOException unused) {
            Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
        }
    }

    public final Task h() {
        Task call;
        ArrayList arrayList = new ArrayList();
        for (File file : qg4.g(((File) this.g.c).listFiles(r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    call = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new a13(this, parseLong));
                }
                arrayList.add(call);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    public final void i() {
        try {
            String f = f();
            if (f != null) {
                try {
                    ((hl4) this.d.e).H("com.crashlytics.version-control-info", f);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void j(Task task) {
        Task task2;
        Task c;
        TaskCompletionSource taskCompletionSource = this.o;
        qg4 qg4Var = this.m.b.b;
        if (qg4.g(((File) qg4Var.e).listFiles()).isEmpty() && qg4.g(((File) qg4Var.f).listFiles()).isEmpty() && qg4.g(((File) qg4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        rje rjeVar = rje.b;
        rjeVar.k("Crash reports are available to be sent.");
        w83 w83Var = this.b;
        if (w83Var.a()) {
            rjeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            rjeVar.g("Automatic data collection is disabled.");
            rjeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (w83Var.c) {
                task2 = w83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new hm7((byte) 16));
            rjeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = fx5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((m23) this.e.b, new jj2(this, task, false, (byte) 17));
    }
}
