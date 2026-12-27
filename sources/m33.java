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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m33 {
    public static final h33 r = new h33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final lb3 b;
    public final ea7 c;
    public final sl4 d;
    public final fa7 e;
    public final zx5 f;
    public final sl4 g;
    public final ct h;
    public final rl2 i;
    public final p33 j;
    public final ll k;
    public final i33 l;
    public final ura m;
    public w43 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public m33(Context context, zx5 zx5Var, lb3 lb3Var, sl4 sl4Var, ea7 ea7Var, ct ctVar, sl4 sl4Var2, rl2 rl2Var, ura uraVar, p33 p33Var, ll llVar, i33 i33Var, fa7 fa7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = zx5Var;
        this.b = lb3Var;
        this.g = sl4Var;
        this.c = ea7Var;
        this.h = ctVar;
        this.d = sl4Var2;
        this.i = rl2Var;
        this.j = p33Var;
        this.k = llVar;
        this.l = i33Var;
        this.m = uraVar;
        this.e = fa7Var;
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
    public final void a(boolean z, ef1 ef1Var, boolean z2) {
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
        fa7.t();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && ef1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    sl4 sl4Var = this.g;
                    rl2 rl2Var = new rl2(sl4Var);
                    rl2Var.c = rl2.f;
                    if (str3 != null) {
                        rl2Var.c = new fh9(sl4Var.b(str3, "userlog"));
                    }
                    sl4 sl4Var2 = this.g;
                    fa7 fa7Var = this.e;
                    us7 us7Var = new us7(sl4Var2);
                    i = 8;
                    sl4 sl4Var3 = new sl4(str3, sl4Var2, fa7Var);
                    b = 4;
                    ((ma6) ((AtomicMarkableReference) ((lq4) sl4Var3.d).b).getReference()).d(us7Var.c(str3, false));
                    ((ma6) ((AtomicMarkableReference) ((lq4) sl4Var3.e).b).getReference()).d(us7Var.c(str3, true));
                    ((AtomicMarkableReference) sl4Var3.h).set(us7Var.d(str3), false);
                    xs4 xs4Var = (xs4) sl4Var3.f;
                    File b2 = sl4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        us7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = us7.b(sr2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    sr2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    us7.f(b2);
                                    sr2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (xs4Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                sr2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            sr2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (xs4Var) {
                        xs4Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            xs4Var.a.addAll(list2.subList(0, 128));
                        } else {
                            xs4Var.a.addAll(list2);
                        }
                    }
                    ura uraVar = this.m;
                    ApplicationExitInfo e3 = uraVar.e(str3, historicalProcessExitReasons, new yi((byte) 6));
                    if (e3 == null) {
                        String i4 = w50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        s43 s43Var = uraVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = ura.c(traceInputStream);
                            wa0 wa0Var = new wa0();
                            wa0Var.d = e3.getImportance();
                            wa0Var.j = (byte) (wa0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                j9f.i("Null processName");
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
                            int i5 = s43Var.a.getResources().getConfiguration().orientation;
                            kb0 kb0Var = new kb0();
                            kb0Var.c = "anr";
                            long j = a.g;
                            kb0Var.b = j;
                            kb0Var.a = (byte) (kb0Var.a | 1);
                            ct ctVar = s43Var.c;
                            if (!s43Var.e.c().b.c || ctVar.c.size() <= 0) {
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
                                    x31 x31Var = (x31) obj;
                                    String str5 = x31Var.a;
                                    if (str5 == null) {
                                        j9f.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = x31Var.b;
                                    if (str6 == null) {
                                        j9f.i("Null arch");
                                        return;
                                    }
                                    String str7 = x31Var.c;
                                    if (str7 == null) {
                                        j9f.i("Null buildId");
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
                                j9f.i("Null processName");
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
                            aq5 aq5Var = new aq5();
                            aq5Var.e = str9;
                            aq5Var.a = i10;
                            byte b4 = (byte) (aq5Var.d | 1);
                            aq5Var.b = i9;
                            aq5Var.c = false;
                            aq5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            vb0 a3 = aq5Var.a();
                            rb0 e5 = s43.e();
                            List a4 = s43Var.a();
                            if (a4 == null) {
                                j9f.i("Null binaries");
                                return;
                            }
                            kb0Var.d = new nb0(new ob0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            kb0Var.e = s43Var.b(i2);
                            lb0 a5 = kb0Var.a();
                            String i11 = w50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            uraVar.b.e(ura.b(ura.a(a5, rl2Var, sl4Var3, Collections.EMPTY_MAP), sl4Var3), str3, true);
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
                String i13 = uwb.i(i3, "ANR feature enabled, but device is API ");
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
            sl4 sl4Var4 = this.g;
            h33 h33Var = new h33((byte) 2);
            File file = new File((File) sl4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(sl4.e(file.listFiles(h33Var))).map(new k20(b)).filter(new yi((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final ura uraVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: tra
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ura.this.e(str3, historicalProcessExitReasons2, new yi((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new j33(uraVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        ura uraVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        v43 v43Var = uraVar3.b;
        sl4 sl4Var5 = v43Var.b;
        sl4Var5.a(".com.google.firebase.crashlytics");
        sl4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) sl4Var5.a).isEmpty()) {
            sl4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) sl4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: rl4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    sl4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = v43Var.d();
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
                sl4.d(new File((File) sl4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i17 = w50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i17, null);
            }
            t43 t43Var = v43.g;
            h33 h33Var2 = v43.i;
            File file3 = new File((File) sl4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = sl4.e(file3.listFiles(h33Var2));
            if (e6.isEmpty()) {
                String n = cz6.n("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", n, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = v43.f(file4);
                        t43Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                lb0 d2 = t43.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(v43Var.a(str12, d2));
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
                    String d3 = new us7(sl4Var5).d(str12);
                    String a6 = v43Var.d.a(str12);
                    File b5 = sl4Var5.b(str12, "report");
                    try {
                        String f2 = v43.f(b5);
                        t43Var.getClass();
                        ua0 j2 = t43.j(f2);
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
                            v43.g(z5 ? new File((File) sl4Var5.f, fb0Var4.b) : new File((File) sl4Var5.e, fb0Var4.b), t43.a.m(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            sl4.d(new File((File) sl4Var5.d, str12));
            z3 = false;
        }
        x50 x50Var = v43Var.c.c().a;
        ArrayList c = v43Var.c();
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
        zx5 zx5Var = this.f;
        ct ctVar = this.h;
        hd0 hd0Var = new hd0(zx5Var.c, ctVar.f, ctVar.g, zx5Var.c().a, rw2.h(ctVar.d != null ? 4 : 1), ctVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        jd0 jd0Var = new jd0(sr2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        qr2 qr2Var = qr2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            qr2 qr2Var2 = (qr2) qr2.b.get(str8.toLowerCase(locale));
            if (qr2Var2 != null) {
                qr2Var = qr2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = qr2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = sr2.a(context);
        boolean h = sr2.h();
        int d = sr2.d();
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
            sl4 sl4Var = this.d;
            synchronized (((String) sl4Var.a)) {
                sl4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((x43) ((fa7) sl4Var.c).c).a(new nab((Object) sl4Var, (Object) str, (Object) ((ma6) ((AtomicMarkableReference) ((lq4) sl4Var.d).b).getReference()).a(), (Object) ((xs4) sl4Var.f).i(), (byte) 23));
            }
        }
        rl2 rl2Var = this.i;
        ((mk4) rl2Var.c).b();
        rl2Var.c = rl2.f;
        if (str != null) {
            rl2Var.c = new fh9(((sl4) rl2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        ura uraVar = this.m;
        s43 s43Var = uraVar.a;
        Charset charset = r43.a;
        ta0 ta0Var = new ta0();
        ta0Var.a = "20.1.1";
        ct ctVar2 = s43Var.c;
        String str12 = ctVar2.a;
        if (str12 == null) {
            j9f.i("Null gmpAppId");
            return;
        }
        ta0Var.b = str12;
        zx5 zx5Var2 = s43Var.b;
        String str13 = zx5Var2.c().a;
        if (str13 == null) {
            j9f.i("Null installationUuid");
            return;
        }
        ta0Var.d = str13;
        ta0Var.e = zx5Var2.c().b;
        ta0Var.f = zx5Var2.c().c;
        String str14 = ctVar2.f;
        if (str14 == null) {
            j9f.i("Null buildVersion");
            return;
        }
        ta0Var.h = str14;
        String str15 = ctVar2.g;
        if (str15 == null) {
            j9f.i("Null displayVersion");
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
            j9f.i("Null identifier");
            return;
        }
        eb0Var.b = str;
        String str16 = s43.g;
        if (str16 == null) {
            j9f.i("Null generator");
            return;
        }
        eb0Var.a = str16;
        String str17 = zx5Var2.c;
        if (str17 == null) {
            j9f.i("Null identifier");
            return;
        }
        ea7 ea7Var = ctVar2.h;
        String str18 = zx5Var2.c().a;
        q53 q53Var = (q53) ea7Var.c;
        if (q53Var == null) {
            q53Var = new q53(ea7Var);
            ea7Var.c = q53Var;
        }
        q53 q53Var2 = q53Var;
        String str19 = q53Var.b;
        if (q53Var2 == null) {
            q53Var2 = new q53(ea7Var);
            ea7Var.c = q53Var2;
        }
        eb0Var.g = new gb0(str17, str14, str15, str18, str19, q53Var2.c);
        dc0 dc0Var = new dc0();
        dc0Var.a = 3;
        dc0Var.e = (byte) (dc0Var.e | 1);
        if (str6 == null) {
            j9f.i("Null version");
            return;
        }
        dc0Var.b = str6;
        if (str2 == null) {
            j9f.i("Null buildVersion");
            return;
        }
        dc0Var.c = str2;
        dc0Var.d = sr2.i();
        dc0Var.e = (byte) (dc0Var.e | 2);
        eb0Var.i = dc0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) s43.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = sr2.a(s43Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = sr2.h();
        int d2 = sr2.d();
        ib0 ib0Var = new ib0();
        ib0Var.a = i3;
        byte b2 = (byte) (ib0Var.j | 1);
        ib0Var.j = b2;
        if (str5 == null) {
            j9f.i("Null model");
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
            j9f.i("Null manufacturer");
            return;
        }
        ib0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            j9f.i("Null modelClass");
            return;
        }
        ib0Var.i = str21;
        eb0Var.j = ib0Var.a();
        eb0Var.l = 3;
        eb0Var.m = (byte) (eb0Var.m | 4);
        ta0Var.j = eb0Var.a();
        ua0 a3 = ta0Var.a();
        sl4 sl4Var2 = uraVar.b.b;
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
            v43.g.getClass();
            v43.g(sl4Var2.b(str22, "report"), t43.a.m(a3));
            File b3 = sl4Var2.b(str22, "start-time");
            long j = fb0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), v43.e);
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
        ExecutorService executorService = ((x43) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new j33(this, str, b));
    }

    public final boolean d(ef1 ef1Var) {
        fa7.t();
        w43 w43Var = this.n;
        boolean z = w43Var != null && w43Var.e.get();
        m9h m9hVar = m9h.d;
        if (z) {
            m9hVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        m9hVar.w4("Finalizing previously open sessions.");
        try {
            a(true, ef1Var, true);
            m9hVar.w4("Closed all previously open sessions.");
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
        int e = sr2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = m33.class.getClassLoader();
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
        for (File file : sl4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new l33(this, parseLong));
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
                    ((lq4) this.d.e).F("com.crashlytics.version-control-info", f);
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
        sl4 sl4Var = this.m.b.b;
        if (sl4.e(((File) sl4Var.e).listFiles()).isEmpty() && sl4.e(((File) sl4Var.f).listFiles()).isEmpty() && sl4.e(((File) sl4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        m9h m9hVar = m9h.d;
        m9hVar.w4("Crash reports are available to be sent.");
        lb3 lb3Var = this.b;
        if (lb3Var.a()) {
            m9hVar.C1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            b = Tasks.forResult(Boolean.TRUE);
        } else {
            m9hVar.C1("Automatic data collection is disabled.");
            m9hVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (lb3Var.c) {
                task2 = lb3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new tfh((byte) 16));
            m9hVar.C1("Waiting for send/deleteUnsentReports to be called.");
            b = yx6.b(onSuccessTask, this.p.getTask());
        }
        b.onSuccessTask((x43) this.e.b, new rl2(this, task, (byte) 17));
    }
}
