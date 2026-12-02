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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class b03 {
    public static final wz2 r = new wz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final v73 b;
    public final t07 c;
    public final as2 d;
    public final u07 e;
    public final yo5 f;
    public final df4 g;
    public final cr h;
    public final ni2 i;
    public final d03 j;
    public final rj k;
    public final xz2 l;
    public final dfa m;
    public k13 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public b03(Context context, yo5 yo5Var, v73 v73Var, df4 df4Var, t07 t07Var, cr crVar, as2 as2Var, ni2 ni2Var, dfa dfaVar, d03 d03Var, rj rjVar, xz2 xz2Var, u07 u07Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = yo5Var;
        this.b = v73Var;
        this.g = df4Var;
        this.c = t07Var;
        this.h = crVar;
        this.d = as2Var;
        this.i = ni2Var;
        this.j = d03Var;
        this.k = rjVar;
        this.l = xz2Var;
        this.m = dfaVar;
        this.e = u07Var;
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
    public final void a(boolean z, uc1 uc1Var, boolean z2) {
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
        u07.y();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && uc1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    df4 df4Var = this.g;
                    ni2 ni2Var = new ni2(df4Var);
                    ni2Var.c = ni2.f;
                    if (str3 != null) {
                        ni2Var.c = new i59(df4Var.b(str3, "userlog"));
                    }
                    df4 df4Var2 = this.g;
                    u07 u07Var = this.e;
                    cj7 cj7Var = new cj7(df4Var2);
                    i = 8;
                    as2 as2Var = new as2(str3, df4Var2, u07Var);
                    b = 4;
                    ((w06) ((AtomicMarkableReference) ((wj4) as2Var.d).b).getReference()).d(cj7Var.c(str3, false));
                    ((w06) ((AtomicMarkableReference) ((wj4) as2Var.e).b).getReference()).d(cj7Var.c(str3, true));
                    ((AtomicMarkableReference) as2Var.h).set(cj7Var.d(str3), false);
                    hm4 hm4Var = (hm4) as2Var.f;
                    File b2 = df4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        cj7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = cj7.b(lo2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    lo2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    cj7.f(b2);
                                    lo2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (hm4Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                lo2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            lo2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (hm4Var) {
                        hm4Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            hm4Var.a.addAll(list2.subList(0, 128));
                        } else {
                            hm4Var.a.addAll(list2);
                        }
                    }
                    dfa dfaVar = this.m;
                    ApplicationExitInfo e3 = dfaVar.e(str3, historicalProcessExitReasons, new dh((byte) 6));
                    if (e3 == null) {
                        String i4 = m00.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        g13 g13Var = dfaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = dfa.c(traceInputStream);
                            o80 o80Var = new o80();
                            o80Var.d = e3.getImportance();
                            o80Var.j = (byte) (o80Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                u5d.j("Null processName");
                                return;
                            }
                            o80Var.b = processName;
                            o80Var.c = e3.getReason();
                            o80Var.j = (byte) (o80Var.j | 2);
                            o80Var.g = e3.getTimestamp();
                            o80Var.j = (byte) (o80Var.j | 32);
                            o80Var.a = e3.getPid();
                            o80Var.j = (byte) (o80Var.j | 1);
                            o80Var.e = e3.getPss();
                            o80Var.j = (byte) (o80Var.j | 8);
                            o80Var.f = e3.getRss();
                            o80Var.j = (byte) (o80Var.j | 16);
                            o80Var.h = str2;
                            p80 a = o80Var.a();
                            int i5 = g13Var.a.getResources().getConfiguration().orientation;
                            c90 c90Var = new c90();
                            c90Var.b = "anr";
                            long j = a.g;
                            c90Var.a = j;
                            c90Var.g = (byte) (c90Var.g | 1);
                            cr crVar = g13Var.c;
                            if (!g13Var.e.c().b.c || crVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = crVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    p11 p11Var = (p11) obj;
                                    String str5 = p11Var.a;
                                    if (str5 == null) {
                                        u5d.j("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = p11Var.b;
                                    if (str6 == null) {
                                        u5d.j("Null arch");
                                        return;
                                    }
                                    String str7 = p11Var.c;
                                    if (str7 == null) {
                                        u5d.j("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new q80(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            o80 o80Var2 = new o80();
                            o80Var2.d = a.d;
                            byte b3 = (byte) (o80Var2.j | 4);
                            o80Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                u5d.j("Null processName");
                                return;
                            }
                            o80Var2.b = str8;
                            o80Var2.c = a.c;
                            o80Var2.g = j;
                            o80Var2.a = a.a;
                            o80Var2.e = a.e;
                            o80Var2.f = a.f;
                            o80Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            o80Var2.h = a.h;
                            o80Var2.i = list3;
                            p80 a2 = o80Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            zg5 zg5Var = new zg5();
                            zg5Var.e = str9;
                            zg5Var.a = i10;
                            byte b4 = (byte) (zg5Var.d | 1);
                            zg5Var.b = i9;
                            zg5Var.c = false;
                            zg5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            n90 a3 = zg5Var.a();
                            j90 e5 = g13.e();
                            List a4 = g13Var.a();
                            if (a4 == null) {
                                u5d.j("Null binaries");
                                return;
                            }
                            c90Var.c = new f90(new g90(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            c90Var.d = g13Var.b(i2);
                            d90 a5 = c90Var.a();
                            String i11 = m00.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            dfaVar.b.e(dfa.b(dfa.a(a5, ni2Var, as2Var, Collections.EMPTY_MAP), as2Var), str3, true);
                        }
                        str2 = null;
                        o80 o80Var3 = new o80();
                        o80Var3.d = e3.getImportance();
                        o80Var3.j = (byte) (o80Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = m00.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String j2 = nm9.j(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", j2, null);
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
            String i13 = m00.i("Finalizing native report for session ", str3);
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
            df4 df4Var3 = this.g;
            wz2 wz2Var = new wz2((byte) 2);
            File file = new File((File) df4Var3.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(df4.g(file.listFiles(wz2Var))).map(new j00(b)).filter(new dh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final dfa dfaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: cfa
                @Override // java.util.function.Supplier
                public final Object get() {
                    return dfa.this.e(str3, historicalProcessExitReasons2, new dh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new yz2(dfaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        dfa dfaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        j13 j13Var = dfaVar3.b;
        df4 df4Var4 = j13Var.b;
        df4Var4.a(".com.google.firebase.crashlytics");
        df4Var4.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) df4Var4.a).isEmpty()) {
            df4Var4.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) df4Var4.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: cf4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    df4Var4.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = j13Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = m00.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                df4.f(new File((File) df4Var4.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = m00.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            h13 h13Var = j13.g;
            wz2 wz2Var2 = j13.i;
            File file3 = new File((File) df4Var4.d, str12);
            file3.mkdirs();
            List<File> g = df4.g(file3.listFiles(wz2Var2));
            if (g.isEmpty()) {
                String o = rw6.o("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", o, null);
                }
            } else {
                Collections.sort(g);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : g) {
                    try {
                        String f = j13.f(file4);
                        h13Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                d90 d2 = h13.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(j13Var.a(str12, d2));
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
                    String d3 = new cj7(df4Var4).d(str12);
                    String a6 = j13Var.d.a(str12);
                    File b5 = df4Var4.b(str12, "report");
                    try {
                        String f2 = j13.f(b5);
                        h13Var.getClass();
                        m80 j3 = h13.j(f2);
                        l80 a7 = j3.a();
                        x80 x80Var = j3.k;
                        if (x80Var != null) {
                            w80 a8 = x80Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new x90(d3);
                            }
                            a7.j = a8.a();
                        }
                        m80 a9 = a7.a();
                        l80 a10 = a9.a();
                        a10.g = a6;
                        x80 x80Var2 = a9.k;
                        if (x80Var2 != null) {
                            w80 a11 = x80Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        m80 a12 = a10.a();
                        x80 x80Var3 = a12.k;
                        if (x80Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        l80 a13 = a12.a();
                        w80 a14 = x80Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        m80 a15 = a13.a();
                        x80 x80Var4 = a15.k;
                        if (x80Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            j13.g(z5 ? new File((File) df4Var4.f, x80Var4.b) : new File((File) df4Var4.e, x80Var4.b), h13.a.N(a15));
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e8);
                    }
                }
            }
            df4.f(new File((File) df4Var4.d, str12));
            z3 = false;
        }
        q30 q30Var = j13Var.c.c().a;
        ArrayList c = j13Var.c();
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
        String i2 = m00.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        yo5 yo5Var = this.f;
        cr crVar = this.h;
        za0 za0Var = new za0(yo5Var.c, crVar.f, crVar.g, yo5Var.c().a, et2.h(crVar.d != null ? 4 : 1), crVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        bb0 bb0Var = new bb0(lo2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        jo2 jo2Var = jo2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            jo2 jo2Var2 = (jo2) jo2.b.get(str8.toLowerCase(locale));
            if (jo2Var2 != null) {
                jo2Var = jo2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = jo2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = lo2.a(context);
        boolean h = lo2.h();
        int d = lo2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ya0(za0Var, bb0Var, new ab0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            as2 as2Var = this.d;
            synchronized (((String) as2Var.c)) {
                as2Var.c = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((l13) ((u07) as2Var.b).c).a(new hxa((Object) as2Var, (Object) str, (Object) ((w06) ((AtomicMarkableReference) ((wj4) as2Var.d).b).getReference()).a(), (Object) ((hm4) as2Var.f).g(), (byte) 22));
            }
        }
        ni2 ni2Var = this.i;
        ((ae4) ni2Var.c).a();
        ni2Var.c = ni2.f;
        if (str != null) {
            ni2Var.c = new i59(((df4) ni2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        dfa dfaVar = this.m;
        g13 g13Var = dfaVar.a;
        Charset charset = f13.a;
        l80 l80Var = new l80();
        l80Var.a = "20.1.1";
        cr crVar2 = g13Var.c;
        String str12 = crVar2.a;
        if (str12 == null) {
            u5d.j("Null gmpAppId");
            return;
        }
        l80Var.b = str12;
        yo5 yo5Var2 = g13Var.b;
        String str13 = yo5Var2.c().a;
        if (str13 == null) {
            u5d.j("Null installationUuid");
            return;
        }
        l80Var.d = str13;
        l80Var.e = yo5Var2.c().b;
        l80Var.f = yo5Var2.c().c;
        String str14 = crVar2.f;
        if (str14 == null) {
            u5d.j("Null buildVersion");
            return;
        }
        l80Var.h = str14;
        String str15 = crVar2.g;
        if (str15 == null) {
            u5d.j("Null displayVersion");
            return;
        }
        l80Var.i = str15;
        l80Var.c = i;
        l80Var.m = (byte) (l80Var.m | 1);
        w80 w80Var = new w80();
        w80Var.f = false;
        byte b = (byte) (w80Var.m | 2);
        w80Var.d = currentTimeMillis;
        w80Var.m = (byte) (b | 1);
        if (str == null) {
            u5d.j("Null identifier");
            return;
        }
        w80Var.b = str;
        String str16 = g13.g;
        if (str16 == null) {
            u5d.j("Null generator");
            return;
        }
        w80Var.a = str16;
        String str17 = yo5Var2.c;
        if (str17 == null) {
            u5d.j("Null identifier");
            return;
        }
        ni2 ni2Var2 = crVar2.h;
        String str18 = yo5Var2.c().a;
        j5 j5Var = (j5) ni2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(ni2Var2);
            ni2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.a;
        if (j5Var2 == null) {
            j5Var2 = new j5(ni2Var2);
            ni2Var2.c = j5Var2;
        }
        w80Var.g = new y80(str17, str14, str15, str18, str19, j5Var2.b);
        v90 v90Var = new v90();
        v90Var.a = 3;
        v90Var.e = (byte) (v90Var.e | 1);
        if (str6 == null) {
            u5d.j("Null version");
            return;
        }
        v90Var.b = str6;
        if (str2 == null) {
            u5d.j("Null buildVersion");
            return;
        }
        v90Var.c = str2;
        v90Var.d = lo2.i();
        v90Var.e = (byte) (v90Var.e | 2);
        w80Var.i = v90Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) g13.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = lo2.a(g13Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = lo2.h();
        int d2 = lo2.d();
        a90 a90Var = new a90();
        a90Var.a = i3;
        byte b2 = (byte) (a90Var.j | 1);
        a90Var.j = b2;
        if (str5 == null) {
            u5d.j("Null model");
            return;
        }
        a90Var.b = str5;
        a90Var.c = availableProcessors2;
        a90Var.d = a2;
        a90Var.e = blockCount2;
        a90Var.f = h2;
        a90Var.g = d2;
        a90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            u5d.j("Null manufacturer");
            return;
        }
        a90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            u5d.j("Null modelClass");
            return;
        }
        a90Var.i = str21;
        w80Var.j = a90Var.a();
        w80Var.l = 3;
        w80Var.m = (byte) (w80Var.m | 4);
        l80Var.j = w80Var.a();
        m80 a3 = l80Var.a();
        df4 df4Var = dfaVar.b.b;
        x80 x80Var = a3.k;
        if (x80Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = x80Var.b;
        try {
            j13.g.getClass();
            j13.g(df4Var.b(str22, "report"), h13.a.N(a3));
            File b3 = df4Var.b(str22, "start-time");
            long j = x80Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), j13.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = m00.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((l13) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new yz2(this, str, b));
    }

    public final boolean d(uc1 uc1Var) {
        u07.y();
        k13 k13Var = this.n;
        boolean z = k13Var != null && k13Var.e.get();
        nge ngeVar = nge.b;
        if (z) {
            ngeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        ngeVar.k("Finalizing previously open sessions.");
        try {
            a(true, uc1Var, true);
            ngeVar.k("Closed all previously open sessions.");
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
        int e = lo2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = b03.class.getClassLoader();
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
        for (File file : df4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new a03(this, parseLong));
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
                    ((wj4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        df4 df4Var = this.m.b.b;
        if (df4.g(((File) df4Var.e).listFiles()).isEmpty() && df4.g(((File) df4Var.f).listFiles()).isEmpty() && df4.g(((File) df4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        nge ngeVar = nge.b;
        ngeVar.k("Crash reports are available to be sent.");
        v73 v73Var = this.b;
        if (v73Var.a()) {
            ngeVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            ngeVar.g("Automatic data collection is disabled.");
            ngeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (v73Var.c) {
                task2 = v73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new dk7((byte) 16));
            ngeVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = uu5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((l13) this.e.b, new ni2(this, task, false, (byte) 18));
    }
}
