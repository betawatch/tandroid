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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class mm2 implements o7, wjf, ow3, lf3, ar2, Continuation, gb9, OnSuccessListener, m8, eqa, mb6, zt2, nmf, dm4, hb9, te, sf7, f6, lo8, mp3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mm2(cl clVar, ud6 ud6Var, ax6 ax6Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = ax6Var;
    }

    @Override // mp3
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

    @Override // zt2
    public final void accept(Object obj) {
        ((mt3) obj).a((ojh) this.b);
    }

    @Override // f6
    public final void b(Canvas canvas, float f, Rect rect, Paint paint) {
        ((cl3) this.b).S(canvas, f, rect, paint);
    }

    @Override // nmf
    public final void d(kmf kmfVar) {
        xm7 xm7Var = (xm7) ((bn3) this.b).b;
        xm7Var.e.execute(new zf7(xm7Var, kmfVar, (byte) 17));
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        aff G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                r13 r13Var = (r13) obj2;
                HashSet hashSet = r13Var.V1;
                if (!r13Var.W1 && (G = r13Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof s8d) {
                        j = ((s8d) obj).id;
                    } else if (obj instanceof iqb) {
                        j = ((iqb) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof b7a) {
                        ((b7a) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).x0(f, i, view);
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
    @Override // hb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(int i, final View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        iqb iqbVar;
        String str;
        in2 in2Var;
        boolean z;
        boolean z2;
        wx5 wx5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final bk3 bk3Var = (bk3) this.b;
        if (bk3Var.R == 0.0f && bk3Var.r0 == 0.0f) {
            final long j = ((ii3) view).I;
            jl3 jl3Var = bk3Var.S0;
            i2 = ((e) jl3Var).currentAccount;
            byte b2 = 1;
            cw6.e0(i2).Q0(true);
            wx5 K = wx5.K(jl3Var, view);
            K.G.set(0, pm.M(8.0f), 0, 0);
            K.Z(ave.a0(pm.M(12.0f), pm.M(12.0f), jl3Var.getThemedColor(ave.X5)));
            K.d0(0.0f, pm.M(8.0f));
            jl3Var.P0 = K;
            if (!iif.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) jl3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != zhf.h(i3).e()) {
                    final s8d b22 = jl3Var.getMessagesController().b2(Long.valueOf(j));
                    iqb O0 = jl3Var.getMessagesController().O0(Long.valueOf(-j));
                    String r = vu7.r(j, 0L, false);
                    i4 = ((e) jl3Var).currentAccount;
                    boolean k0 = NotificationsCustomSettingsActivity.k0(i4, j);
                    i5 = ((e) jl3Var).currentAccount;
                    boolean R3 = gg7.w1(i5).R3();
                    i6 = ((e) jl3Var).currentAccount;
                    boolean p = zhf.h(i6).p();
                    i7 = ((e) jl3Var).currentAccount;
                    boolean K2 = gg7.w1(i7).S1().K(j);
                    i8 = ((e) jl3Var).currentAccount;
                    boolean G = gg7.w1(i8).S1().G(j);
                    if (R3 || j <= 0 || p || (drawable = bk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        iqbVar = O0;
                        str = r;
                        in2Var = null;
                    } else {
                        Drawable drawable2 = bk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            iqbVar = O0;
                            bwe.x(bk3Var, drawable2, ave.z8, jl3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            iqbVar = O0;
                        }
                        str = r;
                        drawable.setColorFilter(new PorterDuffColorFilter(en2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        in2Var = new in2(drawable2, drawable);
                    }
                    if (j < 0 && jl3Var.C3().i(j)) {
                        final byte b5 = 4;
                        jl3Var.P0.a(R.drawable.msg_stories_add, null, rf6.M0(2131754377, null), null, ave.z8, ave.y8, new Runnable() { // from class: xj3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                bk3 bk3Var2 = bk3Var;
                                switch (b6) {
                                    case 0:
                                        bk3Var2.S0.presentFragment(wu1.ra(j2));
                                        break;
                                    case 1:
                                        pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        jl3 jl3Var2 = bk3Var2.S0;
                                        i10 = ((e) jl3Var2).currentAccount;
                                        cw6.e0(i10).S1(j2);
                                        jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        bk3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        bk3Var2.S0.presentFragment(wu1.ra(j2));
                                        break;
                                    default:
                                        bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) jl3Var).currentAccount;
                        if (cw6.e0(i9).J(j)) {
                            z = true;
                            wx5 wx5Var2 = jl3Var.P0;
                            final byte b6 = 5;
                            wx5Var2.l(R.drawable.msg_discussion, rf6.M0(2131745124, null), new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            wx5Var2.l(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            wx5Var2.l(R.drawable.msg_channel, rf6.M0(!gd2.V(iqbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            wx5Var2.l(R.drawable.msg_mute, rf6.M0(2131747395, null), new Runnable() { // from class: yj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    s8d s8dVar = b22;
                                    String str3 = str2;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b10) {
                                        case 0:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            gg7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            jl3Var2.getNotificationsController().g0(j, 0L, true);
                                            trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            j41.b0(jl3Var2).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            jl3 jl3Var3 = bk3Var2.S0;
                                            i11 = ((e) jl3Var3).currentAccount;
                                            gg7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            jl3Var3.getNotificationsController().g0(j, 0L, true);
                                            trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            j41.b0(jl3Var3).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !k0 && j > 0);
                            wx5Var2.H();
                            final byte b10 = 1;
                            wx5Var2.l(R.drawable.msg_unmute, rf6.M0(2131747392, null), new Runnable() { // from class: yj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    s8d s8dVar = b22;
                                    String str3 = str2;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b102) {
                                        case 0:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            gg7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            jl3Var2.getNotificationsController().g0(j, 0L, true);
                                            trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            j41.b0(jl3Var2).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            jl3 jl3Var3 = bk3Var2.S0;
                                            i11 = ((e) jl3Var3).currentAccount;
                                            gg7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            jl3Var3.getNotificationsController().g0(j, 0L, true);
                                            trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            j41.b0(jl3Var3).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, k0 && j > 0);
                            wx5Var2.H();
                            final byte b11 = 0;
                            wx5Var2.l(R.drawable.msg_stories_stealth2, rf6.M0(2131742971, null), new Runnable() { // from class: zj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wue wueVar;
                                    int i10;
                                    wue wueVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    bk3 bk3Var2 = bk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            b0d b0dVar = gg7.w1(zhf.w0).S1().B;
                                            if (b0dVar != null) {
                                                i10 = ((e) jl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < b0dVar.active_until_date) {
                                                    if (view2 instanceof ii3) {
                                                        jl3Var2.I0.i((ii3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = bk3Var2.getContext();
                                            wueVar = ((e) jl3Var2).resourceProvider;
                                            z4b z4bVar = new z4b(context, 0.0f, 1, wueVar);
                                            z4bVar.n1 = new ak3(bk3Var2, view2, b14);
                                            jl3Var2.showDialog(z4bVar);
                                            break;
                                        default:
                                            Context context2 = bk3Var2.getContext();
                                            jl3 jl3Var3 = bk3Var2.S0;
                                            wueVar2 = ((e) jl3Var3).resourceProvider;
                                            z4b z4bVar2 = new z4b(context2, 0.0f, 1, wueVar2);
                                            z4bVar2.n1 = new ak3(bk3Var2, view2, b13);
                                            jl3Var3.showDialog(z4bVar2);
                                            break;
                                    }
                                }
                            }, R3 && j > 0 && p && K2 && !G);
                            wx5Var2.H();
                            z2 = R3 && j > 0 && !p && K2 && !G;
                            String M0 = rf6.M0(2131742971, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: zj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    wue wueVar;
                                    int i10;
                                    wue wueVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    bk3 bk3Var2 = bk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            b0d b0dVar = gg7.w1(zhf.w0).S1().B;
                                            if (b0dVar != null) {
                                                i10 = ((e) jl3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < b0dVar.active_until_date) {
                                                    if (view2 instanceof ii3) {
                                                        jl3Var2.I0.i((ii3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = bk3Var2.getContext();
                                            wueVar = ((e) jl3Var2).resourceProvider;
                                            z4b z4bVar = new z4b(context, 0.0f, 1, wueVar);
                                            z4bVar.n1 = new ak3(bk3Var2, view2, b14);
                                            jl3Var2.showDialog(z4bVar);
                                            break;
                                        default:
                                            Context context2 = bk3Var2.getContext();
                                            jl3 jl3Var3 = bk3Var2.S0;
                                            wueVar2 = ((e) jl3Var3).resourceProvider;
                                            z4b z4bVar2 = new z4b(context2, 0.0f, 1, wueVar2);
                                            z4bVar2.n1 = new ak3(bk3Var2, view2, b13);
                                            jl3Var3.showDialog(z4bVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                wx5Var = wx5Var2;
                            } else {
                                wx5Var2.a(R.drawable.msg_stories_stealth2, in2Var, M0, null, ave.z8, ave.y8, runnable);
                                wx5Var = wx5Var2;
                            }
                            wx5Var.H();
                            boolean z3 = z && !jl3Var.N3();
                            String M02 = rf6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            wx5Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            wx5Var.H();
                            final byte b13 = 2;
                            wx5Var.l(R.drawable.msg_unarchive, rf6.M0(2131743327, null), new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && jl3Var.N3());
                            wx5Var.H();
                            b = 3;
                            wx5Var.l(R.drawable.msg_delete, rf6.M0(2131744166, null), new Runnable() { // from class: xj3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    bk3 bk3Var2 = bk3Var;
                                    switch (b62) {
                                        case 0:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        case 1:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            jl3 jl3Var2 = bk3Var2.S0;
                                            i10 = ((e) jl3Var2).currentAccount;
                                            cw6.e0(i10).S1(j2);
                                            jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            bk3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            bk3Var2.S0.presentFragment(wu1.ra(j2));
                                            break;
                                        default:
                                            bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    wx5 wx5Var22 = jl3Var.P0;
                    final byte b62 = 5;
                    wx5Var22.l(R.drawable.msg_discussion, rf6.M0(2131745124, null), new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    wx5Var22.l(R.drawable.msg_openprofile, rf6.M0(2131747318, null), new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    wx5Var22.l(R.drawable.msg_channel, rf6.M0(!gd2.V(iqbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    wx5Var22.l(R.drawable.msg_mute, rf6.M0(2131747395, null), new Runnable() { // from class: yj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            s8d s8dVar = b22;
                            String str3 = str22;
                            bk3 bk3Var2 = bk3Var;
                            switch (b102) {
                                case 0:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    gg7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    jl3Var2.getNotificationsController().g0(j, 0L, true);
                                    trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    j41.b0(jl3Var2).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    jl3 jl3Var3 = bk3Var2.S0;
                                    i11 = ((e) jl3Var3).currentAccount;
                                    gg7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    jl3Var3.getNotificationsController().g0(j, 0L, true);
                                    trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    j41.b0(jl3Var3).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !k0 && j > 0);
                    wx5Var22.H();
                    final byte b102 = 1;
                    wx5Var22.l(R.drawable.msg_unmute, rf6.M0(2131747392, null), new Runnable() { // from class: yj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            s8d s8dVar = b22;
                            String str3 = str22;
                            bk3 bk3Var2 = bk3Var;
                            switch (b1022) {
                                case 0:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    gg7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    jl3Var2.getNotificationsController().g0(j, 0L, true);
                                    trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    j41.b0(jl3Var2).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    jl3 jl3Var3 = bk3Var2.S0;
                                    i11 = ((e) jl3Var3).currentAccount;
                                    gg7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    jl3Var3.getNotificationsController().g0(j, 0L, true);
                                    trim = s8dVar != null ? s8dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    j41.b0(jl3Var3).V(Arrays.asList(s8dVar), pm.X2(rf6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, k0 && j > 0);
                    wx5Var22.H();
                    final byte b112 = 0;
                    wx5Var22.l(R.drawable.msg_stories_stealth2, rf6.M0(2131742971, null), new Runnable() { // from class: zj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wue wueVar;
                            int i10;
                            wue wueVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            bk3 bk3Var2 = bk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    b0d b0dVar = gg7.w1(zhf.w0).S1().B;
                                    if (b0dVar != null) {
                                        i10 = ((e) jl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < b0dVar.active_until_date) {
                                            if (view2 instanceof ii3) {
                                                jl3Var2.I0.i((ii3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = bk3Var2.getContext();
                                    wueVar = ((e) jl3Var2).resourceProvider;
                                    z4b z4bVar = new z4b(context, 0.0f, 1, wueVar);
                                    z4bVar.n1 = new ak3(bk3Var2, view2, b14);
                                    jl3Var2.showDialog(z4bVar);
                                    break;
                                default:
                                    Context context2 = bk3Var2.getContext();
                                    jl3 jl3Var3 = bk3Var2.S0;
                                    wueVar2 = ((e) jl3Var3).resourceProvider;
                                    z4b z4bVar2 = new z4b(context2, 0.0f, 1, wueVar2);
                                    z4bVar2.n1 = new ak3(bk3Var2, view2, b132);
                                    jl3Var3.showDialog(z4bVar2);
                                    break;
                            }
                        }
                    }, R3 && j > 0 && p && K2 && !G);
                    wx5Var22.H();
                    if (R3) {
                    }
                    String M03 = rf6.M0(2131742971, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: zj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            wue wueVar;
                            int i10;
                            wue wueVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            bk3 bk3Var2 = bk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    b0d b0dVar = gg7.w1(zhf.w0).S1().B;
                                    if (b0dVar != null) {
                                        i10 = ((e) jl3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < b0dVar.active_until_date) {
                                            if (view2 instanceof ii3) {
                                                jl3Var2.I0.i((ii3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = bk3Var2.getContext();
                                    wueVar = ((e) jl3Var2).resourceProvider;
                                    z4b z4bVar = new z4b(context, 0.0f, 1, wueVar);
                                    z4bVar.n1 = new ak3(bk3Var2, view2, b14);
                                    jl3Var2.showDialog(z4bVar);
                                    break;
                                default:
                                    Context context2 = bk3Var2.getContext();
                                    jl3 jl3Var3 = bk3Var2.S0;
                                    wueVar2 = ((e) jl3Var3).resourceProvider;
                                    z4b z4bVar2 = new z4b(context2, 0.0f, 1, wueVar2);
                                    z4bVar2.n1 = new ak3(bk3Var2, view2, b132);
                                    jl3Var3.showDialog(z4bVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    wx5Var.H();
                    if (z) {
                    }
                    String M022 = rf6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    wx5Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    wx5Var.H();
                    final byte b132 = 2;
                    wx5Var.l(R.drawable.msg_unarchive, rf6.M0(2131743327, null), new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && jl3Var.N3());
                    wx5Var.H();
                    b = 3;
                    wx5Var.l(R.drawable.msg_delete, rf6.M0(2131744166, null), new Runnable() { // from class: xj3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            bk3 bk3Var2 = bk3Var;
                            switch (b622) {
                                case 0:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                case 1:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    pm.i3(new bj3(bk3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    jl3 jl3Var2 = bk3Var2.S0;
                                    i10 = ((e) jl3Var2).currentAccount;
                                    cw6.e0(i10).S1(j2);
                                    jl3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    bk3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    bk3Var2.S0.presentFragment(wu1.ra(j2));
                                    break;
                                default:
                                    bk3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (jl3Var.U3) {
                    wx5 wx5Var3 = jl3Var.P0;
                    String M04 = rf6.M0(2131754377, null);
                    int i10 = ave.z8;
                    int i11 = ave.y8;
                    wx5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new zh3(bk3Var, b2));
                    jl3Var.P0.a(R.drawable.msg_stories_archive, null, rf6.M0(2131754076, null), null, i10, i11, new zh3(bk3Var, b3));
                    jl3Var.P0.a(R.drawable.msg_stories_saved, null, rf6.M0(2131745414, null), null, i10, i11, new zh3(bk3Var, b4));
                    b = 3;
                } else {
                    bk3 bk3Var2 = jl3Var.I0;
                    if (bk3Var2 != null) {
                        bk3Var2.n();
                    }
                }
                wx5 wx5Var4 = jl3Var.P0;
                wx5Var4.i = b;
                wx5Var4.d0(pm.M(-8.0f), pm.M(-10.0f));
                wx5Var4.c0();
                return false;
            }
            dy0.H.a();
        }
        return false;
    }

    @Override // lf3
    public final void g(x19 x19Var) {
        hz2 hz2Var = (hz2) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        hz2Var.b.set((hz2) x19Var.get());
    }

    @Override // dm4
    public final void h(float f) {
        zmf zmfVar = ((umf) this.b).b;
        if (zmfVar.f == f) {
            return;
        }
        zmfVar.f = f;
        zmfVar.c(false);
    }

    @Override // sf7
    public final boolean i(jxb jxbVar) {
        ((k50) this.b).run();
        return true;
    }

    @Override // mb6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((dl) obj).s((n74) obj2);
                break;
            case 17:
                ((dl) obj).onSeekStarted((cl) obj2);
                break;
            case 18:
                ((dl) obj).b((fa3) obj2);
                break;
            default:
                ((dl) obj).a((ax6) obj2);
                break;
        }
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        nu2 nu2Var = (nu2) this.b;
        View view = (View) obj2;
        int i = ((aff) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !nu2Var.b0;
                nu2Var.b0 = z;
                ((vre) view).setChecked(z);
                return;
            }
            return;
        }
        s8d b2 = nu2Var.getMessagesController().b2(Long.valueOf(nu2Var.L));
        if (b2 == null || nu2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nu2Var.r, nu2Var.getParentActivity());
        String M0 = rf6.M0(2131751475, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131754056, null);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new y72((Object) nu2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // ow3
    public final void k() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // o7
    public final void l(int i) {
        qm2 qm2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            qm2Var.f(i == 2);
        } else if (i == 3) {
            qm2Var.g();
        }
    }

    @Override // eqa
    public final void m(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((st) this.b).e;
        ks3 ks3Var = (ks3) dataAutoDownloadActivity.c.get(i);
        if (ks3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (ks3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (ks3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ls3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ls3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ls3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = gg7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ls3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            rb9 rb9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            rc9 N = rb9Var.N(i6 + i10);
            if (N != null) {
                st stVar = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                stVar.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((i9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((u13) obj2).invoke(obj);
                break;
            case 9:
                ((u23) obj2).invoke(obj);
                break;
            case 10:
                ((u23) obj2).invoke(obj);
                break;
            case 11:
                ((u23) obj2).invoke(obj);
                break;
            default:
                ((l33) obj2).invoke(obj);
                break;
        }
    }

    @Override // ar2
    public final Object p0(hm2 hm2Var) {
        String str;
        String str2;
        f17 f17Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        uk4 uk4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        xea b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        rk4 rk4Var = (rk4) hm2Var.b(rk4.class);
        al4 al4Var = (al4) hm2Var.b(al4.class);
        c08 s = hm2Var.s(hz2.class);
        c08 s2 = hm2Var.s(zk.class);
        c08 s3 = hm2Var.s(ml4.class);
        ExecutorService executorService = (ExecutorService) hm2Var.l(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) hm2Var.l(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) hm2Var.l(crashlyticsRegistrar.c);
        rk4Var.a();
        Context context = rk4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        f17 f17Var2 = new f17(executorService, executorService2);
        xf4 xf4Var = new xf4();
        String str4 = ((ab0) qt8.a.b(context)).a;
        xf4Var.a = str4;
        File filesDir = context.getFilesDir();
        xf4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? rn2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        xf4.c(file);
        xf4Var.c = file;
        File file2 = new File(file, "open-sessions");
        xf4.c(file2);
        xf4Var.d = file2;
        File file3 = new File(file, "reports");
        xf4.c(file3);
        xf4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        xf4.c(file4);
        xf4Var.f = file4;
        File file5 = new File(file, "native-reports");
        xf4.c(file5);
        xf4Var.h = file5;
        b73 b73Var = new b73(rk4Var);
        hp5 hp5Var = new hp5(context, packageName, al4Var, b73Var);
        hz2 hz2Var = new hz2(s);
        bl blVar = new bl(s2);
        bz2 bz2Var = new bz2(b73Var, xf4Var);
        ul4 ul4Var = ul4.a;
        aea aeaVar = aea.a;
        ul4 ul4Var2 = ul4.a;
        sl4 a = ul4.a(aeaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + aeaVar + " already registered.");
        } else {
            a.b = bz2Var;
            Log.d("FirebaseSessions", "Subscriber " + aeaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        be1 be1Var = new be1(rk4Var, hp5Var, hz2Var, b73Var, new al(blVar), new al(blVar), xf4Var, bz2Var, new je8(s3, (byte) 9), f17Var2);
        f17 f17Var3 = (f17) be1Var.n;
        rk4Var.a();
        String str6 = rk4Var.c.b;
        int e = rn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = rn2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = rn2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            f17Var = f17Var3;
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
                    arrayList.add(new l21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    f17Var3 = f17Var3;
                }
                f17Var = f17Var3;
                str3 = str6;
            } else {
                f17Var = f17Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = c50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            l21 l21Var = (l21) obj;
            String str7 = l21Var.a;
            String str8 = l21Var.b;
            String str9 = l21Var.c;
            int i9 = size;
            StringBuilder o = loa.o("Build id for ", str7, " on ", str8, ": ");
            o.append(str9);
            String sb2 = o.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            rs a2 = rs.a(context, hp5Var, str10, string, arrayList, new e17(context, (byte) 29));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            bj5 bj5Var = new bj5((byte) 22);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = hp5Var.d();
            byte b2 = 28;
            hsi hsiVar = new hsi(b2);
            fx6 fx6Var = new fx6(hsiVar, b2);
            tq9 tq9Var = new tq9(xf4Var);
            Locale locale = Locale.US;
            ud3 ud3Var = new ud3(zo6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), bj5Var);
            String str14 = Build.MANUFACTURER;
            String str15 = hp5.h;
            String s4 = of4.s(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = rn2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = rn2.e(context, "com.crashlytics.android.build_id", "string");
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
            n39 n39Var = new n39(context, new rfa(str10, s4, replaceAll, replaceAll2, hp5Var, sb4.length() > 0 ? rn2.k(sb4) : null, str13, str12, os2.h(d != null ? 4 : i2)), hsiVar, fx6Var, tq9Var, ud3Var, b73Var);
            AtomicReference atomicReference = (AtomicReference) n39Var.h;
            AtomicReference atomicReference2 = n39Var.a;
            if (!((Context) n39Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((rfa) n39Var.c).f) || (b = n39Var.b(i2)) == null) {
                xea b3 = n39Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                b73 b73Var2 = (b73) n39Var.g;
                Task task2 = b73Var2.h.getTask();
                synchronized (b73Var2.c) {
                    task = b73Var2.d.getTask();
                }
                onSuccessTask = do6.c(task2, task).onSuccessTask((p03) f17Var2.b, new xc9(n39Var, f17Var2, false, (byte) 8));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new tk4((byte) 4));
            xf4 xf4Var2 = (xf4) be1Var.h;
            Context context2 = (Context) be1Var.a;
            boolean c = rn2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", rn2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    une.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new z61().a;
            try {
                byte b4 = 22;
                be1Var.e = new e17("crash_marker", xf4Var2, b4);
                be1Var.d = new e17("initialization_marker", xf4Var2, b4);
                f17 f17Var4 = f17Var;
                xf4 xf4Var3 = new xf4(str18, xf4Var2, f17Var4);
                uh2 uh2Var = new uh2(xf4Var2);
                nw3 nw3Var = new nw3(new rta[]{new bj5((byte) 26)});
                ((c08) ((je8) be1Var.m).b).a(new h58((byte) 25));
                be1Var.f = new fz2((Context) be1Var.a, (hp5) be1Var.g, (b73) be1Var.b, (xf4) be1Var.h, (e17) be1Var.e, a2, xf4Var3, uh2Var, xda.d((Context) be1Var.a, (hp5) be1Var.g, (xf4) be1Var.h, a2, uh2Var, xf4Var3, nw3Var, n39Var, (oj3) be1Var.c, (bz2) be1Var.k, (f17) be1Var.n), (hz2) be1Var.l, (al) be1Var.j, (bz2) be1Var.k, (f17) be1Var.n);
                e17 e17Var = (e17) be1Var.d;
                boolean exists = new File((File) ((xf4) e17Var.c).c, (String) e17Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((p03) f17Var4.b).a.submit(new ul(be1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                fz2 fz2Var = (fz2) be1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((p03) fz2Var.e.b).a(new kv2((Object) fz2Var, (Object) str18, (byte) 5));
                o03 o03Var = new o03(new dig(fz2Var), n39Var, defaultUncaughtExceptionHandler, fz2Var.j);
                fz2Var.n = o03Var;
                Thread.setDefaultUncaughtExceptionHandler(o03Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((fz2) be1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((p03) f17Var4.b).a(new gz2(be1Var, n39Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    be1Var.b(n39Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                be1Var.f = null;
            }
            uk4Var = new uk4(be1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            uk4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = qp8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return uk4Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        ((bf2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((dz2) this.b).call();
    }

    @Override // gb9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ mm2(cl clVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ mm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // eqa
    public final void p() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
