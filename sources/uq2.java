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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class uq2 implements o7, axc, i14, dk3, kv2, Continuation, jn9, OnSuccessListener, m8, l5b, fl6, ly2, mzc, rs4, kn9, we, op7, e6, gz8, gu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uq2(pl plVar, on6 on6Var, h67 h67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = h67Var;
    }

    @Override // jn9
    public final boolean G(View view) {
        byte b = this.a;
        return false;
    }

    @Override // gu3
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

    @Override // ly2
    public final void accept(Object obj) {
        ((gy3) obj).a((f6g) this.b);
    }

    @Override // op7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g60) this.b).run();
        return true;
    }

    @Override // mzc
    public final void c(jzc jzcVar) {
        rw7 rw7Var = (rw7) ((mo4) this.b).b;
        rw7Var.e.execute(new wq7(rw7Var, jzcVar, (byte) 14));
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
    @Override // kn9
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
        qr2 qr2Var;
        boolean z;
        boolean z2;
        d76 d76Var;
        final byte b;
        int i9;
        Drawable drawable;
        final to3 to3Var = (to3) this.b;
        if (to3Var.R == 0.0f && to3Var.r0 == 0.0f) {
            final long j = ((bn3) view).I;
            eq3 eq3Var = to3Var.S0;
            i2 = ((e) eq3Var).currentAccount;
            byte b2 = 1;
            i57.e0(i2).Q0(true);
            d76 K = d76.K(eq3Var, view);
            K.G.set(0, cn.M(8.0f), 0, 0);
            K.Z(d7c.a0(cn.M(12.0f), cn.M(12.0f), eq3Var.getThemedColor(d7c.X5)));
            K.d0(0.0f, cn.M(8.0f));
            eq3Var.P0 = K;
            if (!lvc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) eq3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != yuc.h(i3).e()) {
                    final TLRPC.User b22 = eq3Var.getMessagesController().b2(Long.valueOf(j));
                    TLRPC.Chat O0 = eq3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = t48.p(j, 0L, false);
                    i4 = ((e) eq3Var).currentAccount;
                    boolean k0 = NotificationsCustomSettingsActivity.k0(i4, j);
                    i5 = ((e) eq3Var).currentAccount;
                    boolean S3 = cq7.w1(i5).S3();
                    i6 = ((e) eq3Var).currentAccount;
                    boolean p2 = yuc.h(i6).p();
                    i7 = ((e) eq3Var).currentAccount;
                    boolean K2 = cq7.w1(i7).S1().K(j);
                    i8 = ((e) eq3Var).currentAccount;
                    boolean G = cq7.w1(i8).S1().G(j);
                    if (S3 || j <= 0 || p2 || (drawable = to3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = O0;
                        str = p;
                        qr2Var = null;
                    } else {
                        Drawable drawable2 = to3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = O0;
                            f8c.x(to3Var, drawable2, d7c.z8, eq3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(mr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        qr2Var = new qr2(drawable2, drawable);
                    }
                    if (j < 0 && eq3Var.C3().i(j)) {
                        final byte b5 = 4;
                        eq3Var.P0.a(R.drawable.msg_stories_add, null, uo6.M0(2131754377, null), null, d7c.z8, d7c.y8, new Runnable() { // from class: po3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                to3 to3Var2 = to3Var;
                                switch (b6) {
                                    case 0:
                                        to3Var2.S0.presentFragment(wx1.oa(j2));
                                        break;
                                    case 1:
                                        cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        eq3 eq3Var2 = to3Var2.S0;
                                        i10 = ((e) eq3Var2).currentAccount;
                                        i57.e0(i10).S1(j2);
                                        eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        to3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        to3Var2.S0.presentFragment(wx1.oa(j2));
                                        break;
                                    default:
                                        to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) eq3Var).currentAccount;
                        if (i57.e0(i9).J(j)) {
                            z = true;
                            d76 d76Var2 = eq3Var.P0;
                            final byte b6 = 5;
                            d76Var2.l(R.drawable.msg_discussion, uo6.M0(2131745157, null), new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            d76Var2.l(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            d76Var2.l(R.drawable.msg_channel, uo6.M0(!fh2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            d76Var2.l(R.drawable.msg_mute, uo6.M0(2131747428, null), new Runnable() { // from class: qo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    to3 to3Var2 = to3Var;
                                    switch (b10) {
                                        case 0:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            cq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            eq3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            b61.b0(eq3Var2).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            eq3 eq3Var3 = to3Var2.S0;
                                            i11 = ((e) eq3Var3).currentAccount;
                                            cq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            eq3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            b61.b0(eq3Var3).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !k0 && j > 0);
                            d76Var2.H();
                            final byte b10 = 1;
                            d76Var2.l(R.drawable.msg_unmute, uo6.M0(2131747425, null), new Runnable() { // from class: qo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    to3 to3Var2 = to3Var;
                                    switch (b102) {
                                        case 0:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            cq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            eq3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            b61.b0(eq3Var2).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            eq3 eq3Var3 = to3Var2.S0;
                                            i11 = ((e) eq3Var3).currentAccount;
                                            cq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            eq3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            b61.b0(eq3Var3).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, k0 && j > 0);
                            d76Var2.H();
                            final byte b11 = 0;
                            d76Var2.l(R.drawable.msg_stories_stealth2, uo6.M0(2131743008, null), new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    z6c z6cVar;
                                    int i10;
                                    z6c z6cVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    to3 to3Var2 = to3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = cq7.w1(yuc.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) eq3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof bn3) {
                                                        eq3Var2.I0.i((bn3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = to3Var2.getContext();
                                            z6cVar = ((e) eq3Var2).resourceProvider;
                                            wkb wkbVar = new wkb(context, 0.0f, 1, z6cVar);
                                            wkbVar.n1 = new so3(to3Var2, view2, b14);
                                            eq3Var2.showDialog(wkbVar);
                                            break;
                                        default:
                                            Context context2 = to3Var2.getContext();
                                            eq3 eq3Var3 = to3Var2.S0;
                                            z6cVar2 = ((e) eq3Var3).resourceProvider;
                                            wkb wkbVar2 = new wkb(context2, 0.0f, 1, z6cVar2);
                                            wkbVar2.n1 = new so3(to3Var2, view2, b13);
                                            eq3Var3.showDialog(wkbVar2);
                                            break;
                                    }
                                }
                            }, S3 && j > 0 && p2 && K2 && !G);
                            d76Var2.H();
                            z2 = S3 && j > 0 && !p2 && K2 && !G;
                            String M0 = uo6.M0(2131743008, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: ro3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    z6c z6cVar;
                                    int i10;
                                    z6c z6cVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    to3 to3Var2 = to3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = cq7.w1(yuc.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) eq3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof bn3) {
                                                        eq3Var2.I0.i((bn3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = to3Var2.getContext();
                                            z6cVar = ((e) eq3Var2).resourceProvider;
                                            wkb wkbVar = new wkb(context, 0.0f, 1, z6cVar);
                                            wkbVar.n1 = new so3(to3Var2, view2, b14);
                                            eq3Var2.showDialog(wkbVar);
                                            break;
                                        default:
                                            Context context2 = to3Var2.getContext();
                                            eq3 eq3Var3 = to3Var2.S0;
                                            z6cVar2 = ((e) eq3Var3).resourceProvider;
                                            wkb wkbVar2 = new wkb(context2, 0.0f, 1, z6cVar2);
                                            wkbVar2.n1 = new so3(to3Var2, view2, b13);
                                            eq3Var3.showDialog(wkbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                d76Var = d76Var2;
                            } else {
                                d76Var2.a(R.drawable.msg_stories_stealth2, qr2Var, M0, null, d7c.z8, d7c.y8, runnable);
                                d76Var = d76Var2;
                            }
                            d76Var.H();
                            boolean z3 = z && !eq3Var.N3();
                            String M02 = uo6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            d76Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            d76Var.H();
                            final byte b13 = 2;
                            d76Var.l(R.drawable.msg_unarchive, uo6.M0(2131743363, null), new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && eq3Var.N3());
                            d76Var.H();
                            b = 3;
                            d76Var.l(R.drawable.msg_delete, uo6.M0(2131744201, null), new Runnable() { // from class: po3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    to3 to3Var2 = to3Var;
                                    switch (b62) {
                                        case 0:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        case 1:
                                            cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            eq3 eq3Var2 = to3Var2.S0;
                                            i10 = ((e) eq3Var2).currentAccount;
                                            i57.e0(i10).S1(j2);
                                            eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            to3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            to3Var2.S0.presentFragment(wx1.oa(j2));
                                            break;
                                        default:
                                            to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    d76 d76Var22 = eq3Var.P0;
                    final byte b62 = 5;
                    d76Var22.l(R.drawable.msg_discussion, uo6.M0(2131745157, null), new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    d76Var22.l(R.drawable.msg_openprofile, uo6.M0(2131747351, null), new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    d76Var22.l(R.drawable.msg_channel, uo6.M0(!fh2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    d76Var22.l(R.drawable.msg_mute, uo6.M0(2131747428, null), new Runnable() { // from class: qo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            to3 to3Var2 = to3Var;
                            switch (b102) {
                                case 0:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    cq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    eq3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    b61.b0(eq3Var2).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    eq3 eq3Var3 = to3Var2.S0;
                                    i11 = ((e) eq3Var3).currentAccount;
                                    cq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    eq3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    b61.b0(eq3Var3).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !k0 && j > 0);
                    d76Var22.H();
                    final byte b102 = 1;
                    d76Var22.l(R.drawable.msg_unmute, uo6.M0(2131747425, null), new Runnable() { // from class: qo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            to3 to3Var2 = to3Var;
                            switch (b1022) {
                                case 0:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    cq7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    eq3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    b61.b0(eq3Var2).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    eq3 eq3Var3 = to3Var2.S0;
                                    i11 = ((e) eq3Var3).currentAccount;
                                    cq7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    eq3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    b61.b0(eq3Var3).V(Arrays.asList(user), cn.W2(uo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, k0 && j > 0);
                    d76Var22.H();
                    final byte b112 = 0;
                    d76Var22.l(R.drawable.msg_stories_stealth2, uo6.M0(2131743008, null), new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            z6c z6cVar;
                            int i10;
                            z6c z6cVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            to3 to3Var2 = to3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = cq7.w1(yuc.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) eq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof bn3) {
                                                eq3Var2.I0.i((bn3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = to3Var2.getContext();
                                    z6cVar = ((e) eq3Var2).resourceProvider;
                                    wkb wkbVar = new wkb(context, 0.0f, 1, z6cVar);
                                    wkbVar.n1 = new so3(to3Var2, view2, b14);
                                    eq3Var2.showDialog(wkbVar);
                                    break;
                                default:
                                    Context context2 = to3Var2.getContext();
                                    eq3 eq3Var3 = to3Var2.S0;
                                    z6cVar2 = ((e) eq3Var3).resourceProvider;
                                    wkb wkbVar2 = new wkb(context2, 0.0f, 1, z6cVar2);
                                    wkbVar2.n1 = new so3(to3Var2, view2, b132);
                                    eq3Var3.showDialog(wkbVar2);
                                    break;
                            }
                        }
                    }, S3 && j > 0 && p2 && K2 && !G);
                    d76Var22.H();
                    if (S3) {
                    }
                    String M03 = uo6.M0(2131743008, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: ro3
                        @Override // java.lang.Runnable
                        public final void run() {
                            z6c z6cVar;
                            int i10;
                            z6c z6cVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            to3 to3Var2 = to3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = cq7.w1(yuc.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) eq3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof bn3) {
                                                eq3Var2.I0.i((bn3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = to3Var2.getContext();
                                    z6cVar = ((e) eq3Var2).resourceProvider;
                                    wkb wkbVar = new wkb(context, 0.0f, 1, z6cVar);
                                    wkbVar.n1 = new so3(to3Var2, view2, b14);
                                    eq3Var2.showDialog(wkbVar);
                                    break;
                                default:
                                    Context context2 = to3Var2.getContext();
                                    eq3 eq3Var3 = to3Var2.S0;
                                    z6cVar2 = ((e) eq3Var3).resourceProvider;
                                    wkb wkbVar2 = new wkb(context2, 0.0f, 1, z6cVar2);
                                    wkbVar2.n1 = new so3(to3Var2, view2, b132);
                                    eq3Var3.showDialog(wkbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    d76Var.H();
                    if (z) {
                    }
                    String M022 = uo6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    d76Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    d76Var.H();
                    final byte b132 = 2;
                    d76Var.l(R.drawable.msg_unarchive, uo6.M0(2131743363, null), new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && eq3Var.N3());
                    d76Var.H();
                    b = 3;
                    d76Var.l(R.drawable.msg_delete, uo6.M0(2131744201, null), new Runnable() { // from class: po3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            to3 to3Var2 = to3Var;
                            switch (b622) {
                                case 0:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                case 1:
                                    cn.h3(new un3(to3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cn.h3(new un3(to3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    eq3 eq3Var2 = to3Var2.S0;
                                    i10 = ((e) eq3Var2).currentAccount;
                                    i57.e0(i10).S1(j2);
                                    eq3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    to3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    to3Var2.S0.presentFragment(wx1.oa(j2));
                                    break;
                                default:
                                    to3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (eq3Var.U3) {
                    d76 d76Var3 = eq3Var.P0;
                    String M04 = uo6.M0(2131754377, null);
                    int i10 = d7c.z8;
                    int i11 = d7c.y8;
                    d76Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new sm3(to3Var, b2));
                    eq3Var.P0.a(R.drawable.msg_stories_archive, null, uo6.M0(2131754076, null), null, i10, i11, new sm3(to3Var, b3));
                    eq3Var.P0.a(R.drawable.msg_stories_saved, null, uo6.M0(2131745447, null), null, i10, i11, new sm3(to3Var, b4));
                    b = 3;
                } else {
                    to3 to3Var2 = eq3Var.I0;
                    if (to3Var2 != null) {
                        to3Var2.n();
                    }
                }
                d76 d76Var4 = eq3Var.P0;
                d76Var4.i = b;
                d76Var4.d0(cn.M(-8.0f), cn.M(-10.0f));
                d76Var4.c0();
                return false;
            }
            sz0.H.a();
        }
        return false;
    }

    @Override // i14
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // jn9
    public final void f(float f, float f2, int i, View view) {
        yrc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                h63 h63Var = (h63) obj2;
                HashSet hashSet = h63Var.V1;
                if (!h63Var.W1 && (G = h63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof qka) {
                        ((qka) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).y0(f, i, view);
                break;
        }
    }

    @Override // rs4
    public final void g(float f) {
        yzc yzcVar = ((tzc) this.b).b;
        if (yzcVar.f == f) {
            return;
        }
        yzcVar.f = f;
        yzcVar.c(false);
    }

    @Override // o7
    public final void h(int i) {
        yq2 yq2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            yq2Var.a(i == 2);
        } else if (i == 3) {
            yq2Var.b();
        }
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((xp3) this.b).S(canvas, f, rect, paint);
    }

    @Override // fl6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ql) obj).o((hd4) obj2);
                break;
            case 17:
                ((ql) obj).onSeekStarted((pl) obj2);
                break;
            case 18:
                ((ql) obj).i((we3) obj2);
                break;
            default:
                ((ql) obj).a((h67) obj2);
                break;
        }
    }

    @Override // l5b
    public final void j(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((ra2) this.b).e;
        fx3 fx3Var = (fx3) dataAutoDownloadActivity.c.get(i);
        if (fx3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (fx3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (fx3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            gx3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            gx3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            gx3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = cq7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        gx3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            un9 un9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            vo9 N = un9Var.N(i6 + i10);
            if (N != null) {
                ra2 ra2Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                ra2Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // dk3
    public final void k(od9 od9Var) {
        w33 w33Var = (w33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        w33Var.b.set((w33) od9Var.get());
    }

    @Override // axc
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zy2 zy2Var = (zy2) this.b;
        View view = (View) obj2;
        int i = ((yrc) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !zy2Var.b0;
                zy2Var.b0 = z;
                ((a4c) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User b2 = zy2Var.getMessagesController().b2(Long.valueOf(zy2Var.L));
        if (b2 == null || zy2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, zy2Var.r, zy2Var.getParentActivity());
        String M0 = uo6.M0(2131751475, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = uo6.M0(2131754056, null);
        alertDialog$Builder.j(uo6.M0(2131751521, null), new jb2((Object) zy2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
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
            case 8:
                ((k63) obj2).invoke(obj);
                break;
            case 9:
                ((m73) obj2).invoke(obj);
                break;
            case 10:
                ((m73) obj2).invoke(obj);
                break;
            case 11:
                ((m73) obj2).invoke(obj);
                break;
            default:
                ((c83) obj2).invoke(obj);
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((r33) this.b).call();
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        String str;
        String str2;
        ma7 ma7Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        ir4 ir4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        eta b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        fr4 fr4Var = (fr4) pq2Var.a(fr4.class);
        or4 or4Var = (or4) pq2Var.a(or4.class);
        t98 l = pq2Var.l(w33.class);
        t98 l2 = pq2Var.l(ml.class);
        t98 l3 = pq2Var.l(as4.class);
        ExecutorService executorService = (ExecutorService) pq2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) pq2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) pq2Var.g(crashlyticsRegistrar.c);
        fr4Var.a();
        Context context = fr4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        ma7 ma7Var2 = new ma7(executorService, executorService2);
        yl4 yl4Var = new yl4();
        String str4 = ((xb0) t49.a.b(context)).a;
        yl4Var.a = str4;
        File filesDir = context.getFilesDir();
        yl4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? zr2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        yl4.c(file);
        yl4Var.c = file;
        File file2 = new File(file, "open-sessions");
        yl4.c(file2);
        yl4Var.d = file2;
        File file3 = new File(file, "reports");
        yl4.c(file3);
        yl4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        yl4.c(file4);
        yl4Var.f = file4;
        File file5 = new File(file, "native-reports");
        yl4.c(file5);
        yl4Var.h = file5;
        sb3 sb3Var = new sb3(fr4Var);
        gy5 gy5Var = new gy5(context, packageName, or4Var, sb3Var);
        w33 w33Var = new w33(l);
        ol olVar = new ol(l2);
        p33 p33Var = new p33(sb3Var, yl4Var);
        is4 is4Var = is4.a;
        esa esaVar = esa.a;
        is4 is4Var2 = is4.a;
        gs4 a = is4.a(esaVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + esaVar + " already registered.");
        } else {
            a.b = p33Var;
            Log.d("FirebaseSessions", "Subscriber " + esaVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        cg1 cg1Var = new cg1(fr4Var, gy5Var, w33Var, sb3Var, new nl(olVar), new nl(olVar), yl4Var, p33Var, new ap8(l3, (byte) 11), ma7Var2);
        ma7 ma7Var3 = (ma7) cg1Var.n;
        fr4Var.a();
        String str6 = fr4Var.c.b;
        int e = zr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = zr2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = zr2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            ma7Var = ma7Var3;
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
                    arrayList.add(new c41(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    ma7Var3 = ma7Var3;
                }
                ma7Var = ma7Var3;
                str3 = str6;
            } else {
                ma7Var = ma7Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = y50.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            c41 c41Var = (c41) obj;
            String str7 = c41Var.a;
            String str8 = c41Var.b;
            String str9 = c41Var.c;
            int i9 = size;
            StringBuilder m = bxb.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            et a2 = et.a(context, gy5Var, str10, string, arrayList, new la7(context, (byte) 24));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            twf twfVar = new twf((byte) 21);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = gy5Var.d();
            jxe jxeVar = new jxe();
            dv8 dv8Var = new dv8(jxeVar, (byte) 17);
            bw6 bw6Var = new bw6(yl4Var);
            Locale locale = Locale.US;
            mi3 mi3Var = new mi3(jz6.n("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), twfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = gy5.h;
            String r = pl4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = zr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = zr2.e(context, "com.crashlytics.android.build_id", "string");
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
            jf1 jf1Var = new jf1(context, new zta(str10, r, replaceAll, replaceAll2, gy5Var, sb4.length() > 0 ? zr2.k(sb4) : null, str13, str12, yw2.h(d != null ? 4 : i2)), jxeVar, dv8Var, bw6Var, mi3Var, sb3Var);
            AtomicReference atomicReference = (AtomicReference) jf1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) jf1Var.g;
            if (!((Context) jf1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((zta) jf1Var.c).f) || (b = jf1Var.b(i2)) == null) {
                eta b2 = jf1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                sb3 sb3Var2 = (sb3) jf1Var.f;
                Task task2 = sb3Var2.h.getTask();
                synchronized (sb3Var2.c) {
                    task = sb3Var2.d.getTask();
                }
                onSuccessTask = n46.c(task2, task).onSuccessTask((e53) ma7Var2.b, new yi4(jf1Var, ma7Var2, false, (byte) 29));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            byte b3 = 5;
            onSuccessTask.addOnFailureListener(executorService3, new hr4(b3));
            yl4 yl4Var2 = (yl4) cg1Var.h;
            Context context2 = (Context) cg1Var.a;
            boolean c = zr2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", zr2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    qac.g("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new s81().a;
            try {
                byte b4 = 17;
                cg1Var.e = new la7("crash_marker", yl4Var2, b4);
                cg1Var.d = new la7("initialization_marker", yl4Var2, b4);
                ma7 ma7Var4 = ma7Var;
                yl4 yl4Var3 = new yl4(str18, yl4Var2, ma7Var4);
                zl2 zl2Var = new zl2(yl4Var2);
                byte b5 = 25;
                at4 at4Var = new at4(new y8b[]{new twf(b5)});
                ((t98) ((ap8) cg1Var.m).b).a(new qe8((byte) 26));
                cg1Var.f = new t33((Context) cg1Var.a, (gy5) cg1Var.g, (sb3) cg1Var.b, (yl4) cg1Var.h, (la7) cg1Var.e, a2, yl4Var3, zl2Var, bsa.d((Context) cg1Var.a, (gy5) cg1Var.g, (yl4) cg1Var.h, a2, zl2Var, yl4Var3, at4Var, jf1Var, (yi4) cg1Var.c, (p33) cg1Var.k, (ma7) cg1Var.n), (w33) cg1Var.l, (nl) cg1Var.j, (p33) cg1Var.k, (ma7) cg1Var.n);
                la7 la7Var = (la7) cg1Var.d;
                boolean exists = new File((File) ((yl4) la7Var.c).c, (String) la7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((e53) ma7Var4.b).a.submit(new hm(cg1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                t33 t33Var = (t33) cg1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((e53) t33Var.e.b).a(new yz2(t33Var, str18, b3));
                d53 d53Var = new d53(new m3a(t33Var, b5), jf1Var, defaultUncaughtExceptionHandler, t33Var.j);
                t33Var.n = d53Var;
                Thread.setDefaultUncaughtExceptionHandler(d53Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((t33) cg1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((e53) ma7Var4.b).a(new u33(cg1Var, jf1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    cg1Var.b(jf1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                cg1Var.f = null;
            }
            ir4Var = new ir4(cg1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            ir4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = k09.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return ir4Var;
    }

    @Override // jn9
    public final void x(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // we
    public final void y(ef efVar, int i) {
        ((gj2) this.b).run();
    }

    public /* synthetic */ uq2(pl plVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ uq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // l5b
    public final void o() {
    }

    private final void l(View view, float f, float f2) {
    }

    private final void p(View view, float f, float f2) {
    }
}
