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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ow2 implements omc, nx3, mg3, et2, Continuation, pf9, OnSuccessListener, m8, lwa, pe6, ew2, eg3, sn4, qf9, vd, ti7, e6, vr8, kq3, sz7, eza {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ow2(ok okVar, zg6 zg6Var, lz6 lz6Var, IOException iOException, boolean z) {
        this.a = (byte) 17;
        this.b = lz6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // et2
    public final Object H(mo2 mo2Var) {
        String str;
        String str2;
        s37 s37Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        jm4 jm4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        kka b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        gm4 gm4Var = (gm4) mo2Var.a(gm4.class);
        pm4 pm4Var = (pm4) mo2Var.a(pm4.class);
        j28 o = mo2Var.o(q13.class);
        j28 o2 = mo2Var.o(lk.class);
        j28 o3 = mo2Var.o(bn4.class);
        ExecutorService executorService = (ExecutorService) mo2Var.m(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) mo2Var.m(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) mo2Var.m(crashlyticsRegistrar.c);
        gm4Var.a();
        Context context = gm4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        s37 s37Var2 = new s37(executorService, executorService2);
        eh4 eh4Var = new eh4();
        String str4 = ((ma0) ex8.a.b(context)).a;
        eh4Var.a = str4;
        File filesDir = context.getFilesDir();
        eh4Var.b = filesDir;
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
        eh4.c(file);
        eh4Var.c = file;
        File file2 = new File(file, "open-sessions");
        eh4.c(file2);
        eh4Var.d = file2;
        File file3 = new File(file, "reports");
        eh4.c(file3);
        eh4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        eh4.c(file4);
        eh4Var.f = file4;
        File file5 = new File(file, "native-reports");
        eh4.c(file5);
        eh4Var.h = file5;
        k93 k93Var = new k93(gm4Var);
        gs5 gs5Var = new gs5(context, packageName, pm4Var, k93Var);
        q13 q13Var = new q13(o);
        nk nkVar = new nk(o2);
        k13 k13Var = new k13(k93Var, eh4Var);
        jn4 jn4Var = jn4.a;
        lja ljaVar = lja.a;
        jn4 jn4Var2 = jn4.a;
        hn4 a = jn4.a(ljaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + ljaVar + " already registered.");
        } else {
            a.b = k13Var;
            Log.d("FirebaseSessions", "Subscriber " + ljaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ne1 ne1Var = new ne1(gm4Var, gs5Var, q13Var, k93Var, new mk(nkVar), new mk(nkVar), eh4Var, k13Var, new o89((Object) o3, (byte) 3), s37Var2);
        s37 s37Var3 = (s37) ne1Var.n;
        gm4Var.a();
        String str6 = gm4Var.c.b;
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
            s37Var = s37Var3;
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
                    s37Var3 = s37Var3;
                }
                s37Var = s37Var3;
                str3 = str6;
            } else {
                s37Var = s37Var3;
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
            StringBuilder l = c4c.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i8;
        }
        String str10 = str3;
        try {
            ds a2 = ds.a(context, gs5Var, str10, string, arrayList, new vj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            ktf ktfVar = new ktf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = gs5Var.d();
            oef oefVar = new oef((byte) 27);
            fv8 fv8Var = new fv8(oefVar, (byte) 14);
            ui9 ui9Var = new ui9();
            ui9Var.a = new File((File) eh4Var.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            pv2 pv2Var = new pv2(go4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), ktfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = gs5.h;
            String p = go4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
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
            ud1 ud1Var = new ud1(context, new ela(str10, p, replaceAll, replaceAll2, gs5Var, sb4.length() > 0 ? up2.k(sb4) : null, str13, str12, zu2.e(d != null ? 4 : i2)), oefVar, fv8Var, ui9Var, pv2Var, k93Var);
            AtomicReference atomicReference = (AtomicReference) ud1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ud1Var.g;
            if (!((Context) ud1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ela) ud1Var.b).f) || (b2 = ud1Var.b(i2)) == null) {
                kka b3 = ud1Var.b(3);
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
                onSuccessTask = by5.c(task2, task).onSuccessTask((y23) s37Var2.b, new oq4(ud1Var, s37Var2, 0 == true ? 1 : 0, (byte) 25));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new im4(b));
            eh4 eh4Var2 = (eh4) ne1Var.h;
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
                    irb.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new d71().a;
            try {
                byte b4 = 16;
                boolean z = false;
                ne1Var.e = new r37("crash_marker", eh4Var2, z, b4);
                ne1Var.d = new r37("initialization_marker", eh4Var2, z, b4);
                s37 s37Var4 = s37Var;
                it2 it2Var = new it2(str18, eh4Var2, s37Var4);
                vj2 vj2Var = new vj2(eh4Var2);
                oq4 oq4Var = new oq4(new a0b[]{new ktf((byte) 24)});
                ((j28) ((o89) ne1Var.m).b).a(new fd8((byte) 21));
                ne1Var.f = new o13((Context) ne1Var.a, (gs5) ne1Var.g, (k93) ne1Var.b, (eh4) ne1Var.h, (r37) ne1Var.e, a2, it2Var, vj2Var, ija.d((Context) ne1Var.a, (gs5) ne1Var.g, (eh4) ne1Var.h, a2, vj2Var, it2Var, oq4Var, ud1Var, (oq4) ne1Var.c, (k13) ne1Var.k, (s37) ne1Var.n), (q13) ne1Var.l, (mk) ne1Var.j, (k13) ne1Var.k, (s37) ne1Var.n);
                r37 r37Var = (r37) ne1Var.d;
                boolean exists = new File((File) ((eh4) r37Var.c).c, (String) r37Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((y23) s37Var4.b).a.submit(new gl(ne1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                o13 o13Var = (o13) ne1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((y23) o13Var.e.b).a(new ty2((Object) o13Var, (Object) str18, (byte) 3));
                x23 x23Var = new x23(new rjd(o13Var), ud1Var, defaultUncaughtExceptionHandler, o13Var.j);
                o13Var.n = x23Var;
                Thread.setDefaultUncaughtExceptionHandler(x23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((o13) ne1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((y23) s37Var4.b).a(new p13(ne1Var, ud1Var, (byte) 0));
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
            jm4Var = new jm4(ne1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            jm4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = zs8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return jm4Var;
    }

    @Override // kq3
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
        ((ju3) obj).a((bm2) this.b);
    }

    @Override // ti7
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
    @Override // qf9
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
        q06 q06Var;
        final byte b;
        int i9;
        Drawable drawable;
        final cl3 cl3Var = (cl3) this.b;
        if (cl3Var.O == 0.0f && cl3Var.o0 == 0.0f) {
            final long j = ((jj3) view).F;
            nm3 nm3Var = cl3Var.P0;
            i2 = ((e) nm3Var).currentAccount;
            byte b2 = 1;
            my6.d0(i2).P0(true);
            q06 K = q06.K(nm3Var, view);
            K.G.set(0, bm.M(8.0f), 0, 0);
            K.Z(vxb.Z(bm.M(12.0f), bm.M(12.0f), nm3Var.getThemedColor(vxb.X5)));
            K.d0(0.0f, bm.M(8.0f));
            nm3Var.M0 = K;
            if (!klc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) nm3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != wkc.h(i3).e()) {
                    final TLRPC.User X1 = nm3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = nm3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = mx7.p(j, 0L, false);
                    i4 = ((e) nm3Var).currentAccount;
                    boolean e0 = NotificationsCustomSettingsActivity.e0(i4, j);
                    i5 = ((e) nm3Var).currentAccount;
                    boolean N3 = ij7.s1(i5).N3();
                    i6 = ((e) nm3Var).currentAccount;
                    boolean p2 = wkc.h(i6).p();
                    i7 = ((e) nm3Var).currentAccount;
                    boolean K2 = ij7.s1(i7).O1().K(j);
                    i8 = ((e) nm3Var).currentAccount;
                    boolean G = ij7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = cl3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        lp2Var = null;
                    } else {
                        Drawable drawable2 = cl3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            xyb.x(cl3Var, drawable2, vxb.z8, nm3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(hp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        lp2Var = new lp2(drawable2, drawable);
                    }
                    if (j < 0 && nm3Var.v3().i(j)) {
                        final byte b5 = 4;
                        nm3Var.M0.a(R.drawable.msg_stories_add, null, fi6.M0(2131754377, null), null, vxb.z8, vxb.y8, new Runnable() { // from class: yk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                cl3 cl3Var2 = cl3Var;
                                switch (b6) {
                                    case 0:
                                        cl3Var2.P0.presentFragment(gw1.da(j2));
                                        break;
                                    case 1:
                                        bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        nm3 nm3Var2 = cl3Var2.P0;
                                        i10 = ((e) nm3Var2).currentAccount;
                                        my6.d0(i10).R1(j2);
                                        nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        cl3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        cl3Var2.P0.presentFragment(gw1.da(j2));
                                        break;
                                    default:
                                        cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) nm3Var).currentAccount;
                        if (my6.d0(i9).I(j)) {
                            z = true;
                            q06 q06Var2 = nm3Var.M0;
                            final byte b6 = 5;
                            q06Var2.l(R.drawable.msg_discussion, fi6.M0(2131745235, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            q06Var2.l(R.drawable.msg_openprofile, fi6.M0(2131747428, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            q06Var2.l(R.drawable.msg_channel, fi6.M0(!bf2.V(chat) ? 2131747453 : 2131747441, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            q06Var2.l(R.drawable.msg_mute, fi6.M0(2131747505, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b10) {
                                        case 0:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            ij7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            nm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(nm3Var2).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                            break;
                                        default:
                                            nm3 nm3Var3 = cl3Var2.P0;
                                            i11 = ((e) nm3Var3).currentAccount;
                                            ij7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            nm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(nm3Var3).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !e0 && j > 0);
                            q06Var2.H();
                            final byte b10 = 1;
                            q06Var2.l(R.drawable.msg_unmute, fi6.M0(2131747502, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b102) {
                                        case 0:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            ij7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            nm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(nm3Var2).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                            break;
                                        default:
                                            nm3 nm3Var3 = cl3Var2.P0;
                                            i11 = ((e) nm3Var3).currentAccount;
                                            ij7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            nm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(nm3Var3).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, e0 && j > 0);
                            q06Var2.H();
                            final byte b11 = 0;
                            q06Var2.l(R.drawable.msg_stories_stealth2, fi6.M0(2131743117, null), new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rxb rxbVar;
                                    int i10;
                                    rxb rxbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    cl3 cl3Var2 = cl3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ij7.s1(wkc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) nm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof jj3) {
                                                        nm3Var2.F0.i((jj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = cl3Var2.getContext();
                                            rxbVar = ((e) nm3Var2).resourceProvider;
                                            ybb ybbVar = new ybb(context, 0.0f, 1, rxbVar);
                                            ybbVar.k1 = new bl3(cl3Var2, view2, b14);
                                            nm3Var2.showDialog(ybbVar);
                                            break;
                                        default:
                                            Context context2 = cl3Var2.getContext();
                                            nm3 nm3Var3 = cl3Var2.P0;
                                            rxbVar2 = ((e) nm3Var3).resourceProvider;
                                            ybb ybbVar2 = new ybb(context2, 0.0f, 1, rxbVar2);
                                            ybbVar2.k1 = new bl3(cl3Var2, view2, b13);
                                            nm3Var3.showDialog(ybbVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            q06Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = fi6.M0(2131743117, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    rxb rxbVar;
                                    int i10;
                                    rxb rxbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    cl3 cl3Var2 = cl3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ij7.s1(wkc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) nm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof jj3) {
                                                        nm3Var2.F0.i((jj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = cl3Var2.getContext();
                                            rxbVar = ((e) nm3Var2).resourceProvider;
                                            ybb ybbVar = new ybb(context, 0.0f, 1, rxbVar);
                                            ybbVar.k1 = new bl3(cl3Var2, view2, b14);
                                            nm3Var2.showDialog(ybbVar);
                                            break;
                                        default:
                                            Context context2 = cl3Var2.getContext();
                                            nm3 nm3Var3 = cl3Var2.P0;
                                            rxbVar2 = ((e) nm3Var3).resourceProvider;
                                            ybb ybbVar2 = new ybb(context2, 0.0f, 1, rxbVar2);
                                            ybbVar2.k1 = new bl3(cl3Var2, view2, b13);
                                            nm3Var3.showDialog(ybbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                q06Var = q06Var2;
                            } else {
                                q06Var2.a(R.drawable.msg_stories_stealth2, lp2Var, M02, null, vxb.z8, vxb.y8, runnable);
                                q06Var = q06Var2;
                            }
                            q06Var.H();
                            boolean z3 = z && !nm3Var.G3();
                            String M03 = fi6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            q06Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            q06Var.H();
                            final byte b13 = 2;
                            q06Var.l(R.drawable.msg_unarchive, fi6.M0(2131743472, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z && nm3Var.G3());
                            q06Var.H();
                            b = 3;
                            q06Var.l(R.drawable.msg_delete, fi6.M0(2131744308, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        case 1:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            nm3 nm3Var2 = cl3Var2.P0;
                                            i10 = ((e) nm3Var2).currentAccount;
                                            my6.d0(i10).R1(j2);
                                            nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(gw1.da(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    q06 q06Var22 = nm3Var.M0;
                    final byte b62 = 5;
                    q06Var22.l(R.drawable.msg_discussion, fi6.M0(2131745235, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    q06Var22.l(R.drawable.msg_openprofile, fi6.M0(2131747428, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    q06Var22.l(R.drawable.msg_channel, fi6.M0(!bf2.V(chat) ? 2131747453 : 2131747441, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    q06Var22.l(R.drawable.msg_mute, fi6.M0(2131747505, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            cl3 cl3Var2 = cl3Var;
                            switch (b102) {
                                case 0:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    ij7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    nm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(nm3Var2).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                    break;
                                default:
                                    nm3 nm3Var3 = cl3Var2.P0;
                                    i11 = ((e) nm3Var3).currentAccount;
                                    ij7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    nm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(nm3Var3).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !e0 && j > 0);
                    q06Var22.H();
                    final byte b102 = 1;
                    q06Var22.l(R.drawable.msg_unmute, fi6.M0(2131747502, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            cl3 cl3Var2 = cl3Var;
                            switch (b1022) {
                                case 0:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    ij7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    nm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(nm3Var2).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryMutedHint", null, 2131747504, trim)), null, null).j();
                                    break;
                                default:
                                    nm3 nm3Var3 = cl3Var2.P0;
                                    i11 = ((e) nm3Var3).currentAccount;
                                    ij7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    nm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(nm3Var3).V(Arrays.asList(user), bm.V2(fi6.a0("NotificationsStoryUnmutedHint", null, 2131747501, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, e0 && j > 0);
                    q06Var22.H();
                    final byte b112 = 0;
                    q06Var22.l(R.drawable.msg_stories_stealth2, fi6.M0(2131743117, null), new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            rxb rxbVar;
                            int i10;
                            rxb rxbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            cl3 cl3Var2 = cl3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ij7.s1(wkc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) nm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof jj3) {
                                                nm3Var2.F0.i((jj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = cl3Var2.getContext();
                                    rxbVar = ((e) nm3Var2).resourceProvider;
                                    ybb ybbVar = new ybb(context, 0.0f, 1, rxbVar);
                                    ybbVar.k1 = new bl3(cl3Var2, view2, b14);
                                    nm3Var2.showDialog(ybbVar);
                                    break;
                                default:
                                    Context context2 = cl3Var2.getContext();
                                    nm3 nm3Var3 = cl3Var2.P0;
                                    rxbVar2 = ((e) nm3Var3).resourceProvider;
                                    ybb ybbVar2 = new ybb(context2, 0.0f, 1, rxbVar2);
                                    ybbVar2.k1 = new bl3(cl3Var2, view2, b132);
                                    nm3Var3.showDialog(ybbVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    q06Var22.H();
                    if (N3) {
                    }
                    String M022 = fi6.M0(2131743117, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            rxb rxbVar;
                            int i10;
                            rxb rxbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            cl3 cl3Var2 = cl3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ij7.s1(wkc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) nm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof jj3) {
                                                nm3Var2.F0.i((jj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = cl3Var2.getContext();
                                    rxbVar = ((e) nm3Var2).resourceProvider;
                                    ybb ybbVar = new ybb(context, 0.0f, 1, rxbVar);
                                    ybbVar.k1 = new bl3(cl3Var2, view2, b14);
                                    nm3Var2.showDialog(ybbVar);
                                    break;
                                default:
                                    Context context2 = cl3Var2.getContext();
                                    nm3 nm3Var3 = cl3Var2.P0;
                                    rxbVar2 = ((e) nm3Var3).resourceProvider;
                                    ybb ybbVar2 = new ybb(context2, 0.0f, 1, rxbVar2);
                                    ybbVar2.k1 = new bl3(cl3Var2, view2, b132);
                                    nm3Var3.showDialog(ybbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    q06Var.H();
                    if (z) {
                    }
                    String M032 = fi6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    q06Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    q06Var.H();
                    final byte b132 = 2;
                    q06Var.l(R.drawable.msg_unarchive, fi6.M0(2131743472, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z && nm3Var.G3());
                    q06Var.H();
                    b = 3;
                    q06Var.l(R.drawable.msg_delete, fi6.M0(2131744308, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                case 1:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    nm3 nm3Var2 = cl3Var2.P0;
                                    i10 = ((e) nm3Var2).currentAccount;
                                    my6.d0(i10).R1(j2);
                                    nm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(gw1.da(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (nm3Var.R3) {
                    q06 q06Var3 = nm3Var.M0;
                    String M04 = fi6.M0(2131754377, null);
                    int i10 = vxb.z8;
                    int i11 = vxb.y8;
                    q06Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new bj3(cl3Var, b2));
                    nm3Var.M0.a(R.drawable.msg_stories_archive, null, fi6.M0(2131754108, null), null, i10, i11, new bj3(cl3Var, b3));
                    nm3Var.M0.a(R.drawable.msg_stories_saved, null, fi6.M0(2131745525, null), null, i10, i11, new bj3(cl3Var, b4));
                    b = 3;
                } else {
                    cl3 cl3Var2 = nm3Var.F0;
                    if (cl3Var2 != null) {
                        cl3Var2.n();
                    }
                }
                q06 q06Var4 = nm3Var.M0;
                q06Var4.i = b;
                q06Var4.d0(bm.M(-8.0f), bm.M(-10.0f));
                q06Var4.c0();
                return false;
            }
            gy0.E.a();
        }
        return false;
    }

    @Override // mg3
    public final void d(x59 x59Var) {
        q13 q13Var = (q13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        q13Var.b.set((q13) x59Var.get());
    }

    @Override // eza
    public final void e(zya zyaVar, float f, float f2) {
        ((zw3) this.b).i(zyaVar, f, f2);
    }

    @Override // nx3
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        zhc G;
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
                    if (view instanceof zba) {
                        ((zba) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).r0(f, i, view);
                break;
        }
    }

    @Override // sn4
    public final void h(float f) {
        bpc bpcVar = ((woc) this.b).b;
        if (bpcVar.f == f) {
            return;
        }
        bpcVar.f = f;
        bpcVar.c(false);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((gm3) this.b).S(canvas, f, rect, paint);
    }

    @Override // pe6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 14:
                ((pk) obj).u((a94) obj2);
                break;
            case 15:
                ((pk) obj).onSeekStarted((ok) obj2);
                break;
            case 16:
                ((pk) obj).i((kc3) obj2);
                break;
            default:
                ((pk) obj).a((lz6) obj2);
                break;
        }
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        tw2 tw2Var = (tw2) this.b;
        View view = (View) obj2;
        int i = ((zhc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !tw2Var.Y;
                tw2Var.Y = z;
                ((tub) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = tw2Var.getMessagesController().X1(Long.valueOf(tw2Var.I));
        if (X1 == null || tw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tw2Var.r, tw2Var.getParentActivity());
        String M0 = fi6.M0(2131751511, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = fi6.M0(2131754088, null);
        alertDialog$Builder.j(fi6.M0(2131751557, null), new l92((Object) tw2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // lwa
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((t82) this.b).e;
        ht3 ht3Var = (ht3) dataAutoDownloadActivity.c.get(i);
        if (ht3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ht3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ht3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            it3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            it3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            it3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = ij7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        it3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ag9 ag9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            bh9 M = ag9Var.M(i6 + i10);
            if (M != null) {
                t82 t82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                t82Var.t(M, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // pf9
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
    public final fi9 q(int i, sbc sbcVar, int[] iArr) {
        cg3 cg3Var = (cg3) this.b;
        tu5 p = wu5.p();
        for (int i2 = 0; i2 < sbcVar.a; i2++) {
            p.c(new zf3(i, sbcVar, i2, cg3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // sz7
    public final edd r1(View view, edd eddVar) {
        au3 au3Var = (au3) this.b;
        au3Var.e = eddVar;
        sw5 I0 = bm.I0(eddVar, false);
        sw5 I02 = bm.I0(eddVar, true);
        if (!au3Var.f.equals(I0) || !au3Var.h.equals(I02)) {
            bm.m = I0.b;
            bm.n = I0.d;
            au3Var.f = I0;
            au3Var.h = I02;
            au3Var.requestLayout();
        }
        int childCount = au3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = au3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                jrc.b(childAt, eddVar);
            }
        }
        au3Var.invalidate();
        return edd.b;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((m13) this.b).call();
    }

    @Override // pf9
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

    @Override // lwa
    public final void p() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
