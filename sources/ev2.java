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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ev2 implements oic, sw3, rf3, ks2, Continuation, bc9, OnSuccessListener, k8, rsa, ac6, lv2, jf3, qm4, cc9, nd, mg7, ko8, qp3, lw7, jva {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ev2(ck ckVar, ke6 ke6Var, hx6 hx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = hx6Var;
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ks2
    public final Object X(sn2 sn2Var) {
        String str;
        String str2;
        p17 p17Var;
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
        cl4 cl4Var = (cl4) sn2Var.b(cl4.class);
        ll4 ll4Var = (ll4) sn2Var.b(ll4.class);
        yy7 o = sn2Var.o(x03.class);
        yy7 o2 = sn2Var.o(zj.class);
        yy7 o3 = sn2Var.o(yl4.class);
        ExecutorService executorService = (ExecutorService) sn2Var.j(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) sn2Var.j(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) sn2Var.j(crashlyticsRegistrar.c);
        cl4Var.a();
        Context context = cl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        p17 p17Var2 = new p17(executorService, executorService2);
        ag4 ag4Var = new ag4();
        String str4 = ((ba0) vt8.a.b(context)).a;
        ag4Var.a = str4;
        File filesDir = context.getFilesDir();
        ag4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? zo2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ag4.c(file);
        ag4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ag4.c(file2);
        ag4Var.d = file2;
        File file3 = new File(file, "reports");
        ag4.c(file3);
        ag4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ag4.c(file4);
        ag4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ag4.c(file5);
        ag4Var.h = file5;
        p83 p83Var = new p83(cl4Var);
        up5 up5Var = new up5(context, packageName, ll4Var, p83Var);
        x03 x03Var = new x03(o);
        bk bkVar = new bk(o2);
        r03 r03Var = new r03(p83Var, ag4Var);
        hm4 hm4Var = hm4.a;
        vfa vfaVar = vfa.a;
        hm4 hm4Var2 = hm4.a;
        fm4 a = hm4.a(vfaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " already registered.");
        } else {
            a.b = r03Var;
            Log.d("FirebaseSessions", "Subscriber " + vfaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ae1 ae1Var = new ae1(cl4Var, up5Var, x03Var, p83Var, new ak(bkVar), new ak(bkVar), ag4Var, r03Var, new yc9((Object) o3, (byte) 1), p17Var2);
        p17 p17Var3 = (p17) ae1Var.n;
        cl4Var.a();
        String str6 = cl4Var.c.b;
        int e = zo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = zo2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = zo2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            p17Var = p17Var3;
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
                    arrayList.add(new c21(stringArray[i5], stringArray2[i5], stringArray3[i5]));
                    i4 = i5 + 1;
                    str6 = str6;
                    p17Var3 = p17Var3;
                }
                p17Var = p17Var3;
                str3 = str6;
            } else {
                p17Var = p17Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i2 = 3;
            th = null;
        }
        String i6 = a10.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i2)) {
            Log.d(str5, i6, th);
        }
        int size = arrayList.size();
        int i7 = i;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            c21 c21Var = (c21) obj;
            String str7 = c21Var.a;
            String str8 = c21Var.b;
            String str9 = c21Var.c;
            int i8 = size;
            StringBuilder l = zzb.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i8;
        }
        String str10 = str3;
        try {
            qr a2 = qr.a(context, up5Var, str10, string, arrayList, new bj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            new lpf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = up5Var.d();
            qaf qafVar = new qaf((byte) 27);
            yt8 yt8Var = new yt8(qafVar, (byte) 15);
            if9 if9Var = new if9(ag4Var);
            Locale locale = Locale.US;
            String x = en4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings");
            se3 se3Var = new se3();
            se3Var.a = x;
            String str14 = Build.MANUFACTURER;
            String str15 = up5.h;
            String p = en4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = zo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = zo2.e(context, "com.crashlytics.android.build_id", "string");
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
            hd1 hd1Var = new hd1(context, new oha(str10, p, replaceAll, replaceAll2, up5Var, sb4.length() > 0 ? zo2.k(sb4) : null, str13, str17, zt2.g(d != null ? 4 : 1)), qafVar, yt8Var, if9Var, se3Var, p83Var);
            AtomicReference atomicReference = (AtomicReference) hd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) hd1Var.g;
            if (!((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oha) hd1Var.c).f) || (b2 = hd1Var.b(1)) == null) {
                uga b3 = hd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                p83 p83Var2 = (p83) hd1Var.f;
                Task task2 = p83Var2.h.getTask();
                synchronized (p83Var2.c) {
                    task = p83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = qv5.c(task2, task).onSuccessTask((f23) p17Var2.b, new up4(hd1Var, p17Var2, 0 == true ? 1 : 0, (byte) 27));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new el4(b));
            ag4 ag4Var2 = (ag4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = zo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
            String str19 = new q61().a;
            try {
                byte b4 = 17;
                boolean z = false;
                ae1Var.e = new o17("crash_marker", ag4Var2, z, b4);
                ae1Var.d = new o17("initialization_marker", ag4Var2, z, b4);
                p17 p17Var4 = p17Var;
                os2 os2Var = new os2(str19, ag4Var2, p17Var4);
                bj2 bj2Var = new bj2(ag4Var2);
                em4 em4Var = new em4(new ewa[]{new lpf((byte) 24)});
                ((yy7) ((yc9) ae1Var.m).b).a(new zf8((byte) 16));
                ae1Var.f = new v03((Context) ae1Var.a, (up5) ae1Var.g, (p83) ae1Var.b, (ag4) ae1Var.h, (o17) ae1Var.e, a2, os2Var, bj2Var, sfa.d((Context) ae1Var.a, (up5) ae1Var.g, (ag4) ae1Var.h, a2, bj2Var, os2Var, em4Var, hd1Var, (em4) ae1Var.c, (r03) ae1Var.k, (p17) ae1Var.n), (x03) ae1Var.l, (ak) ae1Var.j, (r03) ae1Var.k, (p17) ae1Var.n);
                o17 o17Var = (o17) ae1Var.d;
                boolean exists = new File((File) ((ag4) o17Var.c).c, (String) o17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((f23) p17Var4.b).a.submit(new uk(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                v03 v03Var = (v03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((f23) v03Var.e.b).a(new zw2((Object) v03Var, (Object) str19, (byte) 4));
                e23 e23Var = new e23(new if9(v03Var, (byte) 21), hd1Var, defaultUncaughtExceptionHandler, v03Var.j);
                v03Var.n = e23Var;
                Thread.setDefaultUncaughtExceptionHandler(e23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((v03) ae1Var.f).c(str19);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((f23) p17Var4.b).a(new w03(ae1Var, hd1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ae1Var.b(hd1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                ae1Var.f = null;
            }
            fl4Var = new fl4(ae1Var);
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

    @Override // qp3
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

    @Override // lv2
    public final void accept(Object obj) {
        ((ot3) obj).a((hl2) this.b);
    }

    @Override // mg7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((l40) this.b).run();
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
        qo2 qo2Var;
        boolean z;
        boolean z2;
        dy5 dy5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final hk3 hk3Var = (hk3) this.b;
        if (hk3Var.O == 0.0f && hk3Var.o0 == 0.0f) {
            final long j = ((ni3) view).F;
            sl3 sl3Var = hk3Var.P0;
            i2 = ((e) sl3Var).currentAccount;
            byte b2 = 1;
            iw6.d0(i2).P0(true);
            dy5 K = dy5.K(sl3Var, view);
            K.E.set(0, pl.M(8.0f), 0, 0);
            K.Z(wtb.c0(pl.M(12.0f), pl.M(12.0f), sl3Var.getThemedColor(wtb.d6)));
            K.d0(0.0f, pl.M(8.0f));
            sl3Var.M0 = K;
            if (!mhc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) sl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != ygc.h(i3).e()) {
                    final TLRPC.User X1 = sl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = sl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = fu7.p(j, 0L, false);
                    i4 = ((e) sl3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) sl3Var).currentAccount;
                    boolean N3 = ah7.s1(i5).N3();
                    i6 = ((e) sl3Var).currentAccount;
                    boolean p2 = ygc.h(i6).p();
                    i7 = ((e) sl3Var).currentAccount;
                    boolean K2 = ah7.s1(i7).O1().K(j);
                    i8 = ((e) sl3Var).currentAccount;
                    boolean G = ah7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = hk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        qo2Var = null;
                    } else {
                        Drawable drawable2 = hk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            uub.x(hk3Var, drawable2, wtb.F8, sl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        qo2Var = new qo2(drawable2, drawable);
                    }
                    if (j < 0 && sl3Var.v3().i(j)) {
                        final byte b5 = 4;
                        sl3Var.M0.a(R.drawable.msg_stories_add, null, qf6.M0(2131754377, null), null, wtb.F8, wtb.E8, new Runnable() { // from class: dk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                hk3 hk3Var2 = hk3Var;
                                switch (b6) {
                                    case 0:
                                        hk3Var2.P0.presentFragment(cw1.ga(j2));
                                        break;
                                    case 1:
                                        pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        sl3 sl3Var2 = hk3Var2.P0;
                                        i10 = ((e) sl3Var2).currentAccount;
                                        iw6.d0(i10).R1(j2);
                                        sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        hk3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        hk3Var2.P0.presentFragment(cw1.ga(j2));
                                        break;
                                    default:
                                        hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) sl3Var).currentAccount;
                        if (iw6.d0(i9).I(j)) {
                            z = true;
                            dy5 dy5Var2 = sl3Var.M0;
                            final byte b6 = 5;
                            dy5Var2.l(R.drawable.msg_discussion, qf6.M0(2131745313, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            dy5Var2.l(R.drawable.msg_openprofile, qf6.M0(2131747500, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            dy5Var2.l(R.drawable.msg_channel, qf6.M0(!oe2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            dy5Var2.l(R.drawable.msg_mute, qf6.M0(2131747577, null), new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b10) {
                                        case 0:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            ah7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            sl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            sl3 sl3Var3 = hk3Var2.P0;
                                            i11 = ((e) sl3Var3).currentAccount;
                                            ah7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            sl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            dy5Var2.H();
                            final byte b10 = 1;
                            dy5Var2.l(R.drawable.msg_unmute, qf6.M0(2131747574, null), new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b102) {
                                        case 0:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            ah7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            sl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                            break;
                                        default:
                                            sl3 sl3Var3 = hk3Var2.P0;
                                            i11 = ((e) sl3Var3).currentAccount;
                                            ah7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            sl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            dy5Var2.H();
                            final byte b11 = 0;
                            dy5Var2.l(R.drawable.msg_stories_stealth2, qf6.M0(2131743197, null), new Runnable() { // from class: fk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    stb stbVar;
                                    int i10;
                                    stb stbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    hk3 hk3Var2 = hk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) sl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof ni3) {
                                                        sl3Var2.F0.i((ni3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = hk3Var2.getContext();
                                            stbVar = ((e) sl3Var2).resourceProvider;
                                            z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                            z7bVar.k1 = new gk3(hk3Var2, view2, b14);
                                            sl3Var2.showDialog(z7bVar);
                                            break;
                                        default:
                                            Context context2 = hk3Var2.getContext();
                                            sl3 sl3Var3 = hk3Var2.P0;
                                            stbVar2 = ((e) sl3Var3).resourceProvider;
                                            z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                            z7bVar2.k1 = new gk3(hk3Var2, view2, b13);
                                            sl3Var3.showDialog(z7bVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            dy5Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = qf6.M0(2131743197, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: fk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    stb stbVar;
                                    int i10;
                                    stb stbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    hk3 hk3Var2 = hk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) sl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof ni3) {
                                                        sl3Var2.F0.i((ni3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = hk3Var2.getContext();
                                            stbVar = ((e) sl3Var2).resourceProvider;
                                            z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                            z7bVar.k1 = new gk3(hk3Var2, view2, b14);
                                            sl3Var2.showDialog(z7bVar);
                                            break;
                                        default:
                                            Context context2 = hk3Var2.getContext();
                                            sl3 sl3Var3 = hk3Var2.P0;
                                            stbVar2 = ((e) sl3Var3).resourceProvider;
                                            z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                            z7bVar2.k1 = new gk3(hk3Var2, view2, b13);
                                            sl3Var3.showDialog(z7bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                dy5Var = dy5Var2;
                            } else {
                                dy5Var2.a(R.drawable.msg_stories_stealth2, qo2Var, M02, null, wtb.F8, wtb.E8, runnable);
                                dy5Var = dy5Var2;
                            }
                            dy5Var.H();
                            boolean z3 = z && !sl3Var.F3();
                            String M03 = qf6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            dy5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            dy5Var.H();
                            final byte b13 = 2;
                            dy5Var.l(R.drawable.msg_unarchive, qf6.M0(2131743552, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z && sl3Var.F3());
                            dy5Var.H();
                            b = 3;
                            dy5Var.l(R.drawable.msg_delete, qf6.M0(2131744388, null), new Runnable() { // from class: dk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    hk3 hk3Var2 = hk3Var;
                                    switch (b62) {
                                        case 0:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        case 1:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            sl3 sl3Var2 = hk3Var2.P0;
                                            i10 = ((e) sl3Var2).currentAccount;
                                            iw6.d0(i10).R1(j2);
                                            sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            hk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            hk3Var2.P0.presentFragment(cw1.ga(j2));
                                            break;
                                        default:
                                            hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    dy5 dy5Var22 = sl3Var.M0;
                    final byte b62 = 5;
                    dy5Var22.l(R.drawable.msg_discussion, qf6.M0(2131745313, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    dy5Var22.l(R.drawable.msg_openprofile, qf6.M0(2131747500, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    dy5Var22.l(R.drawable.msg_channel, qf6.M0(!oe2.V(chat) ? 2131747525 : 2131747513, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    dy5Var22.l(R.drawable.msg_mute, qf6.M0(2131747577, null), new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            hk3 hk3Var2 = hk3Var;
                            switch (b102) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    ah7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    sl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    sl3 sl3Var3 = hk3Var2.P0;
                                    i11 = ((e) sl3Var3).currentAccount;
                                    ah7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    sl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    dy5Var22.H();
                    final byte b102 = 1;
                    dy5Var22.l(R.drawable.msg_unmute, qf6.M0(2131747574, null), new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            hk3 hk3Var2 = hk3Var;
                            switch (b1022) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    ah7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    sl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    c41.b0(sl3Var2).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryMutedHint", null, 2131747576, trim)), null, null).j();
                                    break;
                                default:
                                    sl3 sl3Var3 = hk3Var2.P0;
                                    i11 = ((e) sl3Var3).currentAccount;
                                    ah7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    sl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    c41.b0(sl3Var3).V(Arrays.asList(user), pl.U2(qf6.a0("NotificationsStoryUnmutedHint", null, 2131747573, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    dy5Var22.H();
                    final byte b112 = 0;
                    dy5Var22.l(R.drawable.msg_stories_stealth2, qf6.M0(2131743197, null), new Runnable() { // from class: fk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            stb stbVar;
                            int i10;
                            stb stbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            hk3 hk3Var2 = hk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) sl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ni3) {
                                                sl3Var2.F0.i((ni3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = hk3Var2.getContext();
                                    stbVar = ((e) sl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new gk3(hk3Var2, view2, b14);
                                    sl3Var2.showDialog(z7bVar);
                                    break;
                                default:
                                    Context context2 = hk3Var2.getContext();
                                    sl3 sl3Var3 = hk3Var2.P0;
                                    stbVar2 = ((e) sl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new gk3(hk3Var2, view2, b132);
                                    sl3Var3.showDialog(z7bVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    dy5Var22.H();
                    if (N3) {
                    }
                    String M022 = qf6.M0(2131743197, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: fk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            stb stbVar;
                            int i10;
                            stb stbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            hk3 hk3Var2 = hk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ah7.s1(ygc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) sl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof ni3) {
                                                sl3Var2.F0.i((ni3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = hk3Var2.getContext();
                                    stbVar = ((e) sl3Var2).resourceProvider;
                                    z7b z7bVar = new z7b(context, 0.0f, 1, stbVar);
                                    z7bVar.k1 = new gk3(hk3Var2, view2, b14);
                                    sl3Var2.showDialog(z7bVar);
                                    break;
                                default:
                                    Context context2 = hk3Var2.getContext();
                                    sl3 sl3Var3 = hk3Var2.P0;
                                    stbVar2 = ((e) sl3Var3).resourceProvider;
                                    z7b z7bVar2 = new z7b(context2, 0.0f, 1, stbVar2);
                                    z7bVar2.k1 = new gk3(hk3Var2, view2, b132);
                                    sl3Var3.showDialog(z7bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    dy5Var.H();
                    if (z) {
                    }
                    String M032 = qf6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    dy5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    dy5Var.H();
                    final byte b132 = 2;
                    dy5Var.l(R.drawable.msg_unarchive, qf6.M0(2131743552, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z && sl3Var.F3());
                    dy5Var.H();
                    b = 3;
                    dy5Var.l(R.drawable.msg_delete, qf6.M0(2131744388, null), new Runnable() { // from class: dk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            hk3 hk3Var2 = hk3Var;
                            switch (b622) {
                                case 0:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                case 1:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new hj3(hk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    sl3 sl3Var2 = hk3Var2.P0;
                                    i10 = ((e) sl3Var2).currentAccount;
                                    iw6.d0(i10).R1(j2);
                                    sl3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    hk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    hk3Var2.P0.presentFragment(cw1.ga(j2));
                                    break;
                                default:
                                    hk3Var2.P0.presentFragment(ProfileActivity.Q2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (sl3Var.R3) {
                    dy5 dy5Var3 = sl3Var.M0;
                    String M04 = qf6.M0(2131754377, null);
                    int i10 = wtb.F8;
                    int i11 = wtb.E8;
                    dy5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new fi3(hk3Var, b2));
                    sl3Var.M0.a(R.drawable.msg_stories_archive, null, qf6.M0(2131754108, null), null, i10, i11, new fi3(hk3Var, b3));
                    sl3Var.M0.a(R.drawable.msg_stories_saved, null, qf6.M0(2131745597, null), null, i10, i11, new fi3(hk3Var, b4));
                    b = 3;
                } else {
                    hk3 hk3Var2 = sl3Var.F0;
                    if (hk3Var2 != null) {
                        hk3Var2.n();
                    }
                }
                dy5 dy5Var4 = sl3Var.M0;
                dy5Var4.i = b;
                dy5Var4.d0(pl.M(-8.0f), pl.M(-10.0f));
                dy5Var4.c0();
                return false;
            }
            wx0.E.a();
        }
        return false;
    }

    @Override // jva
    public final void d(fva fvaVar, float f, float f2) {
        ((ew3) this.b).i(fvaVar, f, f2);
    }

    @Override // sw3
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
        zv2 zv2Var = (zv2) this.b;
        View view = (View) obj2;
        int i = ((cec) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !zv2Var.Y;
                zv2Var.Y = z;
                ((uqb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = zv2Var.getMessagesController().X1(Long.valueOf(zv2Var.I));
        if (X1 == null || zv2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zv2Var.r, zv2Var.getParentActivity());
        String M0 = qf6.M0(2131751509, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131754088, null);
        alertDialog$Builder.j(qf6.M0(2131751555, null), new f92((Object) zv2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(qf6.M0(2131752562, null), null);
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
                h33 h33Var = (h33) obj2;
                HashSet hashSet = h33Var.S1;
                if (!h33Var.T1 && (G = h33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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

    @Override // rf3
    public final void i(f29 f29Var) {
        x03 x03Var = (x03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        x03Var.b.set((x03) f29Var.get());
    }

    @Override // ac6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((dk) obj).u((g84) obj2);
                break;
            case 16:
                ((dk) obj).onSeekStarted((ck) obj2);
                break;
            case 17:
                ((dk) obj).j((pb3) obj2);
                break;
            default:
                ((dk) obj).h((hx6) obj2);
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
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((q30) this.b).e;
        ms3 ms3Var = (ms3) dataAutoDownloadActivity.c.get(i);
        if (ms3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ms3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ms3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ns3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ns3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ns3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = ah7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ns3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            mc9 mc9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            pd9 L = mc9Var.L(i6 + i10);
            if (L != null) {
                q30 q30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                q30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // jf3
    public final te9 l(int i, r7c r7cVar, int[] iArr) {
        hf3 hf3Var = (hf3) this.b;
        hs5 p = ks5.p();
        for (int i2 = 0; i2 < r7cVar.a; i2++) {
            p.c(new ef3(i, r7cVar, i2, hf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        ((lg2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((k33) obj2).invoke(obj);
                break;
            case 8:
                ((l43) obj2).invoke(obj);
                break;
            case 9:
                ((l43) obj2).invoke(obj);
                break;
            case 10:
                ((l43) obj2).invoke(obj);
                break;
            default:
                ((c53) obj2).invoke(obj);
                break;
        }
    }

    @Override // lw7
    public final d9d p0(View view, d9d d9dVar) {
        ft3 ft3Var = (ft3) this.b;
        ft3Var.e = d9dVar;
        gu5 I0 = pl.I0(d9dVar, false);
        gu5 I02 = pl.I0(d9dVar, true);
        if (!ft3Var.f.equals(I0) || !ft3Var.h.equals(I02)) {
            pl.m = I0.b;
            pl.n = I0.d;
            ft3Var.f = I0;
            ft3Var.h = I02;
            ft3Var.requestLayout();
        }
        int childCount = ft3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ft3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                knc.b(childAt, d9dVar);
            }
        }
        ft3Var.invalidate();
        return d9d.b;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((t03) this.b).call();
    }

    public /* synthetic */ ev2(ck ckVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ev2(Object obj, byte b) {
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
