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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s03 {
    public static final n03 r = new n03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final p83 b;
    public final fj2 c;
    public final ai4 d;
    public final w37 e;
    public final ms5 f;
    public final ai4 g;
    public final ps h;
    public final fj2 i;
    public final v03 j;
    public final yk k;
    public final o03 l;
    public final lia m;
    public c23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public s03(Context context, ms5 ms5Var, p83 p83Var, ai4 ai4Var, fj2 fj2Var, ps psVar, ai4 ai4Var2, fj2 fj2Var2, lia liaVar, v03 v03Var, yk ykVar, o03 o03Var, w37 w37Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ms5Var;
        this.b = p83Var;
        this.g = ai4Var;
        this.c = fj2Var;
        this.h = psVar;
        this.d = ai4Var2;
        this.i = fj2Var2;
        this.j = v03Var;
        this.k = ykVar;
        this.l = o03Var;
        this.m = liaVar;
        this.e = w37Var;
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
    public final void a(boolean z, wd1 wd1Var, boolean z2) {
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
        w37.w();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && wd1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    ai4 ai4Var = this.g;
                    fj2 fj2Var = new fj2(ai4Var);
                    fj2Var.c = fj2.f;
                    if (str3 != null) {
                        fj2Var.c = new f99(ai4Var.b(str3, "userlog"));
                    }
                    ai4 ai4Var2 = this.g;
                    w37 w37Var = this.e;
                    fm7 fm7Var = new fm7(ai4Var2);
                    i = 8;
                    ai4 ai4Var3 = new ai4(str3, ai4Var2, w37Var);
                    b = 4;
                    ((r46) ((AtomicMarkableReference) ((sm4) ai4Var3.d).c).getReference()).d(fm7Var.c(str3, false));
                    ((r46) ((AtomicMarkableReference) ((sm4) ai4Var3.e).c).getReference()).d(fm7Var.c(str3, true));
                    ((AtomicMarkableReference) ai4Var3.h).set(fm7Var.d(str3), false);
                    kj2 kj2Var = (kj2) ai4Var3.f;
                    File b2 = ai4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        fm7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = fm7.b(ep2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    ep2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    fm7.f(b2);
                                    ep2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (kj2Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                ep2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            ep2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (kj2Var) {
                        kj2Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            kj2Var.a.addAll(list2.subList(0, 128));
                        } else {
                            kj2Var.a.addAll(list2);
                        }
                    }
                    lia liaVar = this.m;
                    ApplicationExitInfo e3 = liaVar.e(str3, historicalProcessExitReasons, new nf((byte) 6));
                    if (e3 == null) {
                        String i4 = h50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        y13 y13Var = liaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = lia.c(traceInputStream);
                            ga0 ga0Var = new ga0();
                            ga0Var.d = e3.getImportance();
                            ga0Var.j = (byte) (ga0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                i1g.h("Null processName");
                                return;
                            }
                            ga0Var.b = processName;
                            ga0Var.c = e3.getReason();
                            ga0Var.j = (byte) (ga0Var.j | 2);
                            ga0Var.g = e3.getTimestamp();
                            ga0Var.j = (byte) (ga0Var.j | 32);
                            ga0Var.a = e3.getPid();
                            ga0Var.j = (byte) (ga0Var.j | 1);
                            ga0Var.e = e3.getPss();
                            ga0Var.j = (byte) (ga0Var.j | 8);
                            ga0Var.f = e3.getRss();
                            ga0Var.j = (byte) (ga0Var.j | 16);
                            ga0Var.h = str2;
                            ha0 a = ga0Var.a();
                            int i5 = y13Var.a.getResources().getConfiguration().orientation;
                            ua0 ua0Var = new ua0();
                            ua0Var.c = "anr";
                            long j = a.g;
                            ua0Var.b = j;
                            ua0Var.a = (byte) (ua0Var.a | 1);
                            ps psVar = y13Var.c;
                            if (!y13Var.e.c().b.c || psVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = psVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    w21 w21Var = (w21) obj;
                                    String str5 = w21Var.a;
                                    if (str5 == null) {
                                        i1g.h("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = w21Var.b;
                                    if (str6 == null) {
                                        i1g.h("Null arch");
                                        return;
                                    }
                                    String str7 = w21Var.c;
                                    if (str7 == null) {
                                        i1g.h("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new ia0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            ga0 ga0Var2 = new ga0();
                            ga0Var2.d = a.d;
                            byte b3 = (byte) (ga0Var2.j | 4);
                            ga0Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                i1g.h("Null processName");
                                return;
                            }
                            ga0Var2.b = str8;
                            ga0Var2.c = a.c;
                            ga0Var2.g = j;
                            ga0Var2.a = a.a;
                            ga0Var2.e = a.e;
                            ga0Var2.f = a.f;
                            ga0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            ga0Var2.h = a.h;
                            ga0Var2.i = list3;
                            ha0 a2 = ga0Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            ok5 ok5Var = new ok5();
                            ok5Var.e = str9;
                            ok5Var.a = i10;
                            byte b4 = (byte) (ok5Var.d | 1);
                            ok5Var.b = i9;
                            ok5Var.c = false;
                            ok5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            fb0 a3 = ok5Var.a();
                            bb0 e5 = y13.e();
                            List a4 = y13Var.a();
                            if (a4 == null) {
                                i1g.h("Null binaries");
                                return;
                            }
                            ua0Var.d = new xa0(new ya0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            ua0Var.e = y13Var.b(i2);
                            va0 a5 = ua0Var.a();
                            String i11 = h50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            liaVar.b.e(lia.b(lia.a(a5, fj2Var, ai4Var3, Collections.EMPTY_MAP), ai4Var3), str3, true);
                        }
                        str2 = null;
                        ga0 ga0Var3 = new ga0();
                        ga0Var3.d = e3.getImportance();
                        ga0Var3.j = (byte) (ga0Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = h50.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String j2 = emb.j(i3, "ANR feature enabled, but device is API ");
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
            String i13 = h50.i("Finalizing native report for session ", str3);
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
            ai4 ai4Var4 = this.g;
            n03 n03Var = new n03((byte) 2);
            File file = new File((File) ai4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(ai4.e(file.listFiles(n03Var))).map(new v10(b)).filter(new nf((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final lia liaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: kia
                @Override // java.util.function.Supplier
                public final Object get() {
                    return lia.this.e(str3, historicalProcessExitReasons2, new nf((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new p03(liaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        lia liaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        b23 b23Var = liaVar3.b;
        ai4 ai4Var5 = b23Var.b;
        ai4Var5.a(".com.google.firebase.crashlytics");
        ai4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) ai4Var5.a).isEmpty()) {
            ai4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) ai4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: zh4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    ai4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = b23Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = h50.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                ai4.d(new File((File) ai4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = h50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            z13 z13Var = b23.g;
            n03 n03Var2 = b23.i;
            File file3 = new File((File) ai4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = ai4.e(file3.listFiles(n03Var2));
            if (e6.isEmpty()) {
                String o = ss6.o("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", o, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = b23.f(file4);
                        z13Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                va0 d2 = z13.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(b23Var.a(str12, d2));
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
                    String d3 = new fm7(ai4Var5).d(str12);
                    String a6 = b23Var.d.a(str12);
                    File b5 = ai4Var5.b(str12, "report");
                    try {
                        String f2 = b23.f(b5);
                        z13Var.getClass();
                        ea0 j3 = z13.j(f2);
                        da0 a7 = j3.a();
                        pa0 pa0Var = j3.k;
                        if (pa0Var != null) {
                            oa0 a8 = pa0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new pb0(d3);
                            }
                            a7.j = a8.a();
                        }
                        ea0 a9 = a7.a();
                        da0 a10 = a9.a();
                        a10.g = a6;
                        pa0 pa0Var2 = a9.k;
                        if (pa0Var2 != null) {
                            oa0 a11 = pa0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        ea0 a12 = a10.a();
                        pa0 pa0Var3 = a12.k;
                        if (pa0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        da0 a13 = a12.a();
                        oa0 a14 = pa0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        ea0 a15 = a13.a();
                        pa0 pa0Var4 = a15.k;
                        if (pa0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            b23.g(z5 ? new File((File) ai4Var5.f, pa0Var4.b) : new File((File) ai4Var5.e, pa0Var4.b), z13.a.t0(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            ai4.d(new File((File) ai4Var5.d, str12));
            z3 = false;
        }
        i50 i50Var = b23Var.c.c().a;
        ArrayList c = b23Var.c();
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
        String i2 = h50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        ms5 ms5Var = this.f;
        ps psVar = this.h;
        rc0 rc0Var = new rc0(ms5Var.c, psVar.f, psVar.g, ms5Var.c().a, du2.h(psVar.d != null ? 4 : 1), psVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        tc0 tc0Var = new tc0(ep2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        cp2 cp2Var = cp2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            cp2 cp2Var2 = (cp2) cp2.b.get(str8.toLowerCase(locale));
            if (cp2Var2 != null) {
                cp2Var = cp2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = cp2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = ep2.a(context);
        boolean h = ep2.h();
        int d = ep2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new qc0(rc0Var, tc0Var, new sc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            ai4 ai4Var = this.d;
            synchronized (((String) ai4Var.a)) {
                ai4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((d23) ((w37) ai4Var.c).c).a(new k0b((Object) ai4Var, (Object) str, (Object) ((r46) ((AtomicMarkableReference) ((sm4) ai4Var.d).c).getReference()).a(), (Object) ((kj2) ai4Var.f).a(), (byte) 23));
            }
        }
        fj2 fj2Var = this.i;
        ((ug4) fj2Var.c).a();
        fj2Var.c = fj2.f;
        if (str != null) {
            fj2Var.c = new f99(((ai4) fj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        lia liaVar = this.m;
        y13 y13Var = liaVar.a;
        Charset charset = x13.a;
        da0 da0Var = new da0();
        da0Var.a = "20.1.1";
        ps psVar2 = y13Var.c;
        String str12 = psVar2.a;
        if (str12 == null) {
            i1g.h("Null gmpAppId");
            return;
        }
        da0Var.b = str12;
        ms5 ms5Var2 = y13Var.b;
        String str13 = ms5Var2.c().a;
        if (str13 == null) {
            i1g.h("Null installationUuid");
            return;
        }
        da0Var.d = str13;
        da0Var.e = ms5Var2.c().b;
        da0Var.f = ms5Var2.c().c;
        String str14 = psVar2.f;
        if (str14 == null) {
            i1g.h("Null buildVersion");
            return;
        }
        da0Var.h = str14;
        String str15 = psVar2.g;
        if (str15 == null) {
            i1g.h("Null displayVersion");
            return;
        }
        da0Var.i = str15;
        da0Var.c = i;
        da0Var.m = (byte) (da0Var.m | 1);
        oa0 oa0Var = new oa0();
        oa0Var.f = false;
        byte b = (byte) (oa0Var.m | 2);
        oa0Var.d = currentTimeMillis;
        oa0Var.m = (byte) (b | 1);
        if (str == null) {
            i1g.h("Null identifier");
            return;
        }
        oa0Var.b = str;
        String str16 = y13.g;
        if (str16 == null) {
            i1g.h("Null generator");
            return;
        }
        oa0Var.a = str16;
        String str17 = ms5Var2.c;
        if (str17 == null) {
            i1g.h("Null identifier");
            return;
        }
        fj2 fj2Var2 = psVar2.h;
        String str18 = ms5Var2.c().a;
        i5 i5Var = (i5) fj2Var2.c;
        if (i5Var == null) {
            i5Var = new i5(fj2Var2);
            fj2Var2.c = i5Var;
        }
        i5 i5Var2 = i5Var;
        String str19 = i5Var.b;
        if (i5Var2 == null) {
            i5Var2 = new i5(fj2Var2);
            fj2Var2.c = i5Var2;
        }
        oa0Var.g = new qa0(str17, str14, str15, str18, str19, i5Var2.c);
        nb0 nb0Var = new nb0();
        nb0Var.a = 3;
        nb0Var.e = (byte) (nb0Var.e | 1);
        if (str6 == null) {
            i1g.h("Null version");
            return;
        }
        nb0Var.b = str6;
        if (str2 == null) {
            i1g.h("Null buildVersion");
            return;
        }
        nb0Var.c = str2;
        nb0Var.d = ep2.i();
        nb0Var.e = (byte) (nb0Var.e | 2);
        oa0Var.i = nb0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) y13.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = ep2.a(y13Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = ep2.h();
        int d2 = ep2.d();
        sa0 sa0Var = new sa0();
        sa0Var.a = i3;
        byte b2 = (byte) (sa0Var.j | 1);
        sa0Var.j = b2;
        if (str5 == null) {
            i1g.h("Null model");
            return;
        }
        sa0Var.b = str5;
        sa0Var.c = availableProcessors2;
        sa0Var.d = a2;
        sa0Var.e = blockCount2;
        sa0Var.f = h2;
        sa0Var.g = d2;
        sa0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            i1g.h("Null manufacturer");
            return;
        }
        sa0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            i1g.h("Null modelClass");
            return;
        }
        sa0Var.i = str21;
        oa0Var.j = sa0Var.a();
        oa0Var.l = 3;
        oa0Var.m = (byte) (oa0Var.m | 4);
        da0Var.j = oa0Var.a();
        ea0 a3 = da0Var.a();
        ai4 ai4Var2 = liaVar.b.b;
        pa0 pa0Var = a3.k;
        if (pa0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = pa0Var.b;
        try {
            b23.g.getClass();
            b23.g(ai4Var2.b(str22, "report"), z13.a.t0(a3));
            File b3 = ai4Var2.b(str22, "start-time");
            long j = pa0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), b23.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = h50.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((d23) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new p03(this, str, b));
    }

    public final boolean d(wd1 wd1Var) {
        w37.w();
        c23 c23Var = this.n;
        boolean z = c23Var != null && c23Var.e.get();
        k1i k1iVar = k1i.d;
        if (z) {
            k1iVar.k("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        k1iVar.j("Finalizing previously open sessions.");
        try {
            a(true, wd1Var, true);
            k1iVar.j("Closed all previously open sessions.");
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
        int e = ep2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = s03.class.getClassLoader();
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
        for (File file : ai4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new r03(this, parseLong));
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
                    ((sm4) this.d.e).N("com.crashlytics.version-control-info", f);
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
        Task b;
        TaskCompletionSource taskCompletionSource = this.o;
        ai4 ai4Var = this.m.b.b;
        if (ai4.e(((File) ai4Var.e).listFiles()).isEmpty() && ai4.e(((File) ai4Var.f).listFiles()).isEmpty() && ai4.e(((File) ai4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        k1i k1iVar = k1i.d;
        k1iVar.j("Crash reports are available to be sent.");
        p83 p83Var = this.b;
        if (p83Var.a()) {
            k1iVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            b = Tasks.forResult(Boolean.TRUE);
        } else {
            k1iVar.h("Automatic data collection is disabled.");
            k1iVar.j("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (p83Var.c) {
                task2 = p83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new chi((byte) 16));
            k1iVar.h("Waiting for send/deleteUnsentReports to be called.");
            b = or6.b(onSuccessTask, this.p.getTask());
        }
        b.onSuccessTask((d23) this.e.b, new v37(this, task, false, (byte) 19));
    }
}
