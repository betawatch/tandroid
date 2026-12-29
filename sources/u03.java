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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u03 {
    public static final p03 r = new p03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final q83 b;
    public final gj2 c;
    public final bi4 d;
    public final d57 e;
    public final os5 f;
    public final bi4 g;
    public final ps h;
    public final gj2 i;
    public final w03 j;
    public final yk k;
    public final q03 l;
    public final fka m;
    public d23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public u03(Context context, os5 os5Var, q83 q83Var, bi4 bi4Var, gj2 gj2Var, ps psVar, bi4 bi4Var2, gj2 gj2Var2, fka fkaVar, w03 w03Var, yk ykVar, q03 q03Var, d57 d57Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = os5Var;
        this.b = q83Var;
        this.g = bi4Var;
        this.c = gj2Var;
        this.h = psVar;
        this.d = bi4Var2;
        this.i = gj2Var2;
        this.j = w03Var;
        this.k = ykVar;
        this.l = q03Var;
        this.m = fkaVar;
        this.e = d57Var;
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
    public final void a(boolean z, w89 w89Var, boolean z2) {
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
        d57.w();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && w89Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    bi4 bi4Var = this.g;
                    gj2 gj2Var = new gj2(bi4Var);
                    gj2Var.c = gj2.f;
                    if (str3 != null) {
                        gj2Var.c = new ya9(bi4Var.b(str3, "userlog"));
                    }
                    bi4 bi4Var2 = this.g;
                    d57 d57Var = this.e;
                    kn7 kn7Var = new kn7(bi4Var2);
                    i = 8;
                    bi4 bi4Var3 = new bi4(str3, bi4Var2, d57Var);
                    b = 4;
                    ((s46) ((AtomicMarkableReference) ((tm4) bi4Var3.d).c).getReference()).d(kn7Var.c(str3, false));
                    ((s46) ((AtomicMarkableReference) ((tm4) bi4Var3.e).c).getReference()).d(kn7Var.c(str3, true));
                    ((AtomicMarkableReference) bi4Var3.h).set(kn7Var.d(str3), false);
                    lj2 lj2Var = (lj2) bi4Var3.f;
                    File b2 = bi4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        kn7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = kn7.b(fp2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    fp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    kn7.f(b2);
                                    fp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (lj2Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                fp2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            fp2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (lj2Var) {
                        lj2Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            lj2Var.a.addAll(list2.subList(0, 128));
                        } else {
                            lj2Var.a.addAll(list2);
                        }
                    }
                    fka fkaVar = this.m;
                    ApplicationExitInfo e3 = fkaVar.e(str3, historicalProcessExitReasons, new nf((byte) 6));
                    if (e3 == null) {
                        String i4 = h50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        z13 z13Var = fkaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = fka.c(traceInputStream);
                            ga0 ga0Var = new ga0();
                            ga0Var.d = e3.getImportance();
                            ga0Var.j = (byte) (ga0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                i3g.j("Null processName");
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
                            int i5 = z13Var.a.getResources().getConfiguration().orientation;
                            ua0 ua0Var = new ua0();
                            ua0Var.c = "anr";
                            long j = a.g;
                            ua0Var.b = j;
                            ua0Var.a = (byte) (ua0Var.a | 1);
                            ps psVar = z13Var.c;
                            if (!z13Var.e.c().b.c || psVar.c.size() <= 0) {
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
                                    x21 x21Var = (x21) obj;
                                    String str5 = x21Var.a;
                                    if (str5 == null) {
                                        i3g.j("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = x21Var.b;
                                    if (str6 == null) {
                                        i3g.j("Null arch");
                                        return;
                                    }
                                    String str7 = x21Var.c;
                                    if (str7 == null) {
                                        i3g.j("Null buildId");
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
                                i3g.j("Null processName");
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
                            qk5 qk5Var = new qk5();
                            qk5Var.e = str9;
                            qk5Var.a = i10;
                            byte b4 = (byte) (qk5Var.d | 1);
                            qk5Var.b = i9;
                            qk5Var.c = false;
                            qk5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            fb0 a3 = qk5Var.a();
                            bb0 e5 = z13.e();
                            List a4 = z13Var.a();
                            if (a4 == null) {
                                i3g.j("Null binaries");
                                return;
                            }
                            ua0Var.d = new xa0(new ya0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            ua0Var.e = z13Var.b(i2);
                            va0 a5 = ua0Var.a();
                            String i11 = h50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            fkaVar.b.e(fka.b(fka.a(a5, gj2Var, bi4Var3, Collections.EMPTY_MAP), bi4Var3), str3, true);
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
                String j2 = mob.j(i3, "ANR feature enabled, but device is API ");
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
            bi4 bi4Var4 = this.g;
            p03 p03Var = new p03((byte) 2);
            File file = new File((File) bi4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(bi4.e(file.listFiles(p03Var))).map(new v10(b)).filter(new nf((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final fka fkaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: eka
                @Override // java.util.function.Supplier
                public final Object get() {
                    return fka.this.e(str3, historicalProcessExitReasons2, new nf((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new r03(fkaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        fka fkaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        c23 c23Var = fkaVar3.b;
        bi4 bi4Var5 = c23Var.b;
        bi4Var5.a(".com.google.firebase.crashlytics");
        bi4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) bi4Var5.a).isEmpty()) {
            bi4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) bi4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: ai4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    bi4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = c23Var.d();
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
                bi4.d(new File((File) bi4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = h50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            a23 a23Var = c23.g;
            p03 p03Var2 = c23.i;
            File file3 = new File((File) bi4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = bi4.e(file3.listFiles(p03Var2));
            if (e6.isEmpty()) {
                String o = zt6.o("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", o, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = c23.f(file4);
                        a23Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                va0 d2 = a23.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(c23Var.a(str12, d2));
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
                    String d3 = new kn7(bi4Var5).d(str12);
                    String a6 = c23Var.d.a(str12);
                    File b5 = bi4Var5.b(str12, "report");
                    try {
                        String f2 = c23.f(b5);
                        a23Var.getClass();
                        ea0 j3 = a23.j(f2);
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
                            c23.g(z5 ? new File((File) bi4Var5.f, pa0Var4.b) : new File((File) bi4Var5.e, pa0Var4.b), a23.a.r0(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            bi4.d(new File((File) bi4Var5.d, str12));
            z3 = false;
        }
        i50 i50Var = c23Var.c.c().a;
        ArrayList c = c23Var.c();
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
        os5 os5Var = this.f;
        ps psVar = this.h;
        rc0 rc0Var = new rc0(os5Var.c, psVar.f, psVar.g, os5Var.c().a, eu2.h(psVar.d != null ? 4 : 1), psVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        tc0 tc0Var = new tc0(fp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        dp2 dp2Var = dp2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            dp2 dp2Var2 = (dp2) dp2.b.get(str8.toLowerCase(locale));
            if (dp2Var2 != null) {
                dp2Var = dp2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = dp2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = fp2.a(context);
        boolean h = fp2.h();
        int d = fp2.d();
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
            bi4 bi4Var = this.d;
            synchronized (((String) bi4Var.a)) {
                bi4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((e23) ((d57) bi4Var.c).c).a(new p1b(bi4Var, str, ((s46) ((AtomicMarkableReference) ((tm4) bi4Var.d).c).getReference()).a(), ((lj2) bi4Var.f).a(), (byte) 24));
            }
        }
        gj2 gj2Var = this.i;
        ((vg4) gj2Var.c).a();
        gj2Var.c = gj2.f;
        if (str != null) {
            gj2Var.c = new ya9(((bi4) gj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        fka fkaVar = this.m;
        z13 z13Var = fkaVar.a;
        Charset charset = y13.a;
        da0 da0Var = new da0();
        da0Var.a = "20.1.1";
        ps psVar2 = z13Var.c;
        String str12 = psVar2.a;
        if (str12 == null) {
            i3g.j("Null gmpAppId");
            return;
        }
        da0Var.b = str12;
        os5 os5Var2 = z13Var.b;
        String str13 = os5Var2.c().a;
        if (str13 == null) {
            i3g.j("Null installationUuid");
            return;
        }
        da0Var.d = str13;
        da0Var.e = os5Var2.c().b;
        da0Var.f = os5Var2.c().c;
        String str14 = psVar2.f;
        if (str14 == null) {
            i3g.j("Null buildVersion");
            return;
        }
        da0Var.h = str14;
        String str15 = psVar2.g;
        if (str15 == null) {
            i3g.j("Null displayVersion");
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
            i3g.j("Null identifier");
            return;
        }
        oa0Var.b = str;
        String str16 = z13.g;
        if (str16 == null) {
            i3g.j("Null generator");
            return;
        }
        oa0Var.a = str16;
        String str17 = os5Var2.c;
        if (str17 == null) {
            i3g.j("Null identifier");
            return;
        }
        gj2 gj2Var2 = psVar2.h;
        String str18 = os5Var2.c().a;
        i5 i5Var = (i5) gj2Var2.c;
        if (i5Var == null) {
            i5Var = new i5(gj2Var2);
            gj2Var2.c = i5Var;
        }
        i5 i5Var2 = i5Var;
        String str19 = i5Var.b;
        if (i5Var2 == null) {
            i5Var2 = new i5(gj2Var2);
            gj2Var2.c = i5Var2;
        }
        oa0Var.g = new qa0(str17, str14, str15, str18, str19, i5Var2.c);
        nb0 nb0Var = new nb0();
        nb0Var.a = 3;
        nb0Var.e = (byte) (nb0Var.e | 1);
        if (str6 == null) {
            i3g.j("Null version");
            return;
        }
        nb0Var.b = str6;
        if (str2 == null) {
            i3g.j("Null buildVersion");
            return;
        }
        nb0Var.c = str2;
        nb0Var.d = fp2.i();
        nb0Var.e = (byte) (nb0Var.e | 2);
        oa0Var.i = nb0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) z13.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = fp2.a(z13Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = fp2.h();
        int d2 = fp2.d();
        sa0 sa0Var = new sa0();
        sa0Var.a = i3;
        byte b2 = (byte) (sa0Var.j | 1);
        sa0Var.j = b2;
        if (str5 == null) {
            i3g.j("Null model");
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
            i3g.j("Null manufacturer");
            return;
        }
        sa0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            i3g.j("Null modelClass");
            return;
        }
        sa0Var.i = str21;
        oa0Var.j = sa0Var.a();
        oa0Var.l = 3;
        oa0Var.m = (byte) (oa0Var.m | 4);
        da0Var.j = oa0Var.a();
        ea0 a3 = da0Var.a();
        bi4 bi4Var2 = fkaVar.b.b;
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
            c23.g.getClass();
            c23.g(bi4Var2.b(str22, "report"), a23.a.r0(a3));
            File b3 = bi4Var2.b(str22, "start-time");
            long j = pa0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), c23.e);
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
        ExecutorService executorService = ((e23) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new r03(this, str, b));
    }

    public final boolean d(w89 w89Var) {
        d57.w();
        d23 d23Var = this.n;
        boolean z = d23Var != null && d23Var.e.get();
        d5i d5iVar = d5i.d;
        if (z) {
            d5iVar.k("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        d5iVar.j("Finalizing previously open sessions.");
        try {
            a(true, w89Var, true);
            d5iVar.j("Closed all previously open sessions.");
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
        int e = fp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = u03.class.getClassLoader();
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
        for (File file : bi4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new t03(this, parseLong));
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
                    ((tm4) this.d.e).N("com.crashlytics.version-control-info", f);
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
        bi4 bi4Var = this.m.b.b;
        if (bi4.e(((File) bi4Var.e).listFiles()).isEmpty() && bi4.e(((File) bi4Var.f).listFiles()).isEmpty() && bi4.e(((File) bi4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        d5i d5iVar = d5i.d;
        d5iVar.j("Crash reports are available to be sent.");
        q83 q83Var = this.b;
        if (q83Var.a()) {
            d5iVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            d5iVar.h("Automatic data collection is disabled.");
            d5iVar.j("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (q83Var.c) {
                task2 = q83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new wki((byte) 16));
            d5iVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = wr6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((e23) this.e.b, new c57(this, task, false, (byte) 19));
    }
}
