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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq2 implements o7, cge, e14, vj3, dv2, Continuation, en9, OnSuccessListener, m8, e5b, zk6, ey2, oie, ks4, fn9, ve, ip7, e6, bz8, bu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nq2(nl nlVar, in6 in6Var, b67 b67Var, IOException iOException, boolean z) {
        this.a = (byte) 19;
        this.b = b67Var;
    }

    @Override // bu3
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

    @Override // ey2
    public final void accept(Object obj) {
        ((by3) obj).a((gph) this.b);
    }

    @Override // ip7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((e60) this.b).run();
        return true;
    }

    @Override // oie
    public final void c(lie lieVar) {
        nw7 nw7Var = (nw7) ((gk3) this.b).b;
        nw7Var.e.execute(new qq7(nw7Var, lieVar, (byte) 14));
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        zae G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 7:
                a63 a63Var = (a63) obj2;
                HashSet hashSet = a63Var.V1;
                if (!a63Var.W1 && (G = a63Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof jka) {
                        ((jka) view).c(hashSet.contains(Long.valueOf(j)), true);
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
    @Override // fn9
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
        jr2 jr2Var;
        boolean z;
        boolean z2;
        w66 w66Var;
        final byte b;
        int i9;
        Drawable drawable;
        final no3 no3Var = (no3) this.b;
        if (no3Var.R == 0.0f && no3Var.r0 == 0.0f) {
            final long j = ((vm3) view).I;
            yp3 yp3Var = no3Var.S0;
            i2 = ((e) yp3Var).currentAccount;
            byte b2 = 1;
            c57.e0(i2).Q0(true);
            w66 K = w66.K(yp3Var, view);
            K.G.set(0, an.M(8.0f), 0, 0);
            K.Z(fqd.a0(an.M(12.0f), an.M(12.0f), yp3Var.getThemedColor(fqd.X5)));
            K.d0(0.0f, an.M(8.0f));
            yp3Var.P0 = K;
            if (!nee.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) yp3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != aee.h(i3).e()) {
                    final TLRPC.User b22 = yp3Var.getMessagesController().b2(Long.valueOf(j));
                    TLRPC.Chat O0 = yp3Var.getMessagesController().O0(Long.valueOf(-j));
                    String p = o48.p(j, 0L, false);
                    i4 = ((e) yp3Var).currentAccount;
                    boolean l0 = NotificationsCustomSettingsActivity.l0(i4, j);
                    i5 = ((e) yp3Var).currentAccount;
                    boolean T3 = wp7.w1(i5).T3();
                    i6 = ((e) yp3Var).currentAccount;
                    boolean p2 = aee.h(i6).p();
                    i7 = ((e) yp3Var).currentAccount;
                    boolean K2 = wp7.w1(i7).S1().K(j);
                    i8 = ((e) yp3Var).currentAccount;
                    boolean G = wp7.w1(i8).S1().G(j);
                    if (T3 || j <= 0 || p2 || (drawable = no3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = O0;
                        str = p;
                        jr2Var = null;
                    } else {
                        Drawable drawable2 = no3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = O0;
                            hrd.x(no3Var, drawable2, fqd.z8, yp3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = O0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(fr2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        jr2Var = new jr2(drawable2, drawable);
                    }
                    if (j < 0 && yp3Var.C3().i(j)) {
                        final byte b5 = 4;
                        yp3Var.P0.a(R.drawable.msg_stories_add, null, oo6.M0(2131754377, null), null, fqd.z8, fqd.y8, new Runnable() { // from class: jo3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                no3 no3Var2 = no3Var;
                                switch (b6) {
                                    case 0:
                                        no3Var2.S0.presentFragment(qx1.ra(j2));
                                        break;
                                    case 1:
                                        an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        yp3 yp3Var2 = no3Var2.S0;
                                        i10 = ((e) yp3Var2).currentAccount;
                                        c57.e0(i10).S1(j2);
                                        yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        no3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        no3Var2.S0.presentFragment(qx1.ra(j2));
                                        break;
                                    default:
                                        no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (b22 != null && !b22.contact) {
                        i9 = ((e) yp3Var).currentAccount;
                        if (c57.e0(i9).J(j)) {
                            z = true;
                            w66 w66Var2 = yp3Var.P0;
                            final byte b6 = 5;
                            w66Var2.l(R.drawable.msg_discussion, oo6.M0(2131745157, null), new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            w66Var2.l(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            w66Var2.l(R.drawable.msg_channel, oo6.M0(!xg2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            w66Var2.l(R.drawable.msg_mute, oo6.M0(2131747428, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    no3 no3Var2 = no3Var;
                                    switch (b10) {
                                        case 0:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            wp7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            yp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            w51.b0(yp3Var2).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            yp3 yp3Var3 = no3Var2.S0;
                                            i11 = ((e) yp3Var3).currentAccount;
                                            wp7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            yp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            w51.b0(yp3Var3).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !l0 && j > 0);
                            w66Var2.H();
                            final byte b10 = 1;
                            w66Var2.l(R.drawable.msg_unmute, oo6.M0(2131747425, null), new Runnable() { // from class: ko3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = b22;
                                    String str3 = str2;
                                    no3 no3Var2 = no3Var;
                                    switch (b102) {
                                        case 0:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            wp7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            yp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            w51.b0(yp3Var2).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                            break;
                                        default:
                                            yp3 yp3Var3 = no3Var2.S0;
                                            i11 = ((e) yp3Var3).currentAccount;
                                            wp7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            yp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            w51.b0(yp3Var3).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, l0 && j > 0);
                            w66Var2.H();
                            final byte b11 = 0;
                            w66Var2.l(R.drawable.msg_stories_stealth2, oo6.M0(2131743008, null), new Runnable() { // from class: lo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bqd bqdVar;
                                    int i10;
                                    bqd bqdVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    no3 no3Var2 = no3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = wp7.w1(aee.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) yp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof vm3) {
                                                        yp3Var2.I0.i((vm3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = no3Var2.getContext();
                                            bqdVar = ((e) yp3Var2).resourceProvider;
                                            pkb pkbVar = new pkb(context, 0.0f, 1, bqdVar);
                                            pkbVar.n1 = new mo3(no3Var2, view2, b14);
                                            yp3Var2.showDialog(pkbVar);
                                            break;
                                        default:
                                            Context context2 = no3Var2.getContext();
                                            yp3 yp3Var3 = no3Var2.S0;
                                            bqdVar2 = ((e) yp3Var3).resourceProvider;
                                            pkb pkbVar2 = new pkb(context2, 0.0f, 1, bqdVar2);
                                            pkbVar2.n1 = new mo3(no3Var2, view2, b13);
                                            yp3Var3.showDialog(pkbVar2);
                                            break;
                                    }
                                }
                            }, T3 && j > 0 && p2 && K2 && !G);
                            w66Var2.H();
                            z2 = T3 && j > 0 && !p2 && K2 && !G;
                            String M0 = oo6.M0(2131743008, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: lo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    bqd bqdVar;
                                    int i10;
                                    bqd bqdVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    no3 no3Var2 = no3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = wp7.w1(aee.w0).S1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) yp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof vm3) {
                                                        yp3Var2.I0.i((vm3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = no3Var2.getContext();
                                            bqdVar = ((e) yp3Var2).resourceProvider;
                                            pkb pkbVar = new pkb(context, 0.0f, 1, bqdVar);
                                            pkbVar.n1 = new mo3(no3Var2, view2, b14);
                                            yp3Var2.showDialog(pkbVar);
                                            break;
                                        default:
                                            Context context2 = no3Var2.getContext();
                                            yp3 yp3Var3 = no3Var2.S0;
                                            bqdVar2 = ((e) yp3Var3).resourceProvider;
                                            pkb pkbVar2 = new pkb(context2, 0.0f, 1, bqdVar2);
                                            pkbVar2.n1 = new mo3(no3Var2, view2, b13);
                                            yp3Var3.showDialog(pkbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                w66Var = w66Var2;
                            } else {
                                w66Var2.a(R.drawable.msg_stories_stealth2, jr2Var, M0, null, fqd.z8, fqd.y8, runnable);
                                w66Var = w66Var2;
                            }
                            w66Var.H();
                            boolean z3 = z && !yp3Var.N3();
                            String M02 = oo6.M0(2131754106, null);
                            final char c = 1 == true ? 1 : 0;
                            w66Var.l(R.drawable.msg_archive, M02, new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            w66Var.H();
                            final byte b13 = 2;
                            w66Var.l(R.drawable.msg_unarchive, oo6.M0(2131743363, null), new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z && yp3Var.N3());
                            w66Var.H();
                            b = 3;
                            w66Var.l(R.drawable.msg_delete, oo6.M0(2131744201, null), new Runnable() { // from class: jo3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    no3 no3Var2 = no3Var;
                                    switch (b62) {
                                        case 0:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        case 1:
                                            an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            yp3 yp3Var2 = no3Var2.S0;
                                            i10 = ((e) yp3Var2).currentAccount;
                                            c57.e0(i10).S1(j2);
                                            yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            no3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            no3Var2.S0.presentFragment(qx1.ra(j2));
                                            break;
                                        default:
                                            no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    w66 w66Var22 = yp3Var.P0;
                    final byte b62 = 5;
                    w66Var22.l(R.drawable.msg_discussion, oo6.M0(2131745157, null), new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    w66Var22.l(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    w66Var22.l(R.drawable.msg_channel, oo6.M0(!xg2.V(chat) ? 2131747376 : 2131747364, null), new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    w66Var22.l(R.drawable.msg_mute, oo6.M0(2131747428, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            no3 no3Var2 = no3Var;
                            switch (b102) {
                                case 0:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    wp7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    yp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    w51.b0(yp3Var2).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    yp3 yp3Var3 = no3Var2.S0;
                                    i11 = ((e) yp3Var3).currentAccount;
                                    wp7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    yp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    w51.b0(yp3Var3).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !l0 && j > 0);
                    w66Var22.H();
                    final byte b102 = 1;
                    w66Var22.l(R.drawable.msg_unmute, oo6.M0(2131747425, null), new Runnable() { // from class: ko3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = b22;
                            String str3 = str22;
                            no3 no3Var2 = no3Var;
                            switch (b1022) {
                                case 0:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    wp7.w1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    yp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    w51.b0(yp3Var2).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryMutedHint", null, 2131747427, trim)), null, null).j();
                                    break;
                                default:
                                    yp3 yp3Var3 = no3Var2.S0;
                                    i11 = ((e) yp3Var3).currentAccount;
                                    wp7.w1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    yp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    w51.b0(yp3Var3).V(Arrays.asList(user), an.X2(oo6.a0("NotificationsStoryUnmutedHint", null, 2131747424, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, l0 && j > 0);
                    w66Var22.H();
                    final byte b112 = 0;
                    w66Var22.l(R.drawable.msg_stories_stealth2, oo6.M0(2131743008, null), new Runnable() { // from class: lo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            bqd bqdVar;
                            int i10;
                            bqd bqdVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            no3 no3Var2 = no3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = wp7.w1(aee.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) yp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof vm3) {
                                                yp3Var2.I0.i((vm3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = no3Var2.getContext();
                                    bqdVar = ((e) yp3Var2).resourceProvider;
                                    pkb pkbVar = new pkb(context, 0.0f, 1, bqdVar);
                                    pkbVar.n1 = new mo3(no3Var2, view2, b14);
                                    yp3Var2.showDialog(pkbVar);
                                    break;
                                default:
                                    Context context2 = no3Var2.getContext();
                                    yp3 yp3Var3 = no3Var2.S0;
                                    bqdVar2 = ((e) yp3Var3).resourceProvider;
                                    pkb pkbVar2 = new pkb(context2, 0.0f, 1, bqdVar2);
                                    pkbVar2.n1 = new mo3(no3Var2, view2, b132);
                                    yp3Var3.showDialog(pkbVar2);
                                    break;
                            }
                        }
                    }, T3 && j > 0 && p2 && K2 && !G);
                    w66Var22.H();
                    if (T3) {
                    }
                    String M03 = oo6.M0(2131743008, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: lo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            bqd bqdVar;
                            int i10;
                            bqd bqdVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            no3 no3Var2 = no3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = wp7.w1(aee.w0).S1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) yp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof vm3) {
                                                yp3Var2.I0.i((vm3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = no3Var2.getContext();
                                    bqdVar = ((e) yp3Var2).resourceProvider;
                                    pkb pkbVar = new pkb(context, 0.0f, 1, bqdVar);
                                    pkbVar.n1 = new mo3(no3Var2, view2, b14);
                                    yp3Var2.showDialog(pkbVar);
                                    break;
                                default:
                                    Context context2 = no3Var2.getContext();
                                    yp3 yp3Var3 = no3Var2.S0;
                                    bqdVar2 = ((e) yp3Var3).resourceProvider;
                                    pkb pkbVar2 = new pkb(context2, 0.0f, 1, bqdVar2);
                                    pkbVar2.n1 = new mo3(no3Var2, view2, b132);
                                    yp3Var3.showDialog(pkbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    w66Var.H();
                    if (z) {
                    }
                    String M022 = oo6.M0(2131754106, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    w66Var.l(R.drawable.msg_archive, M022, new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    w66Var.H();
                    final byte b132 = 2;
                    w66Var.l(R.drawable.msg_unarchive, oo6.M0(2131743363, null), new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z && yp3Var.N3());
                    w66Var.H();
                    b = 3;
                    w66Var.l(R.drawable.msg_delete, oo6.M0(2131744201, null), new Runnable() { // from class: jo3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            no3 no3Var2 = no3Var;
                            switch (b622) {
                                case 0:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                case 1:
                                    an.i3(new on3(no3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    an.i3(new on3(no3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    yp3 yp3Var2 = no3Var2.S0;
                                    i10 = ((e) yp3Var2).currentAccount;
                                    c57.e0(i10).S1(j2);
                                    yp3Var2.getMessagesController().S1().l0(j2, true, false);
                                    break;
                                case 4:
                                    no3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    no3Var2.S0.presentFragment(qx1.ra(j2));
                                    break;
                                default:
                                    no3Var2.S0.presentFragment(ProfileActivity.m3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (yp3Var.U3) {
                    w66 w66Var3 = yp3Var.P0;
                    String M04 = oo6.M0(2131754377, null);
                    int i10 = fqd.z8;
                    int i11 = fqd.y8;
                    w66Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new mm3(no3Var, b2));
                    yp3Var.P0.a(R.drawable.msg_stories_archive, null, oo6.M0(2131754076, null), null, i10, i11, new mm3(no3Var, b3));
                    yp3Var.P0.a(R.drawable.msg_stories_saved, null, oo6.M0(2131745447, null), null, i10, i11, new mm3(no3Var, b4));
                    b = 3;
                } else {
                    no3 no3Var2 = yp3Var.I0;
                    if (no3Var2 != null) {
                        no3Var2.n();
                    }
                }
                w66 w66Var4 = yp3Var.P0;
                w66Var4.i = b;
                w66Var4.d0(an.M(-8.0f), an.M(-10.0f));
                w66Var4.c0();
                return false;
            }
            oz0.H.a();
        }
        return false;
    }

    @Override // e14
    public final void f() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // vj3
    public final void g(kd9 kd9Var) {
        p33 p33Var = (p33) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        p33Var.b.set((p33) kd9Var.get());
    }

    @Override // ks4
    public final void h(float f) {
        aje ajeVar = ((vie) this.b).b;
        if (ajeVar.f == f) {
            return;
        }
        ajeVar.f = f;
        ajeVar.c(false);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((rp3) this.b).S(canvas, f, rect, paint);
    }

    @Override // zk6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 16:
                ((ol) obj).o((bd4) obj2);
                break;
            case 17:
                ((ol) obj).onSeekStarted((nl) obj2);
                break;
            case 18:
                ((ol) obj).i((pe3) obj2);
                break;
            default:
                ((ol) obj).a((b67) obj2);
                break;
        }
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        sy2 sy2Var = (sy2) this.b;
        View view = (View) obj2;
        int i = ((zae) obj).d;
        if (i != 1) {
            if (i == 2) {
                boolean z = !sy2Var.b0;
                sy2Var.b0 = z;
                ((cnd) view).setChecked(z);
                return;
            }
            return;
        }
        TLRPC.User b2 = sy2Var.getMessagesController().b2(Long.valueOf(sy2Var.L));
        if (b2 == null || sy2Var.getParentActivity() == null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sy2Var.r, sy2Var.getParentActivity());
        String M0 = oo6.M0(2131751475, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = oo6.M0(2131754056, null);
        alertDialog$Builder.j(oo6.M0(2131751521, null), new db2((Object) sy2Var, (Object) b2, (byte) 10));
        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
        alertDialog$Builder.c(-1);
        alertDialog$Builder.o();
    }

    @Override // o7
    public final void l(int i) {
        rq2 rq2Var = ((q) this.b).a;
        if (i == 1 || i == 2) {
            rq2Var.a(i == 2);
        } else if (i == 3) {
            rq2Var.b();
        }
    }

    @Override // e5b
    public final void m(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((la2) this.b).e;
        ax3 ax3Var = (ax3) dataAutoDownloadActivity.c.get(i);
        if (ax3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (ax3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (ax3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            bx3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            bx3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            bx3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = wp7.w1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        bx3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            pn9 pn9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            qo9 N = pn9Var.N(i6 + i10);
            if (N != null) {
                la2 la2Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                la2Var.t(N, i7 + i10);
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
        ((yi2) this.b).run();
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((d63) obj2).invoke(obj);
                break;
            case 9:
                ((e73) obj2).invoke(obj);
                break;
            case 10:
                ((e73) obj2).invoke(obj);
                break;
            case 11:
                ((e73) obj2).invoke(obj);
                break;
            default:
                ((u73) obj2).invoke(obj);
                break;
        }
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
        byte b = this.a;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((k33) this.b).call();
    }

    @Override // en9
    public final boolean u(View view) {
        byte b = this.a;
        return false;
    }

    @Override // dv2
    public final Object x(iq2 iq2Var) {
        String str;
        String str2;
        fa7 fa7Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        ar4 ar4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        xsa b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        xq4 xq4Var = (xq4) iq2Var.a(xq4.class);
        gr4 gr4Var = (gr4) iq2Var.a(gr4.class);
        o98 k = iq2Var.k(p33.class);
        o98 k2 = iq2Var.k(kl.class);
        o98 k3 = iq2Var.k(sr4.class);
        ExecutorService executorService = (ExecutorService) iq2Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) iq2Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) iq2Var.g(crashlyticsRegistrar.c);
        xq4Var.a();
        Context context = xq4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        fa7 fa7Var2 = new fa7(executorService, executorService2);
        sl4 sl4Var = new sl4();
        String str4 = ((vb0) o49.a.b(context)).a;
        sl4Var.a = str4;
        File filesDir = context.getFilesDir();
        sl4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? sr2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        sl4.c(file);
        sl4Var.c = file;
        File file2 = new File(file, "open-sessions");
        sl4.c(file2);
        sl4Var.d = file2;
        File file3 = new File(file, "reports");
        sl4.c(file3);
        sl4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        sl4.c(file4);
        sl4Var.f = file4;
        File file5 = new File(file, "native-reports");
        sl4.c(file5);
        sl4Var.h = file5;
        lb3 lb3Var = new lb3(xq4Var);
        zx5 zx5Var = new zx5(context, packageName, gr4Var, lb3Var);
        p33 p33Var = new p33(k);
        ml mlVar = new ml(k2);
        i33 i33Var = new i33(lb3Var, sl4Var);
        bs4 bs4Var = bs4.a;
        xra xraVar = xra.a;
        bs4 bs4Var2 = bs4.a;
        zr4 a = bs4.a(xraVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + xraVar + " already registered.");
        } else {
            a.b = i33Var;
            Log.d("FirebaseSessions", "Subscriber " + xraVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        xf1 xf1Var = new xf1(xq4Var, zx5Var, p33Var, lb3Var, new ll(mlVar), new ll(mlVar), sl4Var, i33Var, new qr8((Object) k3, (byte) 8), fa7Var2);
        fa7 fa7Var3 = (fa7) xf1Var.n;
        xq4Var.a();
        String str6 = xq4Var.c.b;
        int e = sr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = sr2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = sr2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = sr2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = sr2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            fa7Var = fa7Var3;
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
                    arrayList.add(new x31(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    fa7Var3 = fa7Var3;
                }
                fa7Var = fa7Var3;
                str3 = str6;
            } else {
                fa7Var = fa7Var3;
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
            x31 x31Var = (x31) obj;
            String str7 = x31Var.a;
            String str8 = x31Var.b;
            String str9 = x31Var.c;
            int i9 = size;
            StringBuilder m = uwb.m("Build id for ", str7, " on ", str8, ": ");
            m.append(str9);
            String sb2 = m.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            ct a2 = ct.a(context, zx5Var, str10, string, arrayList, new ea7(context, (byte) 24));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            tfh tfhVar = new tfh((byte) 21);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = zx5Var.d();
            jgg jggVar = new jgg();
            d79 d79Var = new d79(jggVar, (byte) 14);
            vv6 vv6Var = new vv6();
            vv6Var.a = new File((File) sl4Var.c, "com.crashlytics.settings.json");
            Locale locale = Locale.US;
            ei3 ei3Var = new ei3(cz6.n("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), tfhVar);
            String str14 = Build.MANUFACTURER;
            String str15 = zx5.h;
            String r = jl4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = sr2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = sr2.e(context, "com.crashlytics.android.build_id", "string");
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
            ef1 ef1Var = new ef1(context, new rta(str10, r, replaceAll, replaceAll2, zx5Var, sb4.length() > 0 ? sr2.k(sb4) : null, str13, str12, rw2.h(d != null ? 4 : i2)), jggVar, d79Var, vv6Var, ei3Var, lb3Var);
            AtomicReference atomicReference = (AtomicReference) ef1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) ef1Var.g;
            if (!((Context) ef1Var.b).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((rta) ef1Var.c).f) || (b = ef1Var.b(i2)) == null) {
                xsa b2 = ef1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                lb3 lb3Var2 = (lb3) ef1Var.f;
                Task task2 = lb3Var2.h.getTask();
                synchronized (lb3Var2.c) {
                    task = lb3Var2.d.getTask();
                }
                onSuccessTask = yx6.b(task2, task).onSuccessTask((x43) fa7Var2.b, new si4(ef1Var, fa7Var2, false, (byte) 29));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            byte b3 = 5;
            onSuccessTask.addOnFailureListener(executorService3, new zq4(b3));
            sl4 sl4Var2 = (sl4) xf1Var.h;
            Context context2 = (Context) xf1Var.a;
            boolean c = sr2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", sr2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    ujd.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new n81().a;
            try {
                byte b4 = 17;
                xf1Var.e = new ea7("crash_marker", sl4Var2, b4);
                xf1Var.d = new ea7("initialization_marker", sl4Var2, b4);
                fa7 fa7Var4 = fa7Var;
                sl4 sl4Var3 = new sl4(str18, sl4Var2, fa7Var4);
                rl2 rl2Var = new rl2(sl4Var2);
                ts4 ts4Var = new ts4(new r8b[]{new tfh((byte) 25)});
                ((o98) ((qr8) xf1Var.m).b).a(new le8((byte) 26));
                xf1Var.f = new m33((Context) xf1Var.a, (zx5) xf1Var.g, (lb3) xf1Var.b, (sl4) xf1Var.h, (ea7) xf1Var.e, a2, sl4Var3, rl2Var, ura.d((Context) xf1Var.a, (zx5) xf1Var.g, (sl4) xf1Var.h, a2, rl2Var, sl4Var3, ts4Var, ef1Var, (si4) xf1Var.c, (i33) xf1Var.k, (fa7) xf1Var.n), (p33) xf1Var.l, (ll) xf1Var.j, (i33) xf1Var.k, (fa7) xf1Var.n);
                ea7 ea7Var = (ea7) xf1Var.d;
                boolean exists = new File((File) ((sl4) ea7Var.c).c, (String) ea7Var.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((x43) fa7Var4.b).a.submit(new fm(xf1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                m33 m33Var = (m33) xf1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((x43) m33Var.e.b).a(new rz2(m33Var, str18, b3));
                w43 w43Var = new w43(new jb5(m33Var), ef1Var, defaultUncaughtExceptionHandler, m33Var.j);
                m33Var.n = w43Var;
                Thread.setDefaultUncaughtExceptionHandler(w43Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((m33) xf1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((x43) fa7Var4.b).a(new n33(xf1Var, ef1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    xf1Var.b(ef1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                xf1Var.f = null;
            }
            ar4Var = new ar4(xf1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            ar4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = g09.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return ar4Var;
    }

    public /* synthetic */ nq2(nl nlVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ nq2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e5b
    public final void p() {
    }

    private final void k(View view, float f, float f2) {
    }

    private final void r(View view, float f, float f2) {
    }
}
