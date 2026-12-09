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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nv2 implements elc, bx3, ag3, ts2, Continuation, we9, OnSuccessListener, m8, jva, ud6, uv2, sf3, fn4, xe9, vd, ji7, e6, fr8, yp3, gz7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nv2(ok okVar, eg6 eg6Var, cz6 cz6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = cz6Var;
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // yp3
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

    @Override // uv2
    public final void accept(Object obj) {
        ((xt3) obj).a((pl2) this.b);
    }

    @Override // ji7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((v40) this.b).run();
        return true;
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        sgc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                r33 r33Var = (r33) obj2;
                HashSet hashSet = r33Var.S1;
                if (!r33Var.T1 && (G = r33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof cba) {
                        ((cba) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).q0(f, i, view);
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
    @Override // xe9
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
        zo2 zo2Var;
        boolean z;
        boolean z2;
        wz5 wz5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final qk3 qk3Var = (qk3) this.b;
        if (qk3Var.O == 0.0f && qk3Var.o0 == 0.0f) {
            final long j = ((yi3) view).F;
            bm3 bm3Var = qk3Var.P0;
            i2 = ((e) bm3Var).currentAccount;
            byte b2 = 1;
            dy6.d0(i2).P0(true);
            wz5 K = wz5.K(bm3Var, view);
            K.G.set(0, bm.M(8.0f), 0, 0);
            K.Z(nwb.c0(bm.M(12.0f), bm.M(12.0f), bm3Var.getThemedColor(nwb.d6)));
            K.d0(0.0f, bm.M(8.0f));
            bm3Var.M0 = K;
            if (!bkc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) bm3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != njc.h(i3).e()) {
                    final TLRPC.User X1 = bm3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = bm3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = cx7.p(j, 0L, false);
                    i4 = ((e) bm3Var).currentAccount;
                    boolean d0 = NotificationsCustomSettingsActivity.d0(i4, j);
                    i5 = ((e) bm3Var).currentAccount;
                    boolean N3 = xi7.s1(i5).N3();
                    i6 = ((e) bm3Var).currentAccount;
                    boolean p2 = njc.h(i6).p();
                    i7 = ((e) bm3Var).currentAccount;
                    boolean K2 = xi7.s1(i7).O1().K(j);
                    i8 = ((e) bm3Var).currentAccount;
                    boolean G = xi7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = qk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        zo2Var = null;
                    } else {
                        Drawable drawable2 = qk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            lxb.x(qk3Var, drawable2, nwb.F8, bm3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        zo2Var = new zo2(drawable2, drawable);
                    }
                    if (j < 0 && bm3Var.u3().i(j)) {
                        final byte b5 = 4;
                        bm3Var.M0.a(R.drawable.msg_stories_add, null, kh6.M0(2131754377, null), null, nwb.F8, nwb.E8, new Runnable() { // from class: mk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                qk3 qk3Var2 = qk3Var;
                                switch (b6) {
                                    case 0:
                                        qk3Var2.P0.presentFragment(kw1.ga(j2));
                                        break;
                                    case 1:
                                        bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        bm3 bm3Var2 = qk3Var2.P0;
                                        i10 = ((e) bm3Var2).currentAccount;
                                        dy6.d0(i10).R1(j2);
                                        bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        qk3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        qk3Var2.P0.presentFragment(kw1.ga(j2));
                                        break;
                                    default:
                                        qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) bm3Var).currentAccount;
                        if (dy6.d0(i9).I(j)) {
                            z = true;
                            wz5 wz5Var2 = bm3Var.M0;
                            final byte b6 = 5;
                            wz5Var2.l(R.drawable.msg_discussion, kh6.M0(2131745265, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            wz5Var2.l(R.drawable.msg_openprofile, kh6.M0(2131747452, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            wz5Var2.l(R.drawable.msg_channel, kh6.M0(!we2.V(chat) ? 2131747477 : 2131747465, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            wz5Var2.l(R.drawable.msg_mute, kh6.M0(2131747529, null), new Runnable() { // from class: nk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b10) {
                                        case 0:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            xi7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            bm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(bm3Var2).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, trim)), null, null).j();
                                            break;
                                        default:
                                            bm3 bm3Var3 = qk3Var2.P0;
                                            i11 = ((e) bm3Var3).currentAccount;
                                            xi7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            bm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(bm3Var3).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !d0 && j > 0);
                            wz5Var2.H();
                            final byte b10 = 1;
                            wz5Var2.l(R.drawable.msg_unmute, kh6.M0(2131747526, null), new Runnable() { // from class: nk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b102) {
                                        case 0:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            xi7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            bm3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(bm3Var2).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, trim)), null, null).j();
                                            break;
                                        default:
                                            bm3 bm3Var3 = qk3Var2.P0;
                                            i11 = ((e) bm3Var3).currentAccount;
                                            xi7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            bm3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(bm3Var3).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, d0 && j > 0);
                            wz5Var2.H();
                            final byte b11 = 0;
                            wz5Var2.l(R.drawable.msg_stories_stealth2, kh6.M0(2131743147, null), new Runnable() { // from class: ok3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    iwb iwbVar;
                                    int i10;
                                    iwb iwbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    qk3 qk3Var2 = qk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = xi7.s1(njc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof yi3) {
                                                        bm3Var2.F0.i((yi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = qk3Var2.getContext();
                                            iwbVar = ((e) bm3Var2).resourceProvider;
                                            qab qabVar = new qab(context, 0.0f, 1, iwbVar);
                                            qabVar.k1 = new pk3(qk3Var2, view2, b14);
                                            bm3Var2.showDialog(qabVar);
                                            break;
                                        default:
                                            Context context2 = qk3Var2.getContext();
                                            bm3 bm3Var3 = qk3Var2.P0;
                                            iwbVar2 = ((e) bm3Var3).resourceProvider;
                                            qab qabVar2 = new qab(context2, 0.0f, 1, iwbVar2);
                                            qabVar2.k1 = new pk3(qk3Var2, view2, b13);
                                            bm3Var3.showDialog(qabVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            wz5Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = kh6.M0(2131743147, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: ok3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    iwb iwbVar;
                                    int i10;
                                    iwb iwbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    qk3 qk3Var2 = qk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = xi7.s1(njc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bm3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof yi3) {
                                                        bm3Var2.F0.i((yi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = qk3Var2.getContext();
                                            iwbVar = ((e) bm3Var2).resourceProvider;
                                            qab qabVar = new qab(context, 0.0f, 1, iwbVar);
                                            qabVar.k1 = new pk3(qk3Var2, view2, b14);
                                            bm3Var2.showDialog(qabVar);
                                            break;
                                        default:
                                            Context context2 = qk3Var2.getContext();
                                            bm3 bm3Var3 = qk3Var2.P0;
                                            iwbVar2 = ((e) bm3Var3).resourceProvider;
                                            qab qabVar2 = new qab(context2, 0.0f, 1, iwbVar2);
                                            qabVar2.k1 = new pk3(qk3Var2, view2, b13);
                                            bm3Var3.showDialog(qabVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                wz5Var = wz5Var2;
                            } else {
                                wz5Var2.a(R.drawable.msg_stories_stealth2, zo2Var, M02, null, nwb.F8, nwb.E8, runnable);
                                wz5Var = wz5Var2;
                            }
                            wz5Var.H();
                            boolean z3 = z && !bm3Var.F3();
                            String M03 = kh6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            wz5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            wz5Var.H();
                            final byte b13 = 2;
                            wz5Var.l(R.drawable.msg_unarchive, kh6.M0(2131743502, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z && bm3Var.F3());
                            wz5Var.H();
                            b = 3;
                            wz5Var.l(R.drawable.msg_delete, kh6.M0(2131744338, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    qk3 qk3Var2 = qk3Var;
                                    switch (b62) {
                                        case 0:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        case 1:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bm3 bm3Var2 = qk3Var2.P0;
                                            i10 = ((e) bm3Var2).currentAccount;
                                            dy6.d0(i10).R1(j2);
                                            bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            qk3Var2.P0.presentFragment(kw1.ga(j2));
                                            break;
                                        default:
                                            qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    wz5 wz5Var22 = bm3Var.M0;
                    final byte b62 = 5;
                    wz5Var22.l(R.drawable.msg_discussion, kh6.M0(2131745265, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    wz5Var22.l(R.drawable.msg_openprofile, kh6.M0(2131747452, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    wz5Var22.l(R.drawable.msg_channel, kh6.M0(!we2.V(chat) ? 2131747477 : 2131747465, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    wz5Var22.l(R.drawable.msg_mute, kh6.M0(2131747529, null), new Runnable() { // from class: nk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            qk3 qk3Var2 = qk3Var;
                            switch (b102) {
                                case 0:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    xi7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    bm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(bm3Var2).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, trim)), null, null).j();
                                    break;
                                default:
                                    bm3 bm3Var3 = qk3Var2.P0;
                                    i11 = ((e) bm3Var3).currentAccount;
                                    xi7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    bm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(bm3Var3).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !d0 && j > 0);
                    wz5Var22.H();
                    final byte b102 = 1;
                    wz5Var22.l(R.drawable.msg_unmute, kh6.M0(2131747526, null), new Runnable() { // from class: nk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            qk3 qk3Var2 = qk3Var;
                            switch (b1022) {
                                case 0:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    xi7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    bm3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(bm3Var2).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryMutedHint", null, 2131747528, trim)), null, null).j();
                                    break;
                                default:
                                    bm3 bm3Var3 = qk3Var2.P0;
                                    i11 = ((e) bm3Var3).currentAccount;
                                    xi7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    bm3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(bm3Var3).V(Arrays.asList(user), bm.V2(kh6.a0("NotificationsStoryUnmutedHint", null, 2131747525, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, d0 && j > 0);
                    wz5Var22.H();
                    final byte b112 = 0;
                    wz5Var22.l(R.drawable.msg_stories_stealth2, kh6.M0(2131743147, null), new Runnable() { // from class: ok3
                        @Override // java.lang.Runnable
                        public final void run() {
                            iwb iwbVar;
                            int i10;
                            iwb iwbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            qk3 qk3Var2 = qk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = xi7.s1(njc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof yi3) {
                                                bm3Var2.F0.i((yi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = qk3Var2.getContext();
                                    iwbVar = ((e) bm3Var2).resourceProvider;
                                    qab qabVar = new qab(context, 0.0f, 1, iwbVar);
                                    qabVar.k1 = new pk3(qk3Var2, view2, b14);
                                    bm3Var2.showDialog(qabVar);
                                    break;
                                default:
                                    Context context2 = qk3Var2.getContext();
                                    bm3 bm3Var3 = qk3Var2.P0;
                                    iwbVar2 = ((e) bm3Var3).resourceProvider;
                                    qab qabVar2 = new qab(context2, 0.0f, 1, iwbVar2);
                                    qabVar2.k1 = new pk3(qk3Var2, view2, b132);
                                    bm3Var3.showDialog(qabVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    wz5Var22.H();
                    if (N3) {
                    }
                    String M022 = kh6.M0(2131743147, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: ok3
                        @Override // java.lang.Runnable
                        public final void run() {
                            iwb iwbVar;
                            int i10;
                            iwb iwbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            qk3 qk3Var2 = qk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = xi7.s1(njc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bm3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof yi3) {
                                                bm3Var2.F0.i((yi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = qk3Var2.getContext();
                                    iwbVar = ((e) bm3Var2).resourceProvider;
                                    qab qabVar = new qab(context, 0.0f, 1, iwbVar);
                                    qabVar.k1 = new pk3(qk3Var2, view2, b14);
                                    bm3Var2.showDialog(qabVar);
                                    break;
                                default:
                                    Context context2 = qk3Var2.getContext();
                                    bm3 bm3Var3 = qk3Var2.P0;
                                    iwbVar2 = ((e) bm3Var3).resourceProvider;
                                    qab qabVar2 = new qab(context2, 0.0f, 1, iwbVar2);
                                    qabVar2.k1 = new pk3(qk3Var2, view2, b132);
                                    bm3Var3.showDialog(qabVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    wz5Var.H();
                    if (z) {
                    }
                    String M032 = kh6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    wz5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    wz5Var.H();
                    final byte b132 = 2;
                    wz5Var.l(R.drawable.msg_unarchive, kh6.M0(2131743502, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z && bm3Var.F3());
                    wz5Var.H();
                    b = 3;
                    wz5Var.l(R.drawable.msg_delete, kh6.M0(2131744338, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            qk3 qk3Var2 = qk3Var;
                            switch (b622) {
                                case 0:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                case 1:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r8.F3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    bm.g3(new rj3(qk3Var2.P0, j, !r7.F3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bm3 bm3Var2 = qk3Var2.P0;
                                    i10 = ((e) bm3Var2).currentAccount;
                                    dy6.d0(i10).R1(j2);
                                    bm3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    qk3Var2.P0.presentFragment(kw1.ga(j2));
                                    break;
                                default:
                                    qk3Var2.P0.presentFragment(ProfileActivity.a3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (bm3Var.R3) {
                    wz5 wz5Var3 = bm3Var.M0;
                    String M04 = kh6.M0(2131754377, null);
                    int i10 = nwb.F8;
                    int i11 = nwb.E8;
                    wz5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new qi3(qk3Var, b2));
                    bm3Var.M0.a(R.drawable.msg_stories_archive, null, kh6.M0(2131754108, null), null, i10, i11, new qi3(qk3Var, b3));
                    bm3Var.M0.a(R.drawable.msg_stories_saved, null, kh6.M0(2131745549, null), null, i10, i11, new qi3(qk3Var, b4));
                    b = 3;
                } else {
                    qk3 qk3Var2 = bm3Var.F0;
                    if (qk3Var2 != null) {
                        qk3Var2.n();
                    }
                }
                wz5 wz5Var4 = bm3Var.M0;
                wz5Var4.i = b;
                wz5Var4.d0(bm.M(-8.0f), bm.M(-10.0f));
                wz5Var4.c0();
                return false;
            }
            gy0.E.a();
        }
        return false;
    }

    @Override // ag3
    public final void e(g59 g59Var) {
        g13 g13Var = (g13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        g13Var.b.set((g13) g59Var.get());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        String str;
        String str2;
        j37 j37Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        vl4 vl4Var;
        Task task;
        byte b;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        hja b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        sl4 sl4Var = (sl4) ao2Var.a(sl4.class);
        bm4 bm4Var = (bm4) ao2Var.a(bm4.class);
        s18 l = ao2Var.l(g13.class);
        s18 l2 = ao2Var.l(lk.class);
        s18 l3 = ao2Var.l(nm4.class);
        ExecutorService executorService = (ExecutorService) ao2Var.f(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) ao2Var.f(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) ao2Var.f(crashlyticsRegistrar.c);
        sl4Var.a();
        Context context = sl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        j37 j37Var2 = new j37(executorService, executorService2);
        rg4 rg4Var = new rg4();
        String str4 = ((la0) ow8.a.b(context)).a;
        rg4Var.a = str4;
        File filesDir = context.getFilesDir();
        rg4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? ip2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        rg4.c(file);
        rg4Var.c = file;
        File file2 = new File(file, "open-sessions");
        rg4.c(file2);
        rg4Var.d = file2;
        File file3 = new File(file, "reports");
        rg4.c(file3);
        rg4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        rg4.c(file4);
        rg4Var.f = file4;
        File file5 = new File(file, "native-reports");
        rg4.c(file5);
        rg4Var.h = file5;
        y83 y83Var = new y83(sl4Var);
        mr5 mr5Var = new mr5(context, packageName, bm4Var, y83Var);
        g13 g13Var = new g13(l);
        nk nkVar = new nk(l2);
        a13 a13Var = new a13(y83Var, rg4Var);
        wm4 wm4Var = wm4.a;
        iia iiaVar = iia.a;
        wm4 wm4Var2 = wm4.a;
        um4 a = wm4.a(iiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + iiaVar + " already registered.");
        } else {
            a.b = a13Var;
            Log.d("FirebaseSessions", "Subscriber " + iiaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ke1 ke1Var = new ke1(sl4Var, mr5Var, g13Var, y83Var, new mk(nkVar), new mk(nkVar), rg4Var, a13Var, new cv4(l3), j37Var2);
        j37 j37Var3 = (j37) ke1Var.n;
        sl4Var.a();
        String str6 = sl4Var.c.b;
        int e = ip2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = ip2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = ip2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            j37Var = j37Var3;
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
                    j37Var3 = j37Var3;
                }
                j37Var = j37Var3;
                str3 = str6;
            } else {
                j37Var = j37Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = k10.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            m21 m21Var = (m21) obj;
            String str7 = m21Var.a;
            String str8 = m21Var.b;
            String str9 = m21Var.c;
            int i9 = size;
            StringBuilder l4 = kwb.l("Build id for ", str7, " on ", str8, ": ");
            l4.append(str9);
            String sb2 = l4.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            cs a2 = cs.a(context, mr5Var, str10, string, arrayList, new jj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            zrf zrfVar = new zrf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = mr5Var.d();
            edf edfVar = new edf((byte) 27);
            sm9 sm9Var = new sm9((Object) edfVar, (byte) 8);
            a55 a55Var = new a55(rg4Var);
            Locale locale = Locale.US;
            cf3 cf3Var = new cf3(bh4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), zrfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = mr5.h;
            String p = bh4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = ip2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = ip2.e(context, "com.crashlytics.android.build_id", "string");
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
            rd1 rd1Var = new rd1(context, new bka(str10, p, replaceAll, replaceAll2, mr5Var, sb4.length() > 0 ? ip2.k(sb4) : null, str13, str12, lu2.f(d != null ? 4 : i2)), edfVar, sm9Var, a55Var, cf3Var, y83Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (!((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((bka) rd1Var.c).f) || (b2 = rd1Var.b(i2)) == null) {
                hja b3 = rd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                y83 y83Var2 = (y83) rd1Var.f;
                Task task2 = y83Var2.h.getTask();
                synchronized (y83Var2.c) {
                    task = y83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = hx5.c(task2, task).onSuccessTask((o23) j37Var2.b, new dq4(rd1Var, j37Var2, 0 == true ? 1 : 0, (byte) 25));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new ul4(b));
            rg4 rg4Var2 = (rg4) ke1Var.h;
            Context context2 = (Context) ke1Var.a;
            boolean c = ip2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", ip2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    bqb.d("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new a71().a;
            try {
                byte b4 = 16;
                boolean z = false;
                ke1Var.e = new i37("crash_marker", rg4Var2, z, b4);
                ke1Var.d = new i37("initialization_marker", rg4Var2, z, b4);
                j37 j37Var4 = j37Var;
                xs2 xs2Var = new xs2(str18, rg4Var2, j37Var4);
                jj2 jj2Var = new jj2(rg4Var2);
                dq4 dq4Var = new dq4(new wya[]{new zrf((byte) 24)});
                ((s18) ((cv4) ke1Var.m).a).a(new mc8((byte) 20));
                ke1Var.f = new e13((Context) ke1Var.a, (mr5) ke1Var.g, (y83) ke1Var.b, (rg4) ke1Var.h, (i37) ke1Var.e, a2, xs2Var, jj2Var, fia.d((Context) ke1Var.a, (mr5) ke1Var.g, (rg4) ke1Var.h, a2, jj2Var, xs2Var, dq4Var, rd1Var, (dq4) ke1Var.c, (a13) ke1Var.k, (j37) ke1Var.n), (g13) ke1Var.l, (mk) ke1Var.j, (a13) ke1Var.k, (j37) ke1Var.n);
                i37 i37Var = (i37) ke1Var.d;
                boolean exists = new File((File) ((rg4) i37Var.c).c, (String) i37Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((o23) j37Var4.b).a.submit(new gl(ke1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                e13 e13Var = (e13) ke1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((o23) e13Var.e.b).a(new ix2((Object) e13Var, (Object) str18, (byte) 5));
                n23 n23Var = new n23(new a55(e13Var, (byte) 19), rd1Var, defaultUncaughtExceptionHandler, e13Var.j);
                e13Var.n = n23Var;
                Thread.setDefaultUncaughtExceptionHandler(n23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((e13) ke1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((o23) j37Var4.b).a(new f13(ke1Var, rd1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ke1Var.b(rd1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                ke1Var.f = null;
            }
            vl4Var = new vl4(ke1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            vl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = js8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return vl4Var;
    }

    @Override // bx3
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        ot3 ot3Var = (ot3) this.b;
        ot3Var.e = sbdVar;
        yv5 I0 = bm.I0(sbdVar, false);
        yv5 I02 = bm.I0(sbdVar, true);
        if (!ot3Var.f.equals(I0) || !ot3Var.h.equals(I02)) {
            bm.m = I0.b;
            bm.n = I0.d;
            ot3Var.f = I0;
            ot3Var.h = I02;
            ot3Var.requestLayout();
        }
        int childCount = ot3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ot3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                aqc.b(childAt, sbdVar);
            }
        }
        ot3Var.invalidate();
        return sbd.b;
    }

    @Override // fn4
    public final void g(float f) {
        snc sncVar = ((nnc) this.b).b;
        if (sncVar.f == f) {
            return;
        }
        sncVar.f = f;
        sncVar.c(false);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((h9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // elc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        iw2 iw2Var = (iw2) this.b;
        View view = (View) obj2;
        int i = ((sgc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !iw2Var.Y;
                iw2Var.Y = z;
                ((ktb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = iw2Var.getMessagesController().X1(Long.valueOf(iw2Var.I));
        if (X1 == null || iw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iw2Var.r, iw2Var.getParentActivity());
        String M0 = kh6.M0(2131751510, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131754088, null);
        alertDialog$Builder.j(kh6.M0(2131751556, null), new n92((Object) iw2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // ud6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((pk) obj).u((n84) obj2);
                break;
            case 16:
                ((pk) obj).onSeekStarted((ok) obj2);
                break;
            case 17:
                ((pk) obj).j((yb3) obj2);
                break;
            default:
                ((pk) obj).a((cz6) obj2);
                break;
        }
    }

    @Override // sf3
    public final mh9 j(int i, fac facVar, int[] iArr) {
        qf3 qf3Var = (qf3) this.b;
        zt5 p = cu5.p();
        for (int i2 = 0; i2 < facVar.a; i2++) {
            p.c(new nf3(i, facVar, i2, qf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // jva
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((a40) this.b).e;
        vs3 vs3Var = (vs3) dataAutoDownloadActivity.c.get(i);
        if (vs3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (vs3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (vs3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            ws3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            ws3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            ws3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = xi7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        ws3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            hf9 hf9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            ig9 L = hf9Var.L(i6 + i10);
            if (L != null) {
                a40 a40Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                a40Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // e6
    public final void l(Canvas canvas, float f, Rect rect, Paint paint) {
        ((ul3) this.b).S(canvas, f, rect, paint);
    }

    @Override // vd
    public final void m(de deVar, int i) {
        ((tg2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((u33) obj2).invoke(obj);
                break;
            case 8:
                ((u43) obj2).invoke(obj);
                break;
            case 9:
                ((u43) obj2).invoke(obj);
                break;
            case 10:
                ((u43) obj2).invoke(obj);
                break;
            default:
                ((l53) obj2).invoke(obj);
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((c13) this.b).call();
    }

    public /* synthetic */ nv2(ok okVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ nv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jva
    public final void n() {
    }

    private final void o(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
