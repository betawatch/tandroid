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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class uv2 implements aqc, rx3, jg3, ct2, Continuation, qh9, OnSuccessListener, m8, qya, gf6, cw2, bg3, sn4, rh9, vd, bk7, e6, rt8, qq3, l18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uv2(ok okVar, qh6 qh6Var, t07 t07Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = t07Var;
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        String str;
        String str2;
        b57 b57Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        fm4 fm4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nma b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        dm4 dm4Var = (dm4) ko2Var.b(dm4.class);
        lm4 lm4Var = (lm4) ko2Var.b(lm4.class);
        d48 o = ko2Var.o(o13.class);
        d48 o2 = ko2Var.o(lk.class);
        d48 o3 = ko2Var.o(ym4.class);
        ExecutorService executorService = (ExecutorService) ko2Var.j(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) ko2Var.j(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) ko2Var.j(crashlyticsRegistrar.c);
        dm4Var.a();
        Context context = dm4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        b57 b57Var2 = new b57(executorService, executorService2);
        eh4 eh4Var = new eh4();
        String str4 = ((ma0) az8.a.b(context)).a;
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
            sb.append(str4.length() > 40 ? sp2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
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
        f93 f93Var = new f93(dm4Var);
        ws5 ws5Var = new ws5(context, packageName, lm4Var, f93Var);
        o13 o13Var = new o13(o);
        nk nkVar = new nk(o2);
        h13 h13Var = new h13(f93Var, eh4Var);
        in4 in4Var = in4.a;
        ola olaVar = ola.a;
        in4 in4Var2 = in4.a;
        gn4 a = in4.a(olaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + olaVar + " already registered.");
        } else {
            a.b = h13Var;
            Log.d("FirebaseSessions", "Subscriber " + olaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        je1 je1Var = new je1(dm4Var, ws5Var, o13Var, f93Var, new mk(nkVar), new mk(nkVar), eh4Var, h13Var, new k59((Object) o3, (byte) 4), b57Var2);
        b57 b57Var3 = (b57) je1Var.n;
        dm4Var.a();
        String str6 = dm4Var.c.b;
        int e = sp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = sp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = sp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        boolean z = false;
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            b57Var = b57Var3;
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
                    arrayList.add(new j21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    b57Var3 = b57Var3;
                }
                b57Var = b57Var3;
                str3 = str6;
            } else {
                b57Var = b57Var3;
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
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            j21 j21Var = (j21) obj;
            String str7 = j21Var.a;
            String str8 = j21Var.b;
            String str9 = j21Var.c;
            int i8 = size;
            StringBuilder l = m0c.l("Build id for ", str7, " on ", str8, ": ");
            l.append(str9);
            String sb2 = l.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i8;
        }
        int i9 = i;
        String str10 = str3;
        try {
            ds a2 = ds.a(context, ws5Var, str10, string, arrayList, new a57((byte) 21, (Object) context, z));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, i9)) {
                Log.v(str5, str11, null);
            }
            gxf gxfVar = new gxf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = ws5Var.d();
            kif kifVar = new kif((byte) 27);
            hm8 hm8Var = new hm8(kifVar, (byte) 17);
            cq6 cq6Var = new cq6(eh4Var);
            Locale locale = Locale.US;
            kf3 kf3Var = new kf3(ho4.x("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), gxfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = ws5.h;
            String p = ho4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = sp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = sp2.e(context, "com.crashlytics.android.build_id", "string");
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
            rd1 rd1Var = new rd1(context, new jna(str10, p, replaceAll, replaceAll2, ws5Var, sb4.length() > 0 ? sp2.k(sb4) : null, str13, str12, xu2.e(d != null ? 4 : i2)), kifVar, hm8Var, cq6Var, kf3Var, f93Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (!((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((jna) rd1Var.c).f) || (b = rd1Var.b(i2)) == null) {
                nma b2 = rd1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                f93 f93Var2 = (f93) rd1Var.f;
                Task task2 = f93Var2.h.getTask();
                synchronized (f93Var2.c) {
                    task = f93Var2.d.getTask();
                }
                onSuccessTask = ry5.c(task2, task).onSuccessTask((w23) b57Var2.b, new xq4(rd1Var, b57Var2, false, (byte) 27));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new xu3((byte) 29));
            eh4 eh4Var2 = (eh4) je1Var.h;
            Context context2 = (Context) je1Var.a;
            boolean c = sp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", sp2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    cub.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new a71().a;
            try {
                byte b3 = 18;
                je1Var.e = new vj2("crash_marker", eh4Var2, b3);
                je1Var.d = new vj2("initialization_marker", eh4Var2, b3);
                b57 b57Var4 = b57Var;
                eh4 eh4Var3 = new eh4(str18, eh4Var2, b57Var4);
                vj2 vj2Var = new vj2(eh4Var2);
                fn4 fn4Var = new fn4(new c2b[]{new gxf((byte) 24)});
                ((d48) ((k59) je1Var.m).b).a(new ze8((byte) 21));
                je1Var.f = new l13((Context) je1Var.a, (ws5) je1Var.g, (f93) je1Var.b, (eh4) je1Var.h, (vj2) je1Var.e, a2, eh4Var3, vj2Var, lla.d((Context) je1Var.a, (ws5) je1Var.g, (eh4) je1Var.h, a2, vj2Var, eh4Var3, fn4Var, rd1Var, (fn4) je1Var.c, (h13) je1Var.k, (b57) je1Var.n), (o13) je1Var.l, (mk) je1Var.j, (h13) je1Var.k, (b57) je1Var.n);
                vj2 vj2Var2 = (vj2) je1Var.d;
                boolean exists = new File((File) ((eh4) vj2Var2.c).c, (String) vj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((w23) b57Var4.b).a.submit(new gl(je1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                l13 l13Var = (l13) je1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((w23) l13Var.e.b).a(new qy2((Object) l13Var, (Object) str18, (byte) 3));
                v23 v23Var = new v23(new vx9((Object) l13Var, (byte) 26), rd1Var, defaultUncaughtExceptionHandler, l13Var.j);
                l13Var.n = v23Var;
                Thread.setDefaultUncaughtExceptionHandler(v23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((l13) je1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((w23) b57Var4.b).a(new m13(je1Var, rd1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    je1Var.b(rd1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                je1Var.f = null;
            }
            fm4Var = new fm4(je1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            fm4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = vu8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return fm4Var;
    }

    @Override // l18
    public final bhd N1(View view, bhd bhdVar) {
        gu3 gu3Var = (gu3) this.b;
        gu3Var.e = bhdVar;
        hx5 J0 = bm.J0(bhdVar, false);
        hx5 J02 = bm.J0(bhdVar, true);
        if (!gu3Var.f.equals(J0) || !gu3Var.h.equals(J02)) {
            bm.m = J0.b;
            bm.n = J0.d;
            gu3Var.f = J0;
            gu3Var.h = J02;
            gu3Var.requestLayout();
        }
        int childCount = gu3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = gu3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                cvc.b(childAt, bhdVar);
            }
        }
        gu3Var.invalidate();
        return bhd.b;
    }

    @Override // qq3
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

    @Override // cw2
    public final void accept(Object obj) {
        ((nu3) obj).a((bm2) this.b);
    }

    @Override // bk7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((w40) this.b).run();
        return true;
    }

    @Override // e6
    public final void c(Canvas canvas, float f, Rect rect, Paint paint) {
        ((hm3) this.b).S(canvas, f, rect, paint);
    }

    @Override // rx3
    public final void d() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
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
    @Override // rh9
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
        jp2 jp2Var;
        boolean z;
        boolean z2;
        g16 g16Var;
        final byte b;
        int i9;
        Drawable drawable;
        final cl3 cl3Var = (cl3) this.b;
        if (cl3Var.O == 0.0f && cl3Var.o0 == 0.0f) {
            final long j = ((jj3) view).F;
            om3 om3Var = cl3Var.P0;
            i2 = ((e) om3Var).currentAccount;
            byte b2 = 1;
            uz6.e0(i2).Q0(true);
            g16 K = g16.K(om3Var, view);
            K.G.set(0, bm.M(8.0f), 0, 0);
            K.Z(p0c.a0(bm.M(12.0f), bm.M(12.0f), om3Var.getThemedColor(p0c.X5)));
            K.d0(0.0f, bm.M(8.0f));
            om3Var.M0 = K;
            if (!moc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) om3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != znc.h(i3).e()) {
                    final TLRPC.User Z1 = om3Var.getMessagesController().Z1(Long.valueOf(j));
                    TLRPC.Chat M0 = om3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = vy7.p(j, 0L, false);
                    i4 = ((e) om3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) om3Var).currentAccount;
                    boolean P3 = pk7.u1(i5).P3();
                    i6 = ((e) om3Var).currentAccount;
                    boolean p2 = znc.h(i6).p();
                    i7 = ((e) om3Var).currentAccount;
                    boolean K2 = pk7.u1(i7).Q1().K(j);
                    i8 = ((e) om3Var).currentAccount;
                    boolean G = pk7.u1(i8).Q1().G(j);
                    if (P3 || j <= 0 || p2 || (drawable = cl3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        jp2Var = null;
                    } else {
                        Drawable drawable2 = cl3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            r1c.x(cl3Var, drawable2, p0c.z8, om3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(fp2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        jp2Var = new jp2(drawable2, drawable);
                    }
                    if (j < 0 && om3Var.v3().i(j)) {
                        final byte b5 = 4;
                        om3Var.M0.a(R.drawable.msg_stories_add, null, wi6.M0(2131754377, null), null, p0c.z8, p0c.y8, new Runnable() { // from class: yk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                cl3 cl3Var2 = cl3Var;
                                switch (b6) {
                                    case 0:
                                        cl3Var2.P0.presentFragment(zv1.fa(j2));
                                        break;
                                    case 1:
                                        bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        om3 om3Var2 = cl3Var2.P0;
                                        i10 = ((e) om3Var2).currentAccount;
                                        uz6.e0(i10).S1(j2);
                                        om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        cl3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        cl3Var2.P0.presentFragment(zv1.fa(j2));
                                        break;
                                    default:
                                        cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (Z1 != null && !Z1.contact) {
                        i9 = ((e) om3Var).currentAccount;
                        if (uz6.e0(i9).J(j)) {
                            z = true;
                            g16 g16Var2 = om3Var.M0;
                            final byte b6 = 5;
                            g16Var2.l(R.drawable.msg_discussion, wi6.M0(2131745185, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            g16Var2.l(R.drawable.msg_openprofile, wi6.M0(2131747379, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            g16Var2.l(R.drawable.msg_channel, wi6.M0(!bf2.V(chat) ? 2131747404 : 2131747392, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            g16Var2.l(R.drawable.msg_mute, wi6.M0(2131747456, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = Z1;
                                    String str3 = str2;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b10) {
                                        case 0:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            pk7.u1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            om3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            j41.b0(om3Var2).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, trim)), null, null).j();
                                            break;
                                        default:
                                            om3 om3Var3 = cl3Var2.P0;
                                            i11 = ((e) om3Var3).currentAccount;
                                            pk7.u1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            om3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            j41.b0(om3Var3).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            g16Var2.H();
                            final byte b10 = 1;
                            g16Var2.l(R.drawable.msg_unmute, wi6.M0(2131747453, null), new Runnable() { // from class: zk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = Z1;
                                    String str3 = str2;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b102) {
                                        case 0:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            pk7.u1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            om3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            j41.b0(om3Var2).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, trim)), null, null).j();
                                            break;
                                        default:
                                            om3 om3Var3 = cl3Var2.P0;
                                            i11 = ((e) om3Var3).currentAccount;
                                            pk7.u1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            om3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            j41.b0(om3Var3).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            g16Var2.H();
                            final byte b11 = 0;
                            g16Var2.l(R.drawable.msg_stories_stealth2, wi6.M0(2131743036, null), new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k0c k0cVar;
                                    int i10;
                                    k0c k0cVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    cl3 cl3Var2 = cl3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            om3 om3Var2 = cl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pk7.u1(znc.t0).Q1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) om3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof jj3) {
                                                        om3Var2.F0.i((jj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = cl3Var2.getContext();
                                            k0cVar = ((e) om3Var2).resourceProvider;
                                            ydb ydbVar = new ydb(context, 0.0f, 1, k0cVar);
                                            ydbVar.k1 = new bl3(cl3Var2, view2, b14);
                                            om3Var2.showDialog(ydbVar);
                                            break;
                                        default:
                                            Context context2 = cl3Var2.getContext();
                                            om3 om3Var3 = cl3Var2.P0;
                                            k0cVar2 = ((e) om3Var3).resourceProvider;
                                            ydb ydbVar2 = new ydb(context2, 0.0f, 1, k0cVar2);
                                            ydbVar2.k1 = new bl3(cl3Var2, view2, b13);
                                            om3Var3.showDialog(ydbVar2);
                                            break;
                                    }
                                }
                            }, P3 && j > 0 && p2 && K2 && !G);
                            g16Var2.H();
                            z2 = P3 && j > 0 && !p2 && K2 && !G;
                            String M02 = wi6.M0(2131743036, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: al3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    k0c k0cVar;
                                    int i10;
                                    k0c k0cVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    cl3 cl3Var2 = cl3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            om3 om3Var2 = cl3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pk7.u1(znc.t0).Q1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) om3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof jj3) {
                                                        om3Var2.F0.i((jj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = cl3Var2.getContext();
                                            k0cVar = ((e) om3Var2).resourceProvider;
                                            ydb ydbVar = new ydb(context, 0.0f, 1, k0cVar);
                                            ydbVar.k1 = new bl3(cl3Var2, view2, b14);
                                            om3Var2.showDialog(ydbVar);
                                            break;
                                        default:
                                            Context context2 = cl3Var2.getContext();
                                            om3 om3Var3 = cl3Var2.P0;
                                            k0cVar2 = ((e) om3Var3).resourceProvider;
                                            ydb ydbVar2 = new ydb(context2, 0.0f, 1, k0cVar2);
                                            ydbVar2.k1 = new bl3(cl3Var2, view2, b13);
                                            om3Var3.showDialog(ydbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                g16Var = g16Var2;
                            } else {
                                g16Var2.a(R.drawable.msg_stories_stealth2, jp2Var, M02, null, p0c.z8, p0c.y8, runnable);
                                g16Var = g16Var2;
                            }
                            g16Var.H();
                            boolean z3 = z && !om3Var.G3();
                            String M03 = wi6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            g16Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            g16Var.H();
                            final byte b13 = 2;
                            g16Var.l(R.drawable.msg_unarchive, wi6.M0(2131743391, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, z && om3Var.G3());
                            g16Var.H();
                            b = 3;
                            g16Var.l(R.drawable.msg_delete, wi6.M0(2131744229, null), new Runnable() { // from class: yk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    cl3 cl3Var2 = cl3Var;
                                    switch (b62) {
                                        case 0:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        case 1:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            om3 om3Var2 = cl3Var2.P0;
                                            i10 = ((e) om3Var2).currentAccount;
                                            uz6.e0(i10).S1(j2);
                                            om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            cl3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            cl3Var2.P0.presentFragment(zv1.fa(j2));
                                            break;
                                        default:
                                            cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    g16 g16Var22 = om3Var.M0;
                    final byte b62 = 5;
                    g16Var22.l(R.drawable.msg_discussion, wi6.M0(2131745185, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    g16Var22.l(R.drawable.msg_openprofile, wi6.M0(2131747379, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    g16Var22.l(R.drawable.msg_channel, wi6.M0(!bf2.V(chat) ? 2131747404 : 2131747392, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    g16Var22.l(R.drawable.msg_mute, wi6.M0(2131747456, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = Z1;
                            String str3 = str22;
                            cl3 cl3Var2 = cl3Var;
                            switch (b102) {
                                case 0:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    pk7.u1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    om3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    j41.b0(om3Var2).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, trim)), null, null).j();
                                    break;
                                default:
                                    om3 om3Var3 = cl3Var2.P0;
                                    i11 = ((e) om3Var3).currentAccount;
                                    pk7.u1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    om3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    j41.b0(om3Var3).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    g16Var22.H();
                    final byte b102 = 1;
                    g16Var22.l(R.drawable.msg_unmute, wi6.M0(2131747453, null), new Runnable() { // from class: zk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = Z1;
                            String str3 = str22;
                            cl3 cl3Var2 = cl3Var;
                            switch (b1022) {
                                case 0:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    pk7.u1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    om3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    j41.b0(om3Var2).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryMutedHint", null, 2131747455, trim)), null, null).j();
                                    break;
                                default:
                                    om3 om3Var3 = cl3Var2.P0;
                                    i11 = ((e) om3Var3).currentAccount;
                                    pk7.u1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    om3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    j41.b0(om3Var3).V(Arrays.asList(user), bm.W2(wi6.a0("NotificationsStoryUnmutedHint", null, 2131747452, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    g16Var22.H();
                    final byte b112 = 0;
                    g16Var22.l(R.drawable.msg_stories_stealth2, wi6.M0(2131743036, null), new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            k0c k0cVar;
                            int i10;
                            k0c k0cVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            cl3 cl3Var2 = cl3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    om3 om3Var2 = cl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pk7.u1(znc.t0).Q1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) om3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof jj3) {
                                                om3Var2.F0.i((jj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = cl3Var2.getContext();
                                    k0cVar = ((e) om3Var2).resourceProvider;
                                    ydb ydbVar = new ydb(context, 0.0f, 1, k0cVar);
                                    ydbVar.k1 = new bl3(cl3Var2, view2, b14);
                                    om3Var2.showDialog(ydbVar);
                                    break;
                                default:
                                    Context context2 = cl3Var2.getContext();
                                    om3 om3Var3 = cl3Var2.P0;
                                    k0cVar2 = ((e) om3Var3).resourceProvider;
                                    ydb ydbVar2 = new ydb(context2, 0.0f, 1, k0cVar2);
                                    ydbVar2.k1 = new bl3(cl3Var2, view2, b132);
                                    om3Var3.showDialog(ydbVar2);
                                    break;
                            }
                        }
                    }, P3 && j > 0 && p2 && K2 && !G);
                    g16Var22.H();
                    if (P3) {
                    }
                    String M022 = wi6.M0(2131743036, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: al3
                        @Override // java.lang.Runnable
                        public final void run() {
                            k0c k0cVar;
                            int i10;
                            k0c k0cVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            cl3 cl3Var2 = cl3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    om3 om3Var2 = cl3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = pk7.u1(znc.t0).Q1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) om3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof jj3) {
                                                om3Var2.F0.i((jj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = cl3Var2.getContext();
                                    k0cVar = ((e) om3Var2).resourceProvider;
                                    ydb ydbVar = new ydb(context, 0.0f, 1, k0cVar);
                                    ydbVar.k1 = new bl3(cl3Var2, view2, b14);
                                    om3Var2.showDialog(ydbVar);
                                    break;
                                default:
                                    Context context2 = cl3Var2.getContext();
                                    om3 om3Var3 = cl3Var2.P0;
                                    k0cVar2 = ((e) om3Var3).resourceProvider;
                                    ydb ydbVar2 = new ydb(context2, 0.0f, 1, k0cVar2);
                                    ydbVar2.k1 = new bl3(cl3Var2, view2, b132);
                                    om3Var3.showDialog(ydbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    g16Var.H();
                    if (z) {
                    }
                    String M032 = wi6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    g16Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    g16Var.H();
                    final byte b132 = 2;
                    g16Var.l(R.drawable.msg_unarchive, wi6.M0(2131743391, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, z && om3Var.G3());
                    g16Var.H();
                    b = 3;
                    g16Var.l(R.drawable.msg_delete, wi6.M0(2131744229, null), new Runnable() { // from class: yk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            cl3 cl3Var2 = cl3Var;
                            switch (b622) {
                                case 0:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                case 1:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.h3(new dk3(cl3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    om3 om3Var2 = cl3Var2.P0;
                                    i10 = ((e) om3Var2).currentAccount;
                                    uz6.e0(i10).S1(j2);
                                    om3Var2.getMessagesController().Q1().l0(j2, true, false);
                                    break;
                                case 4:
                                    cl3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    cl3Var2.P0.presentFragment(zv1.fa(j2));
                                    break;
                                default:
                                    cl3Var2.P0.presentFragment(ProfileActivity.d3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (om3Var.R3) {
                    g16 g16Var3 = om3Var.M0;
                    String M04 = wi6.M0(2131754377, null);
                    int i10 = p0c.z8;
                    int i11 = p0c.y8;
                    g16Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new aj3(cl3Var, b2));
                    om3Var.M0.a(R.drawable.msg_stories_archive, null, wi6.M0(2131754108, null), null, i10, i11, new aj3(cl3Var, b3));
                    om3Var.M0.a(R.drawable.msg_stories_saved, null, wi6.M0(2131745475, null), null, i10, i11, new aj3(cl3Var, b4));
                    b = 3;
                } else {
                    cl3 cl3Var2 = om3Var.F0;
                    if (cl3Var2 != null) {
                        cl3Var2.n();
                    }
                }
                g16 g16Var4 = om3Var.M0;
                g16Var4.i = b;
                g16Var4.d0(bm.M(-8.0f), bm.M(-10.0f));
                g16Var4.c0();
                return false;
            }
            cy0.E.a();
        }
        return false;
    }

    @Override // qh9
    public final void f(float f, float f2, int i, View view) {
        ykc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                y33 y33Var = (y33) obj2;
                HashSet hashSet = y33Var.S1;
                if (!y33Var.T1 && (G = y33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof aea) {
                        ((aea) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).r0(f, i, view);
                break;
        }
    }

    @Override // jg3
    public final void g(x79 x79Var) {
        o13 o13Var = (o13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        o13Var.b.set((o13) x79Var.get());
    }

    @Override // sn4
    public final void h(float f) {
        rsc rscVar = ((msc) this.b).b;
        if (rscVar.f == f) {
            return;
        }
        rscVar.f = f;
        rscVar.c(false);
    }

    @Override // gf6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((pk) obj).u((a94) obj2);
                break;
            case 16:
                ((pk) obj).onSeekStarted((ok) obj2);
                break;
            case 17:
                ((pk) obj).j((fc3) obj2);
                break;
            default:
                ((pk) obj).a((t07) obj2);
                break;
        }
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        qw2 qw2Var = (qw2) this.b;
        View view = (View) obj2;
        int i = ((ykc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !qw2Var.Y;
                qw2Var.Y = z;
                ((kxb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User Z1 = qw2Var.getMessagesController().Z1(Long.valueOf(qw2Var.I));
        if (Z1 == null || qw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qw2Var.r, qw2Var.getParentActivity());
        String M0 = wi6.M0(2131751508, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131754088, null);
        alertDialog$Builder.j(wi6.M0(2131751554, null), new g92((Object) qw2Var, (Object) Z1, (byte) 10));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // bg3
    public final gk9 k(int i, sec secVar, int[] iArr) {
        zf3 zf3Var = (zf3) this.b;
        iv5 p = lv5.p();
        for (int i2 = 0; i2 < secVar.a; i2++) {
            p.c(new wf3(i, secVar, i2, zf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // qya
    public final void l(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((o82) this.b).e;
        nt3 nt3Var = (nt3) dataAutoDownloadActivity.c.get(i);
        if (nt3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (nt3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (nt3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ot3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ot3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ot3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = pk7.u1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ot3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            bi9 bi9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            cj9 N = bi9Var.N(i6 + i10);
            if (N != null) {
                o82 o82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                o82Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // m8
    public final void m(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((b43) obj2).invoke(obj);
                break;
            case 8:
                ((c53) obj2).invoke(obj);
                break;
            case 9:
                ((c53) obj2).invoke(obj);
                break;
            case 10:
                ((c53) obj2).invoke(obj);
                break;
            default:
                ((s53) obj2).invoke(obj);
                break;
        }
    }

    @Override // qh9
    public final void s(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((j13) this.b).call();
    }

    @Override // vd
    public final void u(de deVar, int i) {
        ((bh2) this.b).run();
    }

    @Override // qh9
    public final boolean v(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ uv2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ uv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qya
    public final void p() {
    }

    private final void i(View view, float f, float f2) {
    }

    private final void n(View view, float f, float f2) {
    }
}
