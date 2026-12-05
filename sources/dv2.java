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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dv2 implements dkc, tw3, qf3, ks2, Continuation, id9, OnSuccessListener, l8, dua, kc6, kv2, if3, zm4, jd9, nd, wg7, sp8, qp3, ux7, wwa {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv2(ck ckVar, ue6 ue6Var, rx6 rx6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = rx6Var;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        gt3 gt3Var = (gt3) this.b;
        gt3Var.e = tadVar;
        nu5 I0 = pl.I0(tadVar, false);
        nu5 I02 = pl.I0(tadVar, true);
        if (!gt3Var.f.equals(I0) || !gt3Var.h.equals(I02)) {
            pl.m = I0.b;
            pl.n = I0.d;
            gt3Var.f = I0;
            gt3Var.h = I02;
            gt3Var.requestLayout();
        }
        int childCount = gt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                zoc.b(childAt, tadVar);
            }
        }
        gt3Var.invalidate();
        return tad.b;
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
        byte b = this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ks2
    public final Object X(rn2 rn2Var) {
        String str;
        String str2;
        z17 z17Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        pl4 pl4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        bia b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        ml4 ml4Var = (ml4) rn2Var.a(ml4.class);
        vl4 vl4Var = (vl4) rn2Var.a(vl4.class);
        g08 l = rn2Var.l(w03.class);
        g08 l2 = rn2Var.l(zj.class);
        g08 l3 = rn2Var.l(hm4.class);
        ExecutorService executorService = (ExecutorService) rn2Var.f(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) rn2Var.f(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) rn2Var.f(crashlyticsRegistrar.c);
        ml4Var.a();
        Context context = ml4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        z17 z17Var2 = new z17(executorService, executorService2);
        jg4 jg4Var = new jg4();
        String str4 = ((ba0) ev8.a.b(context)).a;
        jg4Var.a = str4;
        File filesDir = context.getFilesDir();
        jg4Var.b = filesDir;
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
        jg4.c(file);
        jg4Var.c = file;
        File file2 = new File(file, "open-sessions");
        jg4.c(file2);
        jg4Var.d = file2;
        File file3 = new File(file, "reports");
        jg4.c(file3);
        jg4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        jg4.c(file4);
        jg4Var.f = file4;
        File file5 = new File(file, "native-reports");
        jg4.c(file5);
        jg4Var.h = file5;
        o83 o83Var = new o83(ml4Var);
        bq5 bq5Var = new bq5(context, packageName, vl4Var, o83Var);
        w03 w03Var = new w03(l);
        bk bkVar = new bk(l2);
        q03 q03Var = new q03(o83Var, jg4Var);
        qm4 qm4Var = qm4.a;
        cha chaVar = cha.a;
        qm4 qm4Var2 = qm4.a;
        om4 a = qm4.a(chaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + chaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + chaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ae1 ae1Var = new ae1(ml4Var, bq5Var, w03Var, o83Var, new ak(bkVar), new ak(bkVar), jg4Var, q03Var, new mc9((Object) l3, (byte) 2), z17Var2);
        z17 z17Var3 = (z17) ae1Var.n;
        ml4Var.a();
        String str6 = ml4Var.c.b;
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
            z17Var = z17Var3;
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
                    arrayList.add(new c21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    z17Var3 = z17Var3;
                }
                z17Var = z17Var3;
                str3 = str6;
            } else {
                z17Var = z17Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = a10.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            c21 c21Var = (c21) obj;
            String str7 = c21Var.a;
            String str8 = c21Var.b;
            String str9 = c21Var.c;
            int i9 = size;
            StringBuilder m = wub.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            qr a2 = qr.a(context, bq5Var, str10, string, arrayList, new aj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            arf arfVar = new arf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = bq5Var.d();
            fcf fcfVar = new fcf((byte) 27);
            vp8 vp8Var = new vp8(fcfVar, (byte) 16);
            ng9 ng9Var = new ng9(jg4Var);
            Locale locale = Locale.US;
            re3 re3Var = new re3(wx6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), arfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = bq5.h;
            String q = tg4.q(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = zo2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = zo2.e(context, "com.crashlytics.android.build_id", "string");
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
            via viaVar = new via(str10, q, replaceAll, replaceAll2, bq5Var, sb4.length() > 0 ? zo2.k(sb4) : null, str13, str12, zt2.g(d != null ? 4 : i2));
            byte b3 = 27;
            hd1 hd1Var = new hd1(context, viaVar, fcfVar, vp8Var, ng9Var, re3Var, o83Var);
            AtomicReference atomicReference = (AtomicReference) hd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) hd1Var.g;
            if (!((Context) hd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((via) hd1Var.c).f) || (b2 = hd1Var.b(i2)) == null) {
                bia b4 = hd1Var.b(3);
                if (b4 != null) {
                    atomicReference2.set(b4);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b4);
                }
                o83 o83Var2 = (o83) hd1Var.f;
                Task task2 = o83Var2.h.getTask();
                synchronized (o83Var2.c) {
                    task = o83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = yv5.c(task2, task).onSuccessTask((e23) z17Var2.b, new cq4(hd1Var, z17Var2, 0 == true ? 1 : 0, b3));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new ol4(b));
            jg4 jg4Var2 = (jg4) ae1Var.h;
            Context context2 = (Context) ae1Var.a;
            boolean c = zo2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zo2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    xob.c("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new q61().a;
            try {
                byte b5 = 17;
                boolean z = false;
                ae1Var.e = new y17("crash_marker", jg4Var2, z, b5);
                ae1Var.d = new y17("initialization_marker", jg4Var2, z, b5);
                z17 z17Var4 = z17Var;
                os2 os2Var = new os2(str18, jg4Var2, z17Var4);
                aj2 aj2Var = new aj2(jg4Var2);
                nm4 nm4Var = new nm4(new rxa[]{new arf((byte) 24)});
                ((g08) ((mc9) ae1Var.m).b).a(new ab8((byte) 21));
                ae1Var.f = new u03((Context) ae1Var.a, (bq5) ae1Var.g, (o83) ae1Var.b, (jg4) ae1Var.h, (y17) ae1Var.e, a2, os2Var, aj2Var, zga.d((Context) ae1Var.a, (bq5) ae1Var.g, (jg4) ae1Var.h, a2, aj2Var, os2Var, nm4Var, hd1Var, (nm4) ae1Var.c, (q03) ae1Var.k, (z17) ae1Var.n), (w03) ae1Var.l, (ak) ae1Var.j, (q03) ae1Var.k, (z17) ae1Var.n);
                y17 y17Var = (y17) ae1Var.d;
                boolean exists = new File((File) ((jg4) y17Var.c).c, (String) y17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) z17Var4.b).a.submit(new uk(ae1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) ae1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new yw2((Object) u03Var, (Object) str18, (byte) 4));
                d23 d23Var = new d23(new ng9(u03Var, (byte) 22), hd1Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) ae1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((e23) z17Var4.b).a(new v03(ae1Var, hd1Var, (byte) 0));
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
            pl4Var = new pl4(ae1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            pl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = xq8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return pl4Var;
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
            DictationAsr.p();
        }
    }

    @Override // kv2
    public final void accept(Object obj) {
        ((pt3) obj).a((gl2) this.b);
    }

    @Override // wg7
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
    @Override // jd9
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
        ny5 ny5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final gk3 gk3Var = (gk3) this.b;
        if (gk3Var.O == 0.0f && gk3Var.o0 == 0.0f) {
            final long j = ((mi3) view).F;
            rl3 rl3Var = gk3Var.P0;
            i2 = ((e) rl3Var).currentAccount;
            byte b2 = 1;
            sw6.d0(i2).P0(true);
            ny5 K = ny5.K(rl3Var, view);
            K.F.set(0, pl.M(8.0f), 0, 0);
            K.Z(lvb.c0(pl.M(12.0f), pl.M(12.0f), rl3Var.getThemedColor(lvb.d6)));
            K.d0(0.0f, pl.M(8.0f));
            rl3Var.M0 = K;
            if (!bjc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) rl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != nic.h(i3).e()) {
                    final TLRPC.User X1 = rl3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = rl3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = qv7.p(j, 0L, false);
                    i4 = ((e) rl3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) rl3Var).currentAccount;
                    boolean N3 = kh7.s1(i5).N3();
                    i6 = ((e) rl3Var).currentAccount;
                    boolean p2 = nic.h(i6).p();
                    i7 = ((e) rl3Var).currentAccount;
                    boolean K2 = kh7.s1(i7).O1().K(j);
                    i8 = ((e) rl3Var).currentAccount;
                    boolean G = kh7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = gk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        qo2Var = null;
                    } else {
                        Drawable drawable2 = gk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            jwb.x(gk3Var, drawable2, lvb.F8, rl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(mo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        qo2Var = new qo2(drawable2, drawable);
                    }
                    if (j < 0 && rl3Var.v3().i(j)) {
                        final byte b5 = 4;
                        rl3Var.M0.a(R.drawable.msg_stories_add, null, ag6.M0(2131754377, null), null, lvb.F8, lvb.E8, new Runnable() { // from class: ck3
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
                                        pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        rl3 rl3Var2 = gk3Var2.P0;
                                        i10 = ((e) rl3Var2).currentAccount;
                                        sw6.d0(i10).R1(j2);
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
                        if (sw6.d0(i9).I(j)) {
                            z = true;
                            ny5 ny5Var2 = rl3Var.M0;
                            final byte b6 = 5;
                            ny5Var2.l(R.drawable.msg_discussion, ag6.M0(2131745273, null), new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                            ny5Var2.l(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                            ny5Var2.l(R.drawable.msg_channel, ag6.M0(!ne2.V(chat) ? 2131747485 : 2131747473, null), new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                            ny5Var2.l(R.drawable.msg_mute, ag6.M0(2131747537, null), new Runnable() { // from class: dk3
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
                                            kh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            rl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, trim)), null, null).j();
                                            break;
                                        default:
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            i11 = ((e) rl3Var3).currentAccount;
                                            kh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            rl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            ny5Var2.H();
                            final byte b10 = 1;
                            ny5Var2.l(R.drawable.msg_unmute, ag6.M0(2131747534, null), new Runnable() { // from class: dk3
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
                                            kh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            rl3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, trim)), null, null).j();
                                            break;
                                        default:
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            i11 = ((e) rl3Var3).currentAccount;
                                            kh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            rl3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            ny5Var2.H();
                            final byte b11 = 0;
                            ny5Var2.l(R.drawable.msg_stories_stealth2, ag6.M0(2131743155, null), new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hvb hvbVar;
                                    int i10;
                                    hvb hvbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    gk3 gk3Var2 = gk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                            hvbVar = ((e) rl3Var2).resourceProvider;
                                            m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                            m9bVar.k1 = new fk3(gk3Var2, view2, b14);
                                            rl3Var2.showDialog(m9bVar);
                                            break;
                                        default:
                                            Context context2 = gk3Var2.getContext();
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            hvbVar2 = ((e) rl3Var3).resourceProvider;
                                            m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                            m9bVar2.k1 = new fk3(gk3Var2, view2, b13);
                                            rl3Var3.showDialog(m9bVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            ny5Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = ag6.M0(2131743155, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: ek3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    hvb hvbVar;
                                    int i10;
                                    hvb hvbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    gk3 gk3Var2 = gk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                            hvbVar = ((e) rl3Var2).resourceProvider;
                                            m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                            m9bVar.k1 = new fk3(gk3Var2, view2, b14);
                                            rl3Var2.showDialog(m9bVar);
                                            break;
                                        default:
                                            Context context2 = gk3Var2.getContext();
                                            rl3 rl3Var3 = gk3Var2.P0;
                                            hvbVar2 = ((e) rl3Var3).resourceProvider;
                                            m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                            m9bVar2.k1 = new fk3(gk3Var2, view2, b13);
                                            rl3Var3.showDialog(m9bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                ny5Var = ny5Var2;
                            } else {
                                ny5Var2.a(R.drawable.msg_stories_stealth2, qo2Var, M02, null, lvb.F8, lvb.E8, runnable);
                                ny5Var = ny5Var2;
                            }
                            ny5Var.H();
                            boolean z3 = z && !rl3Var.F3();
                            String M03 = ag6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            ny5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                            ny5Var.H();
                            final byte b13 = 2;
                            ny5Var.l(R.drawable.msg_unarchive, ag6.M0(2131743510, null), new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                            ny5Var.H();
                            b = 3;
                            ny5Var.l(R.drawable.msg_delete, ag6.M0(2131744346, null), new Runnable() { // from class: ck3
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
                                            pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            rl3 rl3Var2 = gk3Var2.P0;
                                            i10 = ((e) rl3Var2).currentAccount;
                                            sw6.d0(i10).R1(j2);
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
                    ny5 ny5Var22 = rl3Var.M0;
                    final byte b62 = 5;
                    ny5Var22.l(R.drawable.msg_discussion, ag6.M0(2131745273, null), new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5Var22.l(R.drawable.msg_openprofile, ag6.M0(2131747460, null), new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5Var22.l(R.drawable.msg_channel, ag6.M0(!ne2.V(chat) ? 2131747485 : 2131747473, null), new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5Var22.l(R.drawable.msg_mute, ag6.M0(2131747537, null), new Runnable() { // from class: dk3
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
                                    kh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, trim)), null, null).j();
                                    break;
                                default:
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    i11 = ((e) rl3Var3).currentAccount;
                                    kh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    ny5Var22.H();
                    final byte b102 = 1;
                    ny5Var22.l(R.drawable.msg_unmute, ag6.M0(2131747534, null), new Runnable() { // from class: dk3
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
                                    kh7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    rl3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    c41.b0(rl3Var2).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryMutedHint", null, 2131747536, trim)), null, null).j();
                                    break;
                                default:
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    i11 = ((e) rl3Var3).currentAccount;
                                    kh7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    rl3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    c41.b0(rl3Var3).V(Arrays.asList(user), pl.U2(ag6.a0("NotificationsStoryUnmutedHint", null, 2131747533, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    ny5Var22.H();
                    final byte b112 = 0;
                    ny5Var22.l(R.drawable.msg_stories_stealth2, ag6.M0(2131743155, null), new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            hvb hvbVar;
                            int i10;
                            hvb hvbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            gk3 gk3Var2 = gk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                    hvbVar = ((e) rl3Var2).resourceProvider;
                                    m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                    m9bVar.k1 = new fk3(gk3Var2, view2, b14);
                                    rl3Var2.showDialog(m9bVar);
                                    break;
                                default:
                                    Context context2 = gk3Var2.getContext();
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    hvbVar2 = ((e) rl3Var3).resourceProvider;
                                    m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                    m9bVar2.k1 = new fk3(gk3Var2, view2, b132);
                                    rl3Var3.showDialog(m9bVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    ny5Var22.H();
                    if (N3) {
                    }
                    String M022 = ag6.M0(2131743155, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: ek3
                        @Override // java.lang.Runnable
                        public final void run() {
                            hvb hvbVar;
                            int i10;
                            hvb hvbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            gk3 gk3Var2 = gk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kh7.s1(nic.t0).O1().B;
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
                                    hvbVar = ((e) rl3Var2).resourceProvider;
                                    m9b m9bVar = new m9b(context, 0.0f, 1, hvbVar);
                                    m9bVar.k1 = new fk3(gk3Var2, view2, b14);
                                    rl3Var2.showDialog(m9bVar);
                                    break;
                                default:
                                    Context context2 = gk3Var2.getContext();
                                    rl3 rl3Var3 = gk3Var2.P0;
                                    hvbVar2 = ((e) rl3Var3).resourceProvider;
                                    m9b m9bVar2 = new m9b(context2, 0.0f, 1, hvbVar2);
                                    m9bVar2.k1 = new fk3(gk3Var2, view2, b132);
                                    rl3Var3.showDialog(m9bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    ny5Var.H();
                    if (z) {
                    }
                    String M032 = ag6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    ny5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5Var.H();
                    final byte b132 = 2;
                    ny5Var.l(R.drawable.msg_unarchive, ag6.M0(2131743510, null), new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5Var.H();
                    b = 3;
                    ny5Var.l(R.drawable.msg_delete, ag6.M0(2131744346, null), new Runnable() { // from class: ck3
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
                                    pl.f3(new gj3(gk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pl.f3(new gj3(gk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    rl3 rl3Var2 = gk3Var2.P0;
                                    i10 = ((e) rl3Var2).currentAccount;
                                    sw6.d0(i10).R1(j2);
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
                    ny5 ny5Var3 = rl3Var.M0;
                    String M04 = ag6.M0(2131754377, null);
                    int i10 = lvb.F8;
                    int i11 = lvb.E8;
                    ny5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new ei3(gk3Var, b2));
                    rl3Var.M0.a(R.drawable.msg_stories_archive, null, ag6.M0(2131754108, null), null, i10, i11, new ei3(gk3Var, b3));
                    rl3Var.M0.a(R.drawable.msg_stories_saved, null, ag6.M0(2131745557, null), null, i10, i11, new ei3(gk3Var, b4));
                    b = 3;
                } else {
                    gk3 gk3Var2 = rl3Var.F0;
                    if (gk3Var2 != null) {
                        gk3Var2.n();
                    }
                }
                ny5 ny5Var4 = rl3Var.M0;
                ny5Var4.i = b;
                ny5Var4.d0(pl.M(-8.0f), pl.M(-10.0f));
                ny5Var4.c0();
                return false;
            }
            wx0.E.a();
        }
        return false;
    }

    @Override // wwa
    public final void d(swa swaVar, float f, float f2) {
        ((fw3) this.b).i(swaVar, f, f2);
    }

    @Override // tw3
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // id9
    public final boolean e0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        rfc G;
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
                    if (view instanceof w9a) {
                        ((w9a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
                break;
        }
    }

    @Override // zm4
    public final void g(float f) {
        pmc pmcVar = ((kmc) this.b).b;
        if (pmcVar.f == f) {
            return;
        }
        pmcVar.f = f;
        pmcVar.c(false);
    }

    @Override // qf3
    public final void h(m39 m39Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) m39Var.get());
    }

    @Override // kc6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((dk) obj).u((f84) obj2);
                break;
            case 16:
                ((dk) obj).onSeekStarted((ck) obj2);
                break;
            case 17:
                ((dk) obj).j((ob3) obj2);
                break;
            default:
                ((dk) obj).a((rx6) obj2);
                break;
        }
    }

    @Override // dkc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        yv2 yv2Var = (yv2) this.b;
        View view = (View) obj2;
        int i = ((rfc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !yv2Var.Y;
                yv2Var.Y = z;
                ((hsb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = yv2Var.getMessagesController().X1(Long.valueOf(yv2Var.I));
        if (X1 == null || yv2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv2Var.r, yv2Var.getParentActivity());
        String M0 = ag6.M0(2131751509, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = ag6.M0(2131754088, null);
        alertDialog$Builder.j(ag6.M0(2131751555, null), new e92((Object) yv2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // if3
    public final yf9 k(int i, f9c f9cVar, int[] iArr) {
        gf3 gf3Var = (gf3) this.b;
        os5 p = rs5.p();
        for (int i2 = 0; i2 < f9cVar.a; i2++) {
            p.c(new df3(i, f9cVar, i2, gf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // dua
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((q30) this.b).e;
        ns3 ns3Var = (ns3) dataAutoDownloadActivity.c.get(i);
        if (ns3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ns3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ns3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            os3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            os3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            os3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = kh7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        os3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            td9 td9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            ue9 L = td9Var.L(i6 + i10);
            if (L != null) {
                q30 q30Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                q30Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // l8
    public final void m(KeyEvent keyEvent) {
        n8 n8Var = (n8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && n8Var != null && n8Var.isShowing()) {
            n8Var.d(true);
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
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
                ((l43) obj2).invoke(obj);
                break;
            case 9:
                ((l43) obj2).invoke(obj);
                break;
            case 10:
                ((l43) obj2).invoke(obj);
                break;
            default:
                ((b53) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    public /* synthetic */ dv2(ck ckVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ dv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dua
    public final void p() {
    }

    private final void i(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
