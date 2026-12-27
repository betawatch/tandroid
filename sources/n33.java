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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class n33 {
    public static final i33 r = new i33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final mb3 b;
    public final sa7 c;
    public final tl4 d;
    public final ta7 e;
    public final by5 f;
    public final tl4 g;
    public final ct h;
    public final sl2 i;
    public final q33 j;
    public final ll k;
    public final j33 l;
    public final tsa m;
    public x43 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public n33(Context context, by5 by5Var, mb3 mb3Var, tl4 tl4Var, sa7 sa7Var, ct ctVar, tl4 tl4Var2, sl2 sl2Var, tsa tsaVar, q33 q33Var, ll llVar, j33 j33Var, ta7 ta7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = by5Var;
        this.b = mb3Var;
        this.g = tl4Var;
        this.c = sa7Var;
        this.h = ctVar;
        this.d = tl4Var2;
        this.i = sl2Var;
        this.j = q33Var;
        this.k = llVar;
        this.l = j33Var;
        this.m = tsaVar;
        this.e = ta7Var;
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
    public final void a(boolean z, ff1 ff1Var, boolean z2) {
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
        ta7.t();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && ff1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    tl4 tl4Var = this.g;
                    sl2 sl2Var = new sl2(tl4Var);
                    sl2Var.c = sl2.f;
                    if (str3 != null) {
                        sl2Var.c = new ei9(tl4Var.b(str3, "userlog"));
                    }
                    tl4 tl4Var2 = this.g;
                    ta7 ta7Var = this.e;
                    it7 it7Var = new it7(tl4Var2);
                    i = 8;
                    tl4 tl4Var3 = new tl4(str3, tl4Var2, ta7Var);
                    b = 4;
                    ((oa6) ((AtomicMarkableReference) ((mq4) tl4Var3.d).b).getReference()).d(it7Var.c(str3, false));
                    ((oa6) ((AtomicMarkableReference) ((mq4) tl4Var3.e).b).getReference()).d(it7Var.c(str3, true));
                    ((AtomicMarkableReference) tl4Var3.h).set(it7Var.d(str3), false);
                    ys4 ys4Var = (ys4) tl4Var3.f;
                    File b2 = tl4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        it7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = it7.b(tr2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    tr2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    it7.f(b2);
                                    tr2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (ys4Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                tr2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            tr2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (ys4Var) {
                        ys4Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            ys4Var.a.addAll(list2.subList(0, 128));
                        } else {
                            ys4Var.a.addAll(list2);
                        }
                    }
                    tsa tsaVar = this.m;
                    ApplicationExitInfo e3 = tsaVar.e(str3, historicalProcessExitReasons, new yi((byte) 6));
                    if (e3 == null) {
                        String i4 = w50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        t43 t43Var = tsaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = tsa.c(traceInputStream);
                            wa0 wa0Var = new wa0();
                            wa0Var.d = e3.getImportance();
                            wa0Var.j = (byte) (wa0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                yaf.i("Null processName");
                                return;
                            }
                            wa0Var.b = processName;
                            wa0Var.c = e3.getReason();
                            wa0Var.j = (byte) (wa0Var.j | 2);
                            wa0Var.g = e3.getTimestamp();
                            wa0Var.j = (byte) (wa0Var.j | 32);
                            wa0Var.a = e3.getPid();
                            wa0Var.j = (byte) (wa0Var.j | 1);
                            wa0Var.e = e3.getPss();
                            wa0Var.j = (byte) (wa0Var.j | 8);
                            wa0Var.f = e3.getRss();
                            wa0Var.j = (byte) (wa0Var.j | 16);
                            wa0Var.h = str2;
                            xa0 a = wa0Var.a();
                            int i5 = t43Var.a.getResources().getConfiguration().orientation;
                            kb0 kb0Var = new kb0();
                            kb0Var.c = "anr";
                            long j = a.g;
                            kb0Var.b = j;
                            kb0Var.a = (byte) (kb0Var.a | 1);
                            ct ctVar = t43Var.c;
                            if (!t43Var.e.c().b.c || ctVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = ctVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    y31 y31Var = (y31) obj;
                                    String str5 = y31Var.a;
                                    if (str5 == null) {
                                        yaf.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = y31Var.b;
                                    if (str6 == null) {
                                        yaf.i("Null arch");
                                        return;
                                    }
                                    String str7 = y31Var.c;
                                    if (str7 == null) {
                                        yaf.i("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new ya0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            wa0 wa0Var2 = new wa0();
                            wa0Var2.d = a.d;
                            byte b3 = (byte) (wa0Var2.j | 4);
                            wa0Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                yaf.i("Null processName");
                                return;
                            }
                            wa0Var2.b = str8;
                            wa0Var2.c = a.c;
                            wa0Var2.g = j;
                            wa0Var2.a = a.a;
                            wa0Var2.e = a.e;
                            wa0Var2.f = a.f;
                            wa0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            wa0Var2.h = a.h;
                            wa0Var2.i = list3;
                            xa0 a2 = wa0Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            cq5 cq5Var = new cq5();
                            cq5Var.e = str9;
                            cq5Var.a = i10;
                            byte b4 = (byte) (cq5Var.d | 1);
                            cq5Var.b = i9;
                            cq5Var.c = false;
                            cq5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            vb0 a3 = cq5Var.a();
                            rb0 e5 = t43.e();
                            List a4 = t43Var.a();
                            if (a4 == null) {
                                yaf.i("Null binaries");
                                return;
                            }
                            kb0Var.d = new nb0(new ob0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            kb0Var.e = t43Var.b(i2);
                            lb0 a5 = kb0Var.a();
                            String i11 = w50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            tsaVar.b.e(tsa.b(tsa.a(a5, sl2Var, tl4Var3, Collections.EMPTY_MAP), tl4Var3), str3, true);
                        }
                        str2 = null;
                        wa0 wa0Var3 = new wa0();
                        wa0Var3.d = e3.getImportance();
                        wa0Var3.j = (byte) (wa0Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = w50.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String i13 = ayb.i(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", i13, null);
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
            String i14 = w50.i("Finalizing native report for session ", str3);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i14, null);
            }
            this.j.a().getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, null);
            Log.w("FirebaseCrashlytics", "No native core present", null);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
            tl4 tl4Var4 = this.g;
            i33 i33Var = new i33((byte) 2);
            File file = new File((File) tl4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(tl4.e(file.listFiles(i33Var))).map(new k20(b)).filter(new yi((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final tsa tsaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: ssa
                @Override // java.util.function.Supplier
                public final Object get() {
                    return tsa.this.e(str3, historicalProcessExitReasons2, new yi((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new k33(tsaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        tsa tsaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        w43 w43Var = tsaVar3.b;
        tl4 tl4Var5 = w43Var.b;
        tl4Var5.a(".com.google.firebase.crashlytics");
        tl4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) tl4Var5.a).isEmpty()) {
            tl4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) tl4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: sl4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    tl4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = w43Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i15 = i;
        if (d.size() > i15) {
            while (d.size() > i15) {
                String str11 = (String) d.last();
                String i16 = w50.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i16, null);
                }
                tl4.d(new File((File) tl4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i17 = w50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i17, null);
            }
            u43 u43Var = w43.g;
            i33 i33Var2 = w43.i;
            File file3 = new File((File) tl4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = tl4.e(file3.listFiles(i33Var2));
            if (e6.isEmpty()) {
                String n = qz6.n("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", n, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = w43.f(file4);
                        u43Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                lb0 d2 = u43.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(w43Var.a(str12, d2));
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
                    String d3 = new it7(tl4Var5).d(str12);
                    String a6 = w43Var.d.a(str12);
                    File b5 = tl4Var5.b(str12, "report");
                    try {
                        String f2 = w43.f(b5);
                        u43Var.getClass();
                        ua0 j2 = u43.j(f2);
                        ta0 a7 = j2.a();
                        fb0 fb0Var = j2.k;
                        if (fb0Var != null) {
                            eb0 a8 = fb0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new fc0(d3);
                            }
                            a7.j = a8.a();
                        }
                        ua0 a9 = a7.a();
                        ta0 a10 = a9.a();
                        a10.g = a6;
                        fb0 fb0Var2 = a9.k;
                        if (fb0Var2 != null) {
                            eb0 a11 = fb0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        ua0 a12 = a10.a();
                        fb0 fb0Var3 = a12.k;
                        if (fb0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        ta0 a13 = a12.a();
                        eb0 a14 = fb0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        ua0 a15 = a13.a();
                        fb0 fb0Var4 = a15.k;
                        if (fb0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            w43.g(z5 ? new File((File) tl4Var5.f, fb0Var4.b) : new File((File) tl4Var5.e, fb0Var4.b), u43.a.m(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            tl4.d(new File((File) tl4Var5.d, str12));
            z3 = false;
        }
        x50 x50Var = w43Var.c.c().a;
        ArrayList c = w43Var.c();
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
        String i2 = w50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        by5 by5Var = this.f;
        ct ctVar = this.h;
        hd0 hd0Var = new hd0(by5Var.c, ctVar.f, ctVar.g, by5Var.c().a, sw2.h(ctVar.d != null ? 4 : 1), ctVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        jd0 jd0Var = new jd0(tr2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        rr2 rr2Var = rr2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            rr2 rr2Var2 = (rr2) rr2.b.get(str8.toLowerCase(locale));
            if (rr2Var2 != null) {
                rr2Var = rr2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = rr2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = tr2.a(context);
        boolean h = tr2.h();
        int d = tr2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new gd0(hd0Var, jd0Var, new id0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            tl4 tl4Var = this.d;
            synchronized (((String) tl4Var.a)) {
                tl4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((y43) ((ta7) tl4Var.c).c).a(new nbb((Object) tl4Var, (Object) str, (Object) ((oa6) ((AtomicMarkableReference) ((mq4) tl4Var.d).b).getReference()).a(), (Object) ((ys4) tl4Var.f).i(), (byte) 23));
            }
        }
        sl2 sl2Var = this.i;
        ((nk4) sl2Var.c).b();
        sl2Var.c = sl2.f;
        if (str != null) {
            sl2Var.c = new ei9(((tl4) sl2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        tsa tsaVar = this.m;
        t43 t43Var = tsaVar.a;
        Charset charset = s43.a;
        ta0 ta0Var = new ta0();
        ta0Var.a = "20.1.1";
        ct ctVar2 = t43Var.c;
        String str12 = ctVar2.a;
        if (str12 == null) {
            yaf.i("Null gmpAppId");
            return;
        }
        ta0Var.b = str12;
        by5 by5Var2 = t43Var.b;
        String str13 = by5Var2.c().a;
        if (str13 == null) {
            yaf.i("Null installationUuid");
            return;
        }
        ta0Var.d = str13;
        ta0Var.e = by5Var2.c().b;
        ta0Var.f = by5Var2.c().c;
        String str14 = ctVar2.f;
        if (str14 == null) {
            yaf.i("Null buildVersion");
            return;
        }
        ta0Var.h = str14;
        String str15 = ctVar2.g;
        if (str15 == null) {
            yaf.i("Null displayVersion");
            return;
        }
        ta0Var.i = str15;
        ta0Var.c = i;
        ta0Var.m = (byte) (ta0Var.m | 1);
        eb0 eb0Var = new eb0();
        eb0Var.f = false;
        byte b = (byte) (eb0Var.m | 2);
        eb0Var.d = currentTimeMillis;
        eb0Var.m = (byte) (b | 1);
        if (str == null) {
            yaf.i("Null identifier");
            return;
        }
        eb0Var.b = str;
        String str16 = t43.g;
        if (str16 == null) {
            yaf.i("Null generator");
            return;
        }
        eb0Var.a = str16;
        String str17 = by5Var2.c;
        if (str17 == null) {
            yaf.i("Null identifier");
            return;
        }
        sa7 sa7Var = ctVar2.h;
        String str18 = by5Var2.c().a;
        r53 r53Var = (r53) sa7Var.c;
        if (r53Var == null) {
            r53Var = new r53(sa7Var);
            sa7Var.c = r53Var;
        }
        r53 r53Var2 = r53Var;
        String str19 = r53Var.b;
        if (r53Var2 == null) {
            r53Var2 = new r53(sa7Var);
            sa7Var.c = r53Var2;
        }
        eb0Var.g = new gb0(str17, str14, str15, str18, str19, r53Var2.c);
        dc0 dc0Var = new dc0();
        dc0Var.a = 3;
        dc0Var.e = (byte) (dc0Var.e | 1);
        if (str6 == null) {
            yaf.i("Null version");
            return;
        }
        dc0Var.b = str6;
        if (str2 == null) {
            yaf.i("Null buildVersion");
            return;
        }
        dc0Var.c = str2;
        dc0Var.d = tr2.i();
        dc0Var.e = (byte) (dc0Var.e | 2);
        eb0Var.i = dc0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) t43.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = tr2.a(t43Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = tr2.h();
        int d2 = tr2.d();
        ib0 ib0Var = new ib0();
        ib0Var.a = i3;
        byte b2 = (byte) (ib0Var.j | 1);
        ib0Var.j = b2;
        if (str5 == null) {
            yaf.i("Null model");
            return;
        }
        ib0Var.b = str5;
        ib0Var.c = availableProcessors2;
        ib0Var.d = a2;
        ib0Var.e = blockCount2;
        ib0Var.f = h2;
        ib0Var.g = d2;
        ib0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            yaf.i("Null manufacturer");
            return;
        }
        ib0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            yaf.i("Null modelClass");
            return;
        }
        ib0Var.i = str21;
        eb0Var.j = ib0Var.a();
        eb0Var.l = 3;
        eb0Var.m = (byte) (eb0Var.m | 4);
        ta0Var.j = eb0Var.a();
        ua0 a3 = ta0Var.a();
        tl4 tl4Var2 = tsaVar.b.b;
        fb0 fb0Var = a3.k;
        if (fb0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = fb0Var.b;
        try {
            w43.g.getClass();
            w43.g(tl4Var2.b(str22, "report"), u43.a.m(a3));
            File b3 = tl4Var2.b(str22, "start-time");
            long j = fb0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), w43.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = w50.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((y43) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new k33(this, str, b));
    }

    public final boolean d(ff1 ff1Var) {
        ta7.t();
        x43 x43Var = this.n;
        boolean z = x43Var != null && x43Var.e.get();
        bbh bbhVar = bbh.d;
        if (z) {
            bbhVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        bbhVar.w4("Finalizing previously open sessions.");
        try {
            a(true, ff1Var, true);
            bbhVar.w4("Closed all previously open sessions.");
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
        int e = tr2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = n33.class.getClassLoader();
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
        for (File file : tl4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new m33(this, parseLong));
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
                    ((mq4) this.d.e).F("com.crashlytics.version-control-info", f);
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
        tl4 tl4Var = this.m.b.b;
        if (tl4.e(((File) tl4Var.e).listFiles()).isEmpty() && tl4.e(((File) tl4Var.f).listFiles()).isEmpty() && tl4.e(((File) tl4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        bbh bbhVar = bbh.d;
        bbhVar.w4("Crash reports are available to be sent.");
        mb3 mb3Var = this.b;
        if (mb3Var.a()) {
            bbhVar.D1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            bbhVar.D1("Automatic data collection is disabled.");
            bbhVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (mb3Var.c) {
                task2 = mb3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new ihh((byte) 16));
            bbhVar.D1("Waiting for send/deleteUnsentReports to be called.");
            c = nx6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((y43) this.e.b, new sl2(this, task, (byte) 17));
    }
}
