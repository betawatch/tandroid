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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class qt2 implements efc, wu3, zd3, cr2, Continuation, a99, OnSuccessListener, k8, lpa, e96, xt2, rd3, tk4, b99, ed, od7, fl8, zn3, it7, dsa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qt2(tj tjVar, nb6 nb6Var, nu6 nu6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = nu6Var;
    }

    @Override // a99
    public final boolean C(View view) {
        byte b = this.a;
        return false;
    }

    @Override // it7
    public final i5d S(View view, i5d i5dVar) {
        nr3 nr3Var = (nr3) this.b;
        nr3Var.e = i5dVar;
        lr5 I0 = gl.I0(i5dVar, false);
        lr5 I02 = gl.I0(i5dVar, true);
        if (!nr3Var.f.equals(I0) || !nr3Var.h.equals(I02)) {
            gl.m = I0.b;
            gl.n = I0.d;
            nr3Var.f = I0;
            nr3Var.h = I02;
            nr3Var.requestLayout();
        }
        int childCount = nr3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = nr3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                zjc.b(childAt, i5dVar);
            }
        }
        nr3Var.invalidate();
        return i5d.b;
    }

    @Override // zn3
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
        ((wr3) obj).a((zj2) this.b);
    }

    @Override // od7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((n30) this.b).run();
        return true;
    }

    @Override // cr2
    public final Object b0(jm2 jm2Var) {
        String str;
        String str2;
        vy6 vy6Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        ij4 ij4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        uda b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        gj4 gj4Var = (gj4) jm2Var.a(gj4.class);
        oj4 oj4Var = (oj4) jm2Var.a(oj4.class);
        wv7 m = jm2Var.m(jz2.class);
        wv7 m2 = jm2Var.m(qj.class);
        wv7 m3 = jm2Var.m(bk4.class);
        ExecutorService executorService = (ExecutorService) jm2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) jm2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) jm2Var.g(crashlyticsRegistrar.c);
        gj4Var.a();
        Context context = gj4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        vy6 vy6Var2 = new vy6(executorService, executorService2);
        ce4 ce4Var = new ce4();
        String str4 = ((d90) tq8.a.b(context)).a;
        ce4Var.a = str4;
        File filesDir = context.getFilesDir();
        ce4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? sn2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        ce4.c(file);
        ce4Var.c = file;
        File file2 = new File(file, "open-sessions");
        ce4.c(file2);
        ce4Var.d = file2;
        File file3 = new File(file, "reports");
        ce4.c(file3);
        ce4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        ce4.c(file4);
        ce4Var.f = file4;
        File file5 = new File(file, "native-reports");
        ce4.c(file5);
        ce4Var.g = file5;
        y63 y63Var = new y63(gj4Var);
        xm5 xm5Var = new xm5(context, packageName, oj4Var, y63Var);
        jz2 jz2Var = new jz2(m);
        sj sjVar = new sj(m2);
        cz2 cz2Var = new cz2(y63Var, ce4Var);
        kk4 kk4Var = kk4.a;
        vca vcaVar = vca.a;
        kk4 kk4Var2 = kk4.a;
        ik4 a = kk4.a(vcaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + vcaVar + " already registered.");
        } else {
            a.b = cz2Var;
            Log.d("FirebaseSessions", "Subscriber " + vcaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        bd1 bd1Var = new bd1(gj4Var, xm5Var, jz2Var, y63Var, new rj(sjVar), new rj(sjVar), ce4Var, cz2Var, new us8((Object) m3, (byte) 5), vy6Var2);
        vy6 vy6Var3 = (vy6) bd1Var.n;
        gj4Var.a();
        String str6 = gj4Var.c.b;
        int e = sn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = sn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = sn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            vy6Var = vy6Var3;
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
                    vy6Var3 = vy6Var3;
                }
                vy6Var = vy6Var3;
                str3 = str6;
            } else {
                vy6Var = vy6Var3;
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
            StringBuilder l = mqb.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            dr a2 = dr.a(context, xm5Var, str10, string, arrayList, new uy6(context, (byte) 21));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            new rlf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = xm5Var.d();
            w6f w6fVar = new w6f((byte) 27);
            gh9 gh9Var = new gh9((Object) w6fVar, (byte) 8);
            wj6 wj6Var = new wj6(ce4Var);
            Locale locale = Locale.US;
            String y = me4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings");
            bd3 bd3Var = new bd3();
            bd3Var.a = y;
            String str14 = Build.MANUFACTURER;
            String str15 = xm5.h;
            String p = me4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = sn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = sn2.e(context, "com.crashlytics.android.build_id", "string");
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
                str12 = str12;
            }
            String str17 = str12;
            String sb4 = sb3.toString();
            v09 v09Var = new v09(context, new oea(str10, p, replaceAll, replaceAll2, xm5Var, sb4.length() > 0 ? sn2.k(sb4) : null, str13, str17, ks2.h(d != null ? 4 : i2)), w6fVar, gh9Var, wj6Var, bd3Var, y63Var);
            AtomicReference atomicReference = (AtomicReference) v09Var.h;
            AtomicReference atomicReference2 = v09Var.a;
            byte b2 = 28;
            if (!((Context) v09Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((oea) v09Var.c).f) || (b = v09Var.b(i2)) == null) {
                uda b3 = v09Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                y63 y63Var2 = (y63) v09Var.g;
                Task task2 = y63Var2.h.getTask();
                synchronized (y63Var2.c) {
                    task = y63Var2.d.getTask();
                }
                onSuccessTask = us5.c(task2, task).onSuccessTask((r03) vy6Var2.b, new rn4(v09Var, vy6Var2, false, b2));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new bv3(b2));
            ce4 ce4Var2 = (ce4) bd1Var.h;
            Context context2 = (Context) bd1Var.a;
            boolean c = sn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", sn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    wtb.i("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str19 = new s51().a;
            try {
                byte b4 = 18;
                bd1Var.e = new th2("crash_marker", ce4Var2, b4);
                bd1Var.d = new th2("initialization_marker", ce4Var2, b4);
                vy6 vy6Var4 = vy6Var;
                ce4 ce4Var3 = new ce4(str19, ce4Var2, vy6Var4);
                th2 th2Var = new th2(ce4Var2);
                vn4 vn4Var = new vn4(new ysa[]{new rlf((byte) 24)});
                ((wv7) ((us8) bd1Var.m).b).a(new q09((byte) 6));
                bd1Var.f = new hz2((Context) bd1Var.a, (xm5) bd1Var.g, (y63) bd1Var.b, (ce4) bd1Var.h, (th2) bd1Var.e, a2, ce4Var3, th2Var, sca.d((Context) bd1Var.a, (xm5) bd1Var.g, (ce4) bd1Var.h, a2, th2Var, ce4Var3, vn4Var, v09Var, (vn4) bd1Var.c, (cz2) bd1Var.k, (vy6) bd1Var.n), (jz2) bd1Var.l, (rj) bd1Var.j, (cz2) bd1Var.k, (vy6) bd1Var.n);
                th2 th2Var2 = (th2) bd1Var.d;
                boolean exists = new File((File) ((ce4) th2Var2.c).c, (String) th2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((r03) vy6Var4.b).a.submit(new lk(bd1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                hz2 hz2Var = (hz2) bd1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((r03) hz2Var.e.b).a(new kv2((Object) hz2Var, (Object) str19, (byte) 5));
                q03 q03Var = new q03(new kp9((Object) hz2Var, (byte) 22), v09Var, defaultUncaughtExceptionHandler, hz2Var.j);
                hz2Var.n = q03Var;
                Thread.setDefaultUncaughtExceptionHandler(q03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((hz2) bd1Var.f).c(str19);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((r03) vy6Var4.b).a(new iz2(bd1Var, v09Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    bd1Var.b(v09Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                bd1Var.f = null;
            }
            ij4Var = new ij4(bd1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            ij4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = km8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return ij4Var;
    }

    @Override // a99
    public final void d(float f, float f2, int i, View view) {
        tac G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                s13 s13Var = (s13) obj2;
                HashSet hashSet = s13Var.W1;
                if (!s13Var.X1 && (G = s13Var.Y1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof p5a) {
                        ((p5a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).o0(f, i, view);
                break;
        }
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
    @Override // b99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        TLRPC.Chat chat;
        String str;
        in2 in2Var;
        boolean z;
        boolean z2;
        gv5 gv5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final ri3 ri3Var = (ri3) this.b;
        if (ri3Var.O == 0.0f && ri3Var.o0 == 0.0f) {
            final long j = ((xg3) view).F;
            dk3 dk3Var = ri3Var.P0;
            i2 = ((e) dk3Var).currentAccount;
            byte b2 = 1;
            ot6.d0(i2).P0(true);
            gv5 K = gv5.K(dk3Var, view);
            K.E.set(0, gl.M(8.0f), 0, 0);
            K.Z(pqb.c0(gl.M(12.0f), gl.M(12.0f), dk3Var.getThemedColor(pqb.d6)));
            K.d0(0.0f, gl.M(8.0f));
            dk3Var.M0 = K;
            if (!cec.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) dk3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != pdc.h(i3).e()) {
                    final TLRPC.User X1 = dk3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = dk3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = dr7.p(j, 0L, false);
                    i4 = ((e) dk3Var).currentAccount;
                    boolean b0 = NotificationsCustomSettingsActivity.b0(i4, j);
                    i5 = ((e) dk3Var).currentAccount;
                    boolean M3 = ce7.s1(i5).M3();
                    i6 = ((e) dk3Var).currentAccount;
                    boolean p2 = pdc.h(i6).p();
                    i7 = ((e) dk3Var).currentAccount;
                    boolean K2 = ce7.s1(i7).O1().K(j);
                    i8 = ((e) dk3Var).currentAccount;
                    boolean G = ce7.s1(i8).O1().G(j);
                    if (M3 || j <= 0 || p2 || (drawable = ri3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        in2Var = null;
                    } else {
                        Drawable drawable2 = ri3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            nrb.x(ri3Var, drawable2, pqb.F8, dk3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        in2Var = new in2(drawable2, drawable);
                    }
                    if (j < 0 && dk3Var.u3().i(j)) {
                        final byte b5 = 4;
                        dk3Var.M0.a(R.drawable.msg_stories_add, null, sc6.M0(2131754377, null), null, pqb.F8, pqb.E8, new Runnable() { // from class: ni3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                ri3 ri3Var2 = ri3Var;
                                switch (b6) {
                                    case 0:
                                        ri3Var2.P0.presentFragment(cv1.ga(j2));
                                        break;
                                    case 1:
                                        gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        dk3 dk3Var2 = ri3Var2.P0;
                                        i10 = ((e) dk3Var2).currentAccount;
                                        ot6.d0(i10).R1(j2);
                                        dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        ri3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        ri3Var2.P0.presentFragment(cv1.ga(j2));
                                        break;
                                    default:
                                        ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) dk3Var).currentAccount;
                        if (ot6.d0(i9).I(j)) {
                            z = true;
                            gv5 gv5Var2 = dk3Var.M0;
                            final byte b6 = 5;
                            gv5Var2.l(R.drawable.msg_discussion, sc6.M0(2131745321, null), new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            gv5Var2.l(R.drawable.msg_openprofile, sc6.M0(2131747505, null), new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            gv5Var2.l(R.drawable.msg_channel, sc6.M0(!fd2.V(chat) ? 2131747530 : 2131747518, null), new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            gv5Var2.l(R.drawable.msg_mute, sc6.M0(2131747582, null), new Runnable() { // from class: oi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b10) {
                                        case 0:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ce7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            dk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            e31.b0(dk3Var2).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                            break;
                                        default:
                                            dk3 dk3Var3 = ri3Var2.P0;
                                            i11 = ((e) dk3Var3).currentAccount;
                                            ce7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            dk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            e31.b0(dk3Var3).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !b0 && j > 0);
                            gv5Var2.H();
                            final byte b10 = 1;
                            gv5Var2.l(R.drawable.msg_unmute, sc6.M0(2131747579, null), new Runnable() { // from class: oi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b102) {
                                        case 0:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ce7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                            dk3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            e31.b0(dk3Var2).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                            break;
                                        default:
                                            dk3 dk3Var3 = ri3Var2.P0;
                                            i11 = ((e) dk3Var3).currentAccount;
                                            ce7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                            dk3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            e31.b0(dk3Var3).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, b0 && j > 0);
                            gv5Var2.H();
                            final byte b11 = 0;
                            gv5Var2.l(R.drawable.msg_stories_stealth2, sc6.M0(2131743206, null), new Runnable() { // from class: pi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    kqb kqbVar;
                                    int i10;
                                    kqb kqbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ri3 ri3Var2 = ri3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ce7.s1(pdc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) dk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xg3) {
                                                        dk3Var2.F0.i((xg3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ri3Var2.getContext();
                                            kqbVar = ((e) dk3Var2).resourceProvider;
                                            u4b u4bVar = new u4b(context, 0.0f, 1, kqbVar);
                                            u4bVar.o1 = new qi3(ri3Var2, view2, b14);
                                            dk3Var2.showDialog(u4bVar);
                                            break;
                                        default:
                                            Context context2 = ri3Var2.getContext();
                                            dk3 dk3Var3 = ri3Var2.P0;
                                            kqbVar2 = ((e) dk3Var3).resourceProvider;
                                            u4b u4bVar2 = new u4b(context2, 0.0f, 1, kqbVar2);
                                            u4bVar2.o1 = new qi3(ri3Var2, view2, b13);
                                            dk3Var3.showDialog(u4bVar2);
                                            break;
                                    }
                                }
                            }, M3 && j > 0 && p2 && K2 && !G);
                            gv5Var2.H();
                            z2 = M3 && j > 0 && !p2 && K2 && !G;
                            String M02 = sc6.M0(2131743206, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: pi3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    kqb kqbVar;
                                    int i10;
                                    kqb kqbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    ri3 ri3Var2 = ri3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ce7.s1(pdc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) dk3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xg3) {
                                                        dk3Var2.F0.i((xg3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = ri3Var2.getContext();
                                            kqbVar = ((e) dk3Var2).resourceProvider;
                                            u4b u4bVar = new u4b(context, 0.0f, 1, kqbVar);
                                            u4bVar.o1 = new qi3(ri3Var2, view2, b14);
                                            dk3Var2.showDialog(u4bVar);
                                            break;
                                        default:
                                            Context context2 = ri3Var2.getContext();
                                            dk3 dk3Var3 = ri3Var2.P0;
                                            kqbVar2 = ((e) dk3Var3).resourceProvider;
                                            u4b u4bVar2 = new u4b(context2, 0.0f, 1, kqbVar2);
                                            u4bVar2.o1 = new qi3(ri3Var2, view2, b13);
                                            dk3Var3.showDialog(u4bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                gv5Var = gv5Var2;
                            } else {
                                gv5Var2.a(R.drawable.msg_stories_stealth2, in2Var, M02, null, pqb.F8, pqb.E8, runnable);
                                gv5Var = gv5Var2;
                            }
                            gv5Var.H();
                            boolean z3 = z && !dk3Var.E3();
                            String M03 = sc6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            gv5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            gv5Var.H();
                            final byte b13 = 2;
                            gv5Var.l(R.drawable.msg_unarchive, sc6.M0(2131743561, null), new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z && dk3Var.E3());
                            gv5Var.H();
                            b = 3;
                            gv5Var.l(R.drawable.msg_delete, sc6.M0(2131744397, null), new Runnable() { // from class: ni3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    ri3 ri3Var2 = ri3Var;
                                    switch (b62) {
                                        case 0:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        case 1:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            dk3 dk3Var2 = ri3Var2.P0;
                                            i10 = ((e) dk3Var2).currentAccount;
                                            ot6.d0(i10).R1(j2);
                                            dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            ri3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            ri3Var2.P0.presentFragment(cv1.ga(j2));
                                            break;
                                        default:
                                            ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    gv5 gv5Var22 = dk3Var.M0;
                    final byte b62 = 5;
                    gv5Var22.l(R.drawable.msg_discussion, sc6.M0(2131745321, null), new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    gv5Var22.l(R.drawable.msg_openprofile, sc6.M0(2131747505, null), new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    gv5Var22.l(R.drawable.msg_channel, sc6.M0(!fd2.V(chat) ? 2131747530 : 2131747518, null), new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    gv5Var22.l(R.drawable.msg_mute, sc6.M0(2131747582, null), new Runnable() { // from class: oi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            ri3 ri3Var2 = ri3Var;
                            switch (b102) {
                                case 0:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ce7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    dk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    e31.b0(dk3Var2).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                    break;
                                default:
                                    dk3 dk3Var3 = ri3Var2.P0;
                                    i11 = ((e) dk3Var3).currentAccount;
                                    ce7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    dk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    e31.b0(dk3Var3).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !b0 && j > 0);
                    gv5Var22.H();
                    final byte b102 = 1;
                    gv5Var22.l(R.drawable.msg_unmute, sc6.M0(2131747579, null), new Runnable() { // from class: oi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            ri3 ri3Var2 = ri3Var;
                            switch (b1022) {
                                case 0:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ce7.s1(i10).X3.edit().putBoolean("stories_" + str3, false).apply();
                                    dk3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    e31.b0(dk3Var2).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryMutedHint", null, 2131747581, trim)), null, null).j();
                                    break;
                                default:
                                    dk3 dk3Var3 = ri3Var2.P0;
                                    i11 = ((e) dk3Var3).currentAccount;
                                    ce7.s1(i11).X3.edit().putBoolean("stories_" + str3, true).apply();
                                    dk3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    e31.b0(dk3Var3).V(Arrays.asList(user), gl.T2(sc6.a0("NotificationsStoryUnmutedHint", null, 2131747578, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, b0 && j > 0);
                    gv5Var22.H();
                    final byte b112 = 0;
                    gv5Var22.l(R.drawable.msg_stories_stealth2, sc6.M0(2131743206, null), new Runnable() { // from class: pi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            kqb kqbVar;
                            int i10;
                            kqb kqbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            ri3 ri3Var2 = ri3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ce7.s1(pdc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) dk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xg3) {
                                                dk3Var2.F0.i((xg3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ri3Var2.getContext();
                                    kqbVar = ((e) dk3Var2).resourceProvider;
                                    u4b u4bVar = new u4b(context, 0.0f, 1, kqbVar);
                                    u4bVar.o1 = new qi3(ri3Var2, view2, b14);
                                    dk3Var2.showDialog(u4bVar);
                                    break;
                                default:
                                    Context context2 = ri3Var2.getContext();
                                    dk3 dk3Var3 = ri3Var2.P0;
                                    kqbVar2 = ((e) dk3Var3).resourceProvider;
                                    u4b u4bVar2 = new u4b(context2, 0.0f, 1, kqbVar2);
                                    u4bVar2.o1 = new qi3(ri3Var2, view2, b132);
                                    dk3Var3.showDialog(u4bVar2);
                                    break;
                            }
                        }
                    }, M3 && j > 0 && p2 && K2 && !G);
                    gv5Var22.H();
                    if (M3) {
                    }
                    String M022 = sc6.M0(2131743206, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: pi3
                        @Override // java.lang.Runnable
                        public final void run() {
                            kqb kqbVar;
                            int i10;
                            kqb kqbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            ri3 ri3Var2 = ri3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ce7.s1(pdc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) dk3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xg3) {
                                                dk3Var2.F0.i((xg3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = ri3Var2.getContext();
                                    kqbVar = ((e) dk3Var2).resourceProvider;
                                    u4b u4bVar = new u4b(context, 0.0f, 1, kqbVar);
                                    u4bVar.o1 = new qi3(ri3Var2, view2, b14);
                                    dk3Var2.showDialog(u4bVar);
                                    break;
                                default:
                                    Context context2 = ri3Var2.getContext();
                                    dk3 dk3Var3 = ri3Var2.P0;
                                    kqbVar2 = ((e) dk3Var3).resourceProvider;
                                    u4b u4bVar2 = new u4b(context2, 0.0f, 1, kqbVar2);
                                    u4bVar2.o1 = new qi3(ri3Var2, view2, b132);
                                    dk3Var3.showDialog(u4bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    gv5Var.H();
                    if (z) {
                    }
                    String M032 = sc6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    gv5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z3);
                    gv5Var.H();
                    final byte b132 = 2;
                    gv5Var.l(R.drawable.msg_unarchive, sc6.M0(2131743561, null), new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z && dk3Var.E3());
                    gv5Var.H();
                    b = 3;
                    gv5Var.l(R.drawable.msg_delete, sc6.M0(2131744397, null), new Runnable() { // from class: ni3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            ri3 ri3Var2 = ri3Var;
                            switch (b622) {
                                case 0:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                case 1:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r8.E3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    gl.e3(new rh3(ri3Var2.P0, j, !r7.E3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    dk3 dk3Var2 = ri3Var2.P0;
                                    i10 = ((e) dk3Var2).currentAccount;
                                    ot6.d0(i10).R1(j2);
                                    dk3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    ri3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    ri3Var2.P0.presentFragment(cv1.ga(j2));
                                    break;
                                default:
                                    ri3Var2.P0.presentFragment(ProfileActivity.P2(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (dk3Var.R3) {
                    gv5 gv5Var3 = dk3Var.M0;
                    String M04 = sc6.M0(2131754377, null);
                    int i10 = pqb.F8;
                    int i11 = pqb.E8;
                    gv5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new pg3(ri3Var, b2));
                    dk3Var.M0.a(R.drawable.msg_stories_archive, null, sc6.M0(2131754108, null), null, i10, i11, new pg3(ri3Var, b3));
                    dk3Var.M0.a(R.drawable.msg_stories_saved, null, sc6.M0(2131745605, null), null, i10, i11, new pg3(ri3Var, b4));
                    b = 3;
                } else {
                    ri3 ri3Var2 = dk3Var.F0;
                    if (ri3Var2 != null) {
                        ri3Var2.n();
                    }
                }
                gv5 gv5Var4 = dk3Var.M0;
                gv5Var4.i = b;
                gv5Var4.d0(gl.M(-8.0f), gl.M(-10.0f));
                gv5Var4.c0();
                return false;
            }
            yw0.E.a();
        }
        return false;
    }

    @Override // rd3
    public final rb9 f(int i, k4c k4cVar, int[] iArr) {
        pd3 pd3Var = (pd3) this.b;
        lp5 p = op5.p();
        for (int i2 = 0; i2 < k4cVar.a; i2++) {
            p.c(new md3(i, k4cVar, i2, pd3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // zd3
    public final void g(bz8 bz8Var) {
        jz2 jz2Var = (jz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        jz2Var.b.set((jz2) bz8Var.get());
    }

    @Override // tk4
    public final void h(float f) {
        qhc qhcVar = ((lhc) this.b).b;
        if (qhcVar.f == f) {
            return;
        }
        qhcVar.f = f;
        qhcVar.c(false);
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        lu2 lu2Var = (lu2) this.b;
        View view = (View) obj2;
        int i = ((tac) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !lu2Var.Y;
                lu2Var.Y = z;
                ((lnb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = lu2Var.getMessagesController().X1(Long.valueOf(lu2Var.I));
        if (X1 == null || lu2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, lu2Var.r, lu2Var.getParentActivity());
        String M0 = sc6.M0(2131751509, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.M0(2131754088, null);
        alertDialog$Builder.j(sc6.M0(2131751555, null), new w72((Object) lu2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // e96
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((uj) obj).u((n64) obj2);
                break;
            case 16:
                ((uj) obj).onSeekStarted((tj) obj2);
                break;
            case 17:
                ((uj) obj).j((y93) obj2);
                break;
            default:
                ((uj) obj).i((nu6) obj2);
                break;
        }
    }

    @Override // dsa
    public final void k(zra zraVar, float f, float f2) {
        ((lu3) this.b).i(zraVar, f, f2);
    }

    @Override // lpa
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((s20) this.b).e;
        uq3 uq3Var = (uq3) dataAutoDownloadActivity.c.get(i);
        if (uq3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (uq3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (uq3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            vq3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            vq3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            vq3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = ce7.s1(i4).Y3.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        vq3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            l99 l99Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            na9 L = l99Var.L(i6 + i10);
            if (L != null) {
                s20 s20Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                s20Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // wu3
    public final void m() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // k8
    public final void o(KeyEvent keyEvent) {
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
                ((v13) obj2).invoke(obj);
                break;
            case 8:
                ((v23) obj2).invoke(obj);
                break;
            case 9:
                ((v23) obj2).invoke(obj);
                break;
            case 10:
                ((v23) obj2).invoke(obj);
                break;
            default:
                ((l33) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((fz2) this.b).call();
    }

    @Override // a99
    public final void u(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        ((df2) this.b).run();
    }

    public /* synthetic */ qt2(tj tjVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ qt2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lpa
    public final void n() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void j(View view, float f, float f2) {
    }
}
