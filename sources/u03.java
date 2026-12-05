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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class u03 {
    public static final p03 r = new p03((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final o83 b;
    public final y17 c;
    public final os2 d;
    public final z17 e;
    public final bq5 f;
    public final jg4 g;
    public final qr h;
    public final aj2 i;
    public final w03 j;
    public final ak k;
    public final q03 l;
    public final zga m;
    public d23 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public u03(Context context, bq5 bq5Var, o83 o83Var, jg4 jg4Var, y17 y17Var, qr qrVar, os2 os2Var, aj2 aj2Var, zga zgaVar, w03 w03Var, ak akVar, q03 q03Var, z17 z17Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = bq5Var;
        this.b = o83Var;
        this.g = jg4Var;
        this.c = y17Var;
        this.h = qrVar;
        this.d = os2Var;
        this.i = aj2Var;
        this.j = w03Var;
        this.k = akVar;
        this.l = q03Var;
        this.m = zgaVar;
        this.e = z17Var;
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
    public final void a(boolean z, hd1 hd1Var, boolean z2) {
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
        z17.y();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && hd1Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    jg4 jg4Var = this.g;
                    aj2 aj2Var = new aj2(jg4Var);
                    aj2Var.c = aj2.f;
                    if (str3 != null) {
                        aj2Var.c = new i79(jg4Var.b(str3, "userlog"));
                    }
                    jg4 jg4Var2 = this.g;
                    z17 z17Var = this.e;
                    hk7 hk7Var = new hk7(jg4Var2);
                    i = 8;
                    os2 os2Var = new os2(str3, jg4Var2, z17Var);
                    b = 4;
                    ((b26) ((AtomicMarkableReference) ((bl4) os2Var.d).b).getReference()).d(hk7Var.c(str3, false));
                    ((b26) ((AtomicMarkableReference) ((bl4) os2Var.e).b).getReference()).d(hk7Var.c(str3, true));
                    ((AtomicMarkableReference) os2Var.h).set(hk7Var.d(str3), false);
                    k07 k07Var = (k07) os2Var.f;
                    File b2 = jg4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        hk7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = hk7.b(zo2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    zo2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    hk7.f(b2);
                                    zo2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (k07Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                zo2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            zo2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (k07Var) {
                        k07Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            k07Var.a.addAll(list2.subList(0, 128));
                        } else {
                            k07Var.a.addAll(list2);
                        }
                    }
                    zga zgaVar = this.m;
                    ApplicationExitInfo e3 = zgaVar.e(str3, historicalProcessExitReasons, new mh((byte) 6));
                    if (e3 == null) {
                        String i4 = a10.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        z13 z13Var = zgaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = zga.c(traceInputStream);
                            c90 c90Var = new c90();
                            c90Var.d = e3.getImportance();
                            c90Var.j = (byte) (c90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                b8d.i("Null processName");
                                return;
                            }
                            c90Var.b = processName;
                            c90Var.c = e3.getReason();
                            c90Var.j = (byte) (c90Var.j | 2);
                            c90Var.g = e3.getTimestamp();
                            c90Var.j = (byte) (c90Var.j | 32);
                            c90Var.a = e3.getPid();
                            c90Var.j = (byte) (c90Var.j | 1);
                            c90Var.e = e3.getPss();
                            c90Var.j = (byte) (c90Var.j | 8);
                            c90Var.f = e3.getRss();
                            c90Var.j = (byte) (c90Var.j | 16);
                            c90Var.h = str2;
                            d90 a = c90Var.a();
                            int i5 = z13Var.a.getResources().getConfiguration().orientation;
                            q90 q90Var = new q90();
                            q90Var.b = "anr";
                            long j = a.g;
                            q90Var.a = j;
                            q90Var.g = (byte) (q90Var.g | 1);
                            qr qrVar = z13Var.c;
                            if (!z13Var.e.c().b.c || qrVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = qrVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    c21 c21Var = (c21) obj;
                                    String str5 = c21Var.a;
                                    if (str5 == null) {
                                        b8d.i("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = c21Var.b;
                                    if (str6 == null) {
                                        b8d.i("Null arch");
                                        return;
                                    }
                                    String str7 = c21Var.c;
                                    if (str7 == null) {
                                        b8d.i("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new e90(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            c90 c90Var2 = new c90();
                            c90Var2.d = a.d;
                            byte b3 = (byte) (c90Var2.j | 4);
                            c90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                b8d.i("Null processName");
                                return;
                            }
                            c90Var2.b = str8;
                            c90Var2.c = a.c;
                            c90Var2.g = j;
                            c90Var2.a = a.a;
                            c90Var2.e = a.e;
                            c90Var2.f = a.f;
                            c90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            c90Var2.h = a.h;
                            c90Var2.i = list3;
                            d90 a2 = c90Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            di5 di5Var = new di5();
                            di5Var.e = str9;
                            di5Var.a = i10;
                            byte b4 = (byte) (di5Var.d | 1);
                            di5Var.b = i9;
                            di5Var.c = false;
                            di5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            ba0 a3 = di5Var.a();
                            x90 e5 = z13.e();
                            List a4 = z13Var.a();
                            if (a4 == null) {
                                b8d.i("Null binaries");
                                return;
                            }
                            q90Var.c = new t90(new u90(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            q90Var.d = z13Var.b(i2);
                            r90 a5 = q90Var.a();
                            String i11 = a10.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            zgaVar.b.e(zga.b(zga.a(a5, aj2Var, os2Var, Collections.EMPTY_MAP), os2Var), str3, true);
                        }
                        str2 = null;
                        c90 c90Var3 = new c90();
                        c90Var3.d = e3.getImportance();
                        c90Var3.j = (byte) (c90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = a10.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String j2 = io9.j(i3, "ANR feature enabled, but device is API ");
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
            String i13 = a10.i("Finalizing native report for session ", str3);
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
            jg4 jg4Var3 = this.g;
            p03 p03Var = new p03((byte) 2);
            File file = new File((File) jg4Var3.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(jg4.g(file.listFiles(p03Var))).map(new x00(b)).filter(new mh((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final zga zgaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: yga
                @Override // java.util.function.Supplier
                public final Object get() {
                    return zga.this.e(str3, historicalProcessExitReasons2, new mh((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new r03(zgaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        zga zgaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        c23 c23Var = zgaVar3.b;
        jg4 jg4Var4 = c23Var.b;
        jg4Var4.a(".com.google.firebase.crashlytics");
        jg4Var4.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) jg4Var4.a).isEmpty()) {
            jg4Var4.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) jg4Var4.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: ig4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    jg4Var4.a(list[r10]);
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
                String i15 = a10.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                jg4.f(new File((File) jg4Var4.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = a10.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            a23 a23Var = c23.g;
            p03 p03Var2 = c23.i;
            File file3 = new File((File) jg4Var4.d, str12);
            file3.mkdirs();
            List<File> g = jg4.g(file3.listFiles(p03Var2));
            if (g.isEmpty()) {
                String o = wx6.o("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", o, null);
                }
            } else {
                Collections.sort(g);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : g) {
                    try {
                        String f = c23.f(file4);
                        a23Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                r90 d2 = a23.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(c23Var.a(str12, d2));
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
                    String d3 = new hk7(jg4Var4).d(str12);
                    String a6 = c23Var.d.a(str12);
                    File b5 = jg4Var4.b(str12, "report");
                    try {
                        String f2 = c23.f(b5);
                        a23Var.getClass();
                        a90 j3 = a23.j(f2);
                        z80 a7 = j3.a();
                        l90 l90Var = j3.k;
                        if (l90Var != null) {
                            k90 a8 = l90Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new la0(d3);
                            }
                            a7.j = a8.a();
                        }
                        a90 a9 = a7.a();
                        z80 a10 = a9.a();
                        a10.g = a6;
                        l90 l90Var2 = a9.k;
                        if (l90Var2 != null) {
                            k90 a11 = l90Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        a90 a12 = a10.a();
                        l90 l90Var3 = a12.k;
                        if (l90Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        z80 a13 = a12.a();
                        k90 a14 = l90Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        a90 a15 = a13.a();
                        l90 l90Var4 = a15.k;
                        if (l90Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            c23.g(z5 ? new File((File) jg4Var4.f, l90Var4.b) : new File((File) jg4Var4.e, l90Var4.b), a23.a.i(a15));
                        }
                    } catch (IOException e8) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e8);
                    }
                }
            }
            jg4.f(new File((File) jg4Var4.d, str12));
            z3 = false;
        }
        e40 e40Var = c23Var.c.c().a;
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
        String i2 = a10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        bq5 bq5Var = this.f;
        qr qrVar = this.h;
        nb0 nb0Var = new nb0(bq5Var.c, qrVar.f, qrVar.g, bq5Var.c().a, zt2.g(qrVar.d != null ? 4 : 1), qrVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        pb0 pb0Var = new pb0(zo2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        xo2 xo2Var = xo2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            xo2 xo2Var2 = (xo2) xo2.b.get(str8.toLowerCase(locale));
            if (xo2Var2 != null) {
                xo2Var = xo2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = xo2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = zo2.a(context);
        boolean h = zo2.h();
        int d = zo2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new mb0(nb0Var, pb0Var, new ob0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            os2 os2Var = this.d;
            synchronized (((String) os2Var.c)) {
                os2Var.c = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((e23) ((z17) os2Var.b).c).a(new qza((Object) os2Var, (Object) str, (Object) ((b26) ((AtomicMarkableReference) ((bl4) os2Var.d).b).getReference()).a(), (Object) ((k07) os2Var.f).i(), (byte) 22));
            }
        }
        aj2 aj2Var = this.i;
        ((ff4) aj2Var.c).a();
        aj2Var.c = aj2.f;
        if (str != null) {
            aj2Var.c = new i79(((jg4) aj2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        zga zgaVar = this.m;
        z13 z13Var = zgaVar.a;
        Charset charset = y13.a;
        z80 z80Var = new z80();
        z80Var.a = "20.1.1";
        qr qrVar2 = z13Var.c;
        String str12 = qrVar2.a;
        if (str12 == null) {
            b8d.i("Null gmpAppId");
            return;
        }
        z80Var.b = str12;
        bq5 bq5Var2 = z13Var.b;
        String str13 = bq5Var2.c().a;
        if (str13 == null) {
            b8d.i("Null installationUuid");
            return;
        }
        z80Var.d = str13;
        z80Var.e = bq5Var2.c().b;
        z80Var.f = bq5Var2.c().c;
        String str14 = qrVar2.f;
        if (str14 == null) {
            b8d.i("Null buildVersion");
            return;
        }
        z80Var.h = str14;
        String str15 = qrVar2.g;
        if (str15 == null) {
            b8d.i("Null displayVersion");
            return;
        }
        z80Var.i = str15;
        z80Var.c = i;
        z80Var.m = (byte) (z80Var.m | 1);
        k90 k90Var = new k90();
        k90Var.f = false;
        byte b = (byte) (k90Var.m | 2);
        k90Var.d = currentTimeMillis;
        k90Var.m = (byte) (b | 1);
        if (str == null) {
            b8d.i("Null identifier");
            return;
        }
        k90Var.b = str;
        String str16 = z13.g;
        if (str16 == null) {
            b8d.i("Null generator");
            return;
        }
        k90Var.a = str16;
        String str17 = bq5Var2.c;
        if (str17 == null) {
            b8d.i("Null identifier");
            return;
        }
        aj2 aj2Var2 = qrVar2.h;
        String str18 = bq5Var2.c().a;
        j5 j5Var = (j5) aj2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(aj2Var2);
            aj2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.a;
        if (j5Var2 == null) {
            j5Var2 = new j5(aj2Var2);
            aj2Var2.c = j5Var2;
        }
        k90Var.g = new m90(str17, str14, str15, str18, str19, j5Var2.b);
        ja0 ja0Var = new ja0();
        ja0Var.a = 3;
        ja0Var.e = (byte) (ja0Var.e | 1);
        if (str6 == null) {
            b8d.i("Null version");
            return;
        }
        ja0Var.b = str6;
        if (str2 == null) {
            b8d.i("Null buildVersion");
            return;
        }
        ja0Var.c = str2;
        ja0Var.d = zo2.i();
        ja0Var.e = (byte) (ja0Var.e | 2);
        k90Var.i = ja0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) z13.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = zo2.a(z13Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = zo2.h();
        int d2 = zo2.d();
        o90 o90Var = new o90();
        o90Var.a = i3;
        byte b2 = (byte) (o90Var.j | 1);
        o90Var.j = b2;
        if (str5 == null) {
            b8d.i("Null model");
            return;
        }
        o90Var.b = str5;
        o90Var.c = availableProcessors2;
        o90Var.d = a2;
        o90Var.e = blockCount2;
        o90Var.f = h2;
        o90Var.g = d2;
        o90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            b8d.i("Null manufacturer");
            return;
        }
        o90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            b8d.i("Null modelClass");
            return;
        }
        o90Var.i = str21;
        k90Var.j = o90Var.a();
        k90Var.l = 3;
        k90Var.m = (byte) (k90Var.m | 4);
        z80Var.j = k90Var.a();
        a90 a3 = z80Var.a();
        jg4 jg4Var = zgaVar.b.b;
        l90 l90Var = a3.k;
        if (l90Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = l90Var.b;
        try {
            c23.g.getClass();
            c23.g(jg4Var.b(str22, "report"), a23.a.i(a3));
            File b3 = jg4Var.b(str22, "start-time");
            long j = l90Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), c23.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = a10.i("Could not persist report for session ", str22);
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

    public final boolean d(hd1 hd1Var) {
        z17.y();
        d23 d23Var = this.n;
        boolean z = d23Var != null && d23Var.e.get();
        aje ajeVar = aje.b;
        if (z) {
            ajeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        ajeVar.k("Finalizing previously open sessions.");
        try {
            a(true, hd1Var, true);
            ajeVar.k("Closed all previously open sessions.");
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
        int e = zo2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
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
        for (File file : jg4.g(((File) this.g.c).listFiles(r))) {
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
                    ((bl4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        jg4 jg4Var = this.m.b.b;
        if (jg4.g(((File) jg4Var.e).listFiles()).isEmpty() && jg4.g(((File) jg4Var.f).listFiles()).isEmpty() && jg4.g(((File) jg4Var.h).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        aje ajeVar = aje.b;
        ajeVar.k("Crash reports are available to be sent.");
        o83 o83Var = this.b;
        if (o83Var.a()) {
            ajeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            ajeVar.h("Automatic data collection is disabled.");
            ajeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (o83Var.c) {
                task2 = o83Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new il7((byte) 16));
            ajeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = yv5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((e23) this.e.b, new aj2(this, task, false, (byte) 18));
    }
}
