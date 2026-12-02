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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv2 implements oic, rw3, qf3, js2, Continuation, bc9, OnSuccessListener, k8, rsa, zb6, kv2, if3, qm4, cc9, md, lg7, ko8, pp3, lw7, jva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv2(bk bkVar, je6 je6Var, gx6 gx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = gx6Var;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // js2
    public final Object X(rn2 rn2Var) {
        String str;
        String str2;
        o17 o17Var;
        String str3;
        int i;
        int i2;
        Throwable th;
        fl4 fl4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        uga b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i3 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        cl4 cl4Var = (cl4) rn2Var.b(cl4.class);
        ll4 ll4Var = (ll4) rn2Var.b(ll4.class);
        yy7 o = rn2Var.o(w03.class);
        yy7 o2 = rn2Var.o(yj.class);
        yy7 o3 = rn2Var.o(yl4.class);
        ExecutorService executorService = (ExecutorService) rn2Var.j(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) rn2Var.j(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) rn2Var.j(crashlyticsRegistrar.c);
        cl4Var.a();
        Context context = cl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        o17 o17Var2 = new o17(executorService, executorService2);
        zf4 zf4Var = new zf4();
        String str4 = ((aa0) vt8.a.b(context)).a;
        zf4Var.a = str4;
        File filesDir = context.getFilesDir();
        zf4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? yo2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        zf4.c(file);
        zf4Var.c = file;
        File file2 = new File(file, "open-sessions");
        zf4.c(file2);
        zf4Var.d = file2;
        File file3 = new File(file, "reports");
        zf4.c(file3);
        zf4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        zf4.c(file4);
        zf4Var.f = file4;
        File file5 = new File(file, "native-reports");
        zf4.c(file5);
        zf4Var.h = file5;
        o83 o83Var = new o83(cl4Var);
        tp5 tp5Var = new tp5(context, packageName, ll4Var, o83Var);
        w03 w03Var = new w03(o);
        ak akVar = new ak(o2);
        q03 q03Var = new q03(o83Var, zf4Var);
        hm4 hm4Var = hm4.a;
        vfa vfaVar = vfa.a;
        hm4 hm4Var2 = hm4.a;
        fm4 a = hm4.a(vfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        zd1 zd1Var = new zd1(cl4Var, tp5Var, w03Var, o83Var, new zj(akVar), new zj(akVar), zf4Var, q03Var, new yc9((Object) o3, (byte) 1), o17Var2);
        o17 o17Var3 = (o17) zd1Var.n;
        cl4Var.a();
        String str6 = cl4Var.c.b;
        int e = yo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = yo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = yo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            o17Var = o17Var3;
            str3 = str6;
            i = 0;
            i2 = 3;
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
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i4 = 0;
                while (i4 < stringArray3.length) {
                    int i5 = i4;
                    arrayList.add(new b21(stringArray[i5], stringArray2[i5], stringArray3[i5]));
                    i4 = i5 + 1;
                    str6 = str6;
                    o17Var3 = o17Var3;
                }
                o17Var = o17Var3;
                str3 = str6;
            } else {
                o17Var = o17Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i2 = 3;
            th = null;
        }
        String i6 = z00.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i2)) {
            Log.d(str5, i6, th);
        }
        int size = arrayList.size();
        int i7 = i;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            b21 b21Var = (b21) obj;
            String str7 = b21Var.a;
            String str8 = b21Var.b;
            String str9 = b21Var.c;
            int i8 = size;
            StringBuilder l = utb.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i8;
        }
        String str10 = str3;
        try {
            pr a2 = pr.a(context, tp5Var, str10, string, arrayList, new aj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            new mpf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = tp5Var.d();
            raf rafVar = new raf((byte) 27);
            yt8 yt8Var = new yt8(rafVar, (byte) 15);
            if9 if9Var = new if9(zf4Var);
            Locale locale = Locale.US;
            String y = jg4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings");
            re3 re3Var = new re3();
            re3Var.a = y;
            String str14 = Build.MANUFACTURER;
            String str15 = tp5.h;
            String p = jg4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = yo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = yo2.e(context, "com.crashlytics.android.build_id", "string");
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
                str12 = str12;
            }
            String str17 = str12;
            String sb4 = sb3.toString();
            gd1 gd1Var = new gd1(context, new oha(str10, p, replaceAll, replaceAll2, tp5Var, sb4.length() > 0 ? yo2.k(sb4) : null, str13, str17, wt2.h(d != null ? 4 : 1)), rafVar, yt8Var, if9Var, re3Var, o83Var);
            AtomicReference atomicReference = (AtomicReference) gd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) gd1Var.g;
            if (!((Context) gd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oha) gd1Var.c).f) || (b2 = gd1Var.b(1)) == null) {
                uga b3 = gd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                o83 o83Var2 = (o83) gd1Var.f;
                Task task2 = o83Var2.h.getTask();
                synchronized (o83Var2.c) {
                    task = o83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = pv5.c(task2, task).onSuccessTask((e23) o17Var2.b, new tp4(gd1Var, o17Var2, 0 == true ? 1 : 0, (byte) 27));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new el4(b));
            zf4 zf4Var2 = (zf4) zd1Var.h;
            Context context2 = (Context) zd1Var.a;
            boolean c = yo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", yo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    knb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str19 = new p61().a;
            try {
                byte b4 = 17;
                boolean z = false;
                zd1Var.e = new n17("crash_marker", zf4Var2, z, b4);
                zd1Var.d = new n17("initialization_marker", zf4Var2, z, b4);
                o17 o17Var4 = o17Var;
                ns2 ns2Var = new ns2(str19, zf4Var2, o17Var4);
                aj2 aj2Var = new aj2(zf4Var2);
                em4 em4Var = new em4(new ewa[]{new mpf((byte) 24)});
                ((yy7) ((yc9) zd1Var.m).b).a(new zf8((byte) 16));
                zd1Var.f = new u03((Context) zd1Var.a, (tp5) zd1Var.g, (o83) zd1Var.b, (zf4) zd1Var.h, (n17) zd1Var.e, a2, ns2Var, aj2Var, sfa.d((Context) zd1Var.a, (tp5) zd1Var.g, (zf4) zd1Var.h, a2, aj2Var, ns2Var, em4Var, gd1Var, (em4) zd1Var.c, (q03) zd1Var.k, (o17) zd1Var.n), (w03) zd1Var.l, (zj) zd1Var.j, (q03) zd1Var.k, (o17) zd1Var.n);
                n17 n17Var = (n17) zd1Var.d;
                boolean exists = new File((File) ((zf4) n17Var.c).c, (String) n17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) o17Var4.b).a.submit(new tk(zd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) zd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new yw2((Object) u03Var, (Object) str19, (byte) 4));
                d23 d23Var = new d23(new if9(u03Var, (byte) 21), gd1Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) zd1Var.f).c(str19);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((e23) o17Var4.b).a(new v03(zd1Var, gd1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    zd1Var.b(gd1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                zd1Var.f = null;
            }
            fl4Var = new fl4(zd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            fl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = op8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return fl4Var;
    }

    @Override // pp3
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

    @Override // kv2
    public final void accept(Object obj) {
        ((nt3) obj).a((gl2) this.b);
    }

    @Override // lg7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((k40) this.b).run();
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
    @Override // cc9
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
        po2 po2Var;
        boolean z;
        boolean z2;
        cy5 cy5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final gk3 gk3Var = (gk3) this.b;
        if (gk3Var.O == 0.0f && gk3Var.o0 == 0.0f) {
            final long j = ((mi3) view).F;
            rl3 rl3Var = gk3Var.P0;
            i2 = ((e) rl3Var).currentAccount;
            byte b2 = 1;
            hw6.d0(i2).P0(true);
            cy5 K = cy5.K(rl3Var, view);
            K.E.set(0, ol.M(8.0f), 0, 0);
            K.Z(xtb.c0(ol.M(12.0f), ol.M(12.0f), rl3Var.getThemedColor(xtb.d6)));
            K.d0(0.0f, ol.M(8.0f));
            rl3Var.M0 = K;
            if (!mhc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) rl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != ygc.h(i3).e()) {
                    final TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = rl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = fu7.p(j, 0L, false);
                    i4 = ((e) rl3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) rl3Var).currentAccount;
                    boolean L3 = zg7.s1(i5).L3();
                    i6 = ((e) rl3Var).currentAccount;
                    boolean p2 = ygc.h(i6).p();
                    i7 = ((e) rl3Var).currentAccount;
                    boolean K2 = zg7.s1(i7).O1().K(j);
                    i8 = ((e) rl3Var).currentAccount;
                    boolean G = zg7.s1(i8).O1().G(j);
                    if (L3 || j <= 0 || p2 || (drawable = gk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        po2Var = null;
                    } else {
                        Drawable drawable2 = gk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            vub.x(gk3Var, drawable2, xtb.F8, rl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(lo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        po2Var = new po2(drawable2, drawable);
                    }
                    if (j < 0 && rl3Var.v3().i(j)) {
                        final byte b5 = 4;
                        rl3Var.M0.a(R.drawable.msg_stories_add, null, pf6.M0(2131754377, null), null, xtb.F8, xtb.E8, new Runnable() { // from class: ck3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                gk3 gk3Var2 = gk3Var;
                                switch (b6) {
                                    case 0:
                                        gk3Var2.P0.presentFragment(bw1.ga(j2));
                                        break;
                                    case 1:
                                        ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        rl3 rl3Var2 = gk3Var2.P0;
                                        i10 = ((e) rl3Var2).currentAccount;
                                        hw6.d0(i10).R1(j2);
                                        rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        gk3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        gk3Var2.P0.presentFragment(bw1.ga(j2));
                                        break;
                                    default:
                                        gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) rl3Var).currentAccount;
                        if (hw6.d0(i9).I(j)) {
                            z = true;
                            cy5 cy5Var2 = rl3Var.M0;
                            final byte b6 = 5;
                            cy5Var2.l(R.drawable.msg_discussion, pf6.M0(2131745316, null), new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            cy5Var2.l(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            cy5Var2.l(R.drawable.msg_channel, pf6.M0(!ne2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            cy5Var2.l(R.drawable.msg_mute, pf6.M0(2131747577, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b10) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            zg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            rl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            i11 = ((e) rl3Var3).currentAccount;
                                            zg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            rl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            cy5Var2.H();
                            final byte b10 = 1;
                            cy5Var2.l(R.drawable.msg_unmute, pf6.M0(2131747574, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b102) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            zg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            rl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            i11 = ((e) rl3Var3).currentAccount;
                                            zg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            rl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            cy5Var2.H();
                            final byte b11 = 0;
                            cy5Var2.l(R.drawable.msg_stories_stealth2, pf6.M0(2131743200, null), new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    stb stbVar;
                                    int i10;
                                    stb stbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    gk3 gk3Var2 = gk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) rl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof mi3) {
                                                        rl3Var2.F0.i((mi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = gk3Var2.getContext();
                                            stbVar = ((e) rl3Var2).resourceProvider;
                                            z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                            z7bVar.k1 = new fk3(gk3Var2, view2, b14);
                                            rl3Var2.showDialog(z7bVar);
                                            break;
                                        default:
                                            Context context2 = gk3Var2.getContext();
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            stbVar2 = ((e) rl3Var3).resourceProvider;
                                            z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                            z7bVar2.k1 = new fk3(gk3Var2, view2, b13);
                                            rl3Var3.showDialog(z7bVar2);
                                            break;
                                    }
                                }
                            }, L3 && j > 0 && p2 && K2 && !G);
                            cy5Var2.H();
                            z2 = L3 && j > 0 && !p2 && K2 && !G;
                            String M02 = pf6.M0(2131743200, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    stb stbVar;
                                    int i10;
                                    stb stbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    gk3 gk3Var2 = gk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) rl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof mi3) {
                                                        rl3Var2.F0.i((mi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = gk3Var2.getContext();
                                            stbVar = ((e) rl3Var2).resourceProvider;
                                            z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                            z7bVar.k1 = new fk3(gk3Var2, view2, b14);
                                            rl3Var2.showDialog(z7bVar);
                                            break;
                                        default:
                                            Context context2 = gk3Var2.getContext();
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            stbVar2 = ((e) rl3Var3).resourceProvider;
                                            z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                            z7bVar2.k1 = new fk3(gk3Var2, view2, b13);
                                            rl3Var3.showDialog(z7bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                cy5Var = cy5Var2;
                            } else {
                                cy5Var2.a(R.drawable.msg_stories_stealth2, po2Var, M02, null, xtb.F8, xtb.E8, runnable);
                                cy5Var = cy5Var2;
                            }
                            cy5Var.H();
                            boolean z3 = z && !rl3Var.F3();
                            String M03 = pf6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            cy5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            cy5Var.H();
                            final byte b13 = 2;
                            cy5Var.l(R.drawable.msg_unarchive, pf6.M0(2131743555, null), new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z && rl3Var.F3());
                            cy5Var.H();
                            b = 3;
                            cy5Var.l(R.drawable.msg_delete, pf6.M0(2131744391, null), new Runnable() { // from class: ck3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    gk3 gk3Var2 = gk3Var;
                                    switch (b62) {
                                        case 0:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        case 1:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            hw6.d0(i10).R1(j2);
                                            rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            gk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            gk3Var2.P0.presentFragment(bw1.ga(j2));
                                            break;
                                        default:
                                            gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    cy5 cy5Var22 = rl3Var.M0;
                    final byte b62 = 5;
                    cy5Var22.l(R.drawable.msg_discussion, pf6.M0(2131745316, null), new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    cy5Var22.l(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    cy5Var22.l(R.drawable.msg_channel, pf6.M0(!ne2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    cy5Var22.l(R.drawable.msg_mute, pf6.M0(2131747577, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            gk3 gk3Var2 = gk3Var;
                            switch (b102) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    zg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    i11 = ((e) rl3Var3).currentAccount;
                                    zg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    cy5Var22.H();
                    final byte b102 = 1;
                    cy5Var22.l(R.drawable.msg_unmute, pf6.M0(2131747574, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            gk3 gk3Var2 = gk3Var;
                            switch (b1022) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    zg7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    b41.b0(rl3Var2).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    i11 = ((e) rl3Var3).currentAccount;
                                    zg7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    b41.b0(rl3Var3).V(Arrays.asList(user), ol.T2(pf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    cy5Var22.H();
                    final byte b112 = 0;
                    cy5Var22.l(R.drawable.msg_stories_stealth2, pf6.M0(2131743200, null), new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            stb stbVar;
                            int i10;
                            stb stbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            gk3 gk3Var2 = gk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) rl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof mi3) {
                                                rl3Var2.F0.i((mi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = gk3Var2.getContext();
                                    stbVar = ((e) rl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new fk3(gk3Var2, view2, b14);
                                    rl3Var2.showDialog(z7bVar);
                                    break;
                                default:
                                    Context context2 = gk3Var2.getContext();
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    stbVar2 = ((e) rl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new fk3(gk3Var2, view2, b132);
                                    rl3Var3.showDialog(z7bVar2);
                                    break;
                            }
                        }
                    }, L3 && j > 0 && p2 && K2 && !G);
                    cy5Var22.H();
                    if (L3) {
                    }
                    String M022 = pf6.M0(2131743200, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            stb stbVar;
                            int i10;
                            stb stbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            gk3 gk3Var2 = gk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = zg7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) rl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof mi3) {
                                                rl3Var2.F0.i((mi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = gk3Var2.getContext();
                                    stbVar = ((e) rl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new fk3(gk3Var2, view2, b14);
                                    rl3Var2.showDialog(z7bVar);
                                    break;
                                default:
                                    Context context2 = gk3Var2.getContext();
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    stbVar2 = ((e) rl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new fk3(gk3Var2, view2, b132);
                                    rl3Var3.showDialog(z7bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    cy5Var.H();
                    if (z) {
                    }
                    String M032 = pf6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    cy5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    cy5Var.H();
                    final byte b132 = 2;
                    cy5Var.l(R.drawable.msg_unarchive, pf6.M0(2131743555, null), new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z && rl3Var.F3());
                    cy5Var.H();
                    b = 3;
                    cy5Var.l(R.drawable.msg_delete, pf6.M0(2131744391, null), new Runnable() { // from class: ck3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            gk3 gk3Var2 = gk3Var;
                            switch (b622) {
                                case 0:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                case 1:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    ol.e3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    hw6.d0(i10).R1(j2);
                                    rl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    gk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    gk3Var2.P0.presentFragment(bw1.ga(j2));
                                    break;
                                default:
                                    gk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (rl3Var.R3) {
                    cy5 cy5Var3 = rl3Var.M0;
                    String M04 = pf6.M0(2131754377, null);
                    int i10 = xtb.F8;
                    int i11 = xtb.E8;
                    cy5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new ei3(gk3Var, b2));
                    rl3Var.M0.a(R.drawable.msg_stories_archive, null, pf6.M0(2131754108, null), null, i10, i11, new ei3(gk3Var, b3));
                    rl3Var.M0.a(R.drawable.msg_stories_saved, null, pf6.M0(2131745600, null), null, i10, i11, new ei3(gk3Var, b4));
                    b = 3;
                } else {
                    gk3 gk3Var2 = rl3Var.F0;
                    if (gk3Var2 != null) {
                        gk3Var2.n();
                    }
                }
                cy5 cy5Var4 = rl3Var.M0;
                cy5Var4.i = b;
                cy5Var4.d0(ol.M(-8.0f), ol.M(-10.0f));
                cy5Var4.c0();
                return false;
            }
            vx0.E.a();
        }
        return false;
    }

    @Override // jva
    public final void d(fva fvaVar, float f, float f2) {
        ((dw3) this.b).i(fvaVar, f, f2);
    }

    @Override // rw3
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // oic
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yv2 yv2Var = (yv2) this.b;
        View view = (View) obj2;
        int i = ((cec) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !yv2Var.Y;
                yv2Var.Y = z;
                ((uqb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
        if (X1 == null || yv2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv2Var.r, yv2Var.getParentActivity());
        String M0 = pf6.M0(2131751509, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131754088, null);
        alertDialog$Builder.j(pf6.M0(2131751555, null), new e92((Object) yv2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(pf6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // bc9
    public final boolean f0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // qm4
    public final void g(float f) {
        blc blcVar = ((wkc) this.b).b;
        if (blcVar.f == f) {
            return;
        }
        blcVar.f = f;
        blcVar.c(false);
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        cec G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                g33 g33Var = (g33) obj2;
                HashSet hashSet = g33Var.S1;
                if (!g33Var.T1 && (G = g33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof p8a) {
                        ((p8a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                break;
        }
    }

    @Override // qf3
    public final void i(f29 f29Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) f29Var.get());
    }

    @Override // zb6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((ck) obj).u((f84) obj2);
                break;
            case 16:
                ((ck) obj).onSeekStarted((bk) obj2);
                break;
            case 17:
                ((ck) obj).j((ob3) obj2);
                break;
            default:
                ((ck) obj).h((gx6) obj2);
                break;
        }
    }

    @Override // k8
    public final void j(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((f9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override // rsa
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((p30) this.b).e;
        ls3 ls3Var = (ls3) dataAutoDownloadActivity.c.get(i);
        if (ls3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ls3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ls3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ms3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ms3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ms3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = zg7.s1(i4).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ms3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            mc9 mc9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            pd9 L = mc9Var.L(i6 + i10);
            if (L != null) {
                p30 p30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                p30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // if3
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        gs5 p = js5.p();
        for (int i2 = 0; i2 < r7cVar.a; i2++) {
            p.c(new df3(i, r7cVar, i2, gf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        ((kg2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((j33) obj2).invoke(obj);
                break;
            case 8:
                ((k43) obj2).invoke(obj);
                break;
            case 9:
                ((k43) obj2).invoke(obj);
                break;
            case 10:
                ((k43) obj2).invoke(obj);
                break;
            default:
                ((b53) obj2).invoke(obj);
                break;
        }
    }

    @Override // lw7
    public final e9d p0(View view, e9d e9dVar) {
        et3 et3Var = (et3) this.b;
        et3Var.e = e9dVar;
        fu5 I0 = ol.I0(e9dVar, false);
        fu5 I02 = ol.I0(e9dVar, true);
        if (!et3Var.f.equals(I0) || !et3Var.h.equals(I02)) {
            ol.m = I0.b;
            ol.n = I0.d;
            et3Var.f = I0;
            et3Var.h = I02;
            et3Var.requestLayout();
        }
        int childCount = et3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = et3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                knc.b(childAt, e9dVar);
            }
        }
        et3Var.invalidate();
        return e9d.b;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    public /* synthetic */ dv2(bk bkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // rsa
    public final void p() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
