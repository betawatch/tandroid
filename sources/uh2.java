// default package

import android.content.Context;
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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.p;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class uh2 implements m7, pfc, af3, zr2, Continuation, j99, OnSuccessListener, k8, tpa, z96, tu2, re3, bl4, k99, fe, ke7, pl8, wo3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uh2(uk ukVar, ic6 ic6Var, hv6 hv6Var, IOException iOException, boolean z) {
        this.a = (byte) 20;
        this.b = hv6Var;
    }

    @Override // wo3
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

    @Override // tu2
    public final void accept(Object obj) {
        ((us3) obj).a((yk2) this.b);
    }

    @Override // ke7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n40) this.b).run();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        String str;
        String str2;
        oz6 oz6Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        rj4 rj4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        aea b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        oj4 oj4Var = (oj4) hn2Var.a(oj4.class);
        xj4 xj4Var = (xj4) hn2Var.a(xj4.class);
        fw7 l = hn2Var.l(f03.class);
        fw7 l2 = hn2Var.l(rk.class);
        fw7 l3 = hn2Var.l(jk4.class);
        ExecutorService executorService = (ExecutorService) hn2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) hn2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) hn2Var.g(crashlyticsRegistrar.c);
        oj4Var.a();
        Context context = oj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        oz6 oz6Var2 = new oz6(executorService, executorService2);
        je4 je4Var = new je4();
        String str4 = ((da0) ar8.a.b(context)).a;
        je4Var.a = str4;
        File filesDir = context.getFilesDir();
        je4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? po2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        je4.c(file);
        je4Var.c = file;
        File file2 = new File(file, "open-sessions");
        je4.c(file2);
        je4Var.d = file2;
        File file3 = new File(file, "reports");
        je4.c(file3);
        je4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        je4.c(file4);
        je4Var.f = file4;
        File file5 = new File(file, "native-reports");
        je4.c(file5);
        je4Var.g = file5;
        x73 x73Var = new x73(oj4Var);
        sn5 sn5Var = new sn5(context, packageName, xj4Var, x73Var);
        f03 f03Var = new f03(l);
        tk tkVar = new tk(l2);
        zz2 zz2Var = new zz2(x73Var, je4Var);
        sk4 sk4Var = sk4.a;
        bda bdaVar = bda.a;
        sk4 sk4Var2 = sk4.a;
        qk4 a = sk4.a(bdaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + bdaVar + " already registered.");
        } else {
            a.b = zz2Var;
            Log.d("FirebaseSessions", "Subscriber " + bdaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ae1 ae1Var = new ae1(oj4Var, sn5Var, f03Var, x73Var, new sk(tkVar), new sk(tkVar), je4Var, zz2Var, new et8((Object) l3, (byte) 5), oz6Var2);
        oz6 oz6Var3 = (oz6) ae1Var.n;
        oj4Var.a();
        String str6 = oj4Var.c.b;
        int e = po2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = po2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = po2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = po2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = po2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            oz6Var = oz6Var3;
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
                    arrayList.add(new d21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    oz6Var3 = oz6Var3;
                }
                oz6Var = oz6Var3;
                str3 = str6;
            } else {
                oz6Var = oz6Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = b10.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            d21 d21Var = (d21) obj;
            String str7 = d21Var.a;
            String str8 = d21Var.b;
            String str9 = d21Var.c;
            int i9 = size;
            StringBuilder l4 = yqb.l("Build id for ", str7, " on ", str8, ": ");
            l4.append(str9);
            String sb2 = l4.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            ds a2 = ds.a(context, sn5Var, str10, string, arrayList, new si2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            dmf dmfVar = new dmf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = sn5Var.d();
            i7f i7fVar = new i7f((byte) 27);
            dr8 dr8Var = new dr8(i7fVar, (byte) 15);
            rk6 rk6Var = new rk6(je4Var);
            Locale locale = Locale.US;
            ae3 ae3Var = new ae3(te4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), dmfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = sn5.h;
            String p = te4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = po2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = po2.e(context, "com.crashlytics.android.build_id", "string");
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
            String k = sb4.length() > 0 ? po2.k(sb4) : null;
            byte b3 = 27;
            d19 d19Var = new d19(context, new uea(str10, p, replaceAll, replaceAll2, sn5Var, k, str13, str12, ht2.h(d != null ? 4 : i2)), i7fVar, dr8Var, rk6Var, ae3Var, x73Var);
            AtomicReference atomicReference = (AtomicReference) d19Var.h;
            AtomicReference atomicReference2 = d19Var.a;
            if (!((Context) d19Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((uea) d19Var.c).f) || (b2 = d19Var.b(i2)) == null) {
                aea b4 = d19Var.b(3);
                if (b4 != null) {
                    atomicReference2.set(b4);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b4);
                }
                x73 x73Var2 = (x73) d19Var.g;
                Task task2 = x73Var2.h.getTask();
                synchronized (x73Var2.c) {
                    task = x73Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = pt5.c(task2, task).onSuccessTask((n13) oz6Var2.b, new do4(d19Var, oz6Var2, 0 == true ? 1 : 0, b3));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new qj4(b));
            je4 je4Var2 = (je4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = po2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", po2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    okb.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new r61().a;
            try {
                byte b5 = 17;
                ae1Var.e = new nz6("crash_marker", je4Var2, b5);
                ae1Var.d = new nz6("initialization_marker", je4Var2, b5);
                oz6 oz6Var4 = oz6Var;
                je4 je4Var3 = new je4(str18, je4Var2, oz6Var4);
                si2 si2Var = new si2(je4Var2);
                pk4 pk4Var = new pk4(new hta[]{new dmf((byte) 24)});
                ((fw7) ((et8) ae1Var.m).b).a(new vr8((byte) 12));
                ae1Var.f = new d03((Context) ae1Var.a, (sn5) ae1Var.g, (x73) ae1Var.b, (je4) ae1Var.h, (nz6) ae1Var.e, a2, je4Var3, si2Var, yca.d((Context) ae1Var.a, (sn5) ae1Var.g, (je4) ae1Var.h, a2, si2Var, je4Var3, pk4Var, d19Var, (pk4) ae1Var.c, (zz2) ae1Var.k, (oz6) ae1Var.n), (f03) ae1Var.l, (sk) ae1Var.j, (zz2) ae1Var.k, (oz6) ae1Var.n);
                nz6 nz6Var = (nz6) ae1Var.d;
                boolean exists = new File((File) ((je4) nz6Var.c).c, (String) nz6Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((n13) oz6Var4.b).a.submit(new ml(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                d03 d03Var = (d03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((n13) d03Var.e.b).a(new hw2((Object) d03Var, (Object) str18, (byte) 6));
                m13 m13Var = new m13(new tp9((Object) d03Var, (byte) 23), d19Var, defaultUncaughtExceptionHandler, d03Var.j);
                d03Var.n = m13Var;
                Thread.setDefaultUncaughtExceptionHandler(m13Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((d03) ae1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((n13) oz6Var4.b).a(new e03(ae1Var, d19Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ae1Var.b(d19Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                ae1Var.f = null;
            }
            rj4Var = new rj4(ae1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            rj4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = um8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return rj4Var;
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
    @Override // k99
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
        go2 go2Var;
        boolean z;
        boolean z2;
        bw5 bw5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final pj3 pj3Var = (pj3) this.b;
        if (pj3Var.O == 0.0f && pj3Var.o0 == 0.0f) {
            final long j = ((xh3) view).F;
            bl3 bl3Var = pj3Var.P0;
            i2 = ((e) bl3Var).currentAccount;
            byte b2 = 1;
            iu6.d0(i2).P0(true);
            bw5 I = bw5.I(bl3Var, view);
            I.z.set(0, hm.L(8.0f), 0, 0);
            I.X(brb.c0(hm.L(12.0f), hm.L(12.0f), bl3Var.getThemedColor(brb.d6)));
            I.b0(0.0f, hm.L(8.0f));
            bl3Var.M0 = I;
            if (!nec.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) bl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != aec.h(i3).e()) {
                    final TLRPC.User Y1 = bl3Var.getMessagesController().Y1(Long.valueOf(j));
                    TLRPC.Chat N0 = bl3Var.getMessagesController().N0(Long.valueOf(-j));
                    String p = nr7.p(j, 0L, false);
                    i4 = ((e) bl3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) bl3Var).currentAccount;
                    boolean N3 = ye7.t1(i5).N3();
                    i6 = ((e) bl3Var).currentAccount;
                    boolean p2 = aec.h(i6).p();
                    i7 = ((e) bl3Var).currentAccount;
                    boolean K = ye7.t1(i7).P1().K(j);
                    i8 = ((e) bl3Var).currentAccount;
                    boolean G = ye7.t1(i8).P1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = pj3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = N0;
                        str = p;
                        go2Var = null;
                    } else {
                        Drawable drawable2 = pj3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = N0;
                            asb.x(pj3Var, drawable2, brb.F8, bl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = N0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(co2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        go2Var = new go2(drawable2, drawable);
                    }
                    if (j < 0 && bl3Var.v3().i(j)) {
                        final byte b5 = 4;
                        bl3Var.M0.a(R.drawable.msg_stories_add, null, nd6.M0(2131754377, null), null, brb.F8, brb.E8, new Runnable() { // from class: lj3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                pj3 pj3Var2 = pj3Var;
                                switch (b6) {
                                    case 0:
                                        pj3Var2.P0.presentFragment(zv1.ha(j2));
                                        break;
                                    case 1:
                                        hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        bl3 bl3Var2 = pj3Var2.P0;
                                        i10 = ((e) bl3Var2).currentAccount;
                                        iu6.d0(i10).R1(j2);
                                        bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        pj3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        pj3Var2.P0.presentFragment(zv1.ha(j2));
                                        break;
                                    default:
                                        pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (Y1 != null && !Y1.contact) {
                        i9 = ((e) bl3Var).currentAccount;
                        if (iu6.d0(i9).I(j)) {
                            z = true;
                            bw5 bw5Var2 = bl3Var.M0;
                            final byte b6 = 5;
                            bw5Var2.k(R.drawable.msg_discussion, nd6.M0(2131745297, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            bw5Var2.k(R.drawable.msg_openprofile, nd6.M0(2131747481, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            bw5Var2.k(R.drawable.msg_channel, nd6.M0(!de2.V(chat) ? 2131747506 : 2131747494, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            bw5Var2.k(R.drawable.msg_mute, nd6.M0(2131747558, null), new Runnable() { // from class: mj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = Y1;
                                    String str3 = str2;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b10) {
                                        case 0:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            ye7.t1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            bl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d41.b0(bl3Var2).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, trim)), null, null).j();
                                            break;
                                        default:
                                            bl3 bl3Var3 = pj3Var2.P0;
                                            i11 = ((e) bl3Var3).currentAccount;
                                            ye7.t1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            bl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d41.b0(bl3Var3).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            bw5Var2.F();
                            final byte b10 = 1;
                            bw5Var2.k(R.drawable.msg_unmute, nd6.M0(2131747555, null), new Runnable() { // from class: mj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = Y1;
                                    String str3 = str2;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b102) {
                                        case 0:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            ye7.t1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            bl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d41.b0(bl3Var2).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, trim)), null, null).j();
                                            break;
                                        default:
                                            bl3 bl3Var3 = pj3Var2.P0;
                                            i11 = ((e) bl3Var3).currentAccount;
                                            ye7.t1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            bl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d41.b0(bl3Var3).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            bw5Var2.F();
                            final byte b11 = 0;
                            bw5Var2.k(R.drawable.msg_stories_stealth2, nd6.M0(2131743182, null), new Runnable() { // from class: nj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wqb wqbVar;
                                    int i10;
                                    wqb wqbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    pj3 pj3Var2 = pj3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ye7.t1(aec.t0).P1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xh3) {
                                                        bl3Var2.F0.i((xh3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = pj3Var2.getContext();
                                            wqbVar = ((e) bl3Var2).resourceProvider;
                                            a5b a5bVar = new a5b(context, 0.0f, 1, wqbVar);
                                            a5bVar.o1 = new oj3(pj3Var2, view2, b14);
                                            bl3Var2.showDialog(a5bVar);
                                            break;
                                        default:
                                            Context context2 = pj3Var2.getContext();
                                            bl3 bl3Var3 = pj3Var2.P0;
                                            wqbVar2 = ((e) bl3Var3).resourceProvider;
                                            a5b a5bVar2 = new a5b(context2, 0.0f, 1, wqbVar2);
                                            a5bVar2.o1 = new oj3(pj3Var2, view2, b13);
                                            bl3Var3.showDialog(a5bVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K && !G);
                            bw5Var2.F();
                            z2 = N3 && j > 0 && !p2 && K && !G;
                            String M0 = nd6.M0(2131743182, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: nj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wqb wqbVar;
                                    int i10;
                                    wqb wqbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    pj3 pj3Var2 = pj3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ye7.t1(aec.t0).P1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xh3) {
                                                        bl3Var2.F0.i((xh3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = pj3Var2.getContext();
                                            wqbVar = ((e) bl3Var2).resourceProvider;
                                            a5b a5bVar = new a5b(context, 0.0f, 1, wqbVar);
                                            a5bVar.o1 = new oj3(pj3Var2, view2, b14);
                                            bl3Var2.showDialog(a5bVar);
                                            break;
                                        default:
                                            Context context2 = pj3Var2.getContext();
                                            bl3 bl3Var3 = pj3Var2.P0;
                                            wqbVar2 = ((e) bl3Var3).resourceProvider;
                                            a5b a5bVar2 = new a5b(context2, 0.0f, 1, wqbVar2);
                                            a5bVar2.o1 = new oj3(pj3Var2, view2, b13);
                                            bl3Var3.showDialog(a5bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                bw5Var = bw5Var2;
                            } else {
                                bw5Var2.a(R.drawable.msg_stories_stealth2, go2Var, M0, null, brb.F8, brb.E8, runnable);
                                bw5Var = bw5Var2;
                            }
                            bw5Var.F();
                            boolean z3 = z && !bl3Var.F3();
                            String M02 = nd6.M0(2131754114, null);
                            final char c = 1 == true ? 1 : 0;
                            bw5Var.k(R.drawable.msg_archive, M02, new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            bw5Var.F();
                            final byte b13 = 2;
                            bw5Var.k(R.drawable.msg_unarchive, nd6.M0(2131743537, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, z && bl3Var.F3());
                            bw5Var.F();
                            b = 3;
                            bw5Var.k(R.drawable.msg_delete, nd6.M0(2131744373, null), new Runnable() { // from class: lj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    pj3 pj3Var2 = pj3Var;
                                    switch (b62) {
                                        case 0:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        case 1:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bl3 bl3Var2 = pj3Var2.P0;
                                            i10 = ((e) bl3Var2).currentAccount;
                                            iu6.d0(i10).R1(j2);
                                            bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pj3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pj3Var2.P0.presentFragment(zv1.ha(j2));
                                            break;
                                        default:
                                            pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    bw5 bw5Var22 = bl3Var.M0;
                    final byte b62 = 5;
                    bw5Var22.k(R.drawable.msg_discussion, nd6.M0(2131745297, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    bw5Var22.k(R.drawable.msg_openprofile, nd6.M0(2131747481, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    bw5Var22.k(R.drawable.msg_channel, nd6.M0(!de2.V(chat) ? 2131747506 : 2131747494, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    bw5Var22.k(R.drawable.msg_mute, nd6.M0(2131747558, null), new Runnable() { // from class: mj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = Y1;
                            String str3 = str22;
                            pj3 pj3Var2 = pj3Var;
                            switch (b102) {
                                case 0:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    ye7.t1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    bl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d41.b0(bl3Var2).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, trim)), null, null).j();
                                    break;
                                default:
                                    bl3 bl3Var3 = pj3Var2.P0;
                                    i11 = ((e) bl3Var3).currentAccount;
                                    ye7.t1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    bl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d41.b0(bl3Var3).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    bw5Var22.F();
                    final byte b102 = 1;
                    bw5Var22.k(R.drawable.msg_unmute, nd6.M0(2131747555, null), new Runnable() { // from class: mj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = Y1;
                            String str3 = str22;
                            pj3 pj3Var2 = pj3Var;
                            switch (b1022) {
                                case 0:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    ye7.t1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    bl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d41.b0(bl3Var2).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryMutedHint", null, 2131747557, trim)), null, null).j();
                                    break;
                                default:
                                    bl3 bl3Var3 = pj3Var2.P0;
                                    i11 = ((e) bl3Var3).currentAccount;
                                    ye7.t1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    bl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d41.b0(bl3Var3).V(Arrays.asList(user), hm.S2(nd6.a0("NotificationsStoryUnmutedHint", null, 2131747554, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    bw5Var22.F();
                    final byte b112 = 0;
                    bw5Var22.k(R.drawable.msg_stories_stealth2, nd6.M0(2131743182, null), new Runnable() { // from class: nj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wqb wqbVar;
                            int i10;
                            wqb wqbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            pj3 pj3Var2 = pj3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ye7.t1(aec.t0).P1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xh3) {
                                                bl3Var2.F0.i((xh3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = pj3Var2.getContext();
                                    wqbVar = ((e) bl3Var2).resourceProvider;
                                    a5b a5bVar = new a5b(context, 0.0f, 1, wqbVar);
                                    a5bVar.o1 = new oj3(pj3Var2, view2, b14);
                                    bl3Var2.showDialog(a5bVar);
                                    break;
                                default:
                                    Context context2 = pj3Var2.getContext();
                                    bl3 bl3Var3 = pj3Var2.P0;
                                    wqbVar2 = ((e) bl3Var3).resourceProvider;
                                    a5b a5bVar2 = new a5b(context2, 0.0f, 1, wqbVar2);
                                    a5bVar2.o1 = new oj3(pj3Var2, view2, b132);
                                    bl3Var3.showDialog(a5bVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K && !G);
                    bw5Var22.F();
                    if (N3) {
                    }
                    String M03 = nd6.M0(2131743182, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: nj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wqb wqbVar;
                            int i10;
                            wqb wqbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            pj3 pj3Var2 = pj3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ye7.t1(aec.t0).P1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xh3) {
                                                bl3Var2.F0.i((xh3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = pj3Var2.getContext();
                                    wqbVar = ((e) bl3Var2).resourceProvider;
                                    a5b a5bVar = new a5b(context, 0.0f, 1, wqbVar);
                                    a5bVar.o1 = new oj3(pj3Var2, view2, b14);
                                    bl3Var2.showDialog(a5bVar);
                                    break;
                                default:
                                    Context context2 = pj3Var2.getContext();
                                    bl3 bl3Var3 = pj3Var2.P0;
                                    wqbVar2 = ((e) bl3Var3).resourceProvider;
                                    a5b a5bVar2 = new a5b(context2, 0.0f, 1, wqbVar2);
                                    a5bVar2.o1 = new oj3(pj3Var2, view2, b132);
                                    bl3Var3.showDialog(a5bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    bw5Var.F();
                    if (z) {
                    }
                    String M022 = nd6.M0(2131754114, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    bw5Var.k(R.drawable.msg_archive, M022, new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    bw5Var.F();
                    final byte b132 = 2;
                    bw5Var.k(R.drawable.msg_unarchive, nd6.M0(2131743537, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, z && bl3Var.F3());
                    bw5Var.F();
                    b = 3;
                    bw5Var.k(R.drawable.msg_delete, nd6.M0(2131744373, null), new Runnable() { // from class: lj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            pj3 pj3Var2 = pj3Var;
                            switch (b622) {
                                case 0:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                case 1:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    hm.d3(new qi3(pj3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bl3 bl3Var2 = pj3Var2.P0;
                                    i10 = ((e) bl3Var2).currentAccount;
                                    iu6.d0(i10).R1(j2);
                                    bl3Var2.getMessagesController().P1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pj3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pj3Var2.P0.presentFragment(zv1.ha(j2));
                                    break;
                                default:
                                    pj3Var2.P0.presentFragment(ProfileActivity.S2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (bl3Var.R3) {
                    bw5 bw5Var3 = bl3Var.M0;
                    String M04 = nd6.M0(2131754377, null);
                    int i10 = brb.F8;
                    int i11 = brb.E8;
                    bw5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new ph3(pj3Var, b2));
                    bl3Var.M0.a(R.drawable.msg_stories_archive, null, nd6.M0(2131754084, null), null, i10, i11, new ph3(pj3Var, b3));
                    bl3Var.M0.a(R.drawable.msg_stories_saved, null, nd6.M0(2131745581, null), null, i10, i11, new ph3(pj3Var, b4));
                    b = 3;
                } else {
                    pj3 pj3Var2 = bl3Var.F0;
                    if (pj3Var2 != null) {
                        pj3Var2.n();
                    }
                }
                bw5 bw5Var4 = bl3Var.M0;
                bw5Var4.i = b;
                bw5Var4.b0(hm.L(-8.0f), hm.L(-10.0f));
                bw5Var4.a0();
                return false;
            }
            xx0.E.a();
        }
        return false;
    }

    @Override // re3
    public final bc9 f(int i, u4c u4cVar, int[] iArr) {
        pe3 pe3Var = (pe3) this.b;
        hq5 p = kq5.p();
        for (int i2 = 0; i2 < u4cVar.a; i2++) {
            p.c(new me3(i, u4cVar, i2, pe3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // af3
    public final void g(kz8 kz8Var) {
        f03 f03Var = (f03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        f03Var.b.set((f03) kz8Var.get());
    }

    @Override // j99
    public final void h(float f, float f2, int i, View view) {
        ebc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                p23 p23Var = (p23) obj2;
                HashSet hashSet = p23Var.W1;
                if (!p23Var.X1 && (G = p23Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof w5a) {
                        ((w5a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                break;
        }
    }

    @Override // bl4
    public final void i(float f) {
        bic bicVar = ((whc) this.b).b;
        if (bicVar.f == f) {
            return;
        }
        bicVar.f = f;
        bicVar.c(false);
    }

    @Override // z96
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 17:
                ((vk) obj).s((i74) obj2);
                break;
            case 18:
                ((vk) obj).onSeekStarted((uk) obj2);
                break;
            case 19:
                ((vk) obj).j((xa3) obj2);
                break;
            default:
                ((vk) obj).i((hv6) obj2);
                break;
        }
    }

    @Override // m7
    public final void j(int i) {
        on2 on2Var = ((p) this.b).a;
        if (i == 1 || i == 2) {
            on2Var.a(i == 2);
        } else if (i == 3) {
            on2Var.b();
        }
    }

    @Override // tpa
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s30) this.b).e;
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
        SharedPreferences.Editor edit = ye7.t1(i4).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        sr3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            u99 u99Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            xa9 L = u99Var.L(i6 + i10);
            if (L != null) {
                s30 s30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                s30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // pfc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        hv2 hv2Var = (hv2) this.b;
        View view = (View) obj2;
        int i = ((ebc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !hv2Var.Y;
                hv2Var.Y = z;
                ((xnb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User Y1 = hv2Var.getMessagesController().Y1(Long.valueOf(hv2Var.I));
        if (Y1 == null || hv2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hv2Var.r, hv2Var.getParentActivity());
        String M0 = nd6.M0(2131751485, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131754064, null);
        alertDialog$Builder.j(nd6.M0(2131751531, null), new t82((Object) hv2Var, (Object) Y1, (byte) 10));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((s23) obj2).invoke(obj);
                break;
            case 10:
                ((t33) obj2).invoke(obj);
                break;
            case 11:
                ((t33) obj2).invoke(obj);
                break;
            case 12:
                ((t33) obj2).invoke(obj);
                break;
            default:
                ((j43) obj2).invoke(obj);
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

    @Override // j99
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((b03) this.b).call();
    }

    @Override // j99
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ((ag2) this.b).run();
    }

    public /* synthetic */ uh2(uk ukVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ uh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tpa
    public final void n() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void e(View view, float f, float f2) {
    }
}
