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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fy2 {
    public static final ay2 r = new ay2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final x53 b;
    public final yg2 c;
    public final ee4 d;
    public final yy6 e;
    public final jn5 f;
    public final ee4 g;
    public final rs h;
    public final yg2 i;
    public final hy2 j;
    public final al k;
    public final by2 l;
    public final k9a m;
    public oz2 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public fy2(Context context, jn5 jn5Var, x53 x53Var, ee4 ee4Var, yg2 yg2Var, rs rsVar, ee4 ee4Var2, yg2 yg2Var2, k9a k9aVar, hy2 hy2Var, al alVar, by2 by2Var, yy6 yy6Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = jn5Var;
        this.b = x53Var;
        this.g = ee4Var;
        this.c = yg2Var;
        this.h = rsVar;
        this.d = ee4Var2;
        this.i = yg2Var2;
        this.j = hy2Var;
        this.k = alVar;
        this.l = by2Var;
        this.m = k9aVar;
        this.e = yy6Var;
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
    public final void a(boolean z, e09 e09Var, boolean z2) {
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
        yy6.s();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && e09Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    ee4 ee4Var = this.g;
                    yg2 yg2Var = new yg2(ee4Var);
                    yg2Var.c = yg2.f;
                    if (str3 != null) {
                        yg2Var.c = new e29(ee4Var.b(str3, "userlog"));
                    }
                    ee4 ee4Var2 = this.g;
                    yy6 yy6Var = this.e;
                    pg7 pg7Var = new pg7(ee4Var2);
                    i = 8;
                    ee4 ee4Var3 = new ee4(str3, ee4Var2, yy6Var);
                    b = 4;
                    ((fz5) ((AtomicMarkableReference) ((mi4) ee4Var3.d).c).getReference()).d(pg7Var.c(str3, false));
                    ((fz5) ((AtomicMarkableReference) ((mi4) ee4Var3.e).c).getReference()).d(pg7Var.c(str3, true));
                    ((AtomicMarkableReference) ee4Var3.h).set(pg7Var.d(str3), false);
                    ql7 ql7Var = (ql7) ee4Var3.f;
                    File b2 = ee4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        pg7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = pg7.b(vm2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    vm2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    pg7.f(b2);
                                    vm2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (ql7Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                vm2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            vm2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (ql7Var) {
                        ql7Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            ql7Var.a.addAll(list2.subList(0, 128));
                        } else {
                            ql7Var.a.addAll(list2);
                        }
                    }
                    k9a k9aVar = this.m;
                    ApplicationExitInfo e3 = k9aVar.e(str3, historicalProcessExitReasons, new of((byte) 6));
                    if (e3 == null) {
                        String i4 = b50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        kz2 kz2Var = k9aVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = k9a.c(traceInputStream);
                            aa0 aa0Var = new aa0();
                            aa0Var.d = e3.getImportance();
                            aa0Var.j = (byte) (aa0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                tag.j("Null processName");
                                return;
                            }
                            aa0Var.b = processName;
                            aa0Var.c = e3.getReason();
                            aa0Var.j = (byte) (aa0Var.j | 2);
                            aa0Var.g = e3.getTimestamp();
                            aa0Var.j = (byte) (aa0Var.j | 32);
                            aa0Var.a = e3.getPid();
                            aa0Var.j = (byte) (aa0Var.j | 1);
                            aa0Var.e = e3.getPss();
                            aa0Var.j = (byte) (aa0Var.j | 8);
                            aa0Var.f = e3.getRss();
                            aa0Var.j = (byte) (aa0Var.j | 16);
                            aa0Var.h = str2;
                            ba0 a = aa0Var.a();
                            int i5 = kz2Var.a.getResources().getConfiguration().orientation;
                            oa0 oa0Var = new oa0();
                            oa0Var.c = "anr";
                            long j = a.g;
                            oa0Var.b = j;
                            oa0Var.a = (byte) (oa0Var.a | 1);
                            rs rsVar = kz2Var.c;
                            if (!kz2Var.e.c().b.c || rsVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = rsVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    g21 g21Var = (g21) obj;
                                    String str5 = g21Var.a;
                                    if (str5 == null) {
                                        tag.j("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = g21Var.b;
                                    if (str6 == null) {
                                        tag.j("Null arch");
                                        return;
                                    }
                                    String str7 = g21Var.c;
                                    if (str7 == null) {
                                        tag.j("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new ca0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            aa0 aa0Var2 = new aa0();
                            aa0Var2.d = a.d;
                            byte b3 = (byte) (aa0Var2.j | 4);
                            aa0Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                tag.j("Null processName");
                                return;
                            }
                            aa0Var2.b = str8;
                            aa0Var2.c = a.c;
                            aa0Var2.g = j;
                            aa0Var2.a = a.a;
                            aa0Var2.e = a.e;
                            aa0Var2.f = a.f;
                            aa0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            aa0Var2.h = a.h;
                            aa0Var2.i = list3;
                            ba0 a2 = aa0Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            sf5 sf5Var = new sf5();
                            sf5Var.e = str9;
                            sf5Var.a = i10;
                            byte b4 = (byte) (sf5Var.d | 1);
                            sf5Var.b = i9;
                            sf5Var.c = false;
                            sf5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            za0 a3 = sf5Var.a();
                            va0 e5 = kz2.e();
                            List a4 = kz2Var.a();
                            if (a4 == null) {
                                tag.j("Null binaries");
                                return;
                            }
                            oa0Var.d = new ra0(new sa0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            oa0Var.e = kz2Var.b(i2);
                            pa0 a5 = oa0Var.a();
                            String i11 = b50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            k9aVar.b.e(k9a.b(k9a.a(a5, yg2Var, ee4Var3, Collections.EMPTY_MAP), ee4Var3), str3, true);
                        }
                        str2 = null;
                        aa0 aa0Var3 = new aa0();
                        aa0Var3.d = e3.getImportance();
                        aa0Var3.j = (byte) (aa0Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = b50.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String j2 = dja.j(i3, "ANR feature enabled, but device is API ");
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
            String i13 = b50.i("Finalizing native report for session ", str3);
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
            ee4 ee4Var4 = this.g;
            ay2 ay2Var = new ay2((byte) 2);
            File file = new File((File) ee4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(ee4.e(file.listFiles(ay2Var))).map(new p10(b)).filter(new of((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final k9a k9aVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: j9a
                @Override // java.util.function.Supplier
                public final Object get() {
                    return k9a.this.e(str3, historicalProcessExitReasons2, new of((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new cy2(k9aVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        k9a k9aVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        nz2 nz2Var = k9aVar3.b;
        ee4 ee4Var5 = nz2Var.b;
        ee4Var5.a(".com.google.firebase.crashlytics");
        ee4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) ee4Var5.a).isEmpty()) {
            ee4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) ee4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: de4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    ee4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = nz2Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = b50.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                ee4.d(new File((File) ee4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = b50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            lz2 lz2Var = nz2.g;
            ay2 ay2Var2 = nz2.i;
            File file3 = new File((File) ee4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = ee4.e(file3.listFiles(ay2Var2));
            if (e6.isEmpty()) {
                String p = tm6.p("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", p, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = nz2.f(file4);
                        lz2Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                pa0 d2 = lz2.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(nz2Var.a(str12, d2));
                            } finally {
                            }
                        } catch (IllegalStateException e7) {
                            throw new IOException(e7);
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e8);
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
                    String d3 = new pg7(ee4Var5).d(str12);
                    String a6 = nz2Var.d.a(str12);
                    File b5 = ee4Var5.b(str12, "report");
                    try {
                        String f2 = nz2.f(b5);
                        lz2Var.getClass();
                        y90 j3 = lz2.j(f2);
                        x90 a7 = j3.a();
                        ja0 ja0Var = j3.k;
                        if (ja0Var != null) {
                            ia0 a8 = ja0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new jb0(d3);
                            }
                            a7.j = a8.a();
                        }
                        y90 a9 = a7.a();
                        x90 a10 = a9.a();
                        a10.g = a6;
                        ja0 ja0Var2 = a9.k;
                        if (ja0Var2 != null) {
                            ia0 a11 = ja0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        y90 a12 = a10.a();
                        ja0 ja0Var3 = a12.k;
                        if (ja0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        x90 a13 = a12.a();
                        ia0 a14 = ja0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        y90 a15 = a13.a();
                        ja0 ja0Var4 = a15.k;
                        if (ja0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            nz2.g(z5 ? new File((File) ee4Var5.f, ja0Var4.b) : new File((File) ee4Var5.e, ja0Var4.b), lz2.a.X(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            ee4.d(new File((File) ee4Var5.d, str12));
            z3 = false;
        }
        c50 c50Var = nz2Var.c.c().a;
        ArrayList c = nz2Var.c();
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
        String i2 = b50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        jn5 jn5Var = this.f;
        rs rsVar = this.h;
        lc0 lc0Var = new lc0(jn5Var.c, rsVar.f, rsVar.g, jn5Var.c().a, sr2.h(rsVar.d != null ? 4 : 1), rsVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        nc0 nc0Var = new nc0(vm2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        tm2 tm2Var = tm2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            tm2 tm2Var2 = (tm2) tm2.b.get(str8.toLowerCase(locale));
            if (tm2Var2 != null) {
                tm2Var = tm2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = tm2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = vm2.a(context);
        boolean h = vm2.h();
        int d = vm2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new kc0(lc0Var, nc0Var, new mc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            ee4 ee4Var = this.d;
            synchronized (((String) ee4Var.a)) {
                ee4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((pz2) ((yy6) ee4Var.c).c).a(new fqa((Object) ee4Var, str, (Object) ((fz5) ((AtomicMarkableReference) ((mi4) ee4Var.d).c).getReference()).a(), (Object) ((ql7) ee4Var.f).b(), (byte) 24));
            }
        }
        yg2 yg2Var = this.i;
        ((yc4) yg2Var.c).b();
        yg2Var.c = yg2.f;
        if (str != null) {
            yg2Var.c = new e29(((ee4) yg2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        k9a k9aVar = this.m;
        kz2 kz2Var = k9aVar.a;
        Charset charset = jz2.a;
        x90 x90Var = new x90();
        x90Var.a = "20.1.1";
        rs rsVar2 = kz2Var.c;
        String str12 = rsVar2.a;
        if (str12 == null) {
            tag.j("Null gmpAppId");
            return;
        }
        x90Var.b = str12;
        jn5 jn5Var2 = kz2Var.b;
        String str13 = jn5Var2.c().a;
        if (str13 == null) {
            tag.j("Null installationUuid");
            return;
        }
        x90Var.d = str13;
        x90Var.e = jn5Var2.c().b;
        x90Var.f = jn5Var2.c().c;
        String str14 = rsVar2.f;
        if (str14 == null) {
            tag.j("Null buildVersion");
            return;
        }
        x90Var.h = str14;
        String str15 = rsVar2.g;
        if (str15 == null) {
            tag.j("Null displayVersion");
            return;
        }
        x90Var.i = str15;
        x90Var.c = i;
        x90Var.m = (byte) (x90Var.m | 1);
        ia0 ia0Var = new ia0();
        ia0Var.f = false;
        byte b = (byte) (ia0Var.m | 2);
        ia0Var.d = currentTimeMillis;
        ia0Var.m = (byte) (b | 1);
        if (str == null) {
            tag.j("Null identifier");
            return;
        }
        ia0Var.b = str;
        String str16 = kz2.g;
        if (str16 == null) {
            tag.j("Null generator");
            return;
        }
        ia0Var.a = str16;
        String str17 = jn5Var2.c;
        if (str17 == null) {
            tag.j("Null identifier");
            return;
        }
        nf3 nf3Var = rsVar2.h;
        String str18 = jn5Var2.c().a;
        k5 k5Var = (k5) nf3Var.c;
        if (k5Var == null) {
            k5Var = new k5(nf3Var);
            nf3Var.c = k5Var;
        }
        k5 k5Var2 = k5Var;
        String str19 = k5Var.a;
        if (k5Var2 == null) {
            k5Var2 = new k5(nf3Var);
            nf3Var.c = k5Var2;
        }
        ia0Var.g = new ka0(str17, str14, str15, str18, str19, k5Var2.b);
        hb0 hb0Var = new hb0();
        hb0Var.a = 3;
        hb0Var.e = (byte) (hb0Var.e | 1);
        if (str6 == null) {
            tag.j("Null version");
            return;
        }
        hb0Var.b = str6;
        if (str2 == null) {
            tag.j("Null buildVersion");
            return;
        }
        hb0Var.c = str2;
        hb0Var.d = vm2.i();
        hb0Var.e = (byte) (hb0Var.e | 2);
        ia0Var.i = hb0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) kz2.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = vm2.a(kz2Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = vm2.h();
        int d2 = vm2.d();
        ma0 ma0Var = new ma0();
        ma0Var.a = i3;
        byte b2 = (byte) (ma0Var.j | 1);
        ma0Var.j = b2;
        if (str5 == null) {
            tag.j("Null model");
            return;
        }
        ma0Var.b = str5;
        ma0Var.c = availableProcessors2;
        ma0Var.d = a2;
        ma0Var.e = blockCount2;
        ma0Var.f = h2;
        ma0Var.g = d2;
        ma0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            tag.j("Null manufacturer");
            return;
        }
        ma0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            tag.j("Null modelClass");
            return;
        }
        ma0Var.i = str21;
        ia0Var.j = ma0Var.a();
        ia0Var.l = 3;
        ia0Var.m = (byte) (ia0Var.m | 4);
        x90Var.j = ia0Var.a();
        y90 a3 = x90Var.a();
        ee4 ee4Var2 = k9aVar.b.b;
        ja0 ja0Var = a3.k;
        if (ja0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = ja0Var.b;
        try {
            nz2.g.getClass();
            nz2.g(ee4Var2.b(str22, "report"), lz2.a.X(a3));
            File b3 = ee4Var2.b(str22, "start-time");
            long j = ja0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), nz2.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = b50.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((pz2) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new cy2(this, str, b));
    }

    public final boolean d(e09 e09Var) {
        yy6.s();
        oz2 oz2Var = this.n;
        boolean z = oz2Var != null && oz2Var.e.get();
        kci kciVar = kci.d;
        if (z) {
            kciVar.i("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        kciVar.h("Finalizing previously open sessions.");
        try {
            a(true, e09Var, true);
            kciVar.h("Closed all previously open sessions.");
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
        int e = vm2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = fy2.class.getClassLoader();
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
        for (File file : ee4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new ey2(this, parseLong));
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
                    ((mi4) this.d.e).m0("com.crashlytics.version-control-info", f);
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
        ee4 ee4Var = this.m.b.b;
        if (ee4.e(((File) ee4Var.e).listFiles()).isEmpty() && ee4.e(((File) ee4Var.f).listFiles()).isEmpty() && ee4.e(((File) ee4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        kci kciVar = kci.d;
        kciVar.h("Crash reports are available to be sent.");
        x53 x53Var = this.b;
        if (x53Var.a()) {
            kciVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            kciVar.g("Automatic data collection is disabled.");
            kciVar.h("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (x53Var.c) {
                task2 = x53Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new asi((byte) 16));
            kciVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = mt5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((pz2) this.e.b, new xy6(this, task, false, (byte) 22));
    }
}
