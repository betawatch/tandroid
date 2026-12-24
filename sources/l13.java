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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class l13 {
    public static final g13 r = new g13((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final f93 b;
    public final vj2 c;
    public final eh4 d;
    public final b57 e;
    public final ws5 f;
    public final eh4 g;
    public final ds h;
    public final vj2 i;
    public final o13 j;
    public final mk k;
    public final h13 l;
    public final lla m;
    public v23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public l13(Context context, ws5 ws5Var, f93 f93Var, eh4 eh4Var, vj2 vj2Var, ds dsVar, eh4 eh4Var2, vj2 vj2Var2, lla llaVar, o13 o13Var, mk mkVar, h13 h13Var, b57 b57Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ws5Var;
        this.b = f93Var;
        this.g = eh4Var;
        this.c = vj2Var;
        this.h = dsVar;
        this.d = eh4Var2;
        this.i = vj2Var2;
        this.j = o13Var;
        this.k = mkVar;
        this.l = h13Var;
        this.m = llaVar;
        this.e = b57Var;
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
        b57.u();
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
                    eh4 eh4Var = this.g;
                    vj2 vj2Var = new vj2(eh4Var);
                    vj2Var.c = vj2.f;
                    if (str3 != null) {
                        vj2Var.c = new qb9(eh4Var.b(str3, "userlog"));
                    }
                    eh4 eh4Var2 = this.g;
                    b57 b57Var = this.e;
                    ln7 ln7Var = new ln7(eh4Var2);
                    i = 8;
                    eh4 eh4Var3 = new eh4(str3, eh4Var2, b57Var);
                    b = 4;
                    ((v46) ((AtomicMarkableReference) ((sl4) eh4Var3.d).b).getReference()).d(ln7Var.c(str3, false));
                    ((v46) ((AtomicMarkableReference) ((sl4) eh4Var3.e).b).getReference()).d(ln7Var.c(str3, true));
                    ((AtomicMarkableReference) eh4Var3.h).set(ln7Var.d(str3), false);
                    wl9 wl9Var = (wl9) eh4Var3.f;
                    File b2 = eh4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        ln7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = ln7.b(sp2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    sp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    ln7.f(b2);
                                    sp2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (wl9Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                sp2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            sp2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (wl9Var) {
                        wl9Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            wl9Var.a.addAll(list2.subList(0, 128));
                        } else {
                            wl9Var.a.addAll(list2);
                        }
                    }
                    lla llaVar = this.m;
                    ApplicationExitInfo e3 = llaVar.e(str3, historicalProcessExitReasons, new yh((byte) 6));
                    if (e3 == null) {
                        String j = o40.j("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", j, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        r23 r23Var = llaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = lla.c(traceInputStream);
                            n90 n90Var = new n90();
                            n90Var.d = e3.getImportance();
                            n90Var.j = (byte) (n90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                hed.e("Null processName");
                                return;
                            }
                            n90Var.b = processName;
                            n90Var.c = e3.getReason();
                            n90Var.j = (byte) (n90Var.j | 2);
                            n90Var.g = e3.getTimestamp();
                            n90Var.j = (byte) (n90Var.j | 32);
                            n90Var.a = e3.getPid();
                            n90Var.j = (byte) (n90Var.j | 1);
                            n90Var.e = e3.getPss();
                            n90Var.j = (byte) (n90Var.j | 8);
                            n90Var.f = e3.getRss();
                            n90Var.j = (byte) (n90Var.j | 16);
                            n90Var.h = str2;
                            o90 a = n90Var.a();
                            int i4 = r23Var.a.getResources().getConfiguration().orientation;
                            ba0 ba0Var = new ba0();
                            ba0Var.b = "anr";
                            long j2 = a.g;
                            ba0Var.a = j2;
                            ba0Var.g = (byte) (ba0Var.g | 1);
                            ds dsVar = r23Var.c;
                            if (!r23Var.e.c().b.c || dsVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i4;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = dsVar.c;
                                int size = arrayList4.size();
                                i2 = i4;
                                int i5 = 0;
                                while (i5 < size) {
                                    Object obj = arrayList4.get(i5);
                                    int i6 = i5 + 1;
                                    int i7 = size;
                                    j21 j21Var = (j21) obj;
                                    String str5 = j21Var.a;
                                    if (str5 == null) {
                                        hed.e("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = j21Var.b;
                                    if (str6 == null) {
                                        hed.e("Null arch");
                                        return;
                                    }
                                    String str7 = j21Var.c;
                                    if (str7 == null) {
                                        hed.e("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new p90(str6, str5, str7));
                                    size = i7;
                                    i5 = i6;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            n90 n90Var2 = new n90();
                            n90Var2.d = a.d;
                            byte b3 = (byte) (n90Var2.j | 4);
                            n90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                hed.e("Null processName");
                                return;
                            }
                            n90Var2.b = str8;
                            n90Var2.c = a.c;
                            n90Var2.g = j2;
                            n90Var2.a = a.a;
                            n90Var2.e = a.e;
                            n90Var2.f = a.f;
                            n90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            n90Var2.h = a.h;
                            n90Var2.i = list3;
                            o90 a2 = n90Var2.a();
                            int i8 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i8 != 100);
                            String str9 = a2.b;
                            int i9 = a2.a;
                            str9.getClass();
                            xk5 xk5Var = new xk5();
                            xk5Var.e = str9;
                            xk5Var.a = i9;
                            byte b4 = (byte) (xk5Var.d | 1);
                            xk5Var.b = i8;
                            xk5Var.c = false;
                            xk5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            ma0 a3 = xk5Var.a();
                            ia0 e5 = r23.e();
                            List a4 = r23Var.a();
                            if (a4 == null) {
                                hed.e("Null binaries");
                                return;
                            }
                            ba0Var.c = new ea0(new fa0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            ba0Var.d = r23Var.b(i2);
                            ca0 a5 = ba0Var.a();
                            String j3 = o40.j("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", j3, null);
                            }
                            llaVar.b.e(lla.b(lla.a(a5, vj2Var, eh4Var3, Collections.EMPTY_MAP), eh4Var3), str3, true);
                        }
                        str2 = null;
                        n90 n90Var3 = new n90();
                        n90Var3.d = e3.getImportance();
                        n90Var3.j = (byte) (n90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String j4 = o40.j("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", j4, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String k = nu9.k(i3, "ANR feature enabled, but device is API ");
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
            String j5 = o40.j("Finalizing native report for session ", str3);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", j5, null);
            }
            this.j.a().getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str3, null);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str3, null);
            Log.w("FirebaseCrashlytics", "No native core present", null);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) this.a.getSystemService("activity");
            eh4 eh4Var4 = this.g;
            g13 g13Var = new g13((byte) 2);
            File file = new File((File) eh4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(eh4.e(file.listFiles(g13Var))).map(new h10(b)).filter(new yh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final lla llaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: kla
                @Override // java.util.function.Supplier
                public final Object get() {
                    return lla.this.e(str3, historicalProcessExitReasons2, new yh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new i13(llaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        lla llaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        u23 u23Var = llaVar3.b;
        eh4 eh4Var5 = u23Var.b;
        eh4Var5.a(".com.google.firebase.crashlytics");
        eh4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) eh4Var5.a).isEmpty()) {
            eh4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) eh4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: dh4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    eh4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = u23Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i10 = i;
        if (d.size() > i10) {
            while (d.size() > i10) {
                String str11 = (String) d.last();
                String j6 = o40.j("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", j6, null);
                }
                eh4.d(new File((File) eh4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String j7 = o40.j("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", j7, null);
            }
            s23 s23Var = u23.g;
            g13 g13Var2 = u23.i;
            File file3 = new File((File) eh4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = eh4.e(file3.listFiles(g13Var2));
            if (e6.isEmpty()) {
                String x = ho4.x("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", x, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = u23.f(file4);
                        s23Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                ca0 d2 = s23.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(u23Var.a(str12, d2));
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
                    String d3 = new ln7(eh4Var5).d(str12);
                    String a6 = u23Var.d.a(str12);
                    File b5 = eh4Var5.b(str12, "report");
                    try {
                        String f2 = u23.f(b5);
                        s23Var.getClass();
                        l90 j8 = s23.j(f2);
                        k90 a7 = j8.a();
                        w90 w90Var = j8.k;
                        if (w90Var != null) {
                            v90 a8 = w90Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new wa0(d3);
                            }
                            a7.j = a8.a();
                        }
                        l90 a9 = a7.a();
                        k90 a10 = a9.a();
                        a10.g = a6;
                        w90 w90Var2 = a9.k;
                        if (w90Var2 != null) {
                            v90 a11 = w90Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        l90 a12 = a10.a();
                        w90 w90Var3 = a12.k;
                        if (w90Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        k90 a13 = a12.a();
                        v90 a14 = w90Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        l90 a15 = a13.a();
                        w90 w90Var4 = a15.k;
                        if (w90Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            u23.g(z5 ? new File((File) eh4Var5.f, w90Var4.b) : new File((File) eh4Var5.e, w90Var4.b), s23.a.t(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            eh4.d(new File((File) eh4Var5.d, str12));
            z3 = false;
        }
        p40 p40Var = u23Var.c.c().a;
        ArrayList c = u23Var.c();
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
        String j = o40.j("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", j, null);
        }
        Locale locale = Locale.US;
        ws5 ws5Var = this.f;
        ds dsVar = this.h;
        yb0 yb0Var = new yb0(ws5Var.c, dsVar.f, dsVar.g, ws5Var.c().a, xu2.e(dsVar.d != null ? 4 : 1), dsVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        ac0 ac0Var = new ac0(sp2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        qp2 qp2Var = qp2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            qp2 qp2Var2 = (qp2) qp2.b.get(str8.toLowerCase(locale));
            if (qp2Var2 != null) {
                qp2Var = qp2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = qp2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = sp2.a(context);
        boolean h = sp2.h();
        int d = sp2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new xb0(yb0Var, ac0Var, new zb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            eh4 eh4Var = this.d;
            synchronized (((String) eh4Var.a)) {
                eh4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((w23) ((b57) eh4Var.c).c).a(new x3b((Object) eh4Var, (Object) str, (Object) ((v46) ((AtomicMarkableReference) ((sl4) eh4Var.d).b).getReference()).a(), (Object) ((wl9) eh4Var.f).g(), (byte) 23));
            }
        }
        vj2 vj2Var = this.i;
        ((ag4) vj2Var.c).a();
        vj2Var.c = vj2.f;
        if (str != null) {
            vj2Var.c = new qb9(((eh4) vj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        lla llaVar = this.m;
        r23 r23Var = llaVar.a;
        Charset charset = q23.a;
        k90 k90Var = new k90();
        k90Var.a = "20.1.1";
        ds dsVar2 = r23Var.c;
        String str12 = dsVar2.a;
        if (str12 == null) {
            hed.e("Null gmpAppId");
            return;
        }
        k90Var.b = str12;
        ws5 ws5Var2 = r23Var.b;
        String str13 = ws5Var2.c().a;
        if (str13 == null) {
            hed.e("Null installationUuid");
            return;
        }
        k90Var.d = str13;
        k90Var.e = ws5Var2.c().b;
        k90Var.f = ws5Var2.c().c;
        String str14 = dsVar2.f;
        if (str14 == null) {
            hed.e("Null buildVersion");
            return;
        }
        k90Var.h = str14;
        String str15 = dsVar2.g;
        if (str15 == null) {
            hed.e("Null displayVersion");
            return;
        }
        k90Var.i = str15;
        k90Var.c = i;
        k90Var.m = (byte) (k90Var.m | 1);
        v90 v90Var = new v90();
        v90Var.f = false;
        byte b = (byte) (v90Var.m | 2);
        v90Var.d = currentTimeMillis;
        v90Var.m = (byte) (b | 1);
        if (str == null) {
            hed.e("Null identifier");
            return;
        }
        v90Var.b = str;
        String str16 = r23.g;
        if (str16 == null) {
            hed.e("Null generator");
            return;
        }
        v90Var.a = str16;
        String str17 = ws5Var2.c;
        if (str17 == null) {
            hed.e("Null identifier");
            return;
        }
        a57 a57Var = dsVar2.h;
        String str18 = ws5Var2.c().a;
        oh3 oh3Var = (oh3) a57Var.c;
        if (oh3Var == null) {
            oh3Var = new oh3(a57Var);
            a57Var.c = oh3Var;
        }
        oh3 oh3Var2 = oh3Var;
        String str19 = oh3Var.b;
        if (oh3Var2 == null) {
            oh3Var2 = new oh3(a57Var);
            a57Var.c = oh3Var2;
        }
        v90Var.g = new x90(str17, str14, str15, str18, str19, oh3Var2.c);
        ua0 ua0Var = new ua0();
        ua0Var.a = 3;
        ua0Var.e = (byte) (ua0Var.e | 1);
        if (str6 == null) {
            hed.e("Null version");
            return;
        }
        ua0Var.b = str6;
        if (str2 == null) {
            hed.e("Null buildVersion");
            return;
        }
        ua0Var.c = str2;
        ua0Var.d = sp2.i();
        ua0Var.e = (byte) (ua0Var.e | 2);
        v90Var.i = ua0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i2 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) r23.f.get(str8.toLowerCase(locale))) != null) {
            i2 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = sp2.a(r23Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = sp2.h();
        int d2 = sp2.d();
        z90 z90Var = new z90();
        z90Var.a = i2;
        byte b2 = (byte) (z90Var.j | 1);
        z90Var.j = b2;
        if (str5 == null) {
            hed.e("Null model");
            return;
        }
        z90Var.b = str5;
        z90Var.c = availableProcessors2;
        z90Var.d = a2;
        z90Var.e = blockCount2;
        z90Var.f = h2;
        z90Var.g = d2;
        z90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            hed.e("Null manufacturer");
            return;
        }
        z90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            hed.e("Null modelClass");
            return;
        }
        z90Var.i = str21;
        v90Var.j = z90Var.a();
        v90Var.l = 3;
        v90Var.m = (byte) (v90Var.m | 4);
        k90Var.j = v90Var.a();
        l90 a3 = k90Var.a();
        eh4 eh4Var2 = llaVar.b.b;
        w90 w90Var = a3.k;
        if (w90Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = w90Var.b;
        try {
            u23.g.getClass();
            u23.g(eh4Var2.b(str22, "report"), s23.a.t(a3));
            File b3 = eh4Var2.b(str22, "start-time");
            long j2 = w90Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), u23.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j2 * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String j3 = o40.j("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", j3, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((w23) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new i13(this, str, b));
    }

    public final boolean d(rd1 rd1Var) {
        b57.u();
        v23 v23Var = this.n;
        boolean z = v23Var != null && v23Var.e.get();
        gpe gpeVar = gpe.b;
        if (z) {
            gpeVar.m("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        gpeVar.l("Finalizing previously open sessions.");
        try {
            a(true, rd1Var, true);
            gpeVar.l("Closed all previously open sessions.");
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
        int e = sp2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = l13.class.getClassLoader();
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
        for (File file : eh4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new k13(this, parseLong));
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
                    ((sl4) this.d.e).G("com.crashlytics.version-control-info", f);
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
        eh4 eh4Var = this.m.b.b;
        if (eh4.e(((File) eh4Var.e).listFiles()).isEmpty() && eh4.e(((File) eh4Var.f).listFiles()).isEmpty() && eh4.e(((File) eh4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        gpe gpeVar = gpe.b;
        gpeVar.l("Crash reports are available to be sent.");
        f93 f93Var = this.b;
        byte b = 16;
        if (f93Var.a()) {
            gpeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            gpeVar.h("Automatic data collection is disabled.");
            gpeVar.l("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (f93Var.c) {
                task2 = f93Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new mo7(b));
            gpeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = ry5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((w23) this.e.b, new a57(this, task, b));
    }
}
