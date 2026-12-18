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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t23 {
    public static final o23 r = new o23((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final qa3 b;
    public final yk2 c;
    public final nu2 d;
    public final p97 e;
    public final dx5 f;
    public final wk4 g;
    public final es h;
    public final yk2 i;
    public final v23 j;
    public final nk k;
    public final p23 l;
    public final kra m;
    public c43 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public t23(Context context, dx5 dx5Var, qa3 qa3Var, wk4 wk4Var, yk2 yk2Var, es esVar, nu2 nu2Var, yk2 yk2Var2, kra kraVar, v23 v23Var, nk nkVar, p23 p23Var, p97 p97Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = dx5Var;
        this.b = qa3Var;
        this.g = wk4Var;
        this.c = yk2Var;
        this.h = esVar;
        this.d = nu2Var;
        this.i = yk2Var2;
        this.j = v23Var;
        this.k = nkVar;
        this.l = p23Var;
        this.m = kraVar;
        this.e = p97Var;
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
    public final void a(boolean z, le1 le1Var, boolean z2) {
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
        p97.s();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && le1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    wk4 wk4Var = this.g;
                    yk2 yk2Var = new yk2(wk4Var);
                    yk2Var.c = yk2.f;
                    if (str3 != null) {
                        yk2Var.c = new qg9(wk4Var.b(str3, "userlog"));
                    }
                    wk4 wk4Var2 = this.g;
                    p97 p97Var = this.e;
                    as7 as7Var = new as7(wk4Var2);
                    i = 8;
                    nu2 nu2Var = new nu2(str3, wk4Var2, p97Var);
                    b = 4;
                    ((o96) ((AtomicMarkableReference) ((pp4) nu2Var.d).b).getReference()).d(as7Var.c(str3, false));
                    ((o96) ((AtomicMarkableReference) ((pp4) nu2Var.e).b).getReference()).d(as7Var.c(str3, true));
                    ((AtomicMarkableReference) nu2Var.h).set(as7Var.d(str3), false);
                    l49 l49Var = (l49) nu2Var.f;
                    File b2 = wk4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        as7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = as7.b(yq2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    yq2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    as7.f(b2);
                                    yq2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (l49Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                yq2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            yq2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (l49Var) {
                        l49Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            l49Var.a.addAll(list2.subList(0, 128));
                        } else {
                            l49Var.a.addAll(list2);
                        }
                    }
                    kra kraVar = this.m;
                    ApplicationExitInfo e3 = kraVar.e(str3, historicalProcessExitReasons, new zh((byte) 6));
                    if (e3 == null) {
                        String i4 = y40.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        y33 y33Var = kraVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = kra.c(traceInputStream);
                            y90 y90Var = new y90();
                            y90Var.d = e3.getImportance();
                            y90Var.j = (byte) (y90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                ild.c("Null processName");
                                return;
                            }
                            y90Var.b = processName;
                            y90Var.c = e3.getReason();
                            y90Var.j = (byte) (y90Var.j | 2);
                            y90Var.g = e3.getTimestamp();
                            y90Var.j = (byte) (y90Var.j | 32);
                            y90Var.a = e3.getPid();
                            y90Var.j = (byte) (y90Var.j | 1);
                            y90Var.e = e3.getPss();
                            y90Var.j = (byte) (y90Var.j | 8);
                            y90Var.f = e3.getRss();
                            y90Var.j = (byte) (y90Var.j | 16);
                            y90Var.h = str2;
                            z90 a = y90Var.a();
                            int i5 = y33Var.a.getResources().getConfiguration().orientation;
                            ma0 ma0Var = new ma0();
                            ma0Var.c = "anr";
                            long j = a.g;
                            ma0Var.b = j;
                            ma0Var.a = (byte) (ma0Var.a | 1);
                            es esVar = y33Var.c;
                            if (!y33Var.e.c().b.c || esVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = esVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    e31 e31Var = (e31) obj;
                                    String str5 = e31Var.a;
                                    if (str5 == null) {
                                        ild.c("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = e31Var.b;
                                    if (str6 == null) {
                                        ild.c("Null arch");
                                        return;
                                    }
                                    String str7 = e31Var.c;
                                    if (str7 == null) {
                                        ild.c("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new aa0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            y90 y90Var2 = new y90();
                            y90Var2.d = a.d;
                            byte b3 = (byte) (y90Var2.j | 4);
                            y90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                ild.c("Null processName");
                                return;
                            }
                            y90Var2.b = str8;
                            y90Var2.c = a.c;
                            y90Var2.g = j;
                            y90Var2.a = a.a;
                            y90Var2.e = a.e;
                            y90Var2.f = a.f;
                            y90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            y90Var2.h = a.h;
                            y90Var2.i = list3;
                            z90 a2 = y90Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            ep5 ep5Var = new ep5();
                            ep5Var.e = str9;
                            ep5Var.a = i10;
                            byte b4 = (byte) (ep5Var.d | 1);
                            ep5Var.b = i9;
                            ep5Var.c = false;
                            ep5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            xa0 a3 = ep5Var.a();
                            ta0 e5 = y33.e();
                            List a4 = y33Var.a();
                            if (a4 == null) {
                                ild.c("Null binaries");
                                return;
                            }
                            ma0Var.d = new pa0(new qa0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            ma0Var.e = y33Var.b(i2);
                            na0 a5 = ma0Var.a();
                            String i11 = y40.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            kraVar.b.e(kra.b(kra.a(a5, yk2Var, nu2Var, Collections.EMPTY_MAP), nu2Var), str3, true);
                        }
                        str2 = null;
                        y90 y90Var3 = new y90();
                        y90Var3.d = e3.getImportance();
                        y90Var3.j = (byte) (y90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = y40.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String l = le9.l(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", l, null);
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
            String i13 = y40.i("Finalizing native report for session ", str3);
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
            wk4 wk4Var3 = this.g;
            o23 o23Var = new o23((byte) 2);
            File file = new File((File) wk4Var3.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(wk4.g(file.listFiles(o23Var))).map(new m10(b)).filter(new zh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final kra kraVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: jra
                @Override // java.util.function.Supplier
                public final Object get() {
                    return kra.this.e(str3, historicalProcessExitReasons2, new zh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new q23(kraVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        kra kraVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        b43 b43Var = kraVar3.b;
        wk4 wk4Var4 = b43Var.b;
        wk4Var4.a(".com.google.firebase.crashlytics");
        wk4Var4.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) wk4Var4.a).isEmpty()) {
            wk4Var4.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) wk4Var4.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: vk4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    wk4Var4.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = b43Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = y40.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                wk4.f(new File((File) wk4Var4.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = y40.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            z33 z33Var = b43.g;
            o23 o23Var2 = b43.i;
            File file3 = new File((File) wk4Var4.d, str12);
            file3.mkdirs();
            List<File> g = wk4.g(file3.listFiles(o23Var2));
            if (g.isEmpty()) {
                String m = ny6.m("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", m, null);
                }
            } else {
                Collections.sort(g);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : g) {
                    try {
                        String f = b43.f(file4);
                        z33Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                na0 d2 = z33.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(b43Var.a(str12, d2));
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
                    String d3 = new as7(wk4Var4).d(str12);
                    String a6 = b43Var.d.a(str12);
                    File b5 = wk4Var4.b(str12, "report");
                    try {
                        String f2 = b43.f(b5);
                        z33Var.getClass();
                        w90 j2 = z33.j(f2);
                        v90 a7 = j2.a();
                        ha0 ha0Var = j2.k;
                        if (ha0Var != null) {
                            ga0 a8 = ha0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new hb0(d3);
                            }
                            a7.j = a8.a();
                        }
                        w90 a9 = a7.a();
                        v90 a10 = a9.a();
                        a10.g = a6;
                        ha0 ha0Var2 = a9.k;
                        if (ha0Var2 != null) {
                            ga0 a11 = ha0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        w90 a12 = a10.a();
                        ha0 ha0Var3 = a12.k;
                        if (ha0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        v90 a13 = a12.a();
                        ga0 a14 = ha0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        w90 a15 = a13.a();
                        ha0 ha0Var4 = a15.k;
                        if (ha0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            b43.g(z5 ? new File((File) wk4Var4.f, ha0Var4.b) : new File((File) wk4Var4.e, ha0Var4.b), z33.a.B0(a15));
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e8);
                    }
                }
            }
            wk4.f(new File((File) wk4Var4.d, str12));
            z3 = false;
        }
        z40 z40Var = b43Var.c.c().a;
        ArrayList c = b43Var.c();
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
        String i2 = y40.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        dx5 dx5Var = this.f;
        es esVar = this.h;
        jc0 jc0Var = new jc0(dx5Var.c, esVar.f, esVar.g, dx5Var.c().a, xv2.h(esVar.d != null ? 4 : 1), esVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        lc0 lc0Var = new lc0(yq2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        wq2 wq2Var = wq2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            wq2 wq2Var2 = (wq2) wq2.b.get(str8.toLowerCase(locale));
            if (wq2Var2 != null) {
                wq2Var = wq2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = wq2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = yq2.a(context);
        boolean h = yq2.h();
        int d = yq2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ic0(jc0Var, lc0Var, new kc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            nu2 nu2Var = this.d;
            synchronized (((String) nu2Var.c)) {
                nu2Var.c = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((d43) ((p97) nu2Var.b).c).a(new r9b((Object) nu2Var, (Object) str, (Object) ((o96) ((AtomicMarkableReference) ((pp4) nu2Var.d).b).getReference()).a(), (Object) ((l49) nu2Var.f).g(), (byte) 23));
            }
        }
        yk2 yk2Var = this.i;
        ((qj4) yk2Var.c).b();
        yk2Var.c = yk2.f;
        if (str != null) {
            yk2Var.c = new qg9(((wk4) yk2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        kra kraVar = this.m;
        y33 y33Var = kraVar.a;
        Charset charset = x33.a;
        v90 v90Var = new v90();
        v90Var.a = "20.1.1";
        es esVar2 = y33Var.c;
        String str12 = esVar2.a;
        if (str12 == null) {
            ild.c("Null gmpAppId");
            return;
        }
        v90Var.b = str12;
        dx5 dx5Var2 = y33Var.b;
        String str13 = dx5Var2.c().a;
        if (str13 == null) {
            ild.c("Null installationUuid");
            return;
        }
        v90Var.d = str13;
        v90Var.e = dx5Var2.c().b;
        v90Var.f = dx5Var2.c().c;
        String str14 = esVar2.f;
        if (str14 == null) {
            ild.c("Null buildVersion");
            return;
        }
        v90Var.h = str14;
        String str15 = esVar2.g;
        if (str15 == null) {
            ild.c("Null displayVersion");
            return;
        }
        v90Var.i = str15;
        v90Var.c = i;
        v90Var.m = (byte) (v90Var.m | 1);
        ga0 ga0Var = new ga0();
        ga0Var.f = false;
        byte b = (byte) (ga0Var.m | 2);
        ga0Var.d = currentTimeMillis;
        ga0Var.m = (byte) (b | 1);
        if (str == null) {
            ild.c("Null identifier");
            return;
        }
        ga0Var.b = str;
        String str16 = y33.g;
        if (str16 == null) {
            ild.c("Null generator");
            return;
        }
        ga0Var.a = str16;
        String str17 = dx5Var2.c;
        if (str17 == null) {
            ild.c("Null identifier");
            return;
        }
        yk2 yk2Var2 = esVar2.h;
        String str18 = dx5Var2.c().a;
        j5 j5Var = (j5) yk2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(yk2Var2);
            yk2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.a;
        if (j5Var2 == null) {
            j5Var2 = new j5(yk2Var2);
            yk2Var2.c = j5Var2;
        }
        ga0Var.g = new ia0(str17, str14, str15, str18, str19, j5Var2.b);
        fb0 fb0Var = new fb0();
        fb0Var.a = 3;
        fb0Var.e = (byte) (fb0Var.e | 1);
        if (str6 == null) {
            ild.c("Null version");
            return;
        }
        fb0Var.b = str6;
        if (str2 == null) {
            ild.c("Null buildVersion");
            return;
        }
        fb0Var.c = str2;
        fb0Var.d = yq2.i();
        fb0Var.e = (byte) (fb0Var.e | 2);
        ga0Var.i = fb0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) y33.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = yq2.a(y33Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = yq2.h();
        int d2 = yq2.d();
        ka0 ka0Var = new ka0();
        ka0Var.a = i3;
        byte b2 = (byte) (ka0Var.j | 1);
        ka0Var.j = b2;
        if (str5 == null) {
            ild.c("Null model");
            return;
        }
        ka0Var.b = str5;
        ka0Var.c = availableProcessors2;
        ka0Var.d = a2;
        ka0Var.e = blockCount2;
        ka0Var.f = h2;
        ka0Var.g = d2;
        ka0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            ild.c("Null manufacturer");
            return;
        }
        ka0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            ild.c("Null modelClass");
            return;
        }
        ka0Var.i = str21;
        ga0Var.j = ka0Var.a();
        ga0Var.l = 3;
        ga0Var.m = (byte) (ga0Var.m | 4);
        v90Var.j = ga0Var.a();
        w90 a3 = v90Var.a();
        wk4 wk4Var = kraVar.b.b;
        ha0 ha0Var = a3.k;
        if (ha0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = ha0Var.b;
        try {
            b43.g.getClass();
            b43.g(wk4Var.b(str22, "report"), z33.a.B0(a3));
            File b3 = wk4Var.b(str22, "start-time");
            long j = ha0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), b43.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = y40.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((d43) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new q23(this, str, b));
    }

    public final boolean d(le1 le1Var) {
        p97.s();
        c43 c43Var = this.n;
        boolean z = c43Var != null && c43Var.e.get();
        ipf ipfVar = ipf.d;
        if (z) {
            ipfVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        ipfVar.w4("Finalizing previously open sessions.");
        try {
            a(true, le1Var, true);
            ipfVar.w4("Closed all previously open sessions.");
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
        int e = yq2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = t23.class.getClassLoader();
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
        for (File file : wk4.g(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new s23(this, parseLong));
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
                    ((pp4) this.d.e).E("com.crashlytics.version-control-info", f);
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
        wk4 wk4Var = this.m.b.b;
        if (wk4.g(((File) wk4Var.e).listFiles()).isEmpty() && wk4.g(((File) wk4Var.f).listFiles()).isEmpty() && wk4.g(((File) wk4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        ipf ipfVar = ipf.d;
        ipfVar.w4("Crash reports are available to be sent.");
        qa3 qa3Var = this.b;
        if (qa3Var.a()) {
            ipfVar.F1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            ipfVar.F1("Automatic data collection is disabled.");
            ipfVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (qa3Var.c) {
                task2 = qa3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new pvf((byte) 16));
            ipfVar.F1("Waiting for send/deleteUnsentReports to be called.");
            c = j36.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((d43) this.e.b, new o97(this, task));
    }
}
