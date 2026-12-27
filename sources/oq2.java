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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.q;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class oq2 implements o7, ohe, f14, wj3, ev2, Continuation, do9, OnSuccessListener, m8, d6b, bl6, fy2, dke, ls4, eo9, ve, wp7, e6, b09, cu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ oq2(nl nlVar, kn6 kn6Var, p67 p67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = p67Var;
    }

    @Override // cu3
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

    @Override // fy2
    public final void accept(Object obj) {
        ((cy3) obj).a((vqh) this.b);
    }

    @Override // wp7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((e60) this.b).run();
        return true;
    }

    @Override // dke
    public final void c(ake akeVar) {
        bx7 bx7Var = (bx7) ((hk3) this.b).b;
        bx7Var.e.execute(new vq7(bx7Var, akeVar, (byte) 15));
    }

    @Override // do9
    public final void d(float f, float f2, int i, View view) {
        lce G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                b63 b63Var = (b63) obj2;
                HashSet hashSet = b63Var.V1;
                if (!b63Var.W1 && (G = b63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof jla) {
                        ((jla) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    @Override // eo9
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
        kr2 kr2Var;
        boolean z;
        boolean z2;
        y66 y66Var;
        final byte b;
        int i9;
        Drawable drawable;
        final oo3 oo3Var = (oo3) this.b;
        if (oo3Var.R == 0.0f && oo3Var.r0 == 0.0f) {
            final long j = ((wm3) view).I;
            zp3 zp3Var = oo3Var.S0;
            i2 = ((e) zp3Var).currentAccount;
            byte b2 = 1;
            q57.e0(i2).Q0(true);
            y66 K = y66.K(zp3Var, view);
            K.G.set(0, an.M(8.0f), 0, 0);
            K.Z(ord.a0(an.M(12.0f), an.M(12.0f), zp3Var.getThemedColor(ord.X5)));
            K.d0(0.0f, an.M(8.0f));
            zp3Var.P0 = K;
            if (!zfe.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) zp3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != mfe.h(i3).e()) {
                    final TLRPC.User b22 = zp3Var.getMessagesController().b2(Long.valueOf(j));
                    TLRPC.Chat O0 = zp3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = c58.p(j, 0L, false);
                    i4 = ((e) zp3Var).currentAccount;
                    boolean l0 = NotificationsCustomSettingsActivity.l0(i4, j);
                    i5 = ((e) zp3Var).currentAccount;
                    boolean T3 = kq7.w1(i5).T3();
                    i6 = ((e) zp3Var).currentAccount;
                    boolean p2 = mfe.h(i6).p();
                    i7 = ((e) zp3Var).currentAccount;
                    boolean K2 = kq7.w1(i7).S1().K(j);
                    i8 = ((e) zp3Var).currentAccount;
                    boolean G = kq7.w1(i8).S1().G(j);
                    if (T3 || j <= 0 || p2 || (drawable = oo3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = O0;
                        str = p;
                        kr2Var = null;
                    } else {
                        Drawable drawable2 = oo3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = O0;
                            qsd.x(oo3Var, drawable2, ord.z8, zp3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(gr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        kr2Var = new kr2(drawable2, drawable);
                    }
                    if (j < 0 && zp3Var.C3().i(j)) {
                        final byte b5 = 4;
                        zp3Var.P0.a(R.drawable.msg_stories_add, null, qo6.M0(2131754377, null), null, ord.z8, ord.y8, new Runnable() { // from class: ko3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                oo3 oo3Var2 = oo3Var;
                                switch (b6) {
                                    case 0:
                                        oo3Var2.S0.presentFragment(rx1.ra(j2));
                                        break;
                                    case 1:
                                        an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        zp3 zp3Var2 = oo3Var2.S0;
                                        i10 = ((e) zp3Var2).currentAccount;
                                        q57.e0(i10).S1(j2);
                                        zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        oo3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        oo3Var2.S0.presentFragment(rx1.ra(j2));
                                        break;
                                    default:
                                        oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) zp3Var).currentAccount;
                        if (q57.e0(i9).J(j)) {
                            z = true;
                            y66 y66Var2 = zp3Var.P0;
                            final byte b6 = 5;
                            y66Var2.l(R.drawable.msg_discussion, qo6.M0(2131745157, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            y66Var2.l(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            y66Var2.l(R.drawable.msg_channel, qo6.M0(!yg2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            y66Var2.l(R.drawable.msg_mute, qo6.M0(2131747428, null), new Runnable() { // from class: lo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b10) {
                                        case 0:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            kq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            zp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            zp3 zp3Var3 = oo3Var2.S0;
                                            i11 = ((e) zp3Var3).currentAccount;
                                            kq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            zp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !l0 && j > 0);
                            y66Var2.H();
                            final byte b10 = 1;
                            y66Var2.l(R.drawable.msg_unmute, qo6.M0(2131747425, null), new Runnable() { // from class: lo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b102) {
                                        case 0:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            kq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            zp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            zp3 zp3Var3 = oo3Var2.S0;
                                            i11 = ((e) zp3Var3).currentAccount;
                                            kq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            zp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, l0 && j > 0);
                            y66Var2.H();
                            final byte b11 = 0;
                            y66Var2.l(R.drawable.msg_stories_stealth2, qo6.M0(2131743008, null), new Runnable() { // from class: mo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    krd krdVar;
                                    int i10;
                                    krd krdVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    oo3 oo3Var2 = oo3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) zp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof wm3) {
                                                        zp3Var2.I0.i((wm3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = oo3Var2.getContext();
                                            krdVar = ((e) zp3Var2).resourceProvider;
                                            olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                            olbVar.n1 = new no3(oo3Var2, view2, b14);
                                            zp3Var2.showDialog(olbVar);
                                            break;
                                        default:
                                            Context context2 = oo3Var2.getContext();
                                            zp3 zp3Var3 = oo3Var2.S0;
                                            krdVar2 = ((e) zp3Var3).resourceProvider;
                                            olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                            olbVar2.n1 = new no3(oo3Var2, view2, b13);
                                            zp3Var3.showDialog(olbVar2);
                                            break;
                                    }
                                }
                            }, T3 && j > 0 && p2 && K2 && !G);
                            y66Var2.H();
                            z2 = T3 && j > 0 && !p2 && K2 && !G;
                            String M0 = qo6.M0(2131743008, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: mo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    krd krdVar;
                                    int i10;
                                    krd krdVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    oo3 oo3Var2 = oo3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) zp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof wm3) {
                                                        zp3Var2.I0.i((wm3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = oo3Var2.getContext();
                                            krdVar = ((e) zp3Var2).resourceProvider;
                                            olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                            olbVar.n1 = new no3(oo3Var2, view2, b14);
                                            zp3Var2.showDialog(olbVar);
                                            break;
                                        default:
                                            Context context2 = oo3Var2.getContext();
                                            zp3 zp3Var3 = oo3Var2.S0;
                                            krdVar2 = ((e) zp3Var3).resourceProvider;
                                            olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                            olbVar2.n1 = new no3(oo3Var2, view2, b13);
                                            zp3Var3.showDialog(olbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                y66Var = y66Var2;
                            } else {
                                y66Var2.a(R.drawable.msg_stories_stealth2, kr2Var, M0, null, ord.z8, ord.y8, runnable);
                                y66Var = y66Var2;
                            }
                            y66Var.H();
                            boolean z3 = z && !zp3Var.N3();
                            String M02 = qo6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            y66Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            y66Var.H();
                            final byte b13 = 2;
                            y66Var.l(R.drawable.msg_unarchive, qo6.M0(2131743363, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && zp3Var.N3());
                            y66Var.H();
                            b = 3;
                            y66Var.l(R.drawable.msg_delete, qo6.M0(2131744201, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    oo3 oo3Var2 = oo3Var;
                                    switch (b62) {
                                        case 0:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            zp3 zp3Var2 = oo3Var2.S0;
                                            i10 = ((e) zp3Var2).currentAccount;
                                            q57.e0(i10).S1(j2);
                                            zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            oo3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            oo3Var2.S0.presentFragment(rx1.ra(j2));
                                            break;
                                        default:
                                            oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    y66 y66Var22 = zp3Var.P0;
                    final byte b62 = 5;
                    y66Var22.l(R.drawable.msg_discussion, qo6.M0(2131745157, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    y66Var22.l(R.drawable.msg_openprofile, qo6.M0(2131747351, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    y66Var22.l(R.drawable.msg_channel, qo6.M0(!yg2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    y66Var22.l(R.drawable.msg_mute, qo6.M0(2131747428, null), new Runnable() { // from class: lo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            oo3 oo3Var2 = oo3Var;
                            switch (b102) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    kq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    zp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    zp3 zp3Var3 = oo3Var2.S0;
                                    i11 = ((e) zp3Var3).currentAccount;
                                    kq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    zp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !l0 && j > 0);
                    y66Var22.H();
                    final byte b102 = 1;
                    y66Var22.l(R.drawable.msg_unmute, qo6.M0(2131747425, null), new Runnable() { // from class: lo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            oo3 oo3Var2 = oo3Var;
                            switch (b1022) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    kq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    zp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    x51.b0(zp3Var2).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    zp3 zp3Var3 = oo3Var2.S0;
                                    i11 = ((e) zp3Var3).currentAccount;
                                    kq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    zp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    x51.b0(zp3Var3).V(Arrays.asList(user), an.X2(qo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, l0 && j > 0);
                    y66Var22.H();
                    final byte b112 = 0;
                    y66Var22.l(R.drawable.msg_stories_stealth2, qo6.M0(2131743008, null), new Runnable() { // from class: mo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            krd krdVar;
                            int i10;
                            krd krdVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            oo3 oo3Var2 = oo3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) zp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof wm3) {
                                                zp3Var2.I0.i((wm3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = oo3Var2.getContext();
                                    krdVar = ((e) zp3Var2).resourceProvider;
                                    olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                    olbVar.n1 = new no3(oo3Var2, view2, b14);
                                    zp3Var2.showDialog(olbVar);
                                    break;
                                default:
                                    Context context2 = oo3Var2.getContext();
                                    zp3 zp3Var3 = oo3Var2.S0;
                                    krdVar2 = ((e) zp3Var3).resourceProvider;
                                    olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                    olbVar2.n1 = new no3(oo3Var2, view2, b132);
                                    zp3Var3.showDialog(olbVar2);
                                    break;
                            }
                        }
                    }, T3 && j > 0 && p2 && K2 && !G);
                    y66Var22.H();
                    if (T3) {
                    }
                    String M03 = qo6.M0(2131743008, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: mo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            krd krdVar;
                            int i10;
                            krd krdVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            oo3 oo3Var2 = oo3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = kq7.w1(mfe.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) zp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof wm3) {
                                                zp3Var2.I0.i((wm3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = oo3Var2.getContext();
                                    krdVar = ((e) zp3Var2).resourceProvider;
                                    olb olbVar = new olb(context, 0.0f, 1, krdVar);
                                    olbVar.n1 = new no3(oo3Var2, view2, b14);
                                    zp3Var2.showDialog(olbVar);
                                    break;
                                default:
                                    Context context2 = oo3Var2.getContext();
                                    zp3 zp3Var3 = oo3Var2.S0;
                                    krdVar2 = ((e) zp3Var3).resourceProvider;
                                    olb olbVar2 = new olb(context2, 0.0f, 1, krdVar2);
                                    olbVar2.n1 = new no3(oo3Var2, view2, b132);
                                    zp3Var3.showDialog(olbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    y66Var.H();
                    if (z) {
                    }
                    String M022 = qo6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    y66Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    y66Var.H();
                    final byte b132 = 2;
                    y66Var.l(R.drawable.msg_unarchive, qo6.M0(2131743363, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && zp3Var.N3());
                    y66Var.H();
                    b = 3;
                    y66Var.l(R.drawable.msg_delete, qo6.M0(2131744201, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            oo3 oo3Var2 = oo3Var;
                            switch (b622) {
                                case 0:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new pn3(oo3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new pn3(oo3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    zp3 zp3Var2 = oo3Var2.S0;
                                    i10 = ((e) zp3Var2).currentAccount;
                                    q57.e0(i10).S1(j2);
                                    zp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    oo3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    oo3Var2.S0.presentFragment(rx1.ra(j2));
                                    break;
                                default:
                                    oo3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (zp3Var.U3) {
                    y66 y66Var3 = zp3Var.P0;
                    String M04 = qo6.M0(2131754377, null);
                    int i10 = ord.z8;
                    int i11 = ord.y8;
                    y66Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new nm3(oo3Var, b2));
                    zp3Var.P0.a(R.drawable.msg_stories_archive, null, qo6.M0(2131754076, null), null, i10, i11, new nm3(oo3Var, b3));
                    zp3Var.P0.a(R.drawable.msg_stories_saved, null, qo6.M0(2131745447, null), null, i10, i11, new nm3(oo3Var, b4));
                    b = 3;
                } else {
                    oo3 oo3Var2 = zp3Var.I0;
                    if (oo3Var2 != null) {
                        oo3Var2.n();
                    }
                }
                y66 y66Var4 = zp3Var.P0;
                y66Var4.i = b;
                y66Var4.d0(an.M(-8.0f), an.M(-10.0f));
                y66Var4.c0();
                return false;
            }
            oz0.H.a();
        }
        return false;
    }

    @Override // f14
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // wj3
    public final void g(ke9 ke9Var) {
        q33 q33Var = (q33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        q33Var.b.set((q33) ke9Var.get());
    }

    @Override // ls4
    public final void h(float f) {
        pke pkeVar = ((kke) this.b).b;
        if (pkeVar.f == f) {
            return;
        }
        pkeVar.f = f;
        pkeVar.c(false);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((sp3) this.b).S(canvas, f, rect, paint);
    }

    @Override // bl6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ol) obj).o((cd4) obj2);
                break;
            case 17:
                ((ol) obj).onSeekStarted((nl) obj2);
                break;
            case 18:
                ((ol) obj).i((qe3) obj2);
                break;
            default:
                ((ol) obj).a((p67) obj2);
                break;
        }
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        ty2 ty2Var = (ty2) this.b;
        View view = (View) obj2;
        int i = ((lce) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !ty2Var.b0;
                ty2Var.b0 = z;
                ((lod) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User b2 = ty2Var.getMessagesController().b2(Long.valueOf(ty2Var.L));
        if (b2 == null || ty2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ty2Var.r, ty2Var.getParentActivity());
        String M0 = qo6.M0(2131751475, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.M0(2131754056, null);
        alertDialog$Builder.j(qo6.M0(2131751521, null), new eb2((Object) ty2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // o7
    public final void l(int i) {
        sq2 sq2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            sq2Var.a(i == 2);
        } else if (i == 3) {
            sq2Var.b();
        }
    }

    @Override // d6b
    public final void m(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ma2) this.b).e;
        bx3 bx3Var = (bx3) dataAutoDownloadActivity.c.get(i);
        if (bx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (bx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (bx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            cx3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            cx3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            cx3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = kq7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        cx3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            oo9 oo9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            pp9 N = oo9Var.N(i6 + i10);
            if (N != null) {
                ma2 ma2Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                ma2Var.t(N, i7 + i10);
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

    @Override // ve
    public final void o(df dfVar, int i) {
        ((zi2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((e63) obj2).invoke(obj);
                break;
            case 9:
                ((f73) obj2).invoke(obj);
                break;
            case 10:
                ((f73) obj2).invoke(obj);
                break;
            case 11:
                ((f73) obj2).invoke(obj);
                break;
            default:
                ((v73) obj2).invoke(obj);
                break;
        }
    }

    @Override // do9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((l33) this.b).call();
    }

    @Override // do9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        String str;
        String str2;
        ta7 ta7Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        br4 br4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        xta b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        yq4 yq4Var = (yq4) jq2Var.a(yq4.class);
        hr4 hr4Var = (hr4) jq2Var.a(hr4.class);
        ma8 k = jq2Var.k(q33.class);
        ma8 k2 = jq2Var.k(kl.class);
        ma8 k3 = jq2Var.k(tr4.class);
        ExecutorService executorService = (ExecutorService) jq2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) jq2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) jq2Var.g(crashlyticsRegistrar.c);
        yq4Var.a();
        Context context = yq4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        ta7 ta7Var2 = new ta7(executorService, executorService2);
        tl4 tl4Var = new tl4();
        String str4 = ((vb0) n59.a.b(context)).a;
        tl4Var.a = str4;
        File filesDir = context.getFilesDir();
        tl4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? tr2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        tl4.c(file);
        tl4Var.c = file;
        File file2 = new File(file, "open-sessions");
        tl4.c(file2);
        tl4Var.d = file2;
        File file3 = new File(file, "reports");
        tl4.c(file3);
        tl4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        tl4.c(file4);
        tl4Var.f = file4;
        File file5 = new File(file, "native-reports");
        tl4.c(file5);
        tl4Var.h = file5;
        mb3 mb3Var = new mb3(yq4Var);
        by5 by5Var = new by5(context, packageName, hr4Var, mb3Var);
        q33 q33Var = new q33(k);
        ml mlVar = new ml(k2);
        j33 j33Var = new j33(mb3Var, tl4Var);
        cs4 cs4Var = cs4.a;
        wsa wsaVar = wsa.a;
        cs4 cs4Var2 = cs4.a;
        as4 a = cs4.a(wsaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + wsaVar + " already registered.");
        } else {
            a.b = j33Var;
            Log.d("FirebaseSessions", "Subscriber " + wsaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        yf1 yf1Var = new yf1(yq4Var, by5Var, q33Var, mb3Var, new ll(mlVar), new ll(mlVar), tl4Var, j33Var, new qs8((Object) k3, (byte) 8), ta7Var2);
        ta7 ta7Var3 = (ta7) yf1Var.n;
        yq4Var.a();
        String str6 = yq4Var.c.b;
        int e = tr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = tr2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = tr2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            ta7Var = ta7Var3;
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
                    arrayList.add(new y31(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    ta7Var3 = ta7Var3;
                }
                ta7Var = ta7Var3;
                str3 = str6;
            } else {
                ta7Var = ta7Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = w50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            y31 y31Var = (y31) obj;
            String str7 = y31Var.a;
            String str8 = y31Var.b;
            String str9 = y31Var.c;
            int i9 = size;
            StringBuilder m = ayb.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            ct a2 = ct.a(context, by5Var, str10, string, arrayList, new sa7(context, (byte) 24));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            ihh ihhVar = new ihh((byte) 21);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = by5Var.d();
            yhg yhgVar = new yhg();
            c89 c89Var = new c89(yhgVar, (byte) 14);
            xv6 xv6Var = new xv6();
            xv6Var.a = new File((File) tl4Var.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            fi3 fi3Var = new fi3(qz6.n("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), ihhVar);
            String str14 = Build.MANUFACTURER;
            String str15 = by5.h;
            String r = kl4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = tr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = tr2.e(context, "com.crashlytics.android.build_id", "string");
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
            ff1 ff1Var = new ff1(context, new rua(str10, r, replaceAll, replaceAll2, by5Var, sb4.length() > 0 ? tr2.k(sb4) : null, str13, str12, sw2.h(d != null ? 4 : i2)), yhgVar, c89Var, xv6Var, fi3Var, mb3Var);
            AtomicReference atomicReference = (AtomicReference) ff1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ff1Var.g;
            if (!((Context) ff1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((rua) ff1Var.c).f) || (b = ff1Var.b(i2)) == null) {
                xta b2 = ff1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                mb3 mb3Var2 = (mb3) ff1Var.f;
                Task task2 = mb3Var2.h.getTask();
                synchronized (mb3Var2.c) {
                    task = mb3Var2.d.getTask();
                }
                onSuccessTask = nx6.c(task2, task).onSuccessTask((y43) ta7Var2.b, new ti4(ff1Var, ta7Var2, false, (byte) 29));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new ar4((byte) 4));
            tl4 tl4Var2 = (tl4) yf1Var.h;
            Context context2 = (Context) yf1Var.a;
            boolean c = tr2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", tr2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    dld.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new o81().a;
            try {
                byte b3 = 17;
                yf1Var.e = new sa7("crash_marker", tl4Var2, b3);
                yf1Var.d = new sa7("initialization_marker", tl4Var2, b3);
                ta7 ta7Var4 = ta7Var;
                tl4 tl4Var3 = new tl4(str18, tl4Var2, ta7Var4);
                sl2 sl2Var = new sl2(tl4Var2);
                us4 us4Var = new us4(new q9b[]{new ihh((byte) 25)});
                ((ma8) ((qs8) yf1Var.m).b).a(new lf8((byte) 26));
                yf1Var.f = new n33((Context) yf1Var.a, (by5) yf1Var.g, (mb3) yf1Var.b, (tl4) yf1Var.h, (sa7) yf1Var.e, a2, tl4Var3, sl2Var, tsa.d((Context) yf1Var.a, (by5) yf1Var.g, (tl4) yf1Var.h, a2, sl2Var, tl4Var3, us4Var, ff1Var, (ti4) yf1Var.c, (j33) yf1Var.k, (ta7) yf1Var.n), (q33) yf1Var.l, (ll) yf1Var.j, (j33) yf1Var.k, (ta7) yf1Var.n);
                sa7 sa7Var = (sa7) yf1Var.d;
                boolean exists = new File((File) ((tl4) sa7Var.c).c, (String) sa7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((y43) ta7Var4.b).a.submit(new fm(yf1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                n33 n33Var = (n33) yf1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((y43) n33Var.e.b).a(new sz2((Object) n33Var, (Object) str18, (byte) 5));
                x43 x43Var = new x43(new kb5(n33Var), ff1Var, defaultUncaughtExceptionHandler, n33Var.j);
                n33Var.n = x43Var;
                Thread.setDefaultUncaughtExceptionHandler(x43Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((n33) yf1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((y43) ta7Var4.b).a(new o33(yf1Var, ff1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    yf1Var.b(ff1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                yf1Var.f = null;
            }
            br4Var = new br4(yf1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            br4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = g19.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return br4Var;
    }

    public /* synthetic */ oq2(nl nlVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ oq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // d6b
    public final void p() {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
