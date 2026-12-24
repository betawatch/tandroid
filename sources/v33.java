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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class v33 {
    public static final q33 r = new q33((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final ub3 b;
    public final ab7 c;
    public final am4 d;
    public final bb7 e;
    public final ky5 f;
    public final am4 g;
    public final et h;
    public final bm2 i;
    public final y33 j;
    public final nl k;
    public final r33 l;
    public final bta m;
    public f53 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public v33(Context context, ky5 ky5Var, ub3 ub3Var, am4 am4Var, ab7 ab7Var, et etVar, am4 am4Var2, bm2 bm2Var, bta btaVar, y33 y33Var, nl nlVar, r33 r33Var, bb7 bb7Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ky5Var;
        this.b = ub3Var;
        this.g = am4Var;
        this.c = ab7Var;
        this.h = etVar;
        this.d = am4Var2;
        this.i = bm2Var;
        this.j = y33Var;
        this.k = nlVar;
        this.l = r33Var;
        this.m = btaVar;
        this.e = bb7Var;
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
    public final void a(boolean z, lf1 lf1Var, boolean z2) {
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
        bb7.q();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && lf1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    am4 am4Var = this.g;
                    bm2 bm2Var = new bm2(am4Var);
                    bm2Var.c = bm2.f;
                    if (str3 != null) {
                        bm2Var.c = new ki9(am4Var.b(str3, "userlog"));
                    }
                    am4 am4Var2 = this.g;
                    bb7 bb7Var = this.e;
                    mt7 mt7Var = new mt7(am4Var2);
                    i = 8;
                    am4 am4Var3 = new am4(str3, am4Var2, bb7Var);
                    b = 4;
                    ((wa6) ((AtomicMarkableReference) ((vq4) am4Var3.d).b).getReference()).d(mt7Var.c(str3, false));
                    ((wa6) ((AtomicMarkableReference) ((vq4) am4Var3.e).b).getReference()).d(mt7Var.c(str3, true));
                    ((AtomicMarkableReference) am4Var3.h).set(mt7Var.d(str3), false);
                    m97 m97Var = (m97) am4Var3.f;
                    File b2 = am4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        mt7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = mt7.b(bs2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    bs2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    mt7.f(b2);
                                    bs2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (m97Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                bs2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            bs2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (m97Var) {
                        m97Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            m97Var.a.addAll(list2.subList(0, 128));
                        } else {
                            m97Var.a.addAll(list2);
                        }
                    }
                    bta btaVar = this.m;
                    ApplicationExitInfo e3 = btaVar.e(str3, historicalProcessExitReasons, new zi((byte) 6));
                    if (e3 == null) {
                        String i4 = y50.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        b53 b53Var = btaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = bta.c(traceInputStream);
                            ya0 ya0Var = new ya0();
                            ya0Var.d = e3.getImportance();
                            ya0Var.j = (byte) (ya0Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                uod.j("Null processName");
                                return;
                            }
                            ya0Var.b = processName;
                            ya0Var.c = e3.getReason();
                            ya0Var.j = (byte) (ya0Var.j | 2);
                            ya0Var.g = e3.getTimestamp();
                            ya0Var.j = (byte) (ya0Var.j | 32);
                            ya0Var.a = e3.getPid();
                            ya0Var.j = (byte) (ya0Var.j | 1);
                            ya0Var.e = e3.getPss();
                            ya0Var.j = (byte) (ya0Var.j | 8);
                            ya0Var.f = e3.getRss();
                            ya0Var.j = (byte) (ya0Var.j | 16);
                            ya0Var.h = str2;
                            za0 a = ya0Var.a();
                            int i5 = b53Var.a.getResources().getConfiguration().orientation;
                            mb0 mb0Var = new mb0();
                            mb0Var.c = "anr";
                            long j = a.g;
                            mb0Var.b = j;
                            mb0Var.a = (byte) (mb0Var.a | 1);
                            et etVar = b53Var.c;
                            if (!b53Var.e.c().b.c || etVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = etVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    e41 e41Var = (e41) obj;
                                    String str5 = e41Var.a;
                                    if (str5 == null) {
                                        uod.j("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = e41Var.b;
                                    if (str6 == null) {
                                        uod.j("Null arch");
                                        return;
                                    }
                                    String str7 = e41Var.c;
                                    if (str7 == null) {
                                        uod.j("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new ab0(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            ya0 ya0Var2 = new ya0();
                            ya0Var2.d = a.d;
                            byte b3 = (byte) (ya0Var2.j | 4);
                            ya0Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                uod.j("Null processName");
                                return;
                            }
                            ya0Var2.b = str8;
                            ya0Var2.c = a.c;
                            ya0Var2.g = j;
                            ya0Var2.a = a.a;
                            ya0Var2.e = a.e;
                            ya0Var2.f = a.f;
                            ya0Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            ya0Var2.h = a.h;
                            ya0Var2.i = list3;
                            za0 a2 = ya0Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            lq5 lq5Var = new lq5();
                            lq5Var.e = str9;
                            lq5Var.a = i10;
                            byte b4 = (byte) (lq5Var.d | 1);
                            lq5Var.b = i9;
                            lq5Var.c = false;
                            lq5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            xb0 a3 = lq5Var.a();
                            tb0 e5 = b53.e();
                            List a4 = b53Var.a();
                            if (a4 == null) {
                                uod.j("Null binaries");
                                return;
                            }
                            mb0Var.d = new pb0(new qb0(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            mb0Var.e = b53Var.b(i2);
                            nb0 a5 = mb0Var.a();
                            String i11 = y50.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            btaVar.b.e(bta.b(bta.a(a5, bm2Var, am4Var3, Collections.EMPTY_MAP), am4Var3), str3, true);
                        }
                        str2 = null;
                        ya0 ya0Var3 = new ya0();
                        ya0Var3.d = e3.getImportance();
                        ya0Var3.j = (byte) (ya0Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = y50.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String m = dg9.m(i3, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", m, null);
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
            String i13 = y50.i("Finalizing native report for session ", str3);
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
            am4 am4Var4 = this.g;
            q33 q33Var = new q33((byte) 2);
            File file = new File((File) am4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(am4.e(file.listFiles(q33Var))).map(new m20(b)).filter(new zi((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final bta btaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: ata
                @Override // java.util.function.Supplier
                public final Object get() {
                    return bta.this.e(str3, historicalProcessExitReasons2, new zi((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new s33(btaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        bta btaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        e53 e53Var = btaVar3.b;
        am4 am4Var5 = e53Var.b;
        am4Var5.a(".com.google.firebase.crashlytics");
        am4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) am4Var5.a).isEmpty()) {
            am4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) am4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: zl4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    am4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = e53Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = y50.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                am4.d(new File((File) am4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = y50.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            c53 c53Var = e53.g;
            q33 q33Var2 = e53.i;
            File file3 = new File((File) am4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = am4.e(file3.listFiles(q33Var2));
            if (e6.isEmpty()) {
                String m2 = yz6.m("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", m2, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = e53.f(file4);
                        c53Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                nb0 d2 = c53.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(e53Var.a(str12, d2));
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
                    String d3 = new mt7(am4Var5).d(str12);
                    String a6 = e53Var.d.a(str12);
                    File b5 = am4Var5.b(str12, "report");
                    try {
                        String f2 = e53.f(b5);
                        c53Var.getClass();
                        wa0 j2 = c53.j(f2);
                        va0 a7 = j2.a();
                        hb0 hb0Var = j2.k;
                        if (hb0Var != null) {
                            gb0 a8 = hb0Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new hc0(d3);
                            }
                            a7.j = a8.a();
                        }
                        wa0 a9 = a7.a();
                        va0 a10 = a9.a();
                        a10.g = a6;
                        hb0 hb0Var2 = a9.k;
                        if (hb0Var2 != null) {
                            gb0 a11 = hb0Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        wa0 a12 = a10.a();
                        hb0 hb0Var3 = a12.k;
                        if (hb0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        va0 a13 = a12.a();
                        gb0 a14 = hb0Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        wa0 a15 = a13.a();
                        hb0 hb0Var4 = a15.k;
                        if (hb0Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            e53.g(z5 ? new File((File) am4Var5.f, hb0Var4.b) : new File((File) am4Var5.e, hb0Var4.b), c53.a.H0(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            am4.d(new File((File) am4Var5.d, str12));
            z3 = false;
        }
        z50 z50Var = e53Var.c.c().a;
        ArrayList c = e53Var.c();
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
        String i2 = y50.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        ky5 ky5Var = this.f;
        et etVar = this.h;
        jd0 jd0Var = new jd0(ky5Var.c, etVar.f, etVar.g, ky5Var.c().a, ax2.h(etVar.d != null ? 4 : 1), etVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        ld0 ld0Var = new ld0(bs2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        zr2 zr2Var = zr2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            zr2 zr2Var2 = (zr2) zr2.b.get(str8.toLowerCase(locale));
            if (zr2Var2 != null) {
                zr2Var = zr2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = zr2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = bs2.a(context);
        boolean h = bs2.h();
        int d = bs2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new id0(jd0Var, ld0Var, new kd0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            am4 am4Var = this.d;
            synchronized (((String) am4Var.a)) {
                am4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((g53) ((bb7) am4Var.c).c).a(new bbb(am4Var, str, ((wa6) ((AtomicMarkableReference) ((vq4) am4Var.d).b).getReference()).a(), ((m97) am4Var.f).i(), (byte) 24));
            }
        }
        bm2 bm2Var = this.i;
        ((uk4) bm2Var.c).b();
        bm2Var.c = bm2.f;
        if (str != null) {
            bm2Var.c = new ki9(((am4) bm2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        bta btaVar = this.m;
        b53 b53Var = btaVar.a;
        Charset charset = a53.a;
        va0 va0Var = new va0();
        va0Var.a = "20.1.1";
        et etVar2 = b53Var.c;
        String str12 = etVar2.a;
        if (str12 == null) {
            uod.j("Null gmpAppId");
            return;
        }
        va0Var.b = str12;
        ky5 ky5Var2 = b53Var.b;
        String str13 = ky5Var2.c().a;
        if (str13 == null) {
            uod.j("Null installationUuid");
            return;
        }
        va0Var.d = str13;
        va0Var.e = ky5Var2.c().b;
        va0Var.f = ky5Var2.c().c;
        String str14 = etVar2.f;
        if (str14 == null) {
            uod.j("Null buildVersion");
            return;
        }
        va0Var.h = str14;
        String str15 = etVar2.g;
        if (str15 == null) {
            uod.j("Null displayVersion");
            return;
        }
        va0Var.i = str15;
        va0Var.c = i;
        va0Var.m = (byte) (va0Var.m | 1);
        gb0 gb0Var = new gb0();
        gb0Var.f = false;
        byte b = (byte) (gb0Var.m | 2);
        gb0Var.d = currentTimeMillis;
        gb0Var.m = (byte) (b | 1);
        if (str == null) {
            uod.j("Null identifier");
            return;
        }
        gb0Var.b = str;
        String str16 = b53.g;
        if (str16 == null) {
            uod.j("Null generator");
            return;
        }
        gb0Var.a = str16;
        String str17 = ky5Var2.c;
        if (str17 == null) {
            uod.j("Null identifier");
            return;
        }
        ab7 ab7Var = etVar2.h;
        String str18 = ky5Var2.c().a;
        z53 z53Var = (z53) ab7Var.c;
        if (z53Var == null) {
            z53Var = new z53(ab7Var);
            ab7Var.c = z53Var;
        }
        z53 z53Var2 = z53Var;
        String str19 = z53Var.b;
        if (z53Var2 == null) {
            z53Var2 = new z53(ab7Var);
            ab7Var.c = z53Var2;
        }
        gb0Var.g = new ib0(str17, str14, str15, str18, str19, z53Var2.c);
        fc0 fc0Var = new fc0();
        fc0Var.a = 3;
        fc0Var.e = (byte) (fc0Var.e | 1);
        if (str6 == null) {
            uod.j("Null version");
            return;
        }
        fc0Var.b = str6;
        if (str2 == null) {
            uod.j("Null buildVersion");
            return;
        }
        fc0Var.c = str2;
        fc0Var.d = bs2.i();
        fc0Var.e = (byte) (fc0Var.e | 2);
        gb0Var.i = fc0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) b53.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = bs2.a(b53Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = bs2.h();
        int d2 = bs2.d();
        kb0 kb0Var = new kb0();
        kb0Var.a = i3;
        byte b2 = (byte) (kb0Var.j | 1);
        kb0Var.j = b2;
        if (str5 == null) {
            uod.j("Null model");
            return;
        }
        kb0Var.b = str5;
        kb0Var.c = availableProcessors2;
        kb0Var.d = a2;
        kb0Var.e = blockCount2;
        kb0Var.f = h2;
        kb0Var.g = d2;
        kb0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            uod.j("Null manufacturer");
            return;
        }
        kb0Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            uod.j("Null modelClass");
            return;
        }
        kb0Var.i = str21;
        gb0Var.j = kb0Var.a();
        gb0Var.l = 3;
        gb0Var.m = (byte) (gb0Var.m | 4);
        va0Var.j = gb0Var.a();
        wa0 a3 = va0Var.a();
        am4 am4Var2 = btaVar.b.b;
        hb0 hb0Var = a3.k;
        if (hb0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = hb0Var.b;
        try {
            e53.g.getClass();
            e53.g(am4Var2.b(str22, "report"), c53.a.H0(a3));
            File b3 = am4Var2.b(str22, "start-time");
            long j = hb0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), e53.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = y50.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((g53) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new s33(this, str, b));
    }

    public final boolean d(lf1 lf1Var) {
        bb7.q();
        f53 f53Var = this.n;
        boolean z = f53Var != null && f53Var.e.get();
        vrf vrfVar = vrf.d;
        if (z) {
            vrfVar.z4("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        vrfVar.w4("Finalizing previously open sessions.");
        try {
            a(true, lf1Var, true);
            vrfVar.w4("Closed all previously open sessions.");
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
        int e = bs2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = v33.class.getClassLoader();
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
        for (File file : am4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new u33(this, parseLong));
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
                    ((vq4) this.d.e).E("com.crashlytics.version-control-info", f);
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
        am4 am4Var = this.m.b.b;
        if (am4.e(((File) am4Var.e).listFiles()).isEmpty() && am4.e(((File) am4Var.f).listFiles()).isEmpty() && am4.e(((File) am4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        vrf vrfVar = vrf.d;
        vrfVar.w4("Crash reports are available to be sent.");
        ub3 ub3Var = this.b;
        if (ub3Var.a()) {
            vrfVar.F1("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            vrfVar.F1("Automatic data collection is disabled.");
            vrfVar.w4("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (ub3Var.c) {
                task2 = ub3Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new cyf((byte) 16));
            vrfVar.F1("Waiting for send/deleteUnsentReports to be called.");
            c = q46.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((g53) this.e.b, new bm2(this, task, (byte) 17));
    }
}
