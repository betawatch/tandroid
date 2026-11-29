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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class d03 {
    public static final yz2 r = new yz2((byte) 1);
    public static final Charset s = Charset.forName("UTF-8");
    public final Context a;
    public final x73 b;
    public final nz6 c;
    public final je4 d;
    public final oz6 e;
    public final sn5 f;
    public final je4 g;
    public final ds h;
    public final si2 i;
    public final f03 j;
    public final sk k;
    public final zz2 l;
    public final yca m;
    public m13 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();

    public d03(Context context, sn5 sn5Var, x73 x73Var, je4 je4Var, nz6 nz6Var, ds dsVar, je4 je4Var2, si2 si2Var, yca ycaVar, f03 f03Var, sk skVar, zz2 zz2Var, oz6 oz6Var) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = sn5Var;
        this.b = x73Var;
        this.g = je4Var;
        this.c = nz6Var;
        this.h = dsVar;
        this.d = je4Var2;
        this.i = si2Var;
        this.j = f03Var;
        this.k = skVar;
        this.l = zz2Var;
        this.m = ycaVar;
        this.e = oz6Var;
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
    public final void a(boolean z, d19 d19Var, boolean z2) {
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
        oz6.w();
        ArrayList arrayList2 = new ArrayList(this.m.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str3 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && d19Var.c().b.b) {
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    je4 je4Var = this.g;
                    si2 si2Var = new si2(je4Var);
                    si2Var.c = si2.f;
                    if (str3 != null) {
                        si2Var.c = new f39(je4Var.b(str3, "userlog"));
                    }
                    je4 je4Var2 = this.g;
                    oz6 oz6Var = this.e;
                    uh7 uh7Var = new uh7(je4Var2);
                    i = 8;
                    je4 je4Var3 = new je4(str3, je4Var2, oz6Var);
                    b = 4;
                    ((rz5) ((AtomicMarkableReference) ((bj4) je4Var3.d).b).getReference()).d(uh7Var.c(str3, false));
                    ((rz5) ((AtomicMarkableReference) ((bj4) je4Var3.e).b).getReference()).d(uh7Var.c(str3, true));
                    ((AtomicMarkableReference) je4Var3.g).set(uh7Var.d(str3), false);
                    rd9 rd9Var = (rd9) je4Var3.f;
                    File b2 = je4Var2.b(str3, "rollouts-state");
                    if (!b2.exists() || b2.length() == 0) {
                        uh7.g(b2, "The file has a length of zero for session: " + str3);
                        list2 = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(b2);
                            try {
                                try {
                                    list2 = uh7.b(po2.l(fileInputStream2));
                                    String str4 = "Loaded rollouts state:\n" + list2 + "\nfor session " + str3;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str4, null);
                                    }
                                    po2.b(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    uh7.f(b2);
                                    po2.b(fileInputStream2, "Failed to close rollouts state file.");
                                    list2 = Collections.EMPTY_LIST;
                                    synchronized (rd9Var) {
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                                po2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = null;
                            po2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (rd9Var) {
                        rd9Var.a.clear();
                        if (list2.size() > 128) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: 128", null);
                            rd9Var.a.addAll(list2.subList(0, 128));
                        } else {
                            rd9Var.a.addAll(list2);
                        }
                    }
                    yca ycaVar = this.m;
                    ApplicationExitInfo e3 = ycaVar.e(str3, historicalProcessExitReasons, new ei((byte) 6));
                    if (e3 == null) {
                        String i4 = b10.i("No relevant ApplicationExitInfo occurred during session: ", str3);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", i4, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        i13 i13Var = ycaVar.a;
                        try {
                            traceInputStream = e3.getTraceInputStream();
                        } catch (IOException e4) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + e3.toString() + " Error: " + e4, null);
                        }
                        if (traceInputStream != null) {
                            str2 = yca.c(traceInputStream);
                            e90 e90Var = new e90();
                            e90Var.d = e3.getImportance();
                            e90Var.j = (byte) (e90Var.j | 4);
                            processName = e3.getProcessName();
                            if (processName != null) {
                                w3d.j("Null processName");
                                return;
                            }
                            e90Var.b = processName;
                            e90Var.c = e3.getReason();
                            e90Var.j = (byte) (e90Var.j | 2);
                            e90Var.g = e3.getTimestamp();
                            e90Var.j = (byte) (e90Var.j | 32);
                            e90Var.a = e3.getPid();
                            e90Var.j = (byte) (e90Var.j | 1);
                            e90Var.e = e3.getPss();
                            e90Var.j = (byte) (e90Var.j | 8);
                            e90Var.f = e3.getRss();
                            e90Var.j = (byte) (e90Var.j | 16);
                            e90Var.h = str2;
                            f90 a = e90Var.a();
                            int i5 = i13Var.a.getResources().getConfiguration().orientation;
                            s90 s90Var = new s90();
                            s90Var.b = "anr";
                            long j = a.g;
                            s90Var.a = j;
                            s90Var.g = (byte) (s90Var.g | 1);
                            ds dsVar = i13Var.c;
                            if (!i13Var.e.c().b.c || dsVar.c.size() <= 0) {
                                arrayList = arrayList2;
                                i2 = i5;
                                list3 = null;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = dsVar.c;
                                int size = arrayList4.size();
                                i2 = i5;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj = arrayList4.get(i6);
                                    int i7 = i6 + 1;
                                    int i8 = size;
                                    d21 d21Var = (d21) obj;
                                    String str5 = d21Var.a;
                                    if (str5 == null) {
                                        w3d.j("Null libraryName");
                                        return;
                                    }
                                    ArrayList arrayList5 = arrayList4;
                                    String str6 = d21Var.b;
                                    if (str6 == null) {
                                        w3d.j("Null arch");
                                        return;
                                    }
                                    String str7 = d21Var.c;
                                    if (str7 == null) {
                                        w3d.j("Null buildId");
                                        return;
                                    }
                                    arrayList3.add(new g90(str6, str5, str7));
                                    size = i8;
                                    i6 = i7;
                                    arrayList4 = arrayList5;
                                    arrayList2 = arrayList2;
                                }
                                arrayList = arrayList2;
                                list3 = DesugarCollections.unmodifiableList(arrayList3);
                            }
                            e90 e90Var2 = new e90();
                            e90Var2.d = a.d;
                            byte b3 = (byte) (e90Var2.j | 4);
                            e90Var2.j = b3;
                            String str8 = a.b;
                            if (str8 == null) {
                                w3d.j("Null processName");
                                return;
                            }
                            e90Var2.b = str8;
                            e90Var2.c = a.c;
                            e90Var2.g = j;
                            e90Var2.a = a.a;
                            e90Var2.e = a.e;
                            e90Var2.f = a.f;
                            e90Var2.j = (byte) (((byte) (((byte) (((byte) (((byte) (b3 | 2)) | 32)) | 1)) | 8)) | 16);
                            e90Var2.h = a.h;
                            e90Var2.i = list3;
                            f90 a2 = e90Var2.a();
                            int i9 = a2.d;
                            Boolean valueOf = Boolean.valueOf(i9 != 100);
                            String str9 = a2.b;
                            int i10 = a2.a;
                            str9.getClass();
                            tf5 tf5Var = new tf5();
                            tf5Var.e = str9;
                            tf5Var.a = i10;
                            byte b4 = (byte) (tf5Var.d | 1);
                            tf5Var.b = i9;
                            tf5Var.c = false;
                            tf5Var.d = (byte) (((byte) (b4 | 2)) | 4);
                            da0 a3 = tf5Var.a();
                            z90 e5 = i13.e();
                            List a4 = i13Var.a();
                            if (a4 == null) {
                                w3d.j("Null binaries");
                                return;
                            }
                            s90Var.c = new v90(new w90(null, null, a2, null, e5, a4), null, null, valueOf, a3, null, i2);
                            s90Var.d = i13Var.b(i2);
                            t90 a5 = s90Var.a();
                            String i11 = b10.i("Persisting anr for session ", str3);
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", i11, null);
                            }
                            ycaVar.b.e(yca.b(yca.a(a5, si2Var, je4Var3, Collections.EMPTY_MAP), je4Var3), str3, true);
                        }
                        str2 = null;
                        e90 e90Var3 = new e90();
                        e90Var3.d = e3.getImportance();
                        e90Var3.j = (byte) (e90Var3.j | 4);
                        processName = e3.getProcessName();
                        if (processName != null) {
                        }
                    }
                } else {
                    arrayList = arrayList2;
                    i = 8;
                    b = 4;
                    String i12 = b10.i("No ApplicationExitInfo available. Session: ", str3);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", i12, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 8;
                b = 4;
                String k = mk9.k(i3, "ANR feature enabled, but device is API ");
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
            String i13 = b10.i("Finalizing native report for session ", str3);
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
            je4 je4Var4 = this.g;
            yz2 yz2Var = new yz2((byte) 2);
            File file = new File((File) je4Var4.d, str3);
            file.mkdirs();
            List list4 = (List) Collection.-EL.stream(je4.e(file.listFiles(yz2Var))).map(new x00(b)).filter(new ei((byte) 3)).collect(Collectors.toList());
            final List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final yca ycaVar2 = this.m;
            Collection.-EL.stream(list4).findFirst().or(new Supplier() { // from class: xca
                @Override // java.util.function.Supplier
                public final Object get() {
                    return yca.this.e(str3, historicalProcessExitReasons2, new ei((byte) 7)) != null ? Optional.of(7) : Optional.empty();
                }
            }).ifPresent(new a03(ycaVar2, str3, (byte) 3));
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.l.b(null);
            str = null;
        }
        yca ycaVar3 = this.m;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        l13 l13Var = ycaVar3.b;
        je4 je4Var5 = l13Var.b;
        je4Var5.a(".com.google.firebase.crashlytics");
        je4Var5.a(".com.google.firebase.crashlytics-ndk");
        if (!((String) je4Var5.a).isEmpty()) {
            je4Var5.a(".com.google.firebase.crashlytics.files.v1");
            final String str10 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) je4Var5.b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: ie4
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str11) {
                    return str11.startsWith(str10);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    je4Var5.a(list[r10]);
                }
            }
        }
        NavigableSet<String> d = l13Var.d();
        if (str != null) {
            d.remove(str);
        }
        int i14 = i;
        if (d.size() > i14) {
            while (d.size() > i14) {
                String str11 = (String) d.last();
                String i15 = b10.i("Removing session over cap: ", str11);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", i15, null);
                }
                je4.d(new File((File) je4Var5.d, str11));
                d.remove(str11);
            }
        }
        for (String str12 : d) {
            String i16 = b10.i("Finalizing report for session ", str12);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", i16, null);
            }
            j13 j13Var = l13.g;
            yz2 yz2Var2 = l13.i;
            File file3 = new File((File) je4Var5.d, str12);
            file3.mkdirs();
            List<File> e6 = je4.e(file3.listFiles(yz2Var2));
            if (e6.isEmpty()) {
                String y = te4.y("Session ", str12, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", y, null);
                }
            } else {
                Collections.sort(e6);
                ArrayList arrayList6 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : e6) {
                    try {
                        String f = l13.f(file4);
                        j13Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(f));
                            try {
                                t90 d2 = j13.d(jsonReader);
                                jsonReader.close();
                                arrayList6.add(l13Var.a(str12, d2));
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
                    String d3 = new uh7(je4Var5).d(str12);
                    String a6 = l13Var.d.a(str12);
                    File b5 = je4Var5.b(str12, "report");
                    try {
                        String f2 = l13.f(b5);
                        j13Var.getClass();
                        c90 j2 = j13.j(f2);
                        b90 a7 = j2.a();
                        n90 n90Var = j2.k;
                        if (n90Var != null) {
                            m90 a8 = n90Var.a();
                            a8.e = Long.valueOf(currentTimeMillis);
                            a8.f = z5;
                            a8.m = (byte) (a8.m | 2);
                            if (d3 != null) {
                                a8.h = new na0(d3);
                            }
                            a7.j = a8.a();
                        }
                        c90 a9 = a7.a();
                        b90 a10 = a9.a();
                        a10.g = a6;
                        n90 n90Var2 = a9.k;
                        if (n90Var2 != null) {
                            m90 a11 = n90Var2.a();
                            a11.c = a6;
                            a10.j = a11.a();
                        }
                        c90 a12 = a10.a();
                        n90 n90Var3 = a12.k;
                        if (n90Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        b90 a13 = a12.a();
                        m90 a14 = n90Var3.a();
                        a14.k = arrayList6;
                        a13.j = a14.a();
                        c90 a15 = a13.a();
                        n90 n90Var4 = a15.k;
                        if (n90Var4 != null) {
                            String str13 = "appQualitySessionId: " + a6;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str13, null);
                            }
                            l13.g(z5 ? new File((File) je4Var5.f, n90Var4.b) : new File((File) je4Var5.e, n90Var4.b), j13.a.P(a15));
                        }
                    } catch (IOException e9) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + b5, e9);
                    }
                }
            }
            je4.d(new File((File) je4Var5.d, str12));
            z3 = false;
        }
        g40 g40Var = l13Var.c.c().a;
        ArrayList c = l13Var.c();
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
        String i2 = b10.i("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", i2, null);
        }
        Locale locale = Locale.US;
        sn5 sn5Var = this.f;
        ds dsVar = this.h;
        pb0 pb0Var = new pb0(sn5Var.c, dsVar.f, dsVar.g, sn5Var.c().a, ht2.h(dsVar.d != null ? 4 : 1), dsVar.h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        rb0 rb0Var = new rb0(po2.i());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        no2 no2Var = no2.a;
        String str8 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str8)) {
            no2 no2Var2 = (no2) no2.b.get(str8.toLowerCase(locale));
            if (no2Var2 != null) {
                no2Var = no2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int ordinal = no2Var.ordinal();
        String str9 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a = po2.a(context);
        boolean h = po2.h();
        int d = po2.d();
        String str10 = Build.MANUFACTURER;
        String str11 = Build.PRODUCT;
        this.j.d(str, currentTimeMillis, new ob0(pb0Var, rb0Var, new qb0(ordinal, availableProcessors, d, a, blockCount, h)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
            str3 = str10;
            str4 = str11;
            str5 = str9;
            i = 4;
        } else {
            je4 je4Var = this.d;
            synchronized (((String) je4Var.a)) {
                je4Var.a = str;
                str4 = str11;
                str5 = str9;
                str2 = str7;
                str3 = str10;
                i = 4;
                ((n13) ((oz6) je4Var.c).c).a(new gwa((Object) je4Var, (Object) str, (Object) ((rz5) ((AtomicMarkableReference) ((bj4) je4Var.d).b).getReference()).a(), (Object) ((rd9) je4Var.f).g(), (byte) 21));
            }
        }
        si2 si2Var = this.i;
        ((gd4) si2Var.c).a();
        si2Var.c = si2.f;
        if (str != null) {
            si2Var.c = new f39(((je4) si2Var.b).b(str, "userlog"));
        }
        this.l.b(str);
        yca ycaVar = this.m;
        i13 i13Var = ycaVar.a;
        Charset charset = h13.a;
        b90 b90Var = new b90();
        b90Var.a = "20.1.1";
        ds dsVar2 = i13Var.c;
        String str12 = dsVar2.a;
        if (str12 == null) {
            w3d.j("Null gmpAppId");
            return;
        }
        b90Var.b = str12;
        sn5 sn5Var2 = i13Var.b;
        String str13 = sn5Var2.c().a;
        if (str13 == null) {
            w3d.j("Null installationUuid");
            return;
        }
        b90Var.d = str13;
        b90Var.e = sn5Var2.c().b;
        b90Var.f = sn5Var2.c().c;
        String str14 = dsVar2.f;
        if (str14 == null) {
            w3d.j("Null buildVersion");
            return;
        }
        b90Var.h = str14;
        String str15 = dsVar2.g;
        if (str15 == null) {
            w3d.j("Null displayVersion");
            return;
        }
        b90Var.i = str15;
        b90Var.c = i;
        b90Var.m = (byte) (b90Var.m | 1);
        m90 m90Var = new m90();
        m90Var.f = false;
        byte b = (byte) (m90Var.m | 2);
        m90Var.d = currentTimeMillis;
        m90Var.m = (byte) (b | 1);
        if (str == null) {
            w3d.j("Null identifier");
            return;
        }
        m90Var.b = str;
        String str16 = i13.g;
        if (str16 == null) {
            w3d.j("Null generator");
            return;
        }
        m90Var.a = str16;
        String str17 = sn5Var2.c;
        if (str17 == null) {
            w3d.j("Null identifier");
            return;
        }
        si2 si2Var2 = dsVar2.h;
        String str18 = sn5Var2.c().a;
        j5 j5Var = (j5) si2Var2.c;
        if (j5Var == null) {
            j5Var = new j5(si2Var2);
            si2Var2.c = j5Var;
        }
        j5 j5Var2 = j5Var;
        String str19 = j5Var.a;
        if (j5Var2 == null) {
            j5Var2 = new j5(si2Var2);
            si2Var2.c = j5Var2;
        }
        m90Var.g = new o90(str17, str14, str15, str18, str19, j5Var2.b);
        la0 la0Var = new la0();
        la0Var.a = 3;
        la0Var.e = (byte) (la0Var.e | 1);
        if (str6 == null) {
            w3d.j("Null version");
            return;
        }
        la0Var.b = str6;
        if (str2 == null) {
            w3d.j("Null buildVersion");
            return;
        }
        la0Var.c = str2;
        la0Var.d = po2.i();
        la0Var.e = (byte) (la0Var.e | 2);
        m90Var.i = la0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i3 = 7;
        if (!TextUtils.isEmpty(str8) && (num = (Integer) i13.f.get(str8.toLowerCase(locale))) != null) {
            i3 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a2 = po2.a(i13Var.a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean h2 = po2.h();
        int d2 = po2.d();
        q90 q90Var = new q90();
        q90Var.a = i3;
        byte b2 = (byte) (q90Var.j | 1);
        q90Var.j = b2;
        if (str5 == null) {
            w3d.j("Null model");
            return;
        }
        q90Var.b = str5;
        q90Var.c = availableProcessors2;
        q90Var.d = a2;
        q90Var.e = blockCount2;
        q90Var.f = h2;
        q90Var.g = d2;
        q90Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str20 = str3;
        if (str20 == null) {
            w3d.j("Null manufacturer");
            return;
        }
        q90Var.h = str20;
        String str21 = str4;
        if (str21 == null) {
            w3d.j("Null modelClass");
            return;
        }
        q90Var.i = str21;
        m90Var.j = q90Var.a();
        m90Var.l = 3;
        m90Var.m = (byte) (m90Var.m | 4);
        b90Var.j = m90Var.a();
        c90 a3 = b90Var.a();
        je4 je4Var2 = ycaVar.b.b;
        n90 n90Var = a3.k;
        if (n90Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str22 = n90Var.b;
        try {
            l13.g.getClass();
            l13.g(je4Var2.b(str22, "report"), j13.a.P(a3));
            File b3 = je4Var2.b(str22, "start-time");
            long j = n90Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b3), l13.e);
            try {
                outputStreamWriter.write("");
                b3.setLastModified(j * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException e) {
            String i4 = b10.i("Could not persist report for session ", str22);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", i4, e);
            }
        }
    }

    public final void c(String str) {
        ExecutorService executorService = ((n13) this.e.c).a;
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
        profilingManager.registerForAllProfilingResults(executorService, new a03(this, str, b));
    }

    public final boolean d(d19 d19Var) {
        oz6.w();
        m13 m13Var = this.n;
        boolean z = m13Var != null && m13Var.e.get();
        dee deeVar = dee.b;
        if (z) {
            deeVar.l("Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        deeVar.k("Finalizing previously open sessions.");
        try {
            a(true, d19Var, true);
            deeVar.k("Closed all previously open sessions.");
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
        int e = po2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = e == 0 ? null : context.getResources().getString(e);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(s), 0);
        }
        ClassLoader classLoader = d03.class.getClassLoader();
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
        for (File file : je4.e(((File) this.g.c).listFiles(r))) {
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
                    call = Tasks.call(new ScheduledThreadPoolExecutor(1), new c03(this, parseLong));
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
                    ((bj4) this.d.e).H("com.crashlytics.version-control-info", f);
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
        je4 je4Var = this.m.b.b;
        if (je4.e(((File) je4Var.e).listFiles()).isEmpty() && je4.e(((File) je4Var.f).listFiles()).isEmpty() && je4.e(((File) je4Var.g).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        dee deeVar = dee.b;
        deeVar.k("Crash reports are available to be sent.");
        x73 x73Var = this.b;
        if (x73Var.a()) {
            deeVar.h("Automatic data collection is enabled. Allowing upload.");
            taskCompletionSource.trySetResult(Boolean.FALSE);
            c = Tasks.forResult(Boolean.TRUE);
        } else {
            deeVar.h("Automatic data collection is disabled.");
            deeVar.k("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (x73Var.c) {
                task2 = x73Var.d.getTask();
            }
            Task onSuccessTask = task2.onSuccessTask(new vi7((byte) 16));
            deeVar.h("Waiting for send/deleteUnsentReports to be called.");
            c = pt5.c(onSuccessTask, this.p.getTask());
        }
        c.onSuccessTask((n13) this.e.b, new si2(this, task, false, (byte) 18));
    }
}
