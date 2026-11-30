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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hu2 implements lgc, av3, ce3, dr2, Continuation, ga9, OnSuccessListener, k8, tqa, ha6, xt2, ud3, yk4, ha9, fd, qe7, pm8, co3, qu7, lta {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hu2(uj ujVar, rc6 rc6Var, pv6 pv6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = pv6Var;
    }

    @Override // qu7
    public final a7d O(View view, a7d a7dVar) {
        qr3 qr3Var = (qr3) this.b;
        qr3Var.e = a7dVar;
        os5 I0 = hl.I0(a7dVar, false);
        os5 I02 = hl.I0(a7dVar, true);
        if (!qr3Var.f.equals(I0) || !qr3Var.h.equals(I02)) {
            hl.m = I0.b;
            hl.n = I0.d;
            qr3Var.f = I0;
            qr3Var.h = I02;
            qr3Var.requestLayout();
        }
        int childCount = qr3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = qr3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                hlc.b(childAt, a7dVar);
            }
        }
        qr3Var.invalidate();
        return a7d.b;
    }

    @Override // co3
    public final void a(long j, long j2) {
        long[] jArr = (long[]) this.b;
        ExecutorService executorService = DictationLid.a;
        long[] jArr2 = (long[]) DictationAsr.h.get("tinylid.bin");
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

    @Override // xt2
    public final void accept(Object obj) {
        ((zr3) obj).a((ak2) this.b);
    }

    @Override // qe7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n30) this.b).run();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dr2
    public final Object b0(km2 km2Var) {
        String str;
        String str2;
        wz6 wz6Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        pj4 pj4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        afa b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        mj4 mj4Var = (mj4) km2Var.a(mj4.class);
        vj4 vj4Var = (vj4) km2Var.a(vj4.class);
        dx7 l = km2Var.l(kz2.class);
        dx7 l2 = km2Var.l(rj.class);
        dx7 l3 = km2Var.l(hk4.class);
        ExecutorService executorService = (ExecutorService) km2Var.h(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) km2Var.h(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) km2Var.h(crashlyticsRegistrar.c);
        mj4Var.a();
        Context context = mj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        wz6 wz6Var2 = new wz6(executorService, executorService2);
        ie4 ie4Var = new ie4();
        String str4 = ((d90) bs8.a.b(context)).a;
        ie4Var.a = str4;
        File filesDir = context.getFilesDir();
        ie4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? tn2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ie4.c(file);
        ie4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ie4.c(file2);
        ie4Var.d = file2;
        File file3 = new File(file, "reports");
        ie4.c(file3);
        ie4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ie4.c(file4);
        ie4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ie4.c(file5);
        ie4Var.h = file5;
        b73 b73Var = new b73(mj4Var);
        bo5 bo5Var = new bo5(context, packageName, vj4Var, b73Var);
        kz2 kz2Var = new kz2(l);
        tj tjVar = new tj(l2);
        ez2 ez2Var = new ez2(b73Var, ie4Var);
        pk4 pk4Var = pk4.a;
        bea beaVar = bea.a;
        pk4 pk4Var2 = pk4.a;
        nk4 a = pk4.a(beaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + beaVar + " already registered.");
        } else {
            a.b = ez2Var;
            Log.d("FirebaseSessions", "Subscriber " + beaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        bd1 bd1Var = new bd1(mj4Var, bo5Var, kz2Var, b73Var, new sj(tjVar), new sj(tjVar), ie4Var, ez2Var, new du8((Object) l3, (byte) 5), wz6Var2);
        wz6 wz6Var3 = (wz6) bd1Var.n;
        mj4Var.a();
        String str6 = mj4Var.c.b;
        int e = tn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = tn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = tn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            wz6Var = wz6Var3;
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
                    arrayList.add(new e11(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    wz6Var3 = wz6Var3;
                }
                wz6Var = wz6Var3;
                str3 = str6;
            } else {
                wz6Var = wz6Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = b00.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            e11 e11Var = (e11) obj;
            String str7 = e11Var.a;
            String str8 = e11Var.b;
            String str9 = e11Var.c;
            int i9 = size;
            StringBuilder m = irb.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            dr a2 = dr.a(context, bo5Var, str10, string, arrayList, new vz6(context, (byte) 21));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            jnf jnfVar = new jnf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = bo5Var.d();
            o8f o8fVar = new o8f((byte) 27);
            es8 es8Var = new es8(o8fVar, (byte) 15);
            al6 al6Var = new al6(ie4Var);
            Locale locale = Locale.US;
            ed3 ed3Var = new ed3(uv6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), jnfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = bo5.h;
            String q = se4.q(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = tn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = tn2.e(context, "com.crashlytics.android.build_id", "string");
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
            jc1 jc1Var = new jc1(context, new ufa(str10, q, replaceAll, replaceAll2, bo5Var, sb4.length() > 0 ? tn2.k(sb4) : null, str13, str12, ls2.h(d != null ? 4 : i2)), o8fVar, es8Var, al6Var, ed3Var, b73Var);
            AtomicReference atomicReference = (AtomicReference) jc1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) jc1Var.g;
            if (!((Context) jc1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ufa) jc1Var.c).f) || (b2 = jc1Var.b(i2)) == null) {
                afa b3 = jc1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                b73 b73Var2 = (b73) jc1Var.f;
                Task task2 = b73Var2.h.getTask();
                synchronized (b73Var2.c) {
                    task = b73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = xt5.c(task2, task).onSuccessTask((s03) wz6Var2.b, new wn4(jc1Var, wz6Var2, 0 == true ? 1 : 0, (byte) 28));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new oj4(b));
            ie4 ie4Var2 = (ie4) bd1Var.h;
            Context context2 = (Context) bd1Var.a;
            boolean c = tn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", tn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    llb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new s51().a;
            try {
                byte b4 = 18;
                bd1Var.e = new uh2("crash_marker", ie4Var2, b4);
                bd1Var.d = new uh2("initialization_marker", ie4Var2, b4);
                wz6 wz6Var4 = wz6Var;
                hr2 hr2Var = new hr2(str18, ie4Var2, wz6Var4);
                uh2 uh2Var = new uh2(ie4Var2);
                ao4 ao4Var = new ao4(new gua[]{new jnf((byte) 24)});
                ((dx7) ((du8) bd1Var.m).b).a(new vd8((byte) 17));
                bd1Var.f = new iz2((Context) bd1Var.a, (bo5) bd1Var.g, (b73) bd1Var.b, (ie4) bd1Var.h, (uh2) bd1Var.e, a2, hr2Var, uh2Var, yda.d((Context) bd1Var.a, (bo5) bd1Var.g, (ie4) bd1Var.h, a2, uh2Var, hr2Var, ao4Var, jc1Var, (ao4) bd1Var.c, (ez2) bd1Var.k, (wz6) bd1Var.n), (kz2) bd1Var.l, (sj) bd1Var.j, (ez2) bd1Var.k, (wz6) bd1Var.n);
                uh2 uh2Var2 = (uh2) bd1Var.d;
                boolean exists = new File((File) ((ie4) uh2Var2.c).c, (String) uh2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((s03) wz6Var4.b).a.submit(new mk(bd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                iz2 iz2Var = (iz2) bd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((s03) iz2Var.e.b).a(new mv2((Object) iz2Var, (Object) str18, (byte) 5));
                r03 r03Var = new r03(new rq9((Object) iz2Var, (byte) 23), jc1Var, defaultUncaughtExceptionHandler, iz2Var.j);
                iz2Var.n = r03Var;
                Thread.setDefaultUncaughtExceptionHandler(r03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((iz2) bd1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((s03) wz6Var4.b).a(new jz2(bd1Var, jc1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    bd1Var.b(jc1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                bd1Var.f = null;
            }
            pj4Var = new pj4(bd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            pj4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = tn8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return pj4Var;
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
    @Override // ha9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.Chat chat;
        String str;
        jn2 jn2Var;
        boolean z;
        boolean z2;
        jw5 jw5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final ui3 ui3Var = (ui3) this.b;
        if (ui3Var.O == 0.0f && ui3Var.o0 == 0.0f) {
            final long j = ((ah3) view).F;
            gk3 gk3Var = ui3Var.P0;
            i2 = ((e) gk3Var).currentAccount;
            byte b2 = 1;
            qu6.d0(i2).P0(true);
            jw5 K = jw5.K(gk3Var, view);
            K.E.set(0, hl.M(8.0f), 0, 0);
            K.Z(xrb.c0(hl.M(12.0f), hl.M(12.0f), gk3Var.getThemedColor(xrb.d6)));
            K.d0(0.0f, hl.M(8.0f));
            gk3Var.M0 = K;
            if (!jfc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) gk3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != wec.h(i3).e()) {
                    final TLRPC.User X1 = gk3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = gk3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = ls7.p(j, 0L, false);
                    i4 = ((e) gk3Var).currentAccount;
                    boolean c0 = NotificationsCustomSettingsActivity.c0(i4, j);
                    i5 = ((e) gk3Var).currentAccount;
                    boolean M3 = ef7.s1(i5).M3();
                    i6 = ((e) gk3Var).currentAccount;
                    boolean p2 = wec.h(i6).p();
                    i7 = ((e) gk3Var).currentAccount;
                    boolean K2 = ef7.s1(i7).O1().K(j);
                    i8 = ((e) gk3Var).currentAccount;
                    boolean G = ef7.s1(i8).O1().G(j);
                    if (M3 || j <= 0 || p2 || (drawable = ui3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        jn2Var = null;
                    } else {
                        Drawable drawable2 = ui3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            vsb.x(ui3Var, drawable2, xrb.F8, gk3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(fn2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        jn2Var = new jn2(drawable2, drawable);
                    }
                    if (j < 0 && gk3Var.u3().i(j)) {
                        final byte b5 = 4;
                        gk3Var.M0.a(R.drawable.msg_stories_add, null, xd6.M0(2131754377, null), null, xrb.F8, xrb.E8, new Runnable() { // from class: qi3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                ui3 ui3Var2 = ui3Var;
                                switch (b6) {
                                    case 0:
                                        ui3Var2.P0.presentFragment(cv1.fa(j2));
                                        break;
                                    case 1:
                                        hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        gk3 gk3Var2 = ui3Var2.P0;
                                        i10 = ((e) gk3Var2).currentAccount;
                                        qu6.d0(i10).R1(j2);
                                        gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        ui3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        ui3Var2.P0.presentFragment(cv1.fa(j2));
                                        break;
                                    default:
                                        ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) gk3Var).currentAccount;
                        if (qu6.d0(i9).I(j)) {
                            z = true;
                            jw5 jw5Var2 = gk3Var.M0;
                            final byte b6 = 5;
                            jw5Var2.l(R.drawable.msg_discussion, xd6.M0(2131745321, null), new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            jw5Var2.l(R.drawable.msg_openprofile, xd6.M0(2131747505, null), new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            jw5Var2.l(R.drawable.msg_channel, xd6.M0(!gd2.V(chat) ? 2131747530 : 2131747518, null), new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            jw5Var2.l(R.drawable.msg_mute, xd6.M0(2131747582, null), new Runnable() { // from class: ri3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b10) {
                                        case 0:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            ef7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            gk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            e31.b0(gk3Var2).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                            break;
                                        default:
                                            gk3 gk3Var3 = ui3Var2.P0;
                                            i11 = ((e) gk3Var3).currentAccount;
                                            ef7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            gk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            e31.b0(gk3Var3).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !c0 && j > 0);
                            jw5Var2.H();
                            final byte b10 = 1;
                            jw5Var2.l(R.drawable.msg_unmute, xd6.M0(2131747579, null), new Runnable() { // from class: ri3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b102) {
                                        case 0:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            ef7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            gk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            e31.b0(gk3Var2).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                            break;
                                        default:
                                            gk3 gk3Var3 = ui3Var2.P0;
                                            i11 = ((e) gk3Var3).currentAccount;
                                            ef7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            gk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            e31.b0(gk3Var3).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, c0 && j > 0);
                            jw5Var2.H();
                            final byte b11 = 0;
                            jw5Var2.l(R.drawable.msg_stories_stealth2, xd6.M0(2131743206, null), new Runnable() { // from class: si3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    trb trbVar;
                                    int i10;
                                    trb trbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ui3 ui3Var2 = ui3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ef7.s1(wec.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) gk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof ah3) {
                                                        gk3Var2.F0.i((ah3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ui3Var2.getContext();
                                            trbVar = ((e) gk3Var2).resourceProvider;
                                            a6b a6bVar = new a6b(context, 0.0f, 1, trbVar);
                                            a6bVar.o1 = new ti3(ui3Var2, view2, b14);
                                            gk3Var2.showDialog(a6bVar);
                                            break;
                                        default:
                                            Context context2 = ui3Var2.getContext();
                                            gk3 gk3Var3 = ui3Var2.P0;
                                            trbVar2 = ((e) gk3Var3).resourceProvider;
                                            a6b a6bVar2 = new a6b(context2, 0.0f, 1, trbVar2);
                                            a6bVar2.o1 = new ti3(ui3Var2, view2, b13);
                                            gk3Var3.showDialog(a6bVar2);
                                            break;
                                    }
                                }
                            }, M3 && j > 0 && p2 && K2 && !G);
                            jw5Var2.H();
                            z2 = M3 && j > 0 && !p2 && K2 && !G;
                            String M02 = xd6.M0(2131743206, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: si3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    trb trbVar;
                                    int i10;
                                    trb trbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ui3 ui3Var2 = ui3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ef7.s1(wec.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) gk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof ah3) {
                                                        gk3Var2.F0.i((ah3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ui3Var2.getContext();
                                            trbVar = ((e) gk3Var2).resourceProvider;
                                            a6b a6bVar = new a6b(context, 0.0f, 1, trbVar);
                                            a6bVar.o1 = new ti3(ui3Var2, view2, b14);
                                            gk3Var2.showDialog(a6bVar);
                                            break;
                                        default:
                                            Context context2 = ui3Var2.getContext();
                                            gk3 gk3Var3 = ui3Var2.P0;
                                            trbVar2 = ((e) gk3Var3).resourceProvider;
                                            a6b a6bVar2 = new a6b(context2, 0.0f, 1, trbVar2);
                                            a6bVar2.o1 = new ti3(ui3Var2, view2, b13);
                                            gk3Var3.showDialog(a6bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                jw5Var = jw5Var2;
                            } else {
                                jw5Var2.a(R.drawable.msg_stories_stealth2, jn2Var, M02, null, xrb.F8, xrb.E8, runnable);
                                jw5Var = jw5Var2;
                            }
                            jw5Var.H();
                            boolean z3 = z && !gk3Var.E3();
                            String M03 = xd6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            jw5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            jw5Var.H();
                            final byte b13 = 2;
                            jw5Var.l(R.drawable.msg_unarchive, xd6.M0(2131743561, null), new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z && gk3Var.E3());
                            jw5Var.H();
                            b = 3;
                            jw5Var.l(R.drawable.msg_delete, xd6.M0(2131744397, null), new Runnable() { // from class: qi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    ui3 ui3Var2 = ui3Var;
                                    switch (b62) {
                                        case 0:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        case 1:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            gk3 gk3Var2 = ui3Var2.P0;
                                            i10 = ((e) gk3Var2).currentAccount;
                                            qu6.d0(i10).R1(j2);
                                            gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ui3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ui3Var2.P0.presentFragment(cv1.fa(j2));
                                            break;
                                        default:
                                            ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    jw5 jw5Var22 = gk3Var.M0;
                    final byte b62 = 5;
                    jw5Var22.l(R.drawable.msg_discussion, xd6.M0(2131745321, null), new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    jw5Var22.l(R.drawable.msg_openprofile, xd6.M0(2131747505, null), new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    jw5Var22.l(R.drawable.msg_channel, xd6.M0(!gd2.V(chat) ? 2131747530 : 2131747518, null), new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    jw5Var22.l(R.drawable.msg_mute, xd6.M0(2131747582, null), new Runnable() { // from class: ri3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            ui3 ui3Var2 = ui3Var;
                            switch (b102) {
                                case 0:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    ef7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    gk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    e31.b0(gk3Var2).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                    break;
                                default:
                                    gk3 gk3Var3 = ui3Var2.P0;
                                    i11 = ((e) gk3Var3).currentAccount;
                                    ef7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    gk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    e31.b0(gk3Var3).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !c0 && j > 0);
                    jw5Var22.H();
                    final byte b102 = 1;
                    jw5Var22.l(R.drawable.msg_unmute, xd6.M0(2131747579, null), new Runnable() { // from class: ri3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            ui3 ui3Var2 = ui3Var;
                            switch (b1022) {
                                case 0:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    ef7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    gk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    e31.b0(gk3Var2).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                    break;
                                default:
                                    gk3 gk3Var3 = ui3Var2.P0;
                                    i11 = ((e) gk3Var3).currentAccount;
                                    ef7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    gk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    e31.b0(gk3Var3).V(Arrays.asList(user), hl.T2(xd6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, c0 && j > 0);
                    jw5Var22.H();
                    final byte b112 = 0;
                    jw5Var22.l(R.drawable.msg_stories_stealth2, xd6.M0(2131743206, null), new Runnable() { // from class: si3
                        @Override // java.lang.Runnable
                        public final void run() {
                            trb trbVar;
                            int i10;
                            trb trbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            ui3 ui3Var2 = ui3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ef7.s1(wec.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) gk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ah3) {
                                                gk3Var2.F0.i((ah3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ui3Var2.getContext();
                                    trbVar = ((e) gk3Var2).resourceProvider;
                                    a6b a6bVar = new a6b(context, 0.0f, 1, trbVar);
                                    a6bVar.o1 = new ti3(ui3Var2, view2, b14);
                                    gk3Var2.showDialog(a6bVar);
                                    break;
                                default:
                                    Context context2 = ui3Var2.getContext();
                                    gk3 gk3Var3 = ui3Var2.P0;
                                    trbVar2 = ((e) gk3Var3).resourceProvider;
                                    a6b a6bVar2 = new a6b(context2, 0.0f, 1, trbVar2);
                                    a6bVar2.o1 = new ti3(ui3Var2, view2, b132);
                                    gk3Var3.showDialog(a6bVar2);
                                    break;
                            }
                        }
                    }, M3 && j > 0 && p2 && K2 && !G);
                    jw5Var22.H();
                    if (M3) {
                    }
                    String M022 = xd6.M0(2131743206, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: si3
                        @Override // java.lang.Runnable
                        public final void run() {
                            trb trbVar;
                            int i10;
                            trb trbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            ui3 ui3Var2 = ui3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ef7.s1(wec.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) gk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ah3) {
                                                gk3Var2.F0.i((ah3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ui3Var2.getContext();
                                    trbVar = ((e) gk3Var2).resourceProvider;
                                    a6b a6bVar = new a6b(context, 0.0f, 1, trbVar);
                                    a6bVar.o1 = new ti3(ui3Var2, view2, b14);
                                    gk3Var2.showDialog(a6bVar);
                                    break;
                                default:
                                    Context context2 = ui3Var2.getContext();
                                    gk3 gk3Var3 = ui3Var2.P0;
                                    trbVar2 = ((e) gk3Var3).resourceProvider;
                                    a6b a6bVar2 = new a6b(context2, 0.0f, 1, trbVar2);
                                    a6bVar2.o1 = new ti3(ui3Var2, view2, b132);
                                    gk3Var3.showDialog(a6bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    jw5Var.H();
                    if (z) {
                    }
                    String M032 = xd6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    jw5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    jw5Var.H();
                    final byte b132 = 2;
                    jw5Var.l(R.drawable.msg_unarchive, xd6.M0(2131743561, null), new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z && gk3Var.E3());
                    jw5Var.H();
                    b = 3;
                    jw5Var.l(R.drawable.msg_delete, xd6.M0(2131744397, null), new Runnable() { // from class: qi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            ui3 ui3Var2 = ui3Var;
                            switch (b622) {
                                case 0:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                case 1:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hl.e3(new uh3(ui3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    gk3 gk3Var2 = ui3Var2.P0;
                                    i10 = ((e) gk3Var2).currentAccount;
                                    qu6.d0(i10).R1(j2);
                                    gk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ui3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ui3Var2.P0.presentFragment(cv1.fa(j2));
                                    break;
                                default:
                                    ui3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (gk3Var.R3) {
                    jw5 jw5Var3 = gk3Var.M0;
                    String M04 = xd6.M0(2131754377, null);
                    int i10 = xrb.F8;
                    int i11 = xrb.E8;
                    jw5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new sg3(ui3Var, b2));
                    gk3Var.M0.a(R.drawable.msg_stories_archive, null, xd6.M0(2131754108, null), null, i10, i11, new sg3(ui3Var, b3));
                    gk3Var.M0.a(R.drawable.msg_stories_saved, null, xd6.M0(2131745605, null), null, i10, i11, new sg3(ui3Var, b4));
                    b = 3;
                } else {
                    ui3 ui3Var2 = gk3Var.F0;
                    if (ui3Var2 != null) {
                        ui3Var2.n();
                    }
                }
                jw5 jw5Var4 = gk3Var.M0;
                jw5Var4.i = b;
                jw5Var4.d0(hl.M(-8.0f), hl.M(-10.0f));
                jw5Var4.c0();
                return false;
            }
            yw0.E.a();
        }
        return false;
    }

    @Override // lta
    public final void e(hta htaVar, float f, float f2) {
        ((pu3) this.b).i(htaVar, f, f2);
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        mu2 mu2Var = (mu2) this.b;
        View view = (View) obj2;
        int i = ((acc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !mu2Var.Y;
                mu2Var.Y = z;
                ((tob) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = mu2Var.getMessagesController().X1(Long.valueOf(mu2Var.I));
        if (X1 == null || mu2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mu2Var.r, mu2Var.getParentActivity());
        String M0 = xd6.M0(2131751509, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.M0(2131754088, null);
        alertDialog$Builder.j(xd6.M0(2131751555, null), new x72((Object) mu2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // av3
    public final void g() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // ga9
    public final void h(float f, float f2, int i, View view) {
        acc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                t13 t13Var = (t13) obj2;
                HashSet hashSet = t13Var.W1;
                if (!t13Var.X1 && (G = t13Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof w6a) {
                        ((w6a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).p0(f, i, view);
                break;
        }
    }

    @Override // ce3
    public final void i(k09 k09Var) {
        kz2 kz2Var = (kz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        kz2Var.b.set((kz2) k09Var.get());
    }

    @Override // ha6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((vj) obj).u((p64) obj2);
                break;
            case 15:
                ((vj) obj).onSeekStarted((uj) obj2);
                break;
            case 16:
                ((vj) obj).j((ba3) obj2);
                break;
            default:
                ((vj) obj).i((pv6) obj2);
                break;
        }
    }

    @Override // yk4
    public final void j(float f) {
        yic yicVar = ((tic) this.b).b;
        if (yicVar.f == f) {
            return;
        }
        yicVar.f = f;
        yicVar.c(false);
    }

    @Override // ud3
    public final yc9 k(int i, r5c r5cVar, int[] iArr) {
        sd3 sd3Var = (sd3) this.b;
        pq5 p = sq5.p();
        for (int i2 = 0; i2 < r5cVar.a; i2++) {
            p.c(new pd3(i, r5cVar, i2, sd3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // tqa
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s20) this.b).e;
        xq3 xq3Var = (xq3) dataAutoDownloadActivity.c.get(i);
        if (xq3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (xq3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (xq3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            yq3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            yq3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            yq3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = ef7.s1(i4).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        yq3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ra9 ra9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            ub9 L = ra9Var.L(i6 + i10);
            if (L != null) {
                s20 s20Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                s20Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // ga9
    public final void m(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((w13) obj2).invoke(obj);
                break;
            case 7:
                ((x23) obj2).invoke(obj);
                break;
            case 8:
                ((x23) obj2).invoke(obj);
                break;
            case 9:
                ((x23) obj2).invoke(obj);
                break;
            default:
                ((n33) obj2).invoke(obj);
                break;
        }
    }

    @Override // k8
    public final void q(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override // ga9
    public final boolean r(View view) {
        byte b = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((gz2) this.b).call();
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((ef2) obj).run();
                break;
            default:
                ((tu3) obj).a.d.p();
                break;
        }
    }

    public /* synthetic */ hu2(uj ujVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ hu2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tqa
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }
}
