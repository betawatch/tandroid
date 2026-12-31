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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fz2 {
    public static final az2 r = new az2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final b73 b;
    public final e17 c;
    public final xf4 d;
    public final f17 e;
    public final hp5 f;
    public final xf4 g;
    public final rs h;
    public final uh2 i;
    public final hz2 j;
    public final al k;
    public final bz2 l;
    public final xda m;
    public o03 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public fz2(Context context, hp5 hp5Var, b73 b73Var, xf4 xf4Var, e17 e17Var, rs rsVar, xf4 xf4Var2, uh2 uh2Var, xda xdaVar, hz2 hz2Var, al alVar, bz2 bz2Var, f17 f17Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = hp5Var;
        this.b = b73Var;
        this.g = xf4Var;
        this.c = e17Var;
        this.h = rsVar;
        this.d = xf4Var2;
        this.i = uh2Var;
        this.j = hz2Var;
        this.k = alVar;
        this.l = bz2Var;
        this.m = xdaVar;
        this.e = f17Var;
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
    public final void a(boolean z, n39 n39Var, boolean z2) {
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
        f17.r();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && n39Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    xf4 xf4Var = this.g;
                    uh2 uh2Var = new uh2(xf4Var);
                    uh2Var.c = uh2.f;
                    if (str3 != null) {
                        uh2Var.c = new r59(xf4Var.b(str3, "userlog"));
                    }
                    xf4 xf4Var2 = this.g;
                    f17 f17Var = this.e;
                    ej7 ej7Var = new ej7(xf4Var2);
                    i = 8;
                    xf4 xf4Var3 = new xf4(str3, xf4Var2, f17Var);
                    b = 4;
                    ((h16) ((AtomicMarkableReference) ((gk4) xf4Var3.d).c).getReference()).d(ej7Var.c(str3, false));
                    ((h16) ((AtomicMarkableReference) ((gk4) xf4Var3.e).c).getReference()).d(ej7Var.c(str3, true));
                    ((AtomicMarkableReference) xf4Var3.h).set(ej7Var.d(str3), false);
                    zh2 zh2Var = (zh2) xf4Var3.f;
                    File b2 = xf4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        ej7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = ej7.b(rn2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    rn2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    ej7.f(b2);
                                    rn2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (zh2Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                rn2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            rn2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (zh2Var) {
                        zh2Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            zh2Var.a.addAll(list2.subList(0, 128));
                        } else {
                            zh2Var.a.addAll(list2);
                        }
                    }
                    xda xdaVar = this.m;
                    ApplicationExitInfo e3 = xdaVar.e(str3, historicalProcessExitReasons, new rf((byte) 6));
                    if (e3 == null) {
                        String i4 = c50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        k03 k03Var = xdaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = xda.c(traceInputStream);
                            ba0 ba0Var = new ba0();
                            ba0Var.d = e3.getImportance();
                            ba0Var.j = (byte) (ba0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                scg.i("Null processName");
                                return;
                            }
                            ba0Var.b = processName;
                            ba0Var.c = e3.getReason();
                            ba0Var.j = (byte) (ba0Var.j | 2);
                            ba0Var.g = e3.getTimestamp();
                            ba0Var.j = (byte) (ba0Var.j | 32);
                            ba0Var.a = e3.getPid();
                            ba0Var.j = (byte) (ba0Var.j | 1);
                            ba0Var.e = e3.getPss();
                            ba0Var.j = (byte) (ba0Var.j | 8);
                            ba0Var.f = e3.getRss();
                            ba0Var.j = (byte) (ba0Var.j | 16);
                            ba0Var.h = str2;
                            ca0 a = ba0Var.a();
                            int i5 = k03Var.a.getResources().getConfiguration().orientation;
                            pa0 pa0Var = new pa0();
                            pa0Var.c = "anr";
                            long j = a.g;
                            pa0Var.b = j;
                            pa0Var.a = (byte) (pa0Var.a | 1);
                            rs rsVar = k03Var.c;
                            if (!k03Var.e.c().b.c || rsVar.c.size() <= 0) {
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
                                    l21 l21Var = (l21) obj;
                                    String str5 = l21Var.a;
                                    if (str5 == null) {
                                        scg.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = l21Var.b;
                                    if (str6 == null) {
                                        scg.i("Null arch");
                                        return;
                                    }
                                    String str7 = l21Var.c;
                                    if (str7 == null) {
                                        scg.i("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new da0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            ba0 ba0Var2 = new ba0();
                            ba0Var2.d = a.d;
                            byte b3 = (byte) (ba0Var2.j | 4);
                            ba0Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                scg.i("Null processName");
                                return;
                            }
                            ba0Var2.b = str8;
                            ba0Var2.c = a.c;
                            ba0Var2.g = j;
                            ba0Var2.a = a.a;
                            ba0Var2.e = a.e;
                            ba0Var2.f = a.f;
                            ba0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            ba0Var2.h = a.h;
                            ba0Var2.i = list3;
                            ca0 a2 = ba0Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            oh5 oh5Var = new oh5();
                            oh5Var.e = str9;
                            oh5Var.a = i10;
                            byte b4 = (byte) (oh5Var.d | 1);
                            oh5Var.b = i9;
                            oh5Var.c = false;
                            oh5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            ab0 a3 = oh5Var.a();
                            wa0 e5 = k03.e();
                            List a4 = k03Var.a();
                            if (a4 == null) {
                                scg.i("Null binaries");
                                return;
                            }
                            pa0Var.d = new sa0(new ta0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            pa0Var.e = k03Var.b(i2);
                            qa0 a5 = pa0Var.a();
                            String i11 = c50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            xdaVar.b.e(xda.b(xda.a(a5, uh2Var, xf4Var3, Collections.EMPTY_MAP), xf4Var3), str3, true);
                        }
                        str2 = null;
                        ba0 ba0Var3 = new ba0();
                        ba0Var3.d = e3.getImportance();
                        ba0Var3.j = (byte) (ba0Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = c50.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String k = loa.k(i3, "ANR feature enabled, but device is API ");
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
            String i13 = c50.i("Finalizing native report for session ", str3);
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
            xf4 xf4Var4 = this.g;
            az2 az2Var = new az2((byte) 2);
            File file = new File((File) xf4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(xf4.e(file.listFiles(az2Var))).map(new q10(b)).filter(new rf((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final xda xdaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: wda
                @Override // java.util.function.Supplier
                public final Object get() {
                    return xda.this.e(str3, historicalProcessExitReasons2, new rf((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new cz2(xdaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        xda xdaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        n03 n03Var = xdaVar3.b;
        xf4 xf4Var5 = n03Var.b;
        xf4Var5.a(".com.google.firebase.crashlytics");
        xf4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) xf4Var5.a).isEmpty()) {
            xf4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) xf4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: wf4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    xf4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = n03Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = c50.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                xf4.d(new File((File) xf4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = c50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            l03 l03Var = n03.g;
            az2 az2Var2 = n03.i;
            File file3 = new File((File) xf4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = xf4.e(file3.listFiles(az2Var2));
            if (e6.isEmpty()) {
                String o = zo6.o("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", o, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = n03.f(file4);
                        l03Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                qa0 d2 = l03.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(n03Var.a(str12, d2));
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
                    String d3 = new ej7(xf4Var5).d(str12);
                    String a6 = n03Var.d.a(str12);
                    File b5 = xf4Var5.b(str12, "report");
                    try {
                        String f2 = n03.f(b5);
                        l03Var.getClass();
                        z90 j2 = l03.j(f2);
                        y90 a7 = j2.a();
                        ka0 ka0Var = j2.k;
                        if (ka0Var != null) {
                            ja0 a8 = ka0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new kb0(d3);
                            }
                            a7.j = a8.a();
                        }
                        z90 a9 = a7.a();
                        y90 a10 = a9.a();
                        a10.g = a6;
                        ka0 ka0Var2 = a9.k;
                        if (ka0Var2 != null) {
                            ja0 a11 = ka0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        z90 a12 = a10.a();
                        ka0 ka0Var3 = a12.k;
                        if (ka0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        y90 a13 = a12.a();
                        ja0 a14 = ka0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        z90 a15 = a13.a();
                        ka0 ka0Var4 = a15.k;
                        if (ka0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            n03.g(z5 ? new File((File) xf4Var5.f, ka0Var4.b) : new File((File) xf4Var5.e, ka0Var4.b), l03.a.m(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            xf4.d(new File((File) xf4Var5.d, str12));
            z3 = false;
        }
        d50 d50Var = n03Var.c.c().a;
        ArrayList c = n03Var.c();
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
        String i2 = c50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        hp5 hp5Var = this.f;
        rs rsVar = this.h;
        mc0 mc0Var = new mc0(hp5Var.c, rsVar.f, rsVar.g, hp5Var.c().a, os2.h(rsVar.d != null ? 4 : 1), rsVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        oc0 oc0Var = new oc0(rn2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        pn2 pn2Var = pn2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            pn2 pn2Var2 = (pn2) pn2.b.get(str8.toLowerCase(locale));
            if (pn2Var2 != null) {
                pn2Var = pn2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = pn2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = rn2.a(context);
        boolean h = rn2.h();
        int d = rn2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new lc0(mc0Var, oc0Var, new nc0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            xf4 xf4Var = this.d;
            synchronized (((String) xf4Var.a)) {
                xf4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((p03) ((f17) xf4Var.c).c).a(new cva((Object) xf4Var, str, (Object) ((h16) ((AtomicMarkableReference) ((gk4) xf4Var.d).c).getReference()).a(), (Object) ((zh2) xf4Var.f).a(), (byte) 24));
            }
        }
        uh2 uh2Var = this.i;
        ((re4) uh2Var.c).b();
        uh2Var.c = uh2.f;
        if (str != null) {
            uh2Var.c = new r59(((xf4) uh2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        xda xdaVar = this.m;
        k03 k03Var = xdaVar.a;
        Charset charset = j03.a;
        y90 y90Var = new y90();
        y90Var.a = "20.1.1";
        rs rsVar2 = k03Var.c;
        String str12 = rsVar2.a;
        if (str12 == null) {
            scg.i("Null gmpAppId");
            return;
        }
        y90Var.b = str12;
        hp5 hp5Var2 = k03Var.b;
        String str13 = hp5Var2.c().a;
        if (str13 == null) {
            scg.i("Null installationUuid");
            return;
        }
        y90Var.d = str13;
        y90Var.e = hp5Var2.c().b;
        y90Var.f = hp5Var2.c().c;
        String str14 = rsVar2.f;
        if (str14 == null) {
            scg.i("Null buildVersion");
            return;
        }
        y90Var.h = str14;
        String str15 = rsVar2.g;
        if (str15 == null) {
            scg.i("Null displayVersion");
            return;
        }
        y90Var.i = str15;
        y90Var.c = i;
        y90Var.m = (byte) (y90Var.m | 1);
        ja0 ja0Var = new ja0();
        ja0Var.f = false;
        byte b = (byte) (ja0Var.m | 2);
        ja0Var.d = currentTimeMillis;
        ja0Var.m = (byte) (b | 1);
        if (str == null) {
            scg.i("Null identifier");
            return;
        }
        ja0Var.b = str;
        String str16 = k03.g;
        if (str16 == null) {
            scg.i("Null generator");
            return;
        }
        ja0Var.a = str16;
        String str17 = hp5Var2.c;
        if (str17 == null) {
            scg.i("Null identifier");
            return;
        }
        e17 e17Var = rsVar2.h;
        String str18 = hp5Var2.c().a;
        i13 i13Var = (i13) e17Var.c;
        if (i13Var == null) {
            i13Var = new i13(e17Var);
            e17Var.c = i13Var;
        }
        i13 i13Var2 = i13Var;
        String str19 = i13Var.b;
        if (i13Var2 == null) {
            i13Var2 = new i13(e17Var);
            e17Var.c = i13Var2;
        }
        ja0Var.g = new la0(str17, str14, str15, str18, str19, i13Var2.c);
        ib0 ib0Var = new ib0();
        ib0Var.a = 3;
        ib0Var.e = (byte) (ib0Var.e | 1);
        if (str6 == null) {
            scg.i("Null version");
            return;
        }
        ib0Var.b = str6;
        if (str2 == null) {
            scg.i("Null buildVersion");
            return;
        }
        ib0Var.c = str2;
        ib0Var.d = rn2.i();
        ib0Var.e = (byte) (ib0Var.e | 2);
        ja0Var.i = ib0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) k03.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = rn2.a(k03Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = rn2.h();
        int d2 = rn2.d();
        na0 na0Var = new na0();
        na0Var.a = i3;
        byte b2 = (byte) (na0Var.j | 1);
        na0Var.j = b2;
        if (str5 == null) {
            scg.i("Null model");
            return;
        }
        na0Var.b = str5;
        na0Var.c = availableProcessors2;
        na0Var.d = a2;
        na0Var.e = blockCount2;
        na0Var.f = h2;
        na0Var.g = d2;
        na0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            scg.i("Null manufacturer");
            return;
        }
        na0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            scg.i("Null modelClass");
            return;
        }
        na0Var.i = str21;
        ja0Var.j = na0Var.a();
        ja0Var.l = 3;
        ja0Var.m = (byte) (ja0Var.m | 4);
        y90Var.j = ja0Var.a();
        z90 a3 = y90Var.a();
        xf4 xf4Var2 = xdaVar.b.b;
        ka0 ka0Var = a3.k;
        if (ka0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = ka0Var.b;
        try {
            n03.g.getClass();
            n03.g(xf4Var2.b(str22, "report"), l03.a.m(a3));
            File b3 = xf4Var2.b(str22, "start-time");
            long j = ka0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), n03.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = c50.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((p03) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new cz2(this, str, b));
    }

    public final boolean d(n39 n39Var) {
        f17.r();
        o03 o03Var = this.n;
        boolean z = o03Var != null && o03Var.e.get();
        qci qciVar = qci.d;
        if (z) {
            qciVar.j("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        qciVar.h("Finalizing previously open sessions.");
        try {
            a(true, n39Var, true);
            qciVar.h("Closed all previously open sessions.");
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
        int e = rn2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = fz2.class.getClassLoader();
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
        for (File file : xf4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new ez2(this, parseLong));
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
                    ((gk4) this.d.e).V("com.crashlytics.version-control-info", f);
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
        xf4 xf4Var = this.m.b.b;
        if (xf4.e(((File) xf4Var.e).listFiles()).isEmpty() && xf4.e(((File) xf4Var.f).listFiles()).isEmpty() && xf4.e(((File) xf4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        qci qciVar = qci.d;
        qciVar.h("Crash reports are available to be sent.");
        b73 b73Var = this.b;
        if (b73Var.a()) {
            qciVar.g("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            qciVar.g("Automatic data collection is disabled.");
            qciVar.h("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (b73Var.c) {
                task2 = b73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new hsi((byte) 16));
            qciVar.g("Waiting for send/deleteUnsentReports to be called.");
            c = do6.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((p03) this.e.b, new uh2(this, task, (byte) 22));
    }
}
