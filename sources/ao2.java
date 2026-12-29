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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ao2 implements m7, sbf, fy3, ch3, qs2, Continuation, rg9, OnSuccessListener, k8, wwa, af6, ov2, kef, qo4, sg9, re, yj7, d6, jt8, cr3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ao2(al alVar, ih6 ih6Var, y07 y07Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = y07Var;
    }

    @Override // cr3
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

    @Override // ov2
    public final void accept(Object obj) {
        ((cv3) obj).a((lo7) this.b);
    }

    @Override // yj7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((p50) this.b).run();
        return true;
    }

    @Override // kef
    public final void d(hef hefVar) {
        cr7 cr7Var = (cr7) ((cf3) this.b).b;
        cr7Var.e.execute(new fk7(cr7Var, hefVar, (byte) 17));
    }

    @Override // rg9
    public final void e(float f, float f2, int i, View view) {
        v6f G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                f33 f33Var = (f33) obj2;
                HashSet hashSet = f33Var.V1;
                if (!f33Var.W1 && (G = f33Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
                    if (obj instanceof k2d) {
                        j = ((k2d) obj).id;
                    } else if (obj instanceof bxb) {
                        j = ((bxb) obj).id;
                    }
                    if (hashSet.contains(Long.valueOf(j))) {
                        hashSet.remove(Long.valueOf(j));
                    } else {
                        hashSet.add(Long.valueOf(j));
                    }
                    if (view instanceof bda) {
                        ((bda) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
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
    @Override // sg9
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
        bxb bxbVar;
        String str;
        wo2 wo2Var;
        boolean z;
        boolean z2;
        h16 h16Var;
        final byte b;
        int i9;
        Drawable drawable;
        final rl3 rl3Var = (rl3) this.b;
        if (rl3Var.R == 0.0f && rl3Var.r0 == 0.0f) {
            final long j = ((zj3) view).I;
            an3 an3Var = rl3Var.S0;
            i2 = ((e) an3Var).currentAccount;
            byte b2 = 1;
            zz6.e0(i2).Q0(true);
            h16 K = h16.K(an3Var, view);
            K.G.set(0, nm.M(8.0f), 0, 0);
            K.Z(yle.a0(nm.M(12.0f), nm.M(12.0f), an3Var.getThemedColor(yle.X5)));
            K.d0(0.0f, nm.M(8.0f));
            an3Var.P0 = K;
            if (!faf.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) an3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != t9f.h(i3).e()) {
                    final k2d b22 = an3Var.getMessagesController().b2(Long.valueOf(j));
                    bxb O0 = an3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = dz7.p(j, 0L, false);
                    i4 = ((e) an3Var).currentAccount;
                    boolean l0 = NotificationsCustomSettingsActivity.l0(i4, j);
                    i5 = ((e) an3Var).currentAccount;
                    boolean R3 = mk7.w1(i5).R3();
                    i6 = ((e) an3Var).currentAccount;
                    boolean p2 = t9f.h(i6).p();
                    i7 = ((e) an3Var).currentAccount;
                    boolean K2 = mk7.w1(i7).S1().K(j);
                    i8 = ((e) an3Var).currentAccount;
                    boolean G = mk7.w1(i8).S1().G(j);
                    if (R3 || j <= 0 || p2 || (drawable = rl3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        bxbVar = O0;
                        str = p;
                        wo2Var = null;
                    } else {
                        Drawable drawable2 = rl3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            bxbVar = O0;
                            ane.x(rl3Var, drawable2, yle.z8, an3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            bxbVar = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(so2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        wo2Var = new wo2(drawable2, drawable);
                    }
                    if (j < 0 && an3Var.C3().i(j)) {
                        final byte b5 = 4;
                        an3Var.P0.a(R.drawable.msg_stories_add, null, fj6.M0(2131754377, null), null, yle.z8, yle.y8, new Runnable() { // from class: nl3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                rl3 rl3Var2 = rl3Var;
                                switch (b6) {
                                    case 0:
                                        rl3Var2.S0.presentFragment(yv1.ra(j2));
                                        break;
                                    case 1:
                                        nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        an3 an3Var2 = rl3Var2.S0;
                                        i10 = ((e) an3Var2).currentAccount;
                                        zz6.e0(i10).S1(j2);
                                        an3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        rl3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        rl3Var2.S0.presentFragment(yv1.ra(j2));
                                        break;
                                    default:
                                        rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) an3Var).currentAccount;
                        if (zz6.e0(i9).J(j)) {
                            z = true;
                            h16 h16Var2 = an3Var.P0;
                            final byte b6 = 5;
                            h16Var2.l(R.drawable.msg_discussion, fj6.M0(2131745124, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            h16Var2.l(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            h16Var2.l(R.drawable.msg_channel, fj6.M0(!qe2.V(bxbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            h16Var2.l(R.drawable.msg_mute, fj6.M0(2131747395, null), new Runnable() { // from class: ol3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    k2d k2dVar = b22;
                                    String str3 = str2;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b10) {
                                        case 0:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            mk7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            an3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            v41.b0(an3Var2).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            an3 an3Var3 = rl3Var2.S0;
                                            i11 = ((e) an3Var3).currentAccount;
                                            mk7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            an3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            v41.b0(an3Var3).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !l0 && j > 0);
                            h16Var2.H();
                            final byte b10 = 1;
                            h16Var2.l(R.drawable.msg_unmute, fj6.M0(2131747392, null), new Runnable() { // from class: ol3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    k2d k2dVar = b22;
                                    String str3 = str2;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b102) {
                                        case 0:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            mk7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            an3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            v41.b0(an3Var2).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                            break;
                                        default:
                                            an3 an3Var3 = rl3Var2.S0;
                                            i11 = ((e) an3Var3).currentAccount;
                                            mk7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            an3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            v41.b0(an3Var3).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, l0 && j > 0);
                            h16Var2.H();
                            final byte b11 = 0;
                            h16Var2.l(R.drawable.msg_stories_stealth2, fj6.M0(2131742973, null), new Runnable() { // from class: pl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ule uleVar;
                                    int i10;
                                    ule uleVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    rl3 rl3Var2 = rl3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            an3 an3Var2 = rl3Var2.S0;
                                            ouc oucVar = mk7.w1(t9f.w0).S1().B;
                                            if (oucVar != null) {
                                                i10 = ((e) an3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < oucVar.active_until_date) {
                                                    if (view2 instanceof zj3) {
                                                        an3Var2.I0.i((zj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = rl3Var2.getContext();
                                            uleVar = ((e) an3Var2).resourceProvider;
                                            zbb zbbVar = new zbb(context, 0.0f, 1, uleVar);
                                            zbbVar.n1 = new ql3(rl3Var2, view2, b14);
                                            an3Var2.showDialog(zbbVar);
                                            break;
                                        default:
                                            Context context2 = rl3Var2.getContext();
                                            an3 an3Var3 = rl3Var2.S0;
                                            uleVar2 = ((e) an3Var3).resourceProvider;
                                            zbb zbbVar2 = new zbb(context2, 0.0f, 1, uleVar2);
                                            zbbVar2.n1 = new ql3(rl3Var2, view2, b13);
                                            an3Var3.showDialog(zbbVar2);
                                            break;
                                    }
                                }
                            }, R3 && j > 0 && p2 && K2 && !G);
                            h16Var2.H();
                            z2 = R3 && j > 0 && !p2 && K2 && !G;
                            String M0 = fj6.M0(2131742973, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: pl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ule uleVar;
                                    int i10;
                                    ule uleVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    rl3 rl3Var2 = rl3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            an3 an3Var2 = rl3Var2.S0;
                                            ouc oucVar = mk7.w1(t9f.w0).S1().B;
                                            if (oucVar != null) {
                                                i10 = ((e) an3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < oucVar.active_until_date) {
                                                    if (view2 instanceof zj3) {
                                                        an3Var2.I0.i((zj3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = rl3Var2.getContext();
                                            uleVar = ((e) an3Var2).resourceProvider;
                                            zbb zbbVar = new zbb(context, 0.0f, 1, uleVar);
                                            zbbVar.n1 = new ql3(rl3Var2, view2, b14);
                                            an3Var2.showDialog(zbbVar);
                                            break;
                                        default:
                                            Context context2 = rl3Var2.getContext();
                                            an3 an3Var3 = rl3Var2.S0;
                                            uleVar2 = ((e) an3Var3).resourceProvider;
                                            zbb zbbVar2 = new zbb(context2, 0.0f, 1, uleVar2);
                                            zbbVar2.n1 = new ql3(rl3Var2, view2, b13);
                                            an3Var3.showDialog(zbbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                h16Var = h16Var2;
                            } else {
                                h16Var2.a(R.drawable.msg_stories_stealth2, wo2Var, M0, null, yle.z8, yle.y8, runnable);
                                h16Var = h16Var2;
                            }
                            h16Var.H();
                            boolean z3 = z && !an3Var.N3();
                            String M02 = fj6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            h16Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            h16Var.H();
                            final byte b13 = 2;
                            h16Var.l(R.drawable.msg_unarchive, fj6.M0(2131743329, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && an3Var.N3());
                            h16Var.H();
                            b = 3;
                            h16Var.l(R.drawable.msg_delete, fj6.M0(2131744168, null), new Runnable() { // from class: nl3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    rl3 rl3Var2 = rl3Var;
                                    switch (b62) {
                                        case 0:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        case 1:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            an3 an3Var2 = rl3Var2.S0;
                                            i10 = ((e) an3Var2).currentAccount;
                                            zz6.e0(i10).S1(j2);
                                            an3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            rl3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            rl3Var2.S0.presentFragment(yv1.ra(j2));
                                            break;
                                        default:
                                            rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    h16 h16Var22 = an3Var.P0;
                    final byte b62 = 5;
                    h16Var22.l(R.drawable.msg_discussion, fj6.M0(2131745124, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    h16Var22.l(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    h16Var22.l(R.drawable.msg_channel, fj6.M0(!qe2.V(bxbVar) ? 2131747343 : 2131747331, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    h16Var22.l(R.drawable.msg_mute, fj6.M0(2131747395, null), new Runnable() { // from class: ol3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            k2d k2dVar = b22;
                            String str3 = str22;
                            rl3 rl3Var2 = rl3Var;
                            switch (b102) {
                                case 0:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    mk7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    an3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    v41.b0(an3Var2).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    an3 an3Var3 = rl3Var2.S0;
                                    i11 = ((e) an3Var3).currentAccount;
                                    mk7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    an3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    v41.b0(an3Var3).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !l0 && j > 0);
                    h16Var22.H();
                    final byte b102 = 1;
                    h16Var22.l(R.drawable.msg_unmute, fj6.M0(2131747392, null), new Runnable() { // from class: ol3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            k2d k2dVar = b22;
                            String str3 = str22;
                            rl3 rl3Var2 = rl3Var;
                            switch (b1022) {
                                case 0:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    mk7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    an3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    v41.b0(an3Var2).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryMutedHint", null, 2131747394, trim)), null, null).j();
                                    break;
                                default:
                                    an3 an3Var3 = rl3Var2.S0;
                                    i11 = ((e) an3Var3).currentAccount;
                                    mk7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    an3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = k2dVar != null ? k2dVar.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    v41.b0(an3Var3).V(Arrays.asList(k2dVar), nm.X2(fj6.a0("NotificationsStoryUnmutedHint", null, 2131747391, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, l0 && j > 0);
                    h16Var22.H();
                    final byte b112 = 0;
                    h16Var22.l(R.drawable.msg_stories_stealth2, fj6.M0(2131742973, null), new Runnable() { // from class: pl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ule uleVar;
                            int i10;
                            ule uleVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            rl3 rl3Var2 = rl3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    an3 an3Var2 = rl3Var2.S0;
                                    ouc oucVar = mk7.w1(t9f.w0).S1().B;
                                    if (oucVar != null) {
                                        i10 = ((e) an3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < oucVar.active_until_date) {
                                            if (view2 instanceof zj3) {
                                                an3Var2.I0.i((zj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = rl3Var2.getContext();
                                    uleVar = ((e) an3Var2).resourceProvider;
                                    zbb zbbVar = new zbb(context, 0.0f, 1, uleVar);
                                    zbbVar.n1 = new ql3(rl3Var2, view2, b14);
                                    an3Var2.showDialog(zbbVar);
                                    break;
                                default:
                                    Context context2 = rl3Var2.getContext();
                                    an3 an3Var3 = rl3Var2.S0;
                                    uleVar2 = ((e) an3Var3).resourceProvider;
                                    zbb zbbVar2 = new zbb(context2, 0.0f, 1, uleVar2);
                                    zbbVar2.n1 = new ql3(rl3Var2, view2, b132);
                                    an3Var3.showDialog(zbbVar2);
                                    break;
                            }
                        }
                    }, R3 && j > 0 && p2 && K2 && !G);
                    h16Var22.H();
                    if (R3) {
                    }
                    String M03 = fj6.M0(2131742973, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: pl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ule uleVar;
                            int i10;
                            ule uleVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            rl3 rl3Var2 = rl3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    an3 an3Var2 = rl3Var2.S0;
                                    ouc oucVar = mk7.w1(t9f.w0).S1().B;
                                    if (oucVar != null) {
                                        i10 = ((e) an3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < oucVar.active_until_date) {
                                            if (view2 instanceof zj3) {
                                                an3Var2.I0.i((zj3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = rl3Var2.getContext();
                                    uleVar = ((e) an3Var2).resourceProvider;
                                    zbb zbbVar = new zbb(context, 0.0f, 1, uleVar);
                                    zbbVar.n1 = new ql3(rl3Var2, view2, b14);
                                    an3Var2.showDialog(zbbVar);
                                    break;
                                default:
                                    Context context2 = rl3Var2.getContext();
                                    an3 an3Var3 = rl3Var2.S0;
                                    uleVar2 = ((e) an3Var3).resourceProvider;
                                    zbb zbbVar2 = new zbb(context2, 0.0f, 1, uleVar2);
                                    zbbVar2.n1 = new ql3(rl3Var2, view2, b132);
                                    an3Var3.showDialog(zbbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    h16Var.H();
                    if (z) {
                    }
                    String M022 = fj6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    h16Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    h16Var.H();
                    final byte b132 = 2;
                    h16Var.l(R.drawable.msg_unarchive, fj6.M0(2131743329, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && an3Var.N3());
                    h16Var.H();
                    b = 3;
                    h16Var.l(R.drawable.msg_delete, fj6.M0(2131744168, null), new Runnable() { // from class: nl3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            rl3 rl3Var2 = rl3Var;
                            switch (b622) {
                                case 0:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                case 1:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    nm.i3(new sk3(rl3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    an3 an3Var2 = rl3Var2.S0;
                                    i10 = ((e) an3Var2).currentAccount;
                                    zz6.e0(i10).S1(j2);
                                    an3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    rl3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    rl3Var2.S0.presentFragment(yv1.ra(j2));
                                    break;
                                default:
                                    rl3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (an3Var.U3) {
                    h16 h16Var3 = an3Var.P0;
                    String M04 = fj6.M0(2131754377, null);
                    int i10 = yle.z8;
                    int i11 = yle.y8;
                    h16Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new qj3(rl3Var, b2));
                    an3Var.P0.a(R.drawable.msg_stories_archive, null, fj6.M0(2131754076, null), null, i10, i11, new qj3(rl3Var, b3));
                    an3Var.P0.a(R.drawable.msg_stories_saved, null, fj6.M0(2131745414, null), null, i10, i11, new qj3(rl3Var, b4));
                    b = 3;
                } else {
                    rl3 rl3Var2 = an3Var.I0;
                    if (rl3Var2 != null) {
                        rl3Var2.n();
                    }
                }
                h16 h16Var4 = an3Var.P0;
                h16Var4.i = b;
                h16Var4.d0(nm.M(-8.0f), nm.M(-10.0f));
                h16Var4.c0();
                return false;
            }
            oy0.H.a();
        }
        return false;
    }

    @Override // ch3
    public final void g(f79 f79Var) {
        w03 w03Var = (w03) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w03Var.b.set((w03) f79Var.get());
    }

    @Override // m7
    public final void h(int i) {
        eo2 eo2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            eo2Var.a(i == 2);
        } else if (i == 3) {
            eo2Var.b();
        }
    }

    @Override // qo4
    public final void i(float f) {
        wef wefVar = ((ref) this.b).b;
        if (wefVar.f == f) {
            return;
        }
        wefVar.f = f;
        wefVar.c(false);
    }

    @Override // af6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((bl) obj).s((o94) obj2);
                break;
            case 17:
                ((bl) obj).onSeekStarted((al) obj2);
                break;
            case 18:
                ((bl) obj).b((ub3) obj2);
                break;
            default:
                ((bl) obj).a((y07) obj2);
                break;
        }
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        cw2 cw2Var = (cw2) this.b;
        View view = (View) obj2;
        int i = ((v6f) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !cw2Var.b0;
                cw2Var.b0 = z;
                ((tie) view).setChecked(z);
                return;
            }
            return;
        }
        k2d b2 = cw2Var.getMessagesController().b2(Long.valueOf(cw2Var.L));
        if (b2 == null || cw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, cw2Var.r, cw2Var.getParentActivity());
        String M0 = fj6.M0(2131751475, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131754056, null);
        alertDialog$Builder.j(fj6.M0(2131751521, null), new f92((Object) cw2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // fy3
    public final void k() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // d6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((tm3) this.b).S(canvas, f, rect, paint);
    }

    @Override // wwa
    public final void m(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((n82) this.b).e;
        au3 au3Var = (au3) dataAutoDownloadActivity.c.get(i);
        if (au3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (au3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (au3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            bu3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            bu3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            bu3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = mk7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        bu3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ch9 ch9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            ci9 N = ch9Var.N(i6 + i10);
            if (N != null) {
                n82 n82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                n82Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // k8
    public final void n(KeyEvent keyEvent) {
        m8 m8Var = (m8) ((g9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && m8Var != null && m8Var.isShowing()) {
            m8Var.d(true);
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((i33) obj2).invoke(obj);
                break;
            case 9:
                ((j43) obj2).invoke(obj);
                break;
            case 10:
                ((j43) obj2).invoke(obj);
                break;
            case 11:
                ((j43) obj2).invoke(obj);
                break;
            default:
                ((a53) obj2).invoke(obj);
                break;
        }
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        String str;
        String str2;
        d57 d57Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        hn4 hn4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        ila b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        en4 en4Var = (en4) vn2Var.b(en4.class);
        nn4 nn4Var = (nn4) vn2Var.b(nn4.class);
        m48 p = vn2Var.p(w03.class);
        m48 p2 = vn2Var.p(xk.class);
        m48 p3 = vn2Var.p(zn4.class);
        ExecutorService executorService = (ExecutorService) vn2Var.i(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) vn2Var.i(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) vn2Var.i(crashlyticsRegistrar.c);
        en4Var.a();
        Context context = en4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        d57 d57Var2 = new d57(executorService, executorService2);
        bi4 bi4Var = new bi4();
        String str4 = ((fb0) qy8.a.b(context)).a;
        bi4Var.a = str4;
        File filesDir = context.getFilesDir();
        bi4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? fp2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        bi4.c(file);
        bi4Var.c = file;
        File file2 = new File(file, "open-sessions");
        bi4.c(file2);
        bi4Var.d = file2;
        File file3 = new File(file, "reports");
        bi4.c(file3);
        bi4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        bi4.c(file4);
        bi4Var.f = file4;
        File file5 = new File(file, "native-reports");
        bi4.c(file5);
        bi4Var.h = file5;
        q83 q83Var = new q83(en4Var);
        os5 os5Var = new os5(context, packageName, nn4Var, q83Var);
        w03 w03Var = new w03(p);
        zk zkVar = new zk(p2);
        q03 q03Var = new q03(q83Var, bi4Var);
        ho4 ho4Var = ho4.a;
        ika ikaVar = ika.a;
        ho4 ho4Var2 = ho4.a;
        fo4 a = ho4.a(ikaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + ikaVar + " already registered.");
        } else {
            a.b = q03Var;
            Log.d("FirebaseSessions", "Subscriber " + ikaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        qe1 qe1Var = new qe1(en4Var, os5Var, w03Var, q83Var, new yk(zkVar), new yk(zkVar), bi4Var, q03Var, new hj8((Object) p3, (byte) 8), d57Var2);
        d57 d57Var3 = (d57) qe1Var.n;
        en4Var.a();
        String str6 = en4Var.c.b;
        int e = fp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = fp2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = fp2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            d57Var = d57Var3;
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
                    arrayList.add(new x21(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    d57Var3 = d57Var3;
                }
                d57Var = d57Var3;
                str3 = str6;
            } else {
                d57Var = d57Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = h50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            x21 x21Var = (x21) obj;
            String str7 = x21Var.a;
            String str8 = x21Var.b;
            String str9 = x21Var.c;
            int i9 = size;
            StringBuilder n = mob.n("Build id for ", str7, " on ", str8, ": ");
            n.append(str9);
            String sb2 = n.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        byte b2 = 28;
        String str10 = str3;
        try {
            ps a2 = ps.a(context, os5Var, str10, string, arrayList, new gj2(context, (byte) 28));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            ll2 ll2Var = new ll2((byte) 22);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = os5Var.d();
            jbi jbiVar = new jbi(b2);
            v87 v87Var = new v87((Object) jbiVar, (byte) 25);
            sw9 sw9Var = new sw9(bi4Var);
            Locale locale = Locale.US;
            zd3 zd3Var = new zd3(zt6.o("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), ll2Var);
            String str14 = Build.MANUFACTURER;
            String str15 = os5.h;
            String r = sh4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = fp2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = fp2.e(context, "com.crashlytics.android.build_id", "string");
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
            w89 w89Var = new w89(context, new cma(str10, r, replaceAll, replaceAll2, os5Var, sb4.length() > 0 ? fp2.k(sb4) : null, str13, str12, eu2.h(d != null ? 4 : i2)), jbiVar, v87Var, sw9Var, zd3Var, q83Var);
            AtomicReference atomicReference = (AtomicReference) w89Var.h;
            AtomicReference atomicReference2 = w89Var.a;
            byte b3 = 5;
            if (!((Context) w89Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((cma) w89Var.c).f) || (b = w89Var.b(i2)) == null) {
                ila b4 = w89Var.b(3);
                if (b4 != null) {
                    atomicReference2.set(b4);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b4);
                }
                q83 q83Var2 = (q83) w89Var.g;
                Task task2 = q83Var2.h.getTask();
                synchronized (q83Var2.c) {
                    task = q83Var2.d.getTask();
                }
                onSuccessTask = wr6.c(task2, task).onSuccessTask((e23) d57Var2.b, new ul9(w89Var, d57Var2, b3));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new gn4((byte) 4));
            bi4 bi4Var2 = (bi4) qe1Var.h;
            Context context2 = (Context) qe1Var.a;
            boolean c = fp2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", fp2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    rfe.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new l71().a;
            try {
                byte b5 = 21;
                qe1Var.e = new gj2("crash_marker", bi4Var2, b5);
                qe1Var.d = new gj2("initialization_marker", bi4Var2, b5);
                d57 d57Var4 = d57Var;
                bi4 bi4Var3 = new bi4(str18, bi4Var2, d57Var4);
                gj2 gj2Var = new gj2(bi4Var2);
                kf4 kf4Var = new kf4(new j0b[]{new ll2((byte) 26)});
                ((m48) ((hj8) qe1Var.m).b).a(new s98((byte) 25));
                qe1Var.f = new u03((Context) qe1Var.a, (os5) qe1Var.g, (q83) qe1Var.b, (bi4) qe1Var.h, (gj2) qe1Var.e, a2, bi4Var3, gj2Var, fka.d((Context) qe1Var.a, (os5) qe1Var.g, (bi4) qe1Var.h, a2, gj2Var, bi4Var3, kf4Var, w89Var, (ey3) qe1Var.c, (q03) qe1Var.k, (d57) qe1Var.n), (w03) qe1Var.l, (yk) qe1Var.j, (q03) qe1Var.k, (d57) qe1Var.n);
                gj2 gj2Var2 = (gj2) qe1Var.d;
                boolean exists = new File((File) ((bi4) gj2Var2.c).c, (String) gj2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e23) d57Var4.b).a.submit(new sl(qe1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                u03 u03Var = (u03) qe1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e23) u03Var.e.b).a(new zw2(u03Var, str18, b3));
                d23 d23Var = new d23(new sw9((Object) u03Var, (byte) 25), w89Var, defaultUncaughtExceptionHandler, u03Var.j);
                u03Var.n = d23Var;
                Thread.setDefaultUncaughtExceptionHandler(d23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((u03) qe1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((e23) d57Var4.b).a(new v03(qe1Var, w89Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    qe1Var.b(w89Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                qe1Var.f = null;
            }
            hn4Var = new hn4(qe1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            hn4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n2 = nu8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n2, null);
            }
        }
        return hn4Var;
    }

    @Override // rg9
    public final void r(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((s03) this.b).call();
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        ((og2) this.b).run();
    }

    @Override // rg9
    public final boolean z(View view) {
        byte b = this.a;
        return false;
    }

    public /* synthetic */ ao2(al alVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ ao2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // wwa
    public final void o() {
    }

    private final void c(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
