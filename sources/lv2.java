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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lv2 implements vkc, zw3, zf3, ss2, Continuation, ne9, OnSuccessListener, m8, dva, td6, sv2, rf3, en4, oe9, ud, wh7, e6, vq8, xp3, ty7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lv2(nk nkVar, dg6 dg6Var, qy6 qy6Var, IOException iOException, boolean z) {
        this.a = (byte) 18;
        this.b = qy6Var;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        mt3 mt3Var = (mt3) this.b;
        mt3Var.e = kbdVar;
        xv5 I0 = am.I0(kbdVar, false);
        xv5 I02 = am.I0(kbdVar, true);
        if (!mt3Var.f.equals(I0) || !mt3Var.h.equals(I02)) {
            am.m = I0.b;
            am.n = I0.d;
            mt3Var.f = I0;
            mt3Var.h = I02;
            mt3Var.requestLayout();
        }
        int childCount = mt3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mt3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                qpc.b(childAt, kbdVar);
            }
        }
        mt3Var.invalidate();
        return kbd.b;
    }

    @Override // ne9
    public final void O(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // xp3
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

    @Override // sv2
    public final void accept(Object obj) {
        ((vt3) obj).a((pl2) this.b);
    }

    @Override // wh7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((v40) this.b).run();
        return true;
    }

    @Override // ne9
    public final void c(float f, float f2, int i, View view) {
        ggc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 6:
                p33 p33Var = (p33) obj2;
                HashSet hashSet = p33Var.S1;
                if (!p33Var.T1 && (G = p33Var.U1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof vaa) {
                        ((vaa) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).r0(f, i, view);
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
    @Override // oe9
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
        uz5 uz5Var;
        final byte b;
        int i9;
        Drawable drawable;
        final pk3 pk3Var = (pk3) this.b;
        if (pk3Var.O == 0.0f && pk3Var.o0 == 0.0f) {
            final long j = ((xi3) view).F;
            am3 am3Var = pk3Var.P0;
            i2 = ((e) am3Var).currentAccount;
            byte b2 = 1;
            rx6.d0(i2).P0(true);
            uz5 K = uz5.K(am3Var, view);
            K.G.set(0, am.M(8.0f), 0, 0);
            K.Z(jwb.c0(am.M(12.0f), am.M(12.0f), am3Var.getThemedColor(jwb.d6)));
            K.d0(0.0f, am.M(8.0f));
            am3Var.M0 = K;
            if (!rjc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) am3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != djc.h(i3).e()) {
                    final TLRPC.User X1 = am3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = am3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = pw7.p(j, 0L, false);
                    i4 = ((e) am3Var).currentAccount;
                    boolean e0 = NotificationsCustomSettingsActivity.e0(i4, j);
                    i5 = ((e) am3Var).currentAccount;
                    boolean N3 = li7.s1(i5).N3();
                    i6 = ((e) am3Var).currentAccount;
                    boolean p2 = djc.h(i6).p();
                    i7 = ((e) am3Var).currentAccount;
                    boolean K2 = li7.s1(i7).O1().K(j);
                    i8 = ((e) am3Var).currentAccount;
                    boolean G = li7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = pk3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        zo2Var = null;
                    } else {
                        Drawable drawable2 = pk3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            hxb.x(pk3Var, drawable2, jwb.F8, am3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(vo2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        zo2Var = new zo2(drawable2, drawable);
                    }
                    if (j < 0 && am3Var.v3().i(j)) {
                        final byte b5 = 4;
                        am3Var.M0.a(R.drawable.msg_stories_add, null, jh6.M0(2131754377, null), null, jwb.F8, jwb.E8, new Runnable() { // from class: lk3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                pk3 pk3Var2 = pk3Var;
                                switch (b6) {
                                    case 0:
                                        pk3Var2.P0.presentFragment(hw1.ha(j2));
                                        break;
                                    case 1:
                                        am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        am3 am3Var2 = pk3Var2.P0;
                                        i10 = ((e) am3Var2).currentAccount;
                                        rx6.d0(i10).R1(j2);
                                        am3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        pk3Var2.P0.F0.j(j2);
                                        break;
                                    case 5:
                                        pk3Var2.P0.presentFragment(hw1.ha(j2));
                                        break;
                                    default:
                                        pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) am3Var).currentAccount;
                        if (rx6.d0(i9).I(j)) {
                            z = true;
                            uz5 uz5Var2 = am3Var.M0;
                            final byte b6 = 5;
                            uz5Var2.l(R.drawable.msg_discussion, jh6.M0(2131745251, null), new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            uz5Var2.l(R.drawable.msg_openprofile, jh6.M0(2131747444, null), new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            uz5Var2.l(R.drawable.msg_channel, jh6.M0(!ve2.V(chat) ? 2131747469 : 2131747457, null), new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            uz5Var2.l(R.drawable.msg_mute, jh6.M0(2131747521, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b10) {
                                        case 0:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            li7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            am3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(am3Var2).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, trim)), null, null).j();
                                            break;
                                        default:
                                            am3 am3Var3 = pk3Var2.P0;
                                            i11 = ((e) am3Var3).currentAccount;
                                            li7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            am3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(am3Var3).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !e0 && j > 0);
                            uz5Var2.H();
                            final byte b10 = 1;
                            uz5Var2.l(R.drawable.msg_unmute, jh6.M0(2131747518, null), new Runnable() { // from class: mk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b102) {
                                        case 0:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            li7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                            am3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            m41.b0(am3Var2).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, trim)), null, null).j();
                                            break;
                                        default:
                                            am3 am3Var3 = pk3Var2.P0;
                                            i11 = ((e) am3Var3).currentAccount;
                                            li7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                            am3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            m41.b0(am3Var3).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, e0 && j > 0);
                            uz5Var2.H();
                            final byte b11 = 0;
                            uz5Var2.l(R.drawable.msg_stories_stealth2, jh6.M0(2131743133, null), new Runnable() { // from class: nk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ewb ewbVar;
                                    int i10;
                                    ewb ewbVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    pk3 pk3Var2 = pk3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            am3 am3Var2 = pk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = li7.s1(djc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) am3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xi3) {
                                                        am3Var2.F0.i((xi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = pk3Var2.getContext();
                                            ewbVar = ((e) am3Var2).resourceProvider;
                                            mab mabVar = new mab(context, 0.0f, 1, ewbVar);
                                            mabVar.k1 = new ok3(pk3Var2, view2, b14);
                                            am3Var2.showDialog(mabVar);
                                            break;
                                        default:
                                            Context context2 = pk3Var2.getContext();
                                            am3 am3Var3 = pk3Var2.P0;
                                            ewbVar2 = ((e) am3Var3).resourceProvider;
                                            mab mabVar2 = new mab(context2, 0.0f, 1, ewbVar2);
                                            mabVar2.k1 = new ok3(pk3Var2, view2, b13);
                                            am3Var3.showDialog(mabVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            uz5Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = jh6.M0(2131743133, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: nk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ewb ewbVar;
                                    int i10;
                                    ewb ewbVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    pk3 pk3Var2 = pk3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            am3 am3Var2 = pk3Var2.P0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = li7.s1(djc.t0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) am3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof xi3) {
                                                        am3Var2.F0.i((xi3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = pk3Var2.getContext();
                                            ewbVar = ((e) am3Var2).resourceProvider;
                                            mab mabVar = new mab(context, 0.0f, 1, ewbVar);
                                            mabVar.k1 = new ok3(pk3Var2, view2, b14);
                                            am3Var2.showDialog(mabVar);
                                            break;
                                        default:
                                            Context context2 = pk3Var2.getContext();
                                            am3 am3Var3 = pk3Var2.P0;
                                            ewbVar2 = ((e) am3Var3).resourceProvider;
                                            mab mabVar2 = new mab(context2, 0.0f, 1, ewbVar2);
                                            mabVar2.k1 = new ok3(pk3Var2, view2, b13);
                                            am3Var3.showDialog(mabVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                uz5Var = uz5Var2;
                            } else {
                                uz5Var2.a(R.drawable.msg_stories_stealth2, zo2Var, M02, null, jwb.F8, jwb.E8, runnable);
                                uz5Var = uz5Var2;
                            }
                            uz5Var.H();
                            boolean z3 = z && !am3Var.G3();
                            String M03 = jh6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            uz5Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            uz5Var.H();
                            final byte b13 = 2;
                            uz5Var.l(R.drawable.msg_unarchive, jh6.M0(2131743488, null), new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z && am3Var.G3());
                            uz5Var.H();
                            b = 3;
                            uz5Var.l(R.drawable.msg_delete, jh6.M0(2131744324, null), new Runnable() { // from class: lk3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    pk3 pk3Var2 = pk3Var;
                                    switch (b62) {
                                        case 0:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        case 1:
                                            am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            am3 am3Var2 = pk3Var2.P0;
                                            i10 = ((e) am3Var2).currentAccount;
                                            rx6.d0(i10).R1(j2);
                                            am3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            pk3Var2.P0.F0.j(j2);
                                            break;
                                        case 5:
                                            pk3Var2.P0.presentFragment(hw1.ha(j2));
                                            break;
                                        default:
                                            pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    uz5 uz5Var22 = am3Var.M0;
                    final byte b62 = 5;
                    uz5Var22.l(R.drawable.msg_discussion, jh6.M0(2131745251, null), new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    uz5Var22.l(R.drawable.msg_openprofile, jh6.M0(2131747444, null), new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    uz5Var22.l(R.drawable.msg_channel, jh6.M0(!ve2.V(chat) ? 2131747469 : 2131747457, null), new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    uz5Var22.l(R.drawable.msg_mute, jh6.M0(2131747521, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            pk3 pk3Var2 = pk3Var;
                            switch (b102) {
                                case 0:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    li7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    am3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(am3Var2).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, trim)), null, null).j();
                                    break;
                                default:
                                    am3 am3Var3 = pk3Var2.P0;
                                    i11 = ((e) am3Var3).currentAccount;
                                    li7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    am3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(am3Var3).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !e0 && j > 0);
                    uz5Var22.H();
                    final byte b102 = 1;
                    uz5Var22.l(R.drawable.msg_unmute, jh6.M0(2131747518, null), new Runnable() { // from class: mk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            pk3 pk3Var2 = pk3Var;
                            switch (b1022) {
                                case 0:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    li7.s1(i10).Z3.edit().putBoolean("stories_" + str3, false).apply();
                                    am3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    m41.b0(am3Var2).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryMutedHint", null, 2131747520, trim)), null, null).j();
                                    break;
                                default:
                                    am3 am3Var3 = pk3Var2.P0;
                                    i11 = ((e) am3Var3).currentAccount;
                                    li7.s1(i11).Z3.edit().putBoolean("stories_" + str3, true).apply();
                                    am3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    m41.b0(am3Var3).V(Arrays.asList(user), am.V2(jh6.a0("NotificationsStoryUnmutedHint", null, 2131747517, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, e0 && j > 0);
                    uz5Var22.H();
                    final byte b112 = 0;
                    uz5Var22.l(R.drawable.msg_stories_stealth2, jh6.M0(2131743133, null), new Runnable() { // from class: nk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ewb ewbVar;
                            int i10;
                            ewb ewbVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            pk3 pk3Var2 = pk3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    am3 am3Var2 = pk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = li7.s1(djc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) am3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xi3) {
                                                am3Var2.F0.i((xi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = pk3Var2.getContext();
                                    ewbVar = ((e) am3Var2).resourceProvider;
                                    mab mabVar = new mab(context, 0.0f, 1, ewbVar);
                                    mabVar.k1 = new ok3(pk3Var2, view2, b14);
                                    am3Var2.showDialog(mabVar);
                                    break;
                                default:
                                    Context context2 = pk3Var2.getContext();
                                    am3 am3Var3 = pk3Var2.P0;
                                    ewbVar2 = ((e) am3Var3).resourceProvider;
                                    mab mabVar2 = new mab(context2, 0.0f, 1, ewbVar2);
                                    mabVar2.k1 = new ok3(pk3Var2, view2, b132);
                                    am3Var3.showDialog(mabVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    uz5Var22.H();
                    if (N3) {
                    }
                    String M022 = jh6.M0(2131743133, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: nk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            ewb ewbVar;
                            int i10;
                            ewb ewbVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            pk3 pk3Var2 = pk3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    am3 am3Var2 = pk3Var2.P0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = li7.s1(djc.t0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) am3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof xi3) {
                                                am3Var2.F0.i((xi3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = pk3Var2.getContext();
                                    ewbVar = ((e) am3Var2).resourceProvider;
                                    mab mabVar = new mab(context, 0.0f, 1, ewbVar);
                                    mabVar.k1 = new ok3(pk3Var2, view2, b14);
                                    am3Var2.showDialog(mabVar);
                                    break;
                                default:
                                    Context context2 = pk3Var2.getContext();
                                    am3 am3Var3 = pk3Var2.P0;
                                    ewbVar2 = ((e) am3Var3).resourceProvider;
                                    mab mabVar2 = new mab(context2, 0.0f, 1, ewbVar2);
                                    mabVar2.k1 = new ok3(pk3Var2, view2, b132);
                                    am3Var3.showDialog(mabVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    uz5Var.H();
                    if (z) {
                    }
                    String M032 = jh6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    uz5Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    uz5Var.H();
                    final byte b132 = 2;
                    uz5Var.l(R.drawable.msg_unarchive, jh6.M0(2131743488, null), new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z && am3Var.G3());
                    uz5Var.H();
                    b = 3;
                    uz5Var.l(R.drawable.msg_delete, jh6.M0(2131744324, null), new Runnable() { // from class: lk3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            pk3 pk3Var2 = pk3Var;
                            switch (b622) {
                                case 0:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                case 1:
                                    am.g3(new qj3(pk3Var2.P0, j, !r8.G3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    am.g3(new qj3(pk3Var2.P0, j, !r7.G3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    am3 am3Var2 = pk3Var2.P0;
                                    i10 = ((e) am3Var2).currentAccount;
                                    rx6.d0(i10).R1(j2);
                                    am3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    pk3Var2.P0.F0.j(j2);
                                    break;
                                case 5:
                                    pk3Var2.P0.presentFragment(hw1.ha(j2));
                                    break;
                                default:
                                    pk3Var2.P0.presentFragment(ProfileActivity.b3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (am3Var.R3) {
                    uz5 uz5Var3 = am3Var.M0;
                    String M04 = jh6.M0(2131754377, null);
                    int i10 = jwb.F8;
                    int i11 = jwb.E8;
                    uz5Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new pi3(pk3Var, b2));
                    am3Var.M0.a(R.drawable.msg_stories_archive, null, jh6.M0(2131754108, null), null, i10, i11, new pi3(pk3Var, b3));
                    am3Var.M0.a(R.drawable.msg_stories_saved, null, jh6.M0(2131745541, null), null, i10, i11, new pi3(pk3Var, b4));
                    b = 3;
                } else {
                    pk3 pk3Var2 = am3Var.F0;
                    if (pk3Var2 != null) {
                        pk3Var2.n();
                    }
                }
                uz5 uz5Var4 = am3Var.M0;
                uz5Var4.i = b;
                uz5Var4.d0(am.M(-8.0f), am.M(-10.0f));
                uz5Var4.c0();
                return false;
            }
            gy0.E.a();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        String str;
        String str2;
        x27 x27Var;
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
        aja b2;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        sl4 sl4Var = (sl4) ao2Var.a(sl4.class);
        bm4 bm4Var = (bm4) ao2Var.a(bm4.class);
        h18 l = ao2Var.l(e13.class);
        h18 l2 = ao2Var.l(kk.class);
        h18 l3 = ao2Var.l(nm4.class);
        ExecutorService executorService = (ExecutorService) ao2Var.f(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) ao2Var.f(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) ao2Var.f(crashlyticsRegistrar.c);
        sl4Var.a();
        Context context = sl4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        x27 x27Var2 = new x27(executorService, executorService2);
        qg4 qg4Var = new qg4();
        String str4 = ((la0) fw8.a.b(context)).a;
        qg4Var.a = str4;
        File filesDir = context.getFilesDir();
        qg4Var.b = filesDir;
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
        qg4.c(file);
        qg4Var.c = file;
        File file2 = new File(file, "open-sessions");
        qg4.c(file2);
        qg4Var.d = file2;
        File file3 = new File(file, "reports");
        qg4.c(file3);
        qg4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        qg4.c(file4);
        qg4Var.f = file4;
        File file5 = new File(file, "native-reports");
        qg4.c(file5);
        qg4Var.h = file5;
        w83 w83Var = new w83(sl4Var);
        lr5 lr5Var = new lr5(context, packageName, bm4Var, w83Var);
        e13 e13Var = new e13(l);
        mk mkVar = new mk(l2);
        x03 x03Var = new x03(w83Var, qg4Var);
        vm4 vm4Var = vm4.a;
        aia aiaVar = aia.a;
        vm4 vm4Var2 = vm4.a;
        tm4 a = vm4.a(aiaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + aiaVar + " already registered.");
        } else {
            a.b = x03Var;
            Log.d("FirebaseSessions", "Subscriber " + aiaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        je1 je1Var = new je1(sl4Var, lr5Var, e13Var, w83Var, new lk(mkVar), new lk(mkVar), qg4Var, x03Var, new av4(l3), x27Var2);
        x27 x27Var3 = (x27) je1Var.n;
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
            x27Var = x27Var3;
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
                    x27Var3 = x27Var3;
                }
                x27Var = x27Var3;
                str3 = str6;
            } else {
                x27Var = x27Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = j10.i("Mapping file ID is: ", string);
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
            StringBuilder l4 = gwb.l("Build id for ", str7, " on ", str8, ": ");
            l4.append(str9);
            String sb2 = l4.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            cs a2 = cs.a(context, lr5Var, str10, string, arrayList, new jj2(context));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            rrf rrfVar = new rrf((byte) 20);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = lr5Var.d();
            wcf wcfVar = new wcf((byte) 27);
            q79 q79Var = new q79(wcfVar, (byte) 12);
            no6 no6Var = new no6(qg4Var);
            Locale locale = Locale.US;
            af3 af3Var = new af3(ah4.y("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), rrfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = lr5.h;
            String p = ah4.p(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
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
            rd1 rd1Var = new rd1(context, new uja(str10, p, replaceAll, replaceAll2, lr5Var, sb4.length() > 0 ? ip2.k(sb4) : null, str13, str12, ku2.f(d != null ? 4 : i2)), wcfVar, q79Var, no6Var, af3Var, w83Var);
            AtomicReference atomicReference = (AtomicReference) rd1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) rd1Var.g;
            if (!((Context) rd1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((uja) rd1Var.c).f) || (b2 = rd1Var.b(i2)) == null) {
                aja b3 = rd1Var.b(3);
                if (b3 != null) {
                    atomicReference2.set(b3);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b3);
                }
                w83 w83Var2 = (w83) rd1Var.f;
                Task task2 = w83Var2.h.getTask();
                synchronized (w83Var2.c) {
                    task = w83Var2.d.getTask();
                }
                b = 0;
                onSuccessTask = fx5.c(task2, task).onSuccessTask((m23) x27Var2.b, new bq4(rd1Var, x27Var2, 0 == true ? 1 : 0, (byte) 25));
            } else {
                atomicReference2.set(b2);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                onSuccessTask = Tasks.forResult(null);
                b = 0;
            }
            onSuccessTask.addOnFailureListener(executorService3, new ul4(b));
            qg4 qg4Var2 = (qg4) je1Var.h;
            Context context2 = (Context) je1Var.a;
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
                    xpb.d("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new a71().a;
            try {
                byte b4 = 16;
                boolean z = false;
                je1Var.e = new w27("crash_marker", qg4Var2, z, b4);
                je1Var.d = new w27("initialization_marker", qg4Var2, z, b4);
                x27 x27Var4 = x27Var;
                ws2 ws2Var = new ws2(str18, qg4Var2, x27Var4);
                jj2 jj2Var = new jj2(qg4Var2);
                bq4 bq4Var = new bq4(new qya[]{new rrf((byte) 24)});
                ((h18) ((av4) je1Var.m).a).a(new dc8((byte) 20));
                je1Var.f = new b13((Context) je1Var.a, (lr5) je1Var.g, (w83) je1Var.b, (qg4) je1Var.h, (w27) je1Var.e, a2, ws2Var, jj2Var, xha.d((Context) je1Var.a, (lr5) je1Var.g, (qg4) je1Var.h, a2, jj2Var, ws2Var, bq4Var, rd1Var, (bq4) je1Var.c, (x03) je1Var.k, (x27) je1Var.n), (e13) je1Var.l, (lk) je1Var.j, (x03) je1Var.k, (x27) je1Var.n);
                w27 w27Var = (w27) je1Var.d;
                boolean exists = new File((File) ((qg4) w27Var.c).c, (String) w27Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((m23) x27Var4.b).a.submit(new fl(je1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                b13 b13Var = (b13) je1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((m23) b13Var.e.b).a(new gx2((Object) b13Var, (Object) str18, (byte) 5));
                l23 l23Var = new l23(new no6(b13Var), rd1Var, defaultUncaughtExceptionHandler, b13Var.j);
                b13Var.n = l23Var;
                Thread.setDefaultUncaughtExceptionHandler(l23Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((b13) je1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((m23) x27Var4.b).a(new c13(je1Var, rd1Var, (byte) 0));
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
            vl4Var = new vl4(je1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            vl4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = zr8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return vl4Var;
    }

    @Override // zf3
    public final void e(v49 v49Var) {
        e13 e13Var = (e13) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        e13Var.b.set((e13) v49Var.get());
    }

    @Override // rf3
    public final dh9 f(int i, z9c z9cVar, int[] iArr) {
        pf3 pf3Var = (pf3) this.b;
        yt5 p = bu5.p();
        for (int i2 = 0; i2 < z9cVar.a; i2++) {
            p.c(new mf3(i, z9cVar, i2, pf3Var, iArr[i2]));
        }
        return p.f();
    }

    @Override // en4
    public final void g(float f) {
        hnc hncVar = ((cnc) this.b).b;
        if (hncVar.f == f) {
            return;
        }
        hncVar.f = f;
        hncVar.c(false);
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        o8 o8Var = (o8) ((h9) this.b).b;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && o8Var != null && o8Var.isShowing()) {
            o8Var.d(true);
        }
    }

    @Override // vkc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        gw2 gw2Var = (gw2) this.b;
        View view = (View) obj2;
        int i = ((ggc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !gw2Var.Y;
                gw2Var.Y = z;
                ((ftb) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User X1 = gw2Var.getMessagesController().X1(Long.valueOf(gw2Var.I));
        if (X1 == null || gw2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, gw2Var.r, gw2Var.getParentActivity());
        String M0 = jh6.M0(2131751511, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.S = M0;
        ceVar.U = jh6.M0(2131754088, null);
        alertDialog$Builder.j(jh6.M0(2131751557, null), new l92((Object) gw2Var, (Object) X1, (byte) 10));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // td6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 15:
                ((ok) obj).u((m84) obj2);
                break;
            case 16:
                ((ok) obj).onSeekStarted((nk) obj2);
                break;
            case 17:
                ((ok) obj).j((wb3) obj2);
                break;
            default:
                ((ok) obj).a((qy6) obj2);
                break;
        }
    }

    @Override // e6
    public final void j(Canvas canvas, float f, Rect rect, Paint paint) {
        ((tl3) this.b).S(canvas, f, rect, paint);
    }

    @Override // dva
    public final void k(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((t82) this.b).e;
        ts3 ts3Var = (ts3) dataAutoDownloadActivity.c.get(i);
        if (ts3Var == dataAutoDownloadActivity.E) {
            dataAutoDownloadActivity.e = 0;
        } else if (ts3Var == dataAutoDownloadActivity.F) {
            dataAutoDownloadActivity.e = 1;
        } else if (ts3Var == dataAutoDownloadActivity.G) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            us3.q(i8).Q = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            us3.q(i3).R = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            us3.q(i2).S = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = li7.s1(i4).a4.edit();
        edit.putInt(dataAutoDownloadActivity.L, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        us3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            ye9 ye9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            zf9 L = ye9Var.L(i6 + i10);
            if (L != null) {
                t82 t82Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                t82Var.t(L, i7 + i10);
            }
        }
        dataAutoDownloadActivity.J = true;
    }

    @Override // zw3
    public final void l() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.G;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.F);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // ne9
    public final boolean o0(View view) {
        byte b = this.a;
        return false;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                ((s33) obj2).invoke(obj);
                break;
            case 8:
                ((s43) obj2).invoke(obj);
                break;
            case 9:
                ((s43) obj2).invoke(obj);
                break;
            case 10:
                ((s43) obj2).invoke(obj);
                break;
            default:
                ((j53) obj2).invoke(obj);
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ((sg2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((z03) this.b).call();
    }

    public /* synthetic */ lv2(nk nkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ lv2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // dva
    public final void n() {
    }

    private final void m(View view, float f, float f2) {
    }

    private final void o(View view, float f, float f2) {
    }
}
