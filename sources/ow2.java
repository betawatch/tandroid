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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ow2 implements xmc, qx3, mg3, et2, Continuation, tf9, OnSuccessListener, m8, pwa, se6, ew2, eg3, vn4, uf9, vd, xi7, e6, zr8, nq3, wz7, iza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ow2(ok okVar, ch6 ch6Var, pz6 pz6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = pz6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final Object H(mo2 mo2Var) {
        String str;
        String str2;
        w37 w37Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        mm4 mm4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        oka b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        jm4 jm4Var = (jm4) mo2Var.a(jm4.class);
        sm4 sm4Var = (sm4) mo2Var.a(sm4.class);
        o28 o = mo2Var.o(q13.class);
        o28 o2 = mo2Var.o(lk.class);
        o28 o3 = mo2Var.o(en4.class);
        ExecutorService executorService = (ExecutorService) mo2Var.l(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) mo2Var.l(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) mo2Var.l(crashlyticsRegistrar.c);
        jm4Var.a();
        Context context = jm4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        w37 w37Var2 = new w37(executorService, executorService2);
        hh4 hh4Var = new hh4();
        String str4 = ((ma0) ix8.a.b(context)).a;
        hh4Var.a = str4;
        File filesDir = context.getFilesDir();
        hh4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? up2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        hh4.c(file);
        hh4Var.c = file;
        File file2 = new File(file, "open-sessions");
        hh4.c(file2);
        hh4Var.d = file2;
        File file3 = new File(file, "reports");
        hh4.c(file3);
        hh4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        hh4.c(file4);
        hh4Var.f = file4;
        File file5 = new File(file, "native-reports");
        hh4.c(file5);
        hh4Var.h = file5;
        k93 k93Var = new k93(jm4Var);
        js5 js5Var = new js5(context, packageName, sm4Var, k93Var);
        q13 q13Var = new q13(o);
        nk nkVar = new nk(o2);
        k13 k13Var = new k13(k93Var, hh4Var);
        mn4 mn4Var = mn4.a;
        pja pjaVar = pja.a;
        mn4 mn4Var2 = mn4.a;
        kn4 a = mn4.a(pjaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + pjaVar + " already registered.");
        } else {
            a.b = k13Var;
            Log.d("FirebaseSessions", "Subscriber " + pjaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ne1 ne1Var = new ne1(jm4Var, js5Var, q13Var, k93Var, new mk(nkVar), new mk(nkVar), hh4Var, k13Var, new s89((Object) o3, (byte) 3), w37Var2);
        w37 w37Var3 = (w37) ne1Var.n;
        jm4Var.a();
        String str6 = jm4Var.c.b;
        int e = up2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = up2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = up2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = up2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = up2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            w37Var = w37Var3;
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
                    arrayList.add(new m21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    w37Var3 = w37Var3;
                }
                w37Var = w37Var3;
                str3 = str6;
            } else {
                w37Var = w37Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String j = o40.j("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, j, th);
        }
        int size = arrayList.size();
        int i7 = i;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            m21 m21Var = (m21) obj;
            String str7 = m21Var.a;
            String str8 = m21Var.b;
            String str9 = m21Var.c;
            int i8 = size;
            StringBuilder l = l4c.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i8;
        }
        String str10 = str3;
        try {
            ds a2 = ds.a(context, js5Var, str10, string, arrayList, new vj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            wtf wtfVar = new wtf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = js5Var.d();
            aff affVar = new aff((byte) 27);
            jv8 jv8Var = new jv8(affVar, (byte) 14);
            yi9 yi9Var = new yi9();
            yi9Var.a = new File((File) hh4Var.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            pv2 pv2Var = new pv2(jo4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), wtfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = js5.h;
            String p = jo4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = up2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = up2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {e5 != 0 ? context.getResources().getString(e5) : null, str10, str13, str12};
            ArrayList arrayList2 = new ArrayList();
            int i9 = 0;
            while (i9 < 4) {
                String str16 = strArr[i9];
                String[] strArr2 = strArr;
                if (str16 != null) {
                    arrayList2.add(str16.replace("-", "").toLowerCase(Locale.US));
                }
                i9++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb3 = new StringBuilder();
            int size2 = arrayList2.size();
            int i10 = 0;
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                sb3.append((String) obj2);
                arrayList2 = arrayList2;
            }
            String sb4 = sb3.toString();
            ud1 ud1Var = new ud1(context, new ila(str10, p, replaceAll, replaceAll2, js5Var, sb4.length() > 0 ? up2.k(sb4) : null, str13, str12, zu2.e(d != null ? 4 : i2)), affVar, jv8Var, yi9Var, pv2Var, k93Var);
            AtomicReference atomicReference = (AtomicReference) ud1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ud1Var.g;
            if (!((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ila) ud1Var.b).f) || (b2 = ud1Var.b(i2)) == null) {
                oka b3 = ud1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                k93 k93Var2 = (k93) ud1Var.f;
                Task task2 = k93Var2.h.getTask();
                synchronized (k93Var2.c) {
                    task = k93Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = ey5.c(task2, task).onSuccessTask((y23) w37Var2.b, new rq4(ud1Var, w37Var2, 0 == true ? 1 : 0, (byte) 25));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new lm4(b));
            hh4 hh4Var2 = (hh4) ne1Var.h;
            Context context2 = (Context) ne1Var.a;
            boolean c = up2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", up2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    trb.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new d71().a;
            try {
                byte b4 = 16;
                boolean z = false;
                ne1Var.e = new v37("crash_marker", hh4Var2, z, b4);
                ne1Var.d = new v37("initialization_marker", hh4Var2, z, b4);
                w37 w37Var4 = w37Var;
                it2 it2Var = new it2(str18, hh4Var2, w37Var4);
                vj2 vj2Var = new vj2(hh4Var2);
                rq4 rq4Var = new rq4(new e0b[]{new wtf((byte) 24)});
                ((o28) ((s89) ne1Var.m).b).a(new jd8((byte) 21));
                ne1Var.f = new o13((Context) ne1Var.a, (js5) ne1Var.g, (k93) ne1Var.b, (hh4) ne1Var.h, (v37) ne1Var.e, a2, it2Var, vj2Var, mja.d((Context) ne1Var.a, (js5) ne1Var.g, (hh4) ne1Var.h, a2, vj2Var, it2Var, rq4Var, ud1Var, (rq4) ne1Var.c, (k13) ne1Var.k, (w37) ne1Var.n), (q13) ne1Var.l, (mk) ne1Var.j, (k13) ne1Var.k, (w37) ne1Var.n);
                v37 v37Var = (v37) ne1Var.d;
                boolean exists = new File((File) ((hh4) v37Var.c).c, (String) v37Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((y23) w37Var4.b).a.submit(new gl(ne1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                o13 o13Var = (o13) ne1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((y23) o13Var.e.b).a(new ty2((Object) o13Var, (Object) str18, (byte) 3));
                x23 x23Var = new x23(new ckd(o13Var), ud1Var, defaultUncaughtExceptionHandler, o13Var.j);
                o13Var.n = x23Var;
                Thread.setDefaultUncaughtExceptionHandler(x23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((o13) ne1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((y23) w37Var4.b).a(new p13(ne1Var, ud1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ne1Var.b(ud1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                ne1Var.f = null;
            }
            mm4Var = new mm4(ne1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            mm4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = dt8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return mm4Var;
    }

    @Override // nq3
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
            DictationAsr.p();
        }
    }

    @Override // ew2
    public final void accept(Object obj) {
        ((mu3) obj).a((bm2) this.b);
    }

    @Override // xi7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((w40) this.b).run();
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
    @Override // uf9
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
        lp2 lp2Var;
        boolean z;
        boolean z2;
        t06 t06Var;
        final byte b;
        int i9;
        Drawable drawable;
        final dl3 dl3Var = (dl3) this.b;
        if (dl3Var.O == 0.0f && dl3Var.o0 == 0.0f) {
            final long j = ((kj3) view).F;
            om3 om3Var = dl3Var.P0;
            i2 = ((e) om3Var).currentAccount;
            byte b2 = 1;
            qy6.d0(i2).P0(true);
            t06 K = t06.K(om3Var, view);
            K.G.set(0, bm.M(8.0f), 0, 0);
            K.Z(eyb.Z(bm.M(12.0f), bm.M(12.0f), om3Var.getThemedColor(eyb.X5)));
            K.d0(0.0f, bm.M(8.0f));
            om3Var.M0 = K;
            if (!tlc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) om3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != glc.h(i3).e()) {
                    final TLRPC.User X1 = om3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = om3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = qx7.p(j, 0L, false);
                    i4 = ((e) om3Var).currentAccount;
                    boolean e0 = NotificationsCustomSettingsActivity.e0(i4, j);
                    i5 = ((e) om3Var).currentAccount;
                    boolean N3 = mj7.s1(i5).N3();
                    i6 = ((e) om3Var).currentAccount;
                    boolean p2 = glc.h(i6).p();
                    i7 = ((e) om3Var).currentAccount;
                    boolean K2 = mj7.s1(i7).O1().K(j);
                    i8 = ((e) om3Var).currentAccount;
                    boolean G = mj7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = dl3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        lp2Var = null;
                    } else {
                        Drawable drawable2 = dl3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            gzb.x(dl3Var, drawable2, eyb.z8, om3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        lp2Var = new lp2(drawable2, drawable);
                    }
                    if (j < 0 && om3Var.v3().i(j)) {
                        final byte b5 = 4;
                        om3Var.M0.a(R.drawable.msg_stories_add, null, ii6.M0(2131754377, null), null, eyb.z8, eyb.y8, new Runnable() { // from class: zk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                dl3 dl3Var2 = dl3Var;
                                switch (b6) {
                                    case 0:
                                        dl3Var2.P0.presentFragment(gw1.da(j2));
                                        break;
                                    case 1:
                                        bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        om3 om3Var2 = dl3Var2.P0;
                                        i10 = ((e) om3Var2).currentAccount;
                                        qy6.d0(i10).R1(j2);
                                        om3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        dl3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        dl3Var2.P0.presentFragment(gw1.da(j2));
                                        break;
                                    default:
                                        dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) om3Var).currentAccount;
                        if (qy6.d0(i9).I(j)) {
                            z = true;
                            t06 t06Var2 = om3Var.M0;
                            final byte b6 = 5;
                            t06Var2.l(R.drawable.msg_discussion, ii6.M0(2131745235, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            t06Var2.l(R.drawable.msg_openprofile, ii6.M0(2131747428, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            t06Var2.l(R.drawable.msg_channel, ii6.M0(!bf2.V(chat) ? 2131747453 : 2131747441, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            t06Var2.l(R.drawable.msg_mute, ii6.M0(2131747505, null), new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b10) {
                                        case 0:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            mj7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            om3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(om3Var2).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                            break;
                                        default:
                                            om3 om3Var3 = dl3Var2.P0;
                                            i11 = ((e) om3Var3).currentAccount;
                                            mj7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            om3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(om3Var3).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !e0 && j > 0);
                            t06Var2.H();
                            final byte b10 = 1;
                            t06Var2.l(R.drawable.msg_unmute, ii6.M0(2131747502, null), new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b102) {
                                        case 0:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            mj7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            om3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(om3Var2).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                            break;
                                        default:
                                            om3 om3Var3 = dl3Var2.P0;
                                            i11 = ((e) om3Var3).currentAccount;
                                            mj7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            om3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(om3Var3).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, e0 && j > 0);
                            t06Var2.H();
                            final byte b11 = 0;
                            t06Var2.l(R.drawable.msg_stories_stealth2, ii6.M0(2131743117, null), new Runnable() { // from class: bl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ayb aybVar;
                                    int i10;
                                    ayb aybVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    dl3 dl3Var2 = dl3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            om3 om3Var2 = dl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = mj7.s1(glc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) om3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof kj3) {
                                                        om3Var2.F0.i((kj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = dl3Var2.getContext();
                                            aybVar = ((e) om3Var2).resourceProvider;
                                            ccb ccbVar = new ccb(context, 0.0f, 1, aybVar);
                                            ccbVar.k1 = new cl3(dl3Var2, view2, b14);
                                            om3Var2.showDialog(ccbVar);
                                            break;
                                        default:
                                            Context context2 = dl3Var2.getContext();
                                            om3 om3Var3 = dl3Var2.P0;
                                            aybVar2 = ((e) om3Var3).resourceProvider;
                                            ccb ccbVar2 = new ccb(context2, 0.0f, 1, aybVar2);
                                            ccbVar2.k1 = new cl3(dl3Var2, view2, b13);
                                            om3Var3.showDialog(ccbVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            t06Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = ii6.M0(2131743117, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: bl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ayb aybVar;
                                    int i10;
                                    ayb aybVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    dl3 dl3Var2 = dl3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            om3 om3Var2 = dl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = mj7.s1(glc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) om3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof kj3) {
                                                        om3Var2.F0.i((kj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = dl3Var2.getContext();
                                            aybVar = ((e) om3Var2).resourceProvider;
                                            ccb ccbVar = new ccb(context, 0.0f, 1, aybVar);
                                            ccbVar.k1 = new cl3(dl3Var2, view2, b14);
                                            om3Var2.showDialog(ccbVar);
                                            break;
                                        default:
                                            Context context2 = dl3Var2.getContext();
                                            om3 om3Var3 = dl3Var2.P0;
                                            aybVar2 = ((e) om3Var3).resourceProvider;
                                            ccb ccbVar2 = new ccb(context2, 0.0f, 1, aybVar2);
                                            ccbVar2.k1 = new cl3(dl3Var2, view2, b13);
                                            om3Var3.showDialog(ccbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                t06Var = t06Var2;
                            } else {
                                t06Var2.a(R.drawable.msg_stories_stealth2, lp2Var, M02, null, eyb.z8, eyb.y8, runnable);
                                t06Var = t06Var2;
                            }
                            t06Var.H();
                            boolean z3 = z && !om3Var.G3();
                            String M03 = ii6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            t06Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            t06Var.H();
                            final byte b13 = 2;
                            t06Var.l(R.drawable.msg_unarchive, ii6.M0(2131743472, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z && om3Var.G3());
                            t06Var.H();
                            b = 3;
                            t06Var.l(R.drawable.msg_delete, ii6.M0(2131744308, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    dl3 dl3Var2 = dl3Var;
                                    switch (b62) {
                                        case 0:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = dl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            qy6.d0(i10).R1(j2);
                                            om3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            dl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            dl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    t06 t06Var22 = om3Var.M0;
                    final byte b62 = 5;
                    t06Var22.l(R.drawable.msg_discussion, ii6.M0(2131745235, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    t06Var22.l(R.drawable.msg_openprofile, ii6.M0(2131747428, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    t06Var22.l(R.drawable.msg_channel, ii6.M0(!bf2.V(chat) ? 2131747453 : 2131747441, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    t06Var22.l(R.drawable.msg_mute, ii6.M0(2131747505, null), new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            dl3 dl3Var2 = dl3Var;
                            switch (b102) {
                                case 0:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    mj7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    om3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(om3Var2).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                    break;
                                default:
                                    om3 om3Var3 = dl3Var2.P0;
                                    i11 = ((e) om3Var3).currentAccount;
                                    mj7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    om3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(om3Var3).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !e0 && j > 0);
                    t06Var22.H();
                    final byte b102 = 1;
                    t06Var22.l(R.drawable.msg_unmute, ii6.M0(2131747502, null), new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            dl3 dl3Var2 = dl3Var;
                            switch (b1022) {
                                case 0:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    mj7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    om3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(om3Var2).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                    break;
                                default:
                                    om3 om3Var3 = dl3Var2.P0;
                                    i11 = ((e) om3Var3).currentAccount;
                                    mj7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    om3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(om3Var3).V(Arrays.asList(user), bm.V2(ii6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, e0 && j > 0);
                    t06Var22.H();
                    final byte b112 = 0;
                    t06Var22.l(R.drawable.msg_stories_stealth2, ii6.M0(2131743117, null), new Runnable() { // from class: bl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ayb aybVar;
                            int i10;
                            ayb aybVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            dl3 dl3Var2 = dl3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    om3 om3Var2 = dl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = mj7.s1(glc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) om3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof kj3) {
                                                om3Var2.F0.i((kj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = dl3Var2.getContext();
                                    aybVar = ((e) om3Var2).resourceProvider;
                                    ccb ccbVar = new ccb(context, 0.0f, 1, aybVar);
                                    ccbVar.k1 = new cl3(dl3Var2, view2, b14);
                                    om3Var2.showDialog(ccbVar);
                                    break;
                                default:
                                    Context context2 = dl3Var2.getContext();
                                    om3 om3Var3 = dl3Var2.P0;
                                    aybVar2 = ((e) om3Var3).resourceProvider;
                                    ccb ccbVar2 = new ccb(context2, 0.0f, 1, aybVar2);
                                    ccbVar2.k1 = new cl3(dl3Var2, view2, b132);
                                    om3Var3.showDialog(ccbVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    t06Var22.H();
                    if (N3) {
                    }
                    String M022 = ii6.M0(2131743117, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: bl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ayb aybVar;
                            int i10;
                            ayb aybVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            dl3 dl3Var2 = dl3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    om3 om3Var2 = dl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = mj7.s1(glc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) om3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof kj3) {
                                                om3Var2.F0.i((kj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = dl3Var2.getContext();
                                    aybVar = ((e) om3Var2).resourceProvider;
                                    ccb ccbVar = new ccb(context, 0.0f, 1, aybVar);
                                    ccbVar.k1 = new cl3(dl3Var2, view2, b14);
                                    om3Var2.showDialog(ccbVar);
                                    break;
                                default:
                                    Context context2 = dl3Var2.getContext();
                                    om3 om3Var3 = dl3Var2.P0;
                                    aybVar2 = ((e) om3Var3).resourceProvider;
                                    ccb ccbVar2 = new ccb(context2, 0.0f, 1, aybVar2);
                                    ccbVar2.k1 = new cl3(dl3Var2, view2, b132);
                                    om3Var3.showDialog(ccbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    t06Var.H();
                    if (z) {
                    }
                    String M032 = ii6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    t06Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    t06Var.H();
                    final byte b132 = 2;
                    t06Var.l(R.drawable.msg_unarchive, ii6.M0(2131743472, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z && om3Var.G3());
                    t06Var.H();
                    b = 3;
                    t06Var.l(R.drawable.msg_delete, ii6.M0(2131744308, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            dl3 dl3Var2 = dl3Var;
                            switch (b622) {
                                case 0:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new ek3(dl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = dl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    qy6.d0(i10).R1(j2);
                                    om3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    dl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    dl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    dl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (om3Var.R3) {
                    t06 t06Var3 = om3Var.M0;
                    String M04 = ii6.M0(2131754377, null);
                    int i10 = eyb.z8;
                    int i11 = eyb.y8;
                    t06Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new cj3(dl3Var, b2));
                    om3Var.M0.a(R.drawable.msg_stories_archive, null, ii6.M0(2131754108, null), null, i10, i11, new cj3(dl3Var, b3));
                    om3Var.M0.a(R.drawable.msg_stories_saved, null, ii6.M0(2131745525, null), null, i10, i11, new cj3(dl3Var, b4));
                    b = 3;
                } else {
                    dl3 dl3Var2 = om3Var.F0;
                    if (dl3Var2 != null) {
                        dl3Var2.n();
                    }
                }
                t06 t06Var4 = om3Var.M0;
                t06Var4.i = b;
                t06Var4.d0(bm.M(-8.0f), bm.M(-10.0f));
                t06Var4.c0();
                return false;
            }
            gy0.E.a();
        }
        return false;
    }

    @Override // mg3
    public final void d(b69 b69Var) {
        q13 q13Var = (q13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        q13Var.b.set((q13) b69Var.get());
    }

    @Override // iza
    public final void e(dza dzaVar, float f, float f2) {
        ((cx3) this.b).i(dzaVar, f, f2);
    }

    @Override // qx3
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        iic G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 5:
                c43 c43Var = (c43) obj2;
                HashSet hashSet = c43Var.S1;
                if (!c43Var.T1 && (G = c43Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof dca) {
                        ((dca) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).r0(f, i, view);
                break;
        }
    }

    @Override // vn4
    public final void h(float f) {
        kpc kpcVar = ((fpc) this.b).b;
        if (kpcVar.f == f) {
            return;
        }
        kpcVar.f = f;
        kpcVar.c(false);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((hm3) this.b).S(canvas, f, rect, paint);
    }

    @Override // se6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((pk) obj).u((d94) obj2);
                break;
            case 15:
                ((pk) obj).onSeekStarted((ok) obj2);
                break;
            case 16:
                ((pk) obj).i((kc3) obj2);
                break;
            default:
                ((pk) obj).a((pz6) obj2);
                break;
        }
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tw2 tw2Var = (tw2) this.b;
        View view = (View) obj2;
        int i = ((iic) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !tw2Var.Y;
                tw2Var.Y = z;
                ((cvb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
        if (X1 == null || tw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tw2Var.r, tw2Var.getParentActivity());
        String M0 = ii6.M0(2131751511, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = ii6.M0(2131754088, null);
        alertDialog$Builder.j(ii6.M0(2131751557, null), new l92((Object) tw2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // pwa
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((t82) this.b).e;
        kt3 kt3Var = (kt3) dataAutoDownloadActivity.c.get(i);
        if (kt3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (kt3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (kt3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            lt3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            lt3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            lt3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = mj7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        lt3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            eg9 eg9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            fh9 M = eg9Var.M(i6 + i10);
            if (M != null) {
                t82 t82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                t82Var.t(M, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        ((bh2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                ((f43) obj2).invoke(obj);
                break;
            case 7:
                ((g53) obj2).invoke(obj);
                break;
            case 8:
                ((g53) obj2).invoke(obj);
                break;
            case 9:
                ((g53) obj2).invoke(obj);
                break;
            default:
                ((x53) obj2).invoke(obj);
                break;
        }
    }

    @Override // eg3
    public final ji9 q(int i, bcc bccVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        wu5 p = zu5.p();
        for (int i2 = 0; i2 < bccVar.a; i2++) {
            p.c(new zf3(i, bccVar, i2, cg3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        du3 du3Var = (du3) this.b;
        du3Var.e = pddVar;
        vw5 I0 = bm.I0(pddVar, false);
        vw5 I02 = bm.I0(pddVar, true);
        if (!du3Var.f.equals(I0) || !du3Var.h.equals(I02)) {
            bm.m = I0.b;
            bm.n = I0.d;
            du3Var.f = I0;
            du3Var.h = I02;
            du3Var.requestLayout();
        }
        int childCount = du3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = du3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                trc.b(childAt, pddVar);
            }
        }
        du3Var.invalidate();
        return pdd.b;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((m13) this.b).call();
    }

    @Override // tf9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ow2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ow2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // pwa
    public final void p() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
