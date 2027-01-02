// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ql2 implements o7, vjf, dv3, he3, eq2, Continuation, p79, OnSuccessListener, m8, ila, j96, ct2, nmf, kk4, q79, te, dd7, f6, ml8, do3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ql2(cl clVar, sb6 sb6Var, tu6 tu6Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = tu6Var;
    }

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        String str;
        String str2;
        yy6 yy6Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        aj4 aj4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        laa b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        xi4 xi4Var = (xi4) ll2Var.b(xi4.class);
        gj4 gj4Var = (gj4) ll2Var.b(gj4.class);
        mx7 p = ll2Var.p(hy2.class);
        mx7 p2 = ll2Var.p(zk.class);
        mx7 p3 = ll2Var.p(sj4.class);
        ExecutorService executorService = (ExecutorService) ll2Var.h(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) ll2Var.h(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) ll2Var.h(crashlyticsRegistrar.c);
        xi4Var.a();
        Context context = xi4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        yy6 yy6Var2 = new yy6(executorService, executorService2);
        ee4 ee4Var = new ee4();
        String str4 = ((za0) nq8.a.b(context)).a;
        ee4Var.a = str4;
        File filesDir = context.getFilesDir();
        ee4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? vm2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ee4.c(file);
        ee4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ee4.c(file2);
        ee4Var.d = file2;
        File file3 = new File(file, "reports");
        ee4.c(file3);
        ee4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ee4.c(file4);
        ee4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ee4.c(file5);
        ee4Var.h = file5;
        x53 x53Var = new x53(xi4Var);
        jn5 jn5Var = new jn5(context, packageName, gj4Var, x53Var);
        hy2 hy2Var = new hy2(p);
        bl blVar = new bl(p2);
        by2 by2Var = new by2(x53Var, ee4Var);
        bk4 bk4Var = bk4.a;
        n9a n9aVar = n9a.a;
        bk4 bk4Var2 = bk4.a;
        zj4 a = bk4.a(n9aVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + n9aVar + " already registered.");
        } else {
            a.b = by2Var;
            Log.d("FirebaseSessions", "Subscriber " + n9aVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        vd1 vd1Var = new vd1(xi4Var, jn5Var, hy2Var, x53Var, new al(blVar), new al(blVar), ee4Var, by2Var, new mq6((Object) p3, (byte) 17), yy6Var2);
        yy6 yy6Var3 = (yy6) vd1Var.n;
        xi4Var.a();
        String str6 = xi4Var.c.b;
        int e = vm2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = vm2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = vm2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = vm2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = vm2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        byte b2 = 0;
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            yy6Var = yy6Var3;
            str3 = str6;
            i = 2;
            i2 = 1;
            i3 = 3;
            String format = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, format, null);
            }
        } else {
            i = 2;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new g21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    yy6Var3 = yy6Var3;
                }
                yy6Var = yy6Var3;
                str3 = str6;
            } else {
                yy6Var = yy6Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = b50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            g21 g21Var = (g21) obj;
            String str7 = g21Var.a;
            String str8 = g21Var.b;
            String str9 = g21Var.c;
            int i9 = size;
            StringBuilder n = dja.n("Build id for ", str7, " on ", str8, ": ");
            n.append(str9);
            String sb2 = n.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        int i10 = i;
        String str10 = str3;
        try {
            rs a2 = rs.a(context, jn5Var, str10, string, arrayList, new nf3(context, b2));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, i10)) {
                Log.v(str5, str11, null);
            }
            new fh5((byte) 22);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = jn5Var.d();
            asi asiVar = new asi((byte) 28);
            vm7 vm7Var = new vm7(asiVar, (byte) 23);
            t25 t25Var = new t25();
            t25Var.a = new File((File) ee4Var.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            String p4 = tm6.p("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings");
            qc3 qc3Var = new qc3();
            qc3Var.a = p4;
            String str14 = Build.MANUFACTURER;
            String str15 = jn5.h;
            String s = vd4.s(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = vm2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = vm2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {e5 != 0 ? context.getResources().getString(e5) : null, str10, str13, str12};
            ArrayList arrayList2 = new ArrayList();
            int i11 = 0;
            while (i11 < 4) {
                String str16 = strArr[i11];
                String[] strArr2 = strArr;
                if (str16 != null) {
                    arrayList2.add(str16.replace("-", "").toLowerCase(Locale.US));
                }
                i11++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i12 = 0;
            while (i12 < size2) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                sb3.append((String) obj2);
                str12 = str12;
            }
            String str17 = str12;
            String sb4 = sb3.toString();
            e09 e09Var = new e09(context, new fba(str10, s, replaceAll, replaceAll2, jn5Var, sb4.length() > 0 ? vm2.k(sb4) : null, str13, str17, sr2.h(d != null ? 4 : i2)), asiVar, vm7Var, t25Var, qc3Var, x53Var);
            AtomicReference atomicReference = (AtomicReference) e09Var.h;
            AtomicReference atomicReference2 = e09Var.a;
            if (!((Context) e09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((fba) e09Var.c).f) || (b = e09Var.b(i2)) == null) {
                laa b3 = e09Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                x53 x53Var2 = (x53) e09Var.g;
                Task task2 = x53Var2.h.getTask();
                synchronized (x53Var2.c) {
                    task = x53Var2.d.getTask();
                }
                onSuccessTask = mt5.c(task2, task).onSuccessTask((pz2) yy6Var2.b, new lq8(e09Var, yy6Var2, false, (byte) 10));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new zi4((byte) 4));
            ee4 ee4Var2 = (ee4) vd1Var.h;
            Context context2 = (Context) vd1Var.a;
            boolean c = vm2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", vm2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str18 = a2.b;
            if (c) {
                if (TextUtils.isEmpty(str18)) {
                    Log.e(str5, ".");
                    Log.e(str5, ".     |  | ");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".   \\ |  | /");
                    Log.e(str5, ".    \\    /");
                    Log.e(str5, ".     \\  /");
                    Log.e(str5, ".      \\/");
                    Log.e(str5, ".");
                    Log.e(str5, "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    Log.e(str5, ".");
                    Log.e(str5, ".      /\\");
                    Log.e(str5, ".     /  \\");
                    Log.e(str5, ".    /    \\");
                    Log.e(str5, ".   / |  | \\");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".     |  |");
                    Log.e(str5, ".");
                    fce.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str19 = new t61().a;
            try {
                byte b4 = 23;
                boolean z = false;
                vd1Var.e = new yg2("crash_marker", ee4Var2, z, b4);
                vd1Var.d = new yg2("initialization_marker", ee4Var2, z, b4);
                yy6 yy6Var4 = yy6Var;
                ee4 ee4Var3 = new ee4(str19, ee4Var2, yy6Var4);
                yg2 yg2Var = new yg2(ee4Var2);
                byte b5 = 26;
                nf3 nf3Var = new nf3(new voa[]{new fh5(b5)});
                ((mx7) ((mq6) vd1Var.m).b).a(new r28((byte) 25));
                vd1Var.f = new fy2((Context) vd1Var.a, (jn5) vd1Var.g, (x53) vd1Var.b, (ee4) vd1Var.h, (yg2) vd1Var.e, a2, ee4Var3, yg2Var, k9a.d((Context) vd1Var.a, (jn5) vd1Var.g, (ee4) vd1Var.h, a2, yg2Var, ee4Var3, nf3Var, e09Var, (cu3) vd1Var.c, (by2) vd1Var.k, (yy6) vd1Var.n), (hy2) vd1Var.l, (al) vd1Var.j, (by2) vd1Var.k, (yy6) vd1Var.n);
                yg2 yg2Var2 = (yg2) vd1Var.d;
                boolean exists = new File((File) ((ee4) yg2Var2.c).c, (String) yg2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((pz2) yy6Var4.b).a.submit(new ul(vd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                fy2 fy2Var = (fy2) vd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((pz2) fy2Var.e.b).a(new mu2((Object) fy2Var, (Object) str19, (byte) 5));
                oz2 oz2Var = new oz2(new mm9(fy2Var, b5), e09Var, defaultUncaughtExceptionHandler, fy2Var.j);
                fy2Var.n = oz2Var;
                Thread.setDefaultUncaughtExceptionHandler(oz2Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((fy2) vd1Var.f).c(str19);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((pz2) yy6Var4.b).a(new gy2(vd1Var, e09Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    vd1Var.b(e09Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                vd1Var.f = null;
            }
            aj4Var = new aj4(vd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            aj4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n2 = qm8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n2, null);
            }
        }
        return aj4Var;
    }

    @Override // p79
    public final boolean H(View view) {
        byte b = this.a;
        return false;
    }

    @Override // do3
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.i.get("tinylid.bin");
        if (jArr2 != null) {
            jArr2[0] = j;
            if (j2 > 0) {
                jArr2[1] = j2;
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - jArr[0] > 100) {
            jArr[0] = elapsedRealtime;
            DictationAsr.v();
        }
    }

    @Override // ct2
    public final void accept(Object obj) {
        ((cs3) obj).a((hjh) this.b);
    }

    @Override // f6
    public final void b(Canvas canvas, float f, Rect rect, Paint paint) {
        ((wj3) this.b).S(canvas, f, rect, paint);
    }

    @Override // dd7
    public final boolean c(bvb bvbVar) {
        ((j50) this.b).run();
        return true;
    }

    @Override // nmf
    public final void d(kmf kmfVar) {
        ik7 ik7Var = (ik7) ((mq6) this.b).b;
        ik7Var.e.execute(new kd7(ik7Var, kmfVar, (byte) 17));
    }

    @Override // dv3
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0227  */
    @Override // q79
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        jlb jlbVar;
        String str;
        mm2 mm2Var;
        boolean z;
        boolean z2;
        uv5 uv5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final xi3 xi3Var = (xi3) this.b;
        if (xi3Var.R == 0.0f && xi3Var.r0 == 0.0f) {
            final long j = ((fh3) view).I;
            dk3 dk3Var = xi3Var.S0;
            i2 = ((e) dk3Var).currentAccount;
            byte b2 = 1;
            ut6.e0(i2).Q0(true);
            uv5 K = uv5.K(dk3Var, view);
            K.G.set(0, pm.M(8.0f), 0, 0);
            K.Z(eve.a0(pm.M(12.0f), pm.M(12.0f), dk3Var.getThemedColor(eve.X5)));
            K.d0(0.0f, pm.M(8.0f));
            dk3Var.P0 = K;
            if (!hif.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) dk3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != yhf.h(i3).e()) {
                    final w8d b22 = dk3Var.getMessagesController().b2(Long.valueOf(j));
                    jlb O0 = dk3Var.getMessagesController().O0(Long.valueOf(-j));
                    String r = is7.r(j, 0L, false);
                    i4 = ((e) dk3Var).currentAccount;
                    boolean j0 = NotificationsCustomSettingsActivity.j0(i4, j);
                    i5 = ((e) dk3Var).currentAccount;
                    boolean R3 = rd7.w1(i5).R3();
                    i6 = ((e) dk3Var).currentAccount;
                    boolean p = yhf.h(i6).p();
                    i7 = ((e) dk3Var).currentAccount;
                    boolean K2 = rd7.w1(i7).S1().K(j);
                    i8 = ((e) dk3Var).currentAccount;
                    boolean G = rd7.w1(i8).S1().G(j);
                    if (R3 || j <= 0 || p || (drawable = xi3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        jlbVar = O0;
                        str = r;
                        mm2Var = null;
                    } else {
                        Drawable drawable2 = xi3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            jlbVar = O0;
                            fwe.x(xi3Var, drawable2, eve.z8, dk3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            jlbVar = O0;
                        }
                        str = r;
                        drawable.setColorFilter(new PorterDuffColorFilter(im2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        mm2Var = new mm2(drawable2, drawable);
                    }
                    if (j < 0 && dk3Var.C3().i(j)) {
                        final byte b5 = 4;
                        dk3Var.P0.a(R.drawable.msg_stories_add, null, md6.M0(2131754377, null), null, eve.z8, eve.y8, new Runnable() { // from class: ti3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                xi3 xi3Var2 = xi3Var;
                                switch (b6) {
                                    case 0:
                                        xi3Var2.S0.presentFragment(ku1.ra(j2));
                                        break;
                                    case 1:
                                        pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        dk3 dk3Var2 = xi3Var2.S0;
                                        i10 = ((e) dk3Var2).currentAccount;
                                        ut6.e0(i10).S1(j2);
                                        dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        xi3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        xi3Var2.S0.presentFragment(ku1.ra(j2));
                                        break;
                                    default:
                                        xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) dk3Var).currentAccount;
                        if (ut6.e0(i9).J(j)) {
                            z = true;
                            uv5 uv5Var2 = dk3Var.P0;
                            final byte b6 = 5;
                            uv5Var2.l(R.drawable.msg_discussion, md6.M0(2131745124, null), new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            uv5Var2.l(R.drawable.msg_openprofile, md6.M0(2131747318, null), new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            uv5Var2.l(R.drawable.msg_channel, md6.M0(!lc2.V(jlbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            uv5Var2.l(R.drawable.msg_mute, md6.M0(2131747395, null), new Runnable() { // from class: ui3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    w8d w8dVar = b22;
                                    String str3 = str2;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b10) {
                                        case 0:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            rd7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            dk3Var2.getNotificationsController().i0(j, 0L, true);
                                            trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d41.b0(dk3Var2).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            dk3 dk3Var3 = xi3Var2.S0;
                                            i11 = ((e) dk3Var3).currentAccount;
                                            rd7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            dk3Var3.getNotificationsController().i0(j, 0L, true);
                                            trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d41.b0(dk3Var3).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !j0 && j > 0);
                            uv5Var2.H();
                            final byte b10 = 1;
                            uv5Var2.l(R.drawable.msg_unmute, md6.M0(2131747392, null), new Runnable() { // from class: ui3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    w8d w8dVar = b22;
                                    String str3 = str2;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b102) {
                                        case 0:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            rd7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            dk3Var2.getNotificationsController().i0(j, 0L, true);
                                            trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d41.b0(dk3Var2).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            dk3 dk3Var3 = xi3Var2.S0;
                                            i11 = ((e) dk3Var3).currentAccount;
                                            rd7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            dk3Var3.getNotificationsController().i0(j, 0L, true);
                                            trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d41.b0(dk3Var3).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, j0 && j > 0);
                            uv5Var2.H();
                            final byte b11 = 0;
                            uv5Var2.l(R.drawable.msg_stories_stealth2, md6.M0(2131742909, null), new Runnable() { // from class: vi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ave aveVar;
                                    int i10;
                                    ave aveVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    xi3 xi3Var2 = xi3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            f0d f0dVar = rd7.w1(yhf.w0).S1().B;
                                            if (f0dVar != null) {
                                                i10 = ((e) dk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < f0dVar.active_until_date) {
                                                    if (view2 instanceof fh3) {
                                                        dk3Var2.I0.i((fh3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = xi3Var2.getContext();
                                            aveVar = ((e) dk3Var2).resourceProvider;
                                            zza zzaVar = new zza(context, 0.0f, 1, aveVar);
                                            zzaVar.n1 = new wi3(xi3Var2, view2, b14);
                                            dk3Var2.showDialog(zzaVar);
                                            break;
                                        default:
                                            Context context2 = xi3Var2.getContext();
                                            dk3 dk3Var3 = xi3Var2.S0;
                                            aveVar2 = ((e) dk3Var3).resourceProvider;
                                            zza zzaVar2 = new zza(context2, 0.0f, 1, aveVar2);
                                            zzaVar2.n1 = new wi3(xi3Var2, view2, b13);
                                            dk3Var3.showDialog(zzaVar2);
                                            break;
                                    }
                                }
                            }, R3 && j > 0 && p && K2 && !G);
                            uv5Var2.H();
                            z2 = R3 && j > 0 && !p && K2 && !G;
                            String M0 = md6.M0(2131742909, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: vi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ave aveVar;
                                    int i10;
                                    ave aveVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    xi3 xi3Var2 = xi3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            f0d f0dVar = rd7.w1(yhf.w0).S1().B;
                                            if (f0dVar != null) {
                                                i10 = ((e) dk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < f0dVar.active_until_date) {
                                                    if (view2 instanceof fh3) {
                                                        dk3Var2.I0.i((fh3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = xi3Var2.getContext();
                                            aveVar = ((e) dk3Var2).resourceProvider;
                                            zza zzaVar = new zza(context, 0.0f, 1, aveVar);
                                            zzaVar.n1 = new wi3(xi3Var2, view2, b14);
                                            dk3Var2.showDialog(zzaVar);
                                            break;
                                        default:
                                            Context context2 = xi3Var2.getContext();
                                            dk3 dk3Var3 = xi3Var2.S0;
                                            aveVar2 = ((e) dk3Var3).resourceProvider;
                                            zza zzaVar2 = new zza(context2, 0.0f, 1, aveVar2);
                                            zzaVar2.n1 = new wi3(xi3Var2, view2, b13);
                                            dk3Var3.showDialog(zzaVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                uv5Var = uv5Var2;
                            } else {
                                uv5Var2.a(R.drawable.msg_stories_stealth2, mm2Var, M0, null, eve.z8, eve.y8, runnable);
                                uv5Var = uv5Var2;
                            }
                            uv5Var.H();
                            boolean z3 = z && !dk3Var.N3();
                            String M02 = md6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            uv5Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            uv5Var.H();
                            final byte b13 = 2;
                            uv5Var.l(R.drawable.msg_unarchive, md6.M0(2131743265, null), new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && dk3Var.N3());
                            uv5Var.H();
                            b = 3;
                            uv5Var.l(R.drawable.msg_delete, md6.M0(2131744131, null), new Runnable() { // from class: ti3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    xi3 xi3Var2 = xi3Var;
                                    switch (b62) {
                                        case 0:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = xi3Var2.S0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ut6.e0(i10).S1(j2);
                                            dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            xi3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            xi3Var2.S0.presentFragment(ku1.ra(j2));
                                            break;
                                        default:
                                            xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    uv5 uv5Var22 = dk3Var.P0;
                    final byte b62 = 5;
                    uv5Var22.l(R.drawable.msg_discussion, md6.M0(2131745124, null), new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    uv5Var22.l(R.drawable.msg_openprofile, md6.M0(2131747318, null), new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    uv5Var22.l(R.drawable.msg_channel, md6.M0(!lc2.V(jlbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    uv5Var22.l(R.drawable.msg_mute, md6.M0(2131747395, null), new Runnable() { // from class: ui3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            w8d w8dVar = b22;
                            String str3 = str22;
                            xi3 xi3Var2 = xi3Var;
                            switch (b102) {
                                case 0:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    rd7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    dk3Var2.getNotificationsController().i0(j, 0L, true);
                                    trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d41.b0(dk3Var2).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    dk3 dk3Var3 = xi3Var2.S0;
                                    i11 = ((e) dk3Var3).currentAccount;
                                    rd7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    dk3Var3.getNotificationsController().i0(j, 0L, true);
                                    trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d41.b0(dk3Var3).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !j0 && j > 0);
                    uv5Var22.H();
                    final byte b102 = 1;
                    uv5Var22.l(R.drawable.msg_unmute, md6.M0(2131747392, null), new Runnable() { // from class: ui3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            w8d w8dVar = b22;
                            String str3 = str22;
                            xi3 xi3Var2 = xi3Var;
                            switch (b1022) {
                                case 0:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    rd7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    dk3Var2.getNotificationsController().i0(j, 0L, true);
                                    trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d41.b0(dk3Var2).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    dk3 dk3Var3 = xi3Var2.S0;
                                    i11 = ((e) dk3Var3).currentAccount;
                                    rd7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    dk3Var3.getNotificationsController().i0(j, 0L, true);
                                    trim = w8dVar != null ? w8dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d41.b0(dk3Var3).V(Arrays.asList(w8dVar), pm.X2(md6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, j0 && j > 0);
                    uv5Var22.H();
                    final byte b112 = 0;
                    uv5Var22.l(R.drawable.msg_stories_stealth2, md6.M0(2131742909, null), new Runnable() { // from class: vi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ave aveVar;
                            int i10;
                            ave aveVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            xi3 xi3Var2 = xi3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    f0d f0dVar = rd7.w1(yhf.w0).S1().B;
                                    if (f0dVar != null) {
                                        i10 = ((e) dk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < f0dVar.active_until_date) {
                                            if (view2 instanceof fh3) {
                                                dk3Var2.I0.i((fh3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = xi3Var2.getContext();
                                    aveVar = ((e) dk3Var2).resourceProvider;
                                    zza zzaVar = new zza(context, 0.0f, 1, aveVar);
                                    zzaVar.n1 = new wi3(xi3Var2, view2, b14);
                                    dk3Var2.showDialog(zzaVar);
                                    break;
                                default:
                                    Context context2 = xi3Var2.getContext();
                                    dk3 dk3Var3 = xi3Var2.S0;
                                    aveVar2 = ((e) dk3Var3).resourceProvider;
                                    zza zzaVar2 = new zza(context2, 0.0f, 1, aveVar2);
                                    zzaVar2.n1 = new wi3(xi3Var2, view2, b132);
                                    dk3Var3.showDialog(zzaVar2);
                                    break;
                            }
                        }
                    }, R3 && j > 0 && p && K2 && !G);
                    uv5Var22.H();
                    if (R3) {
                    }
                    String M03 = md6.M0(2131742909, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: vi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ave aveVar;
                            int i10;
                            ave aveVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            xi3 xi3Var2 = xi3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    f0d f0dVar = rd7.w1(yhf.w0).S1().B;
                                    if (f0dVar != null) {
                                        i10 = ((e) dk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < f0dVar.active_until_date) {
                                            if (view2 instanceof fh3) {
                                                dk3Var2.I0.i((fh3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = xi3Var2.getContext();
                                    aveVar = ((e) dk3Var2).resourceProvider;
                                    zza zzaVar = new zza(context, 0.0f, 1, aveVar);
                                    zzaVar.n1 = new wi3(xi3Var2, view2, b14);
                                    dk3Var2.showDialog(zzaVar);
                                    break;
                                default:
                                    Context context2 = xi3Var2.getContext();
                                    dk3 dk3Var3 = xi3Var2.S0;
                                    aveVar2 = ((e) dk3Var3).resourceProvider;
                                    zza zzaVar2 = new zza(context2, 0.0f, 1, aveVar2);
                                    zzaVar2.n1 = new wi3(xi3Var2, view2, b132);
                                    dk3Var3.showDialog(zzaVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    uv5Var.H();
                    if (z) {
                    }
                    String M022 = md6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    uv5Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    uv5Var.H();
                    final byte b132 = 2;
                    uv5Var.l(R.drawable.msg_unarchive, md6.M0(2131743265, null), new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && dk3Var.N3());
                    uv5Var.H();
                    b = 3;
                    uv5Var.l(R.drawable.msg_delete, md6.M0(2131744131, null), new Runnable() { // from class: ti3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            xi3 xi3Var2 = xi3Var;
                            switch (b622) {
                                case 0:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new yh3(xi3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = xi3Var2.S0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ut6.e0(i10).S1(j2);
                                    dk3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    xi3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    xi3Var2.S0.presentFragment(ku1.ra(j2));
                                    break;
                                default:
                                    xi3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (dk3Var.U3) {
                    uv5 uv5Var3 = dk3Var.P0;
                    String M04 = md6.M0(2131754377, null);
                    int i10 = eve.z8;
                    int i11 = eve.y8;
                    uv5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new wg3(xi3Var, b2));
                    dk3Var.P0.a(R.drawable.msg_stories_archive, null, md6.M0(2131754076, null), null, i10, i11, new wg3(xi3Var, b3));
                    dk3Var.P0.a(R.drawable.msg_stories_saved, null, md6.M0(2131745414, null), null, i10, i11, new wg3(xi3Var, b4));
                    b = 3;
                } else {
                    xi3 xi3Var2 = dk3Var.I0;
                    if (xi3Var2 != null) {
                        xi3Var2.n();
                    }
                }
                uv5 uv5Var4 = dk3Var.P0;
                uv5Var4.i = b;
                uv5Var4.d0(pm.M(-8.0f), pm.M(-10.0f));
                uv5Var4.c0();
                return false;
            }
            yx0.H.a();
        }
        return false;
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        zef G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                o03 o03Var = (o03) obj2;
                HashSet hashSet = o03Var.V1;
                if (!o03Var.W1 && (G = o03Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof w8d) {
                        j = ((w8d) obj).id;
                    } else if (obj instanceof jlb) {
                        j = ((jlb) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof p2a) {
                        ((p2a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                break;
        }
    }

    @Override // kk4
    public final void h(float f) {
        zmf zmfVar = ((umf) this.b).b;
        if (zmfVar.f == f) {
            return;
        }
        zmfVar.f = f;
        zmfVar.c(false);
    }

    @Override // he3
    public final void i(oy8 oy8Var) {
        hy2 hy2Var = (hy2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        hy2Var.b.set((hy2) oy8Var.get());
    }

    @Override // j96
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((dl) obj).f((v54) obj2);
                break;
            case 17:
                ((dl) obj).onSeekStarted((cl) obj2);
                break;
            case 18:
                ((dl) obj).b((a93) obj2);
                break;
            default:
                ((dl) obj).a((tu6) obj2);
                break;
        }
    }

    @Override // ila
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((st) this.b).e;
        br3 br3Var = (br3) dataAutoDownloadActivity.c.get(i);
        if (br3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (br3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (br3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            cr3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            cr3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            cr3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = rd7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        cr3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            a89 a89Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            z89 N = a89Var.N(i6 + i10);
            if (N != null) {
                st stVar = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                stVar.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        pt2 pt2Var = (pt2) this.b;
        View view = (View) obj2;
        int i = ((zef) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !pt2Var.b0;
                pt2Var.b0 = z;
                ((ase) view).setChecked(z);
                return;
            }
            return;
        }
        w8d b2 = pt2Var.getMessagesController().b2(Long.valueOf(pt2Var.L));
        if (b2 == null || pt2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pt2Var.r, pt2Var.getParentActivity());
        String M0 = md6.M0(2131751475, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = md6.M0(2131754056, null);
        alertDialog$Builder.j(md6.M0(2131751521, null), new i72((Object) pt2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(md6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // o7
    public final void o(int i) {
        ul2 ul2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            ul2Var.g(i == 2);
        } else if (i == 3) {
            ul2Var.i();
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((r03) obj2).invoke(obj);
                break;
            case 9:
                ((r13) obj2).invoke(obj);
                break;
            case 10:
                ((r13) obj2).invoke(obj);
                break;
            case 11:
                ((r13) obj2).invoke(obj);
                break;
            default:
                ((i23) obj2).invoke(obj);
                break;
        }
    }

    @Override // m8
    public final void p(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        ((ge2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((dy2) this.b).call();
    }

    public /* synthetic */ ql2(cl clVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ql2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ila
    public final void u() {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void m(View view, float f, float f2) {
    }
}
