// default package

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class ku2 implements thc, xv3, xe3, wr2, Continuation, jb9, OnSuccessListener, k8, yra, fb6, ru2, pe3, vl4, kb9, ed, rf7, vn8, vo3, vv7, qua {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ku2(tj tjVar, od6 od6Var, mw6 mw6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = mw6Var;
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // wr2
    public final Object X(dn2 dn2Var) {
        String str;
        String str2;
        u07 u07Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        lk4 lk4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        fga b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ik4 ik4Var = (ik4) dn2Var.a(ik4.class);
        rk4 rk4Var = (rk4) dn2Var.a(rk4.class);
        iy7 k = dn2Var.k(d03.class);
        iy7 k2 = dn2Var.k(qj.class);
        iy7 k3 = dn2Var.k(dl4.class);
        ExecutorService executorService = (ExecutorService) dn2Var.f(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) dn2Var.f(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) dn2Var.f(crashlyticsRegistrar.c);
        ik4Var.a();
        Context context = ik4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        u07 u07Var2 = new u07(executorService, executorService2);
        df4 df4Var = new df4();
        String str4 = ((n90) gt8.a.b(context)).a;
        df4Var.a = str4;
        File filesDir = context.getFilesDir();
        df4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? lo2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        df4.c(file);
        df4Var.c = file;
        File file2 = new File(file, "open-sessions");
        df4.c(file2);
        df4Var.d = file2;
        File file3 = new File(file, "reports");
        df4.c(file3);
        df4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        df4.c(file4);
        df4Var.f = file4;
        File file5 = new File(file, "native-reports");
        df4.c(file5);
        df4Var.h = file5;
        v73 v73Var = new v73(ik4Var);
        yo5 yo5Var = new yo5(context, packageName, rk4Var, v73Var);
        d03 d03Var = new d03(k);
        sj sjVar = new sj(k2);
        xz2 xz2Var = new xz2(v73Var, df4Var);
        ml4 ml4Var = ml4.a;
        gfa gfaVar = gfa.a;
        ml4 ml4Var2 = ml4.a;
        kl4 a = ml4.a(gfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + gfaVar + " already registered.");
        } else {
            a.b = xz2Var;
            Log.d("FirebaseSessions", "Subscriber " + gfaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        nd1 nd1Var = new nd1(ik4Var, yo5Var, d03Var, v73Var, new rj(sjVar), new rj(sjVar), df4Var, xz2Var, new xm8((Object) k3, (byte) 7), u07Var2);
        u07 u07Var3 = (u07) nd1Var.n;
        ik4Var.a();
        String str6 = ik4Var.c.b;
        int e = lo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = lo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = lo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            u07Var = u07Var3;
            str3 = str6;
            i = 0;
            i2 = 1;
            i3 = 3;
            String format = String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4));
            th = null;
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, format, null);
            }
        } else {
            i = 0;
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            i2 = 1;
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    int i6 = i5;
                    arrayList.add(new p11(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    u07Var3 = u07Var3;
                }
                u07Var = u07Var3;
                str3 = str6;
            } else {
                u07Var = u07Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = m00.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            p11 p11Var = (p11) obj;
            String str7 = p11Var.a;
            String str8 = p11Var.b;
            String str9 = p11Var.c;
            int i9 = size;
            StringBuilder m = psb.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            cr a2 = cr.a(context, yo5Var, str10, string, arrayList, new ni2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            mof mofVar = new mof((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = yo5Var.d();
            r9f r9fVar = new r9f((byte) 27);
            jc9 jc9Var = new jc9(r9fVar, (byte) 10);
            xl6 xl6Var = new xl6(df4Var);
            Locale locale = Locale.US;
            yd3 yd3Var = new yd3(rw6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), mofVar);
            String str14 = Build.MANUFACTURER;
            String str15 = yo5.h;
            String q = nf4.q(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = lo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = lo2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {e5 != 0 ? context.getResources().getString(e5) : null, str10, str13, str12};
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            while (i10 < 4) {
                String str16 = strArr[i10];
                String[] strArr2 = strArr;
                if (str16 != null) {
                    arrayList2.add(str16.replace("-", "").toLowerCase(Locale.US));
                }
                i10++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = arrayList2.get(i11);
                i11++;
                sb3.append((String) obj2);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            zga zgaVar = new zga(str10, q, replaceAll, replaceAll2, yo5Var, sb4.length() > 0 ? lo2.k(sb4) : null, str13, str12, et2.h(d != null ? 4 : i2));
            byte b3 = 27;
            uc1 uc1Var = new uc1(context, zgaVar, r9fVar, jc9Var, xl6Var, yd3Var, v73Var);
            AtomicReference atomicReference = (AtomicReference) uc1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) uc1Var.g;
            if (!((Context) uc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zga) uc1Var.c).f) || (b2 = uc1Var.b(i2)) == null) {
                fga b4 = uc1Var.b(3);
                if (b4 != null) {
                    atomicReference2.set(b4);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b4);
                }
                v73 v73Var2 = (v73) uc1Var.f;
                Task task2 = v73Var2.h.getTask();
                synchronized (v73Var2.c) {
                    task = v73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = uu5.c(task2, task).onSuccessTask((l13) u07Var2.b, new zo4(uc1Var, u07Var2, 0 == true ? 1 : 0, b3));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new kk4(b));
            df4 df4Var2 = (df4) nd1Var.h;
            Context context2 = (Context) nd1Var.a;
            boolean c = lo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", lo2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str17 = a2.b;
            if (c) {
                if (TextUtils.isEmpty(str17)) {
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
                    rmb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new d61().a;
            try {
                byte b5 = 17;
                boolean z = false;
                nd1Var.e = new t07("crash_marker", df4Var2, z, b5);
                nd1Var.d = new t07("initialization_marker", df4Var2, z, b5);
                u07 u07Var4 = u07Var;
                as2 as2Var = new as2(str18, df4Var2, u07Var4);
                ni2 ni2Var = new ni2(df4Var2);
                jl4 jl4Var = new jl4(new lva[]{new mof((byte) 24)});
                ((iy7) ((xm8) nd1Var.m).b).a(new af8(b5));
                nd1Var.f = new b03((Context) nd1Var.a, (yo5) nd1Var.g, (v73) nd1Var.b, (df4) nd1Var.h, (t07) nd1Var.e, a2, as2Var, ni2Var, dfa.d((Context) nd1Var.a, (yo5) nd1Var.g, (df4) nd1Var.h, a2, ni2Var, as2Var, jl4Var, uc1Var, (jl4) nd1Var.c, (xz2) nd1Var.k, (u07) nd1Var.n), (d03) nd1Var.l, (rj) nd1Var.j, (xz2) nd1Var.k, (u07) nd1Var.n);
                t07 t07Var = (t07) nd1Var.d;
                boolean exists = new File((File) ((df4) t07Var.c).c, (String) t07Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((l13) u07Var4.b).a.submit(new lk(nd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                b03 b03Var = (b03) nd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((l13) b03Var.e.b).a(new fw2((Object) b03Var, (Object) str18, (byte) 4));
                k13 k13Var = new k13(new xl6(b03Var, (byte) 21), uc1Var, defaultUncaughtExceptionHandler, b03Var.j);
                b03Var.n = k13Var;
                Thread.setDefaultUncaughtExceptionHandler(k13Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((b03) nd1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((l13) u07Var4.b).a(new c03(nd1Var, uc1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    nd1Var.b(uc1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                nd1Var.f = null;
            }
            lk4Var = new lk4(nd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            lk4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = zo8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return lk4Var;
    }

    @Override // vo3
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
            DictationAsr.o();
        }
    }

    @Override // ru2
    public final void accept(Object obj) {
        ((ts3) obj).a((tk2) this.b);
    }

    @Override // rf7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((x30) this.b).run();
        return true;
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
    @Override // kb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.Chat chat;
        String str;
        co2 co2Var;
        boolean z;
        boolean z2;
        hx5 hx5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final nj3 nj3Var = (nj3) this.b;
        if (nj3Var.O == 0.0f && nj3Var.o0 == 0.0f) {
            final long j = ((th3) view).F;
            yk3 yk3Var = nj3Var.P0;
            i2 = ((e) yk3Var).currentAccount;
            byte b2 = 1;
            nv6.d0(i2).P0(true);
            hx5 K = hx5.K(yk3Var, view);
            K.E.set(0, gl.M(8.0f), 0, 0);
            K.Z(etb.c0(gl.M(12.0f), gl.M(12.0f), yk3Var.getThemedColor(etb.d6)));
            K.d0(0.0f, gl.M(8.0f));
            yk3Var.M0 = K;
            if (!rgc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) yk3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != dgc.h(i3).e()) {
                    final TLRPC.User X1 = yk3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = yk3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = pt7.p(j, 0L, false);
                    i4 = ((e) yk3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) yk3Var).currentAccount;
                    boolean M3 = fg7.s1(i5).M3();
                    i6 = ((e) yk3Var).currentAccount;
                    boolean p2 = dgc.h(i6).p();
                    i7 = ((e) yk3Var).currentAccount;
                    boolean K2 = fg7.s1(i7).O1().K(j);
                    i8 = ((e) yk3Var).currentAccount;
                    boolean G = fg7.s1(i8).O1().G(j);
                    if (M3 || j <= 0 || p2 || (drawable = nj3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        co2Var = null;
                    } else {
                        Drawable drawable2 = nj3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            cub.x(nj3Var, drawable2, etb.F8, yk3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(yn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        co2Var = new co2(drawable2, drawable);
                    }
                    if (j < 0 && yk3Var.v3().i(j)) {
                        final byte b5 = 4;
                        yk3Var.M0.a(R.drawable.msg_stories_add, null, ue6.M0(2131754377, null), null, etb.F8, etb.E8, new Runnable() { // from class: jj3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                nj3 nj3Var2 = nj3Var;
                                switch (b6) {
                                    case 0:
                                        nj3Var2.P0.presentFragment(ov1.ga(j2));
                                        break;
                                    case 1:
                                        gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        yk3 yk3Var2 = nj3Var2.P0;
                                        i10 = ((e) yk3Var2).currentAccount;
                                        nv6.d0(i10).R1(j2);
                                        yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        nj3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        nj3Var2.P0.presentFragment(ov1.ga(j2));
                                        break;
                                    default:
                                        nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) yk3Var).currentAccount;
                        if (nv6.d0(i9).I(j)) {
                            z = true;
                            hx5 hx5Var2 = yk3Var.M0;
                            final byte b6 = 5;
                            hx5Var2.l(R.drawable.msg_discussion, ue6.M0(2131745316, null), new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            hx5Var2.l(R.drawable.msg_openprofile, ue6.M0(2131747500, null), new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            hx5Var2.l(R.drawable.msg_channel, ue6.M0(!ae2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            hx5Var2.l(R.drawable.msg_mute, ue6.M0(2131747577, null), new Runnable() { // from class: kj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b10) {
                                        case 0:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            fg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            yk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            yk3 yk3Var3 = nj3Var2.P0;
                                            i11 = ((e) yk3Var3).currentAccount;
                                            fg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            yk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            hx5Var2.H();
                            final byte b10 = 1;
                            hx5Var2.l(R.drawable.msg_unmute, ue6.M0(2131747574, null), new Runnable() { // from class: kj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b102) {
                                        case 0:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            fg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            yk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            yk3 yk3Var3 = nj3Var2.P0;
                                            i11 = ((e) yk3Var3).currentAccount;
                                            fg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            yk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            hx5Var2.H();
                            final byte b11 = 0;
                            hx5Var2.l(R.drawable.msg_stories_stealth2, ue6.M0(2131743201, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    atb atbVar;
                                    int i10;
                                    atb atbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    nj3 nj3Var2 = nj3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) yk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof th3) {
                                                        yk3Var2.F0.i((th3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = nj3Var2.getContext();
                                            atbVar = ((e) yk3Var2).resourceProvider;
                                            g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                            g7bVar.k1 = new mj3(nj3Var2, view2, b14);
                                            yk3Var2.showDialog(g7bVar);
                                            break;
                                        default:
                                            Context context2 = nj3Var2.getContext();
                                            yk3 yk3Var3 = nj3Var2.P0;
                                            atbVar2 = ((e) yk3Var3).resourceProvider;
                                            g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                            g7bVar2.k1 = new mj3(nj3Var2, view2, b13);
                                            yk3Var3.showDialog(g7bVar2);
                                            break;
                                    }
                                }
                            }, M3 && j > 0 && p2 && K2 && !G);
                            hx5Var2.H();
                            z2 = M3 && j > 0 && !p2 && K2 && !G;
                            String M02 = ue6.M0(2131743201, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    atb atbVar;
                                    int i10;
                                    atb atbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    nj3 nj3Var2 = nj3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) yk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof th3) {
                                                        yk3Var2.F0.i((th3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = nj3Var2.getContext();
                                            atbVar = ((e) yk3Var2).resourceProvider;
                                            g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                            g7bVar.k1 = new mj3(nj3Var2, view2, b14);
                                            yk3Var2.showDialog(g7bVar);
                                            break;
                                        default:
                                            Context context2 = nj3Var2.getContext();
                                            yk3 yk3Var3 = nj3Var2.P0;
                                            atbVar2 = ((e) yk3Var3).resourceProvider;
                                            g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                            g7bVar2.k1 = new mj3(nj3Var2, view2, b13);
                                            yk3Var3.showDialog(g7bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                hx5Var = hx5Var2;
                            } else {
                                hx5Var2.a(R.drawable.msg_stories_stealth2, co2Var, M02, null, etb.F8, etb.E8, runnable);
                                hx5Var = hx5Var2;
                            }
                            hx5Var.H();
                            boolean z3 = z && !yk3Var.F3();
                            String M03 = ue6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            hx5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            hx5Var.H();
                            final byte b13 = 2;
                            hx5Var.l(R.drawable.msg_unarchive, ue6.M0(2131743556, null), new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z && yk3Var.F3());
                            hx5Var.H();
                            b = 3;
                            hx5Var.l(R.drawable.msg_delete, ue6.M0(2131744392, null), new Runnable() { // from class: jj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    nj3 nj3Var2 = nj3Var;
                                    switch (b62) {
                                        case 0:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yk3 yk3Var2 = nj3Var2.P0;
                                            i10 = ((e) yk3Var2).currentAccount;
                                            nv6.d0(i10).R1(j2);
                                            yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            nj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            nj3Var2.P0.presentFragment(ov1.ga(j2));
                                            break;
                                        default:
                                            nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    hx5 hx5Var22 = yk3Var.M0;
                    final byte b62 = 5;
                    hx5Var22.l(R.drawable.msg_discussion, ue6.M0(2131745316, null), new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    hx5Var22.l(R.drawable.msg_openprofile, ue6.M0(2131747500, null), new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    hx5Var22.l(R.drawable.msg_channel, ue6.M0(!ae2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    hx5Var22.l(R.drawable.msg_mute, ue6.M0(2131747577, null), new Runnable() { // from class: kj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            nj3 nj3Var2 = nj3Var;
                            switch (b102) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    fg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    yk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    yk3 yk3Var3 = nj3Var2.P0;
                                    i11 = ((e) yk3Var3).currentAccount;
                                    fg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    yk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    hx5Var22.H();
                    final byte b102 = 1;
                    hx5Var22.l(R.drawable.msg_unmute, ue6.M0(2131747574, null), new Runnable() { // from class: kj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            nj3 nj3Var2 = nj3Var;
                            switch (b1022) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    fg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    yk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    p31.b0(yk3Var2).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    yk3 yk3Var3 = nj3Var2.P0;
                                    i11 = ((e) yk3Var3).currentAccount;
                                    fg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    yk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    p31.b0(yk3Var3).V(Arrays.asList(user), gl.T2(ue6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    hx5Var22.H();
                    final byte b112 = 0;
                    hx5Var22.l(R.drawable.msg_stories_stealth2, ue6.M0(2131743201, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            atb atbVar;
                            int i10;
                            atb atbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            nj3 nj3Var2 = nj3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) yk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof th3) {
                                                yk3Var2.F0.i((th3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = nj3Var2.getContext();
                                    atbVar = ((e) yk3Var2).resourceProvider;
                                    g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                    g7bVar.k1 = new mj3(nj3Var2, view2, b14);
                                    yk3Var2.showDialog(g7bVar);
                                    break;
                                default:
                                    Context context2 = nj3Var2.getContext();
                                    yk3 yk3Var3 = nj3Var2.P0;
                                    atbVar2 = ((e) yk3Var3).resourceProvider;
                                    g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                    g7bVar2.k1 = new mj3(nj3Var2, view2, b132);
                                    yk3Var3.showDialog(g7bVar2);
                                    break;
                            }
                        }
                    }, M3 && j > 0 && p2 && K2 && !G);
                    hx5Var22.H();
                    if (M3) {
                    }
                    String M022 = ue6.M0(2131743201, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            atb atbVar;
                            int i10;
                            atb atbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            nj3 nj3Var2 = nj3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = fg7.s1(dgc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) yk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof th3) {
                                                yk3Var2.F0.i((th3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = nj3Var2.getContext();
                                    atbVar = ((e) yk3Var2).resourceProvider;
                                    g7b g7bVar = new g7b(context, 0.0f, 1, atbVar);
                                    g7bVar.k1 = new mj3(nj3Var2, view2, b14);
                                    yk3Var2.showDialog(g7bVar);
                                    break;
                                default:
                                    Context context2 = nj3Var2.getContext();
                                    yk3 yk3Var3 = nj3Var2.P0;
                                    atbVar2 = ((e) yk3Var3).resourceProvider;
                                    g7b g7bVar2 = new g7b(context2, 0.0f, 1, atbVar2);
                                    g7bVar2.k1 = new mj3(nj3Var2, view2, b132);
                                    yk3Var3.showDialog(g7bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    hx5Var.H();
                    if (z) {
                    }
                    String M032 = ue6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    hx5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    hx5Var.H();
                    final byte b132 = 2;
                    hx5Var.l(R.drawable.msg_unarchive, ue6.M0(2131743556, null), new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z && yk3Var.F3());
                    hx5Var.H();
                    b = 3;
                    hx5Var.l(R.drawable.msg_delete, ue6.M0(2131744392, null), new Runnable() { // from class: jj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            nj3 nj3Var2 = nj3Var;
                            switch (b622) {
                                case 0:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new ni3(nj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yk3 yk3Var2 = nj3Var2.P0;
                                    i10 = ((e) yk3Var2).currentAccount;
                                    nv6.d0(i10).R1(j2);
                                    yk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    nj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    nj3Var2.P0.presentFragment(ov1.ga(j2));
                                    break;
                                default:
                                    nj3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (yk3Var.R3) {
                    hx5 hx5Var3 = yk3Var.M0;
                    String M04 = ue6.M0(2131754377, null);
                    int i10 = etb.F8;
                    int i11 = etb.E8;
                    hx5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new lh3(nj3Var, b2));
                    yk3Var.M0.a(R.drawable.msg_stories_archive, null, ue6.M0(2131754108, null), null, i10, i11, new lh3(nj3Var, b3));
                    yk3Var.M0.a(R.drawable.msg_stories_saved, null, ue6.M0(2131745600, null), null, i10, i11, new lh3(nj3Var, b4));
                    b = 3;
                } else {
                    nj3 nj3Var2 = yk3Var.F0;
                    if (nj3Var2 != null) {
                        nj3Var2.n();
                    }
                }
                hx5 hx5Var4 = yk3Var.M0;
                hx5Var4.i = b;
                hx5Var4.d0(gl.M(-8.0f), gl.M(-10.0f));
                hx5Var4.c0();
                return false;
            }
            jx0.E.a();
        }
        return false;
    }

    @Override // qua
    public final void d(mua muaVar, float f, float f2) {
        ((jv3) this.b).i(muaVar, f, f2);
    }

    @Override // xv3
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // thc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        fv2 fv2Var = (fv2) this.b;
        View view = (View) obj2;
        int i = ((hdc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !fv2Var.Y;
                fv2Var.Y = z;
                ((bqb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = fv2Var.getMessagesController().X1(Long.valueOf(fv2Var.I));
        if (X1 == null || fv2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fv2Var.r, fv2Var.getParentActivity());
        String M0 = ue6.M0(2131751509, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131754088, null);
        alertDialog$Builder.j(ue6.M0(2131751555, null), new r82((Object) fv2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // jb9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // vl4
    public final void g(float f) {
        gkc gkcVar = ((bkc) this.b).b;
        if (gkcVar.f == f) {
            return;
        }
        gkcVar.f = f;
        gkcVar.c(false);
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        hdc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                n23 n23Var = (n23) obj2;
                HashSet hashSet = n23Var.S1;
                if (!n23Var.T1 && (G = n23Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof TLRPC.User) {
                        j = ((TLRPC.User) obj).id;
                    } else if (obj instanceof TLRPC.Chat) {
                        j = ((TLRPC.Chat) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof a8a) {
                        ((a8a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                break;
        }
    }

    @Override // xe3
    public final void i(o19 o19Var) {
        d03 d03Var = (d03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        d03Var.b.set((d03) o19Var.get());
    }

    @Override // fb6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((uj) obj).u((k74) obj2);
                break;
            case 16:
                ((uj) obj).onSeekStarted((tj) obj2);
                break;
            case 17:
                ((uj) obj).j((va3) obj2);
                break;
            default:
                ((uj) obj).h((mw6) obj2);
                break;
        }
    }

    @Override // pe3
    public final de9 k(int i, y6c y6cVar, int[] iArr) {
        ne3 ne3Var = (ne3) this.b;
        lr5 p = or5.p();
        for (int i2 = 0; i2 < y6cVar.a; i2++) {
            p.c(new ke3(i, y6cVar, i2, ne3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // yra
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((c30) this.b).e;
        rr3 rr3Var = (rr3) dataAutoDownloadActivity.c.get(i);
        if (rr3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (rr3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (rr3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            sr3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            sr3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            sr3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = fg7.s1(i4).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        sr3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ub9 ub9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            zc9 L = ub9Var.L(i6 + i10);
            if (L != null) {
                c30 c30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                c30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // k8
    public final void m(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((q23) obj2).invoke(obj);
                break;
            case 8:
                ((r33) obj2).invoke(obj);
                break;
            case 9:
                ((r33) obj2).invoke(obj);
                break;
            case 10:
                ((r33) obj2).invoke(obj);
                break;
            default:
                ((i43) obj2).invoke(obj);
                break;
        }
    }

    @Override // vv7
    public final f8d q0(View view, f8d f8dVar) {
        ks3 ks3Var = (ks3) this.b;
        ks3Var.e = f8dVar;
        kt5 I0 = gl.I0(f8dVar, false);
        kt5 I02 = gl.I0(f8dVar, true);
        if (!ks3Var.f.equals(I0) || !ks3Var.h.equals(I02)) {
            gl.m = I0.b;
            gl.n = I0.d;
            ks3Var.f = I0;
            ks3Var.h = I02;
            ks3Var.requestLayout();
        }
        int childCount = ks3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ks3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                pmc.b(childAt, f8dVar);
            }
        }
        ks3Var.invalidate();
        return f8d.b;
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        ((xf2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((zz2) this.b).call();
    }

    public /* synthetic */ ku2(tj tjVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ku2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // yra
    public final void n() {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
