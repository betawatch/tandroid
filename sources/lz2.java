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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ContactsWidgetConfigActivity;
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz2 implements d04, aj3, ju2, Continuation, qm9, OnSuccessListener, m8, n4b, yj6, kx2, nyc, nr4, rm9, wd, qo7, e6, sy8, bt3, i68, f7b {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lz2(pk pkVar, im6 im6Var, k57 k57Var, IOException iOException, boolean z) {
        this.a = (byte) 16;
        this.b = k57Var;
    }

    @Override // qm9
    public final boolean J(View view) {
        byte b = this.a;
        return false;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        tw3 tw3Var = (tw3) this.b;
        tw3Var.e = codVar;
        u16 I0 = cm.I0(codVar, false);
        u16 I02 = cm.I0(codVar, true);
        if (!tw3Var.f.equals(I0) || !tw3Var.h.equals(I02)) {
            cm.m = I0.b;
            cm.n = I0.d;
            tw3Var.f = I0;
            tw3Var.h = I02;
            tw3Var.requestLayout();
        }
        int childCount = tw3Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = tw3Var.getChildAt(i);
            if ((childAt instanceof ActionBarLayout) || childAt.getTag() == null) {
                c2d.b(childAt, codVar);
            }
        }
        tw3Var.invalidate();
        return cod.b;
    }

    @Override // bt3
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

    @Override // kx2
    public final void accept(Object obj) {
        ((ax3) obj).a((c5g) this.b);
    }

    @Override // qo7
    public final boolean b(TLRPC.TL_error tL_error) {
        ((g50) this.b).run();
        return true;
    }

    @Override // nyc
    public final void c(kyc kycVar) {
        uv7 uv7Var = (uv7) ((kn4) this.b).a;
        uv7Var.e.execute(new dq7(uv7Var, kycVar, (byte) 13));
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
    @Override // rm9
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
        pq2 pq2Var;
        boolean z;
        boolean z2;
        y56 y56Var;
        final byte b;
        int i9;
        Drawable drawable;
        final qn3 qn3Var = (qn3) this.b;
        if (qn3Var.R == 0.0f && qn3Var.r0 == 0.0f) {
            final long j = ((yl3) view).I;
            bp3 bp3Var = qn3Var.S0;
            i2 = ((e) bp3Var).currentAccount;
            byte b2 = 1;
            l47.d0(i2).P0(true);
            y56 K = y56.K(bp3Var, view);
            K.G.set(0, cm.M(8.0f), 0, 0);
            K.Z(j6c.Z(cm.M(12.0f), cm.M(12.0f), bp3Var.getThemedColor(j6c.X5)));
            K.d0(0.0f, cm.M(8.0f));
            bp3Var.P0 = K;
            if (!muc.C(j)) {
                try {
                    view.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                i3 = ((e) bp3Var).currentAccount;
                byte b3 = 2;
                byte b4 = 3;
                if (j != ztc.h(i3).e()) {
                    final TLRPC.User X1 = bp3Var.getMessagesController().X1(Long.valueOf(j));
                    TLRPC.Chat M0 = bp3Var.getMessagesController().M0(Long.valueOf(-j));
                    String p = t38.p(j, 0L, false);
                    i4 = ((e) bp3Var).currentAccount;
                    boolean k0 = NotificationsCustomSettingsActivity.k0(i4, j);
                    i5 = ((e) bp3Var).currentAccount;
                    boolean N3 = ep7.s1(i5).N3();
                    i6 = ((e) bp3Var).currentAccount;
                    boolean p2 = ztc.h(i6).p();
                    i7 = ((e) bp3Var).currentAccount;
                    boolean K2 = ep7.s1(i7).O1().K(j);
                    i8 = ((e) bp3Var).currentAccount;
                    boolean G = ep7.s1(i8).O1().G(j);
                    if (N3 || j <= 0 || p2 || (drawable = qn3Var.getContext().getDrawable(R.drawable.msg_gallery_locked2)) == null) {
                        chat = M0;
                        str = p;
                        pq2Var = null;
                    } else {
                        Drawable drawable2 = qn3Var.getContext().getDrawable(R.drawable.msg_stealth_locked);
                        if (drawable2 != null) {
                            chat = M0;
                            m7c.x(qn3Var, drawable2, j6c.z8, bp3Var.getResourceProvider(), PorterDuff.Mode.MULTIPLY);
                        } else {
                            chat = M0;
                        }
                        str = p;
                        drawable.setColorFilter(new PorterDuffColorFilter(lq2.f(0.5f, -1, -16777216), PorterDuff.Mode.MULTIPLY));
                        pq2Var = new pq2(drawable2, drawable);
                    }
                    if (j < 0 && bp3Var.C3().i(j)) {
                        final byte b5 = 4;
                        bp3Var.P0.a(R.drawable.msg_stories_add, null, on6.M0(2131754377, null), null, j6c.z8, j6c.y8, new Runnable() { // from class: mn3
                            @Override // java.lang.Runnable
                            public final void run() {
                                int i10;
                                byte b6 = b5;
                                long j2 = j;
                                qn3 qn3Var2 = qn3Var;
                                switch (b6) {
                                    case 0:
                                        qn3Var2.S0.presentFragment(zw1.ka(j2));
                                        break;
                                    case 1:
                                        cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                        break;
                                    case 2:
                                        cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                        break;
                                    case 3:
                                        bp3 bp3Var2 = qn3Var2.S0;
                                        i10 = ((e) bp3Var2).currentAccount;
                                        l47.d0(i10).R1(j2);
                                        bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                        break;
                                    case 4:
                                        qn3Var2.S0.I0.j(j2);
                                        break;
                                    case 5:
                                        qn3Var2.S0.presentFragment(zw1.ka(j2));
                                        break;
                                    default:
                                        qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                        break;
                                }
                            }
                        });
                    }
                    if (X1 != null && !X1.contact) {
                        i9 = ((e) bp3Var).currentAccount;
                        if (l47.d0(i9).I(j)) {
                            z = true;
                            y56 y56Var2 = bp3Var.P0;
                            final byte b6 = 5;
                            y56Var2.l(R.drawable.msg_discussion, on6.M0(2131745199, null), new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b6;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b7 = 6;
                            y56Var2.l(R.drawable.msg_openprofile, on6.M0(2131747392, null), new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b7;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, j <= 0);
                            final byte b8 = 0;
                            y56Var2.l(R.drawable.msg_channel, on6.M0(!dg2.V(chat) ? 2131747417 : 2131747405, null), new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b8;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, j >= 0);
                            final byte b9 = 0;
                            final String str2 = str;
                            y56Var2.l(R.drawable.msg_mute, on6.M0(2131747469, null), new Runnable() { // from class: nn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b10 = b9;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b10) {
                                        case 0:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            ep7.s1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            bp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d51.b0(bp3Var2).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, trim)), null, null).j();
                                            break;
                                        default:
                                            bp3 bp3Var3 = qn3Var2.S0;
                                            i11 = ((e) bp3Var3).currentAccount;
                                            ep7.s1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            bp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d51.b0(bp3Var3).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, !k0 && j > 0);
                            y56Var2.H();
                            final byte b10 = 1;
                            y56Var2.l(R.drawable.msg_unmute, on6.M0(2131747466, null), new Runnable() { // from class: nn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    String trim;
                                    int i11;
                                    byte b102 = b10;
                                    TLRPC.User user = X1;
                                    String str3 = str2;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b102) {
                                        case 0:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            ep7.s1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                            bp3Var2.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf = trim.indexOf(" ");
                                            if (indexOf > 0) {
                                                trim = trim.substring(0, indexOf);
                                            }
                                            d51.b0(bp3Var2).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, trim)), null, null).j();
                                            break;
                                        default:
                                            bp3 bp3Var3 = qn3Var2.S0;
                                            i11 = ((e) bp3Var3).currentAccount;
                                            ep7.s1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                            bp3Var3.getNotificationsController().c0(j, 0L, true);
                                            trim = user != null ? user.first_name.trim() : "";
                                            int indexOf2 = trim.indexOf(" ");
                                            if (indexOf2 > 0) {
                                                trim = trim.substring(0, indexOf2);
                                            }
                                            d51.b0(bp3Var3).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, trim)), null, null).j();
                                            break;
                                    }
                                }
                            }, k0 && j > 0);
                            y56Var2.H();
                            final byte b11 = 0;
                            y56Var2.l(R.drawable.msg_stories_stealth2, on6.M0(2131743081, null), new Runnable() { // from class: on3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f6c f6cVar;
                                    int i10;
                                    f6c f6cVar2;
                                    byte b12 = b11;
                                    byte b13 = 0;
                                    View view2 = view;
                                    qn3 qn3Var2 = qn3Var;
                                    byte b14 = 1;
                                    switch (b12) {
                                        case 0:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ep7.s1(ztc.w0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof yl3) {
                                                        bp3Var2.I0.i((yl3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = qn3Var2.getContext();
                                            f6cVar = ((e) bp3Var2).resourceProvider;
                                            xjb xjbVar = new xjb(context, 0.0f, 1, f6cVar);
                                            xjbVar.n1 = new pn3(qn3Var2, view2, b14);
                                            bp3Var2.showDialog(xjbVar);
                                            break;
                                        default:
                                            Context context2 = qn3Var2.getContext();
                                            bp3 bp3Var3 = qn3Var2.S0;
                                            f6cVar2 = ((e) bp3Var3).resourceProvider;
                                            xjb xjbVar2 = new xjb(context2, 0.0f, 1, f6cVar2);
                                            xjbVar2.n1 = new pn3(qn3Var2, view2, b13);
                                            bp3Var3.showDialog(xjbVar2);
                                            break;
                                    }
                                }
                            }, N3 && j > 0 && p2 && K2 && !G);
                            y56Var2.H();
                            z2 = N3 && j > 0 && !p2 && K2 && !G;
                            String M02 = on6.M0(2131743081, null);
                            final byte b12 = 1;
                            Runnable runnable = new Runnable() { // from class: on3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    f6c f6cVar;
                                    int i10;
                                    f6c f6cVar2;
                                    byte b122 = b12;
                                    byte b13 = 0;
                                    View view2 = view;
                                    qn3 qn3Var2 = qn3Var;
                                    byte b14 = 1;
                                    switch (b122) {
                                        case 0:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ep7.s1(ztc.w0).O1().B;
                                            if (tL_storiesStealthMode != null) {
                                                i10 = ((e) bp3Var2).currentAccount;
                                                if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                                    if (view2 instanceof yl3) {
                                                        bp3Var2.I0.i((yl3) view2, false);
                                                        break;
                                                    }
                                                }
                                            }
                                            Context context = qn3Var2.getContext();
                                            f6cVar = ((e) bp3Var2).resourceProvider;
                                            xjb xjbVar = new xjb(context, 0.0f, 1, f6cVar);
                                            xjbVar.n1 = new pn3(qn3Var2, view2, b14);
                                            bp3Var2.showDialog(xjbVar);
                                            break;
                                        default:
                                            Context context2 = qn3Var2.getContext();
                                            bp3 bp3Var3 = qn3Var2.S0;
                                            f6cVar2 = ((e) bp3Var3).resourceProvider;
                                            xjb xjbVar2 = new xjb(context2, 0.0f, 1, f6cVar2);
                                            xjbVar2.n1 = new pn3(qn3Var2, view2, b13);
                                            bp3Var3.showDialog(xjbVar2);
                                            break;
                                    }
                                }
                            };
                            if (z2) {
                                y56Var = y56Var2;
                            } else {
                                y56Var2.a(R.drawable.msg_stories_stealth2, pq2Var, M02, null, j6c.z8, j6c.y8, runnable);
                                y56Var = y56Var2;
                            }
                            y56Var.H();
                            boolean z3 = z && !bp3Var.N3();
                            String M03 = on6.M0(2131754138, null);
                            final char c = 1 == true ? 1 : 0;
                            y56Var.l(R.drawable.msg_archive, M03, new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = c;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, z3);
                            y56Var.H();
                            final byte b13 = 2;
                            y56Var.l(R.drawable.msg_unarchive, on6.M0(2131743436, null), new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b13;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, z && bp3Var.N3());
                            y56Var.H();
                            b = 3;
                            y56Var.l(R.drawable.msg_delete, on6.M0(2131744272, null), new Runnable() { // from class: mn3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    int i10;
                                    byte b62 = b;
                                    long j2 = j;
                                    qn3 qn3Var2 = qn3Var;
                                    switch (b62) {
                                        case 0:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        case 1:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                            break;
                                        case 2:
                                            cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                            break;
                                        case 3:
                                            bp3 bp3Var2 = qn3Var2.S0;
                                            i10 = ((e) bp3Var2).currentAccount;
                                            l47.d0(i10).R1(j2);
                                            bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                            break;
                                        case 4:
                                            qn3Var2.S0.I0.j(j2);
                                            break;
                                        case 5:
                                            qn3Var2.S0.presentFragment(zw1.ka(j2));
                                            break;
                                        default:
                                            qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                            break;
                                    }
                                }
                            }, z);
                        }
                    }
                    z = false;
                    y56 y56Var22 = bp3Var.P0;
                    final byte b62 = 5;
                    y56Var22.l(R.drawable.msg_discussion, on6.M0(2131745199, null), new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b62;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b72 = 6;
                    y56Var22.l(R.drawable.msg_openprofile, on6.M0(2131747392, null), new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b72;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, j <= 0);
                    final byte b82 = 0;
                    y56Var22.l(R.drawable.msg_channel, on6.M0(!dg2.V(chat) ? 2131747417 : 2131747405, null), new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b82;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, j >= 0);
                    final byte b92 = 0;
                    final String str22 = str;
                    y56Var22.l(R.drawable.msg_mute, on6.M0(2131747469, null), new Runnable() { // from class: nn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b102 = b92;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            qn3 qn3Var2 = qn3Var;
                            switch (b102) {
                                case 0:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    ep7.s1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    bp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d51.b0(bp3Var2).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, trim)), null, null).j();
                                    break;
                                default:
                                    bp3 bp3Var3 = qn3Var2.S0;
                                    i11 = ((e) bp3Var3).currentAccount;
                                    ep7.s1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    bp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d51.b0(bp3Var3).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, !k0 && j > 0);
                    y56Var22.H();
                    final byte b102 = 1;
                    y56Var22.l(R.drawable.msg_unmute, on6.M0(2131747466, null), new Runnable() { // from class: nn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            String trim;
                            int i11;
                            byte b1022 = b102;
                            TLRPC.User user = X1;
                            String str3 = str22;
                            qn3 qn3Var2 = qn3Var;
                            switch (b1022) {
                                case 0:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    ep7.s1(i10).c4.edit().putBoolean("stories_" + str3, false).apply();
                                    bp3Var2.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf = trim.indexOf(" ");
                                    if (indexOf > 0) {
                                        trim = trim.substring(0, indexOf);
                                    }
                                    d51.b0(bp3Var2).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryMutedHint", null, 2131747468, trim)), null, null).j();
                                    break;
                                default:
                                    bp3 bp3Var3 = qn3Var2.S0;
                                    i11 = ((e) bp3Var3).currentAccount;
                                    ep7.s1(i11).c4.edit().putBoolean("stories_" + str3, true).apply();
                                    bp3Var3.getNotificationsController().c0(j, 0L, true);
                                    trim = user != null ? user.first_name.trim() : "";
                                    int indexOf2 = trim.indexOf(" ");
                                    if (indexOf2 > 0) {
                                        trim = trim.substring(0, indexOf2);
                                    }
                                    d51.b0(bp3Var3).V(Arrays.asList(user), cm.V2(on6.a0("NotificationsStoryUnmutedHint", null, 2131747465, trim)), null, null).j();
                                    break;
                            }
                        }
                    }, k0 && j > 0);
                    y56Var22.H();
                    final byte b112 = 0;
                    y56Var22.l(R.drawable.msg_stories_stealth2, on6.M0(2131743081, null), new Runnable() { // from class: on3
                        @Override // java.lang.Runnable
                        public final void run() {
                            f6c f6cVar;
                            int i10;
                            f6c f6cVar2;
                            byte b122 = b112;
                            byte b132 = 0;
                            View view2 = view;
                            qn3 qn3Var2 = qn3Var;
                            byte b14 = 1;
                            switch (b122) {
                                case 0:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ep7.s1(ztc.w0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof yl3) {
                                                bp3Var2.I0.i((yl3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = qn3Var2.getContext();
                                    f6cVar = ((e) bp3Var2).resourceProvider;
                                    xjb xjbVar = new xjb(context, 0.0f, 1, f6cVar);
                                    xjbVar.n1 = new pn3(qn3Var2, view2, b14);
                                    bp3Var2.showDialog(xjbVar);
                                    break;
                                default:
                                    Context context2 = qn3Var2.getContext();
                                    bp3 bp3Var3 = qn3Var2.S0;
                                    f6cVar2 = ((e) bp3Var3).resourceProvider;
                                    xjb xjbVar2 = new xjb(context2, 0.0f, 1, f6cVar2);
                                    xjbVar2.n1 = new pn3(qn3Var2, view2, b132);
                                    bp3Var3.showDialog(xjbVar2);
                                    break;
                            }
                        }
                    }, N3 && j > 0 && p2 && K2 && !G);
                    y56Var22.H();
                    if (N3) {
                    }
                    String M022 = on6.M0(2131743081, null);
                    final byte b122 = 1;
                    Runnable runnable2 = new Runnable() { // from class: on3
                        @Override // java.lang.Runnable
                        public final void run() {
                            f6c f6cVar;
                            int i10;
                            f6c f6cVar2;
                            byte b1222 = b122;
                            byte b132 = 0;
                            View view2 = view;
                            qn3 qn3Var2 = qn3Var;
                            byte b14 = 1;
                            switch (b1222) {
                                case 0:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    TL_stories.TL_storiesStealthMode tL_storiesStealthMode = ep7.s1(ztc.w0).O1().B;
                                    if (tL_storiesStealthMode != null) {
                                        i10 = ((e) bp3Var2).currentAccount;
                                        if (ConnectionsManager.getInstance(i10).getCurrentTime() < tL_storiesStealthMode.active_until_date) {
                                            if (view2 instanceof yl3) {
                                                bp3Var2.I0.i((yl3) view2, false);
                                                break;
                                            }
                                        }
                                    }
                                    Context context = qn3Var2.getContext();
                                    f6cVar = ((e) bp3Var2).resourceProvider;
                                    xjb xjbVar = new xjb(context, 0.0f, 1, f6cVar);
                                    xjbVar.n1 = new pn3(qn3Var2, view2, b14);
                                    bp3Var2.showDialog(xjbVar);
                                    break;
                                default:
                                    Context context2 = qn3Var2.getContext();
                                    bp3 bp3Var3 = qn3Var2.S0;
                                    f6cVar2 = ((e) bp3Var3).resourceProvider;
                                    xjb xjbVar2 = new xjb(context2, 0.0f, 1, f6cVar2);
                                    xjbVar2.n1 = new pn3(qn3Var2, view2, b132);
                                    bp3Var3.showDialog(xjbVar2);
                                    break;
                            }
                        }
                    };
                    if (z2) {
                    }
                    y56Var.H();
                    if (z) {
                    }
                    String M032 = on6.M0(2131754138, null);
                    final byte c2 = 1 == true ? 1 : 0;
                    y56Var.l(R.drawable.msg_archive, M032, new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = c2;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, z3);
                    y56Var.H();
                    final byte b132 = 2;
                    y56Var.l(R.drawable.msg_unarchive, on6.M0(2131743436, null), new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b132;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, z && bp3Var.N3());
                    y56Var.H();
                    b = 3;
                    y56Var.l(R.drawable.msg_delete, on6.M0(2131744272, null), new Runnable() { // from class: mn3
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i10;
                            byte b622 = b;
                            long j2 = j;
                            qn3 qn3Var2 = qn3Var;
                            switch (b622) {
                                case 0:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                case 1:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r8.N3(), (byte) 0), 200L);
                                    break;
                                case 2:
                                    cm.g3(new rm3(qn3Var2.S0, j, !r7.N3(), (byte) 0), 200L);
                                    break;
                                case 3:
                                    bp3 bp3Var2 = qn3Var2.S0;
                                    i10 = ((e) bp3Var2).currentAccount;
                                    l47.d0(i10).R1(j2);
                                    bp3Var2.getMessagesController().O1().l0(j2, true, false);
                                    break;
                                case 4:
                                    qn3Var2.S0.I0.j(j2);
                                    break;
                                case 5:
                                    qn3Var2.S0.presentFragment(zw1.ka(j2));
                                    break;
                                default:
                                    qn3Var2.S0.presentFragment(ProfileActivity.i3(j2));
                                    break;
                            }
                        }
                    }, z);
                } else if (bp3Var.U3) {
                    y56 y56Var3 = bp3Var.P0;
                    String M04 = on6.M0(2131754377, null);
                    int i10 = j6c.z8;
                    int i11 = j6c.y8;
                    y56Var3.a(R.drawable.msg_stories_add, null, M04, null, i10, i11, new ql3(qn3Var, b2));
                    bp3Var.P0.a(R.drawable.msg_stories_archive, null, on6.M0(2131754108, null), null, i10, i11, new ql3(qn3Var, b3));
                    bp3Var.P0.a(R.drawable.msg_stories_saved, null, on6.M0(2131745489, null), null, i10, i11, new ql3(qn3Var, b4));
                    b = 3;
                } else {
                    qn3 qn3Var2 = bp3Var.I0;
                    if (qn3Var2 != null) {
                        qn3Var2.n();
                    }
                }
                y56 y56Var4 = bp3Var.P0;
                y56Var4.i = b;
                y56Var4.d0(cm.M(-8.0f), cm.M(-10.0f));
                y56Var4.c0();
                return false;
            }
            uy0.H.a();
        }
        return false;
    }

    @Override // d04
    public final void e() {
        ContactsWidgetConfigActivity contactsWidgetConfigActivity = (ContactsWidgetConfigActivity) this.b;
        int i = ContactsWidgetConfigActivity.J;
        Intent intent = new Intent();
        intent.putExtra("appWidgetId", contactsWidgetConfigActivity.I);
        contactsWidgetConfigActivity.setResult(-1, intent);
        contactsWidgetConfigActivity.finish();
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        zqc G;
        Object obj;
        long j;
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 4:
                g53 g53Var = (g53) obj2;
                HashSet hashSet = g53Var.V1;
                if (!g53Var.W1 && (G = g53Var.X1.G(i - 1)) != null && (obj = G.H) != null) {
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
                    if (view instanceof yja) {
                        ((yja) view).c(hashSet.contains(Long.valueOf(j)), true);
                        break;
                    }
                }
                break;
            default:
                ((DataAutoDownloadActivity) obj2).x0(f, i, view);
                break;
        }
    }

    @Override // aj3
    public final void g(vc9 vc9Var) {
        v23 v23Var = (v23) this.b;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
        }
        v23Var.b.set((v23) vc9Var.get());
    }

    @Override // nr4
    public final void h(float f) {
        zyc zycVar = ((uyc) this.b).b;
        if (zycVar.f == f) {
            return;
        }
        zycVar.f = f;
        zycVar.c(false);
    }

    @Override // e6
    public final void i(Canvas canvas, float f, Rect rect, Paint paint) {
        ((uo3) this.b).S(canvas, f, rect, paint);
    }

    @Override // yj6
    public final void invoke(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case 13:
                ((qk) obj).t((dc4) obj2);
                break;
            case 14:
                ((qk) obj).onSeekStarted((pk) obj2);
                break;
            case 15:
                ((qk) obj).i((ud3) obj2);
                break;
            default:
                ((qk) obj).a((k57) obj2);
                break;
        }
    }

    @Override // f7b
    public final void m(b7b b7bVar, float f, float f2) {
        ((pz3) this.b).i(b7bVar, f, f2);
    }

    @Override // n4b
    public final void n(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        DataAutoDownloadActivity dataAutoDownloadActivity = (DataAutoDownloadActivity) ((w92) this.b).e;
        aw3 aw3Var = (aw3) dataAutoDownloadActivity.c.get(i);
        if (aw3Var == dataAutoDownloadActivity.H) {
            dataAutoDownloadActivity.e = 0;
        } else if (aw3Var == dataAutoDownloadActivity.I) {
            dataAutoDownloadActivity.e = 1;
        } else if (aw3Var == dataAutoDownloadActivity.J) {
            dataAutoDownloadActivity.e = 2;
        } else {
            dataAutoDownloadActivity.e = 3;
        }
        int i9 = dataAutoDownloadActivity.f;
        if (i9 == 0) {
            i8 = ((e) dataAutoDownloadActivity).currentAccount;
            bw3.q(i8).T = dataAutoDownloadActivity.e;
        } else if (i9 == 1) {
            i3 = ((e) dataAutoDownloadActivity).currentAccount;
            bw3.q(i3).U = dataAutoDownloadActivity.e;
        } else {
            i2 = ((e) dataAutoDownloadActivity).currentAccount;
            bw3.q(i2).V = dataAutoDownloadActivity.e;
        }
        i4 = ((e) dataAutoDownloadActivity).currentAccount;
        SharedPreferences.Editor edit = ep7.s1(i4).d4.edit();
        edit.putInt(dataAutoDownloadActivity.O, dataAutoDownloadActivity.e);
        edit.commit();
        i5 = ((e) dataAutoDownloadActivity).currentAccount;
        bw3.q(i5).g();
        for (int i10 = 0; i10 < 4; i10++) {
            bn9 bn9Var = dataAutoDownloadActivity.b;
            i6 = dataAutoDownloadActivity.photosRow;
            co9 N = bn9Var.N(i6 + i10);
            if (N != null) {
                w92 w92Var = dataAutoDownloadActivity.a;
                i7 = dataAutoDownloadActivity.photosRow;
                w92Var.t(N, i7 + i10);
            }
        }
        dataAutoDownloadActivity.M = true;
    }

    @Override // m8
    public final void o(KeyEvent keyEvent) {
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
            case 5:
                ((j53) obj2).invoke(obj);
                break;
            case 6:
                ((k63) obj2).invoke(obj);
                break;
            case 7:
                ((k63) obj2).invoke(obj);
                break;
            case 8:
                ((k63) obj2).invoke(obj);
                break;
            default:
                ((a73) obj2).invoke(obj);
                break;
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((ei2) obj).run();
                break;
            default:
                ((vz3) obj).a.d.p();
                break;
        }
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        return (Task) ((r23) this.b).call();
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        String str;
        String str2;
        p97 p97Var;
        String str3;
        int i;
        int i2;
        int i3;
        Throwable th;
        dq4 dq4Var;
        Task task;
        Task onSuccessTask;
        NetworkInfo activeNetworkInfo;
        nsa b;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.b;
        int i4 = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        aq4 aq4Var = (aq4) pp2Var.b(aq4.class);
        jq4 jq4Var = (jq4) pp2Var.b(jq4.class);
        b98 o = pp2Var.o(v23.class);
        b98 o2 = pp2Var.o(mk.class);
        b98 o3 = pp2Var.o(vq4.class);
        ExecutorService executorService = (ExecutorService) pp2Var.i(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) pp2Var.i(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) pp2Var.i(crashlyticsRegistrar.c);
        aq4Var.a();
        Context context = aq4Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 20.1.1 for " + packageName, null);
        p97 p97Var2 = new p97(executorService, executorService2);
        wk4 wk4Var = new wk4();
        String str4 = ((xa0) d49.a.b(context)).a;
        wk4Var.a = str4;
        File filesDir = context.getFilesDir();
        wk4Var.b = filesDir;
        if (str4.isEmpty()) {
            str = "FirebaseCrashlytics";
            str2 = ".com.google.firebase.crashlytics.files.v1";
        } else {
            StringBuilder sb = new StringBuilder(".crashlytics.v3");
            sb.append(File.separator);
            str = "FirebaseCrashlytics";
            sb.append(str4.length() > 40 ? yq2.k(str4) : str4.replaceAll("[^a-zA-Z0-9.]", "_"));
            str2 = sb.toString();
        }
        File file = new File(filesDir, str2);
        wk4.c(file);
        wk4Var.c = file;
        File file2 = new File(file, "open-sessions");
        wk4.c(file2);
        wk4Var.d = file2;
        File file3 = new File(file, "reports");
        wk4.c(file3);
        wk4Var.e = file3;
        File file4 = new File(file, "priority-reports");
        wk4.c(file4);
        wk4Var.f = file4;
        File file5 = new File(file, "native-reports");
        wk4.c(file5);
        wk4Var.h = file5;
        qa3 qa3Var = new qa3(aq4Var);
        dx5 dx5Var = new dx5(context, packageName, jq4Var, qa3Var);
        v23 v23Var = new v23(o);
        ok okVar = new ok(o2);
        p23 p23Var = new p23(qa3Var, wk4Var);
        er4 er4Var = er4.a;
        nra nraVar = nra.a;
        er4 er4Var2 = er4.a;
        cr4 a = er4.a(nraVar);
        if (a.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + nraVar + " already registered.");
        } else {
            a.b = p23Var;
            Log.d("FirebaseSessions", "Subscriber " + nraVar + " registered.");
            a.a.countDown();
        }
        String str5 = str;
        ef1 ef1Var = new ef1(aq4Var, dx5Var, v23Var, qa3Var, new nk(okVar), new nk(okVar), wk4Var, p23Var, new pf9((Object) o3, (byte) 3), p97Var2);
        p97 p97Var3 = (p97) ef1Var.n;
        aq4Var.a();
        String str6 = aq4Var.c.b;
        int e = yq2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = yq2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = yq2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            p97Var = p97Var3;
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
                    arrayList.add(new e31(stringArray[i6], stringArray2[i6], stringArray3[i6]));
                    i5 = i6 + 1;
                    str6 = str6;
                    p97Var3 = p97Var3;
                }
                p97Var = p97Var3;
                str3 = str6;
            } else {
                p97Var = p97Var3;
                str3 = str6;
                String format2 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable(str5, 3)) {
                    Log.d(str5, format2, null);
                }
            }
            i3 = 3;
            th = null;
        }
        String i7 = y40.i("Mapping file ID is: ", string);
        if (Log.isLoggable(str5, i3)) {
            Log.d(str5, i7, th);
        }
        int size = arrayList.size();
        int i8 = i;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            e31 e31Var = (e31) obj;
            String str7 = e31Var.a;
            String str8 = e31Var.b;
            String str9 = e31Var.c;
            int i9 = size;
            StringBuilder j = cyb.j("Build id for ", str7, " on ", str8, ": ");
            j.append(str9);
            String sb2 = j.toString();
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, sb2, null);
            }
            size = i9;
        }
        String str10 = str3;
        try {
            es a2 = es.a(context, dx5Var, str10, string, arrayList, new yk2(context, (byte) 25));
            String str11 = "Installer package name is: " + a2.d;
            if (Log.isLoggable(str5, 2)) {
                Log.v(str5, str11, null);
            }
            pvf pvfVar = new pvf((byte) 21);
            String str12 = a2.f;
            String str13 = a2.g;
            String d = dx5Var.d();
            ewe eweVar = new ewe();
            it8 it8Var = new it8(eweVar, (byte) 16);
            uu6 uu6Var = new uu6(wk4Var);
            Locale locale = Locale.US;
            ha5 ha5Var = new ha5(ny6.m("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str10, "/settings"), pvfVar);
            String str14 = Build.MANUFACTURER;
            String str15 = dx5.h;
            String r = nk4.r(str14.replaceAll(str15, ""), "/", Build.MODEL.replaceAll(str15, ""));
            String replaceAll = Build.VERSION.INCREMENTAL.replaceAll(str15, "");
            String replaceAll2 = Build.VERSION.RELEASE.replaceAll(str15, "");
            int e5 = yq2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (e5 == 0) {
                e5 = yq2.e(context, "com.crashlytics.android.build_id", "string");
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
            le1 le1Var = new le1(context, new ita(str10, r, replaceAll, replaceAll2, dx5Var, sb4.length() > 0 ? yq2.k(sb4) : null, str13, str12, xv2.h(d != null ? 4 : i2)), eweVar, it8Var, uu6Var, ha5Var, qa3Var);
            AtomicReference atomicReference = (AtomicReference) le1Var.h;
            AtomicReference atomicReference2 = (AtomicReference) le1Var.g;
            if (!((Context) le1Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((ita) le1Var.b).f) || (b = le1Var.b(i2)) == null) {
                nsa b2 = le1Var.b(3);
                if (b2 != null) {
                    atomicReference2.set(b2);
                    ((TaskCompletionSource) atomicReference.get()).trySetResult(b2);
                }
                qa3 qa3Var2 = (qa3) le1Var.f;
                Task task2 = qa3Var2.h.getTask();
                synchronized (qa3Var2.c) {
                    task = qa3Var2.d.getTask();
                }
                onSuccessTask = j36.c(task2, task).onSuccessTask((d43) p97Var2.b, new iga(le1Var, p97Var2, false, (byte) 2));
            } else {
                atomicReference2.set(b);
                ((TaskCompletionSource) atomicReference.get()).trySetResult(b);
                onSuccessTask = Tasks.forResult(null);
            }
            onSuccessTask.addOnFailureListener(executorService3, new cq4((byte) 4));
            wk4 wk4Var2 = (wk4) ef1Var.h;
            Context context2 = (Context) ef1Var.a;
            boolean c = yq2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", yq2.c(context2, "com.crashlytics.RequireBuildId", true));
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
                    wzb.b("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable(str5, 2)) {
                Log.v(str5, "Configured not to require a build ID.", null);
            }
            String str18 = new u71().a;
            try {
                byte b3 = 18;
                ef1Var.e = new yk2("crash_marker", wk4Var2, b3);
                ef1Var.d = new yk2("initialization_marker", wk4Var2, b3);
                p97 p97Var4 = p97Var;
                nu2 nu2Var = new nu2(str18, wk4Var2, p97Var4);
                yk2 yk2Var = new yk2(wk4Var2);
                lu4 lu4Var = new lu4(new a8b[]{new pvf((byte) 25)});
                ((b98) ((pf9) ef1Var.m).b).a(new ce8((byte) 26));
                ef1Var.f = new t23((Context) ef1Var.a, (dx5) ef1Var.g, (qa3) ef1Var.b, (wk4) ef1Var.h, (yk2) ef1Var.e, a2, nu2Var, yk2Var, kra.d((Context) ef1Var.a, (dx5) ef1Var.g, (wk4) ef1Var.h, a2, yk2Var, nu2Var, lu4Var, le1Var, (bb4) ef1Var.c, (p23) ef1Var.k, (p97) ef1Var.n), (v23) ef1Var.l, (nk) ef1Var.j, (p23) ef1Var.k, (p97) ef1Var.n);
                yk2 yk2Var2 = (yk2) ef1Var.d;
                boolean exists = new File((File) ((wk4) yk2Var2.c).c, (String) yk2Var2.b).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((d43) p97Var4.b).a.submit(new hl(ef1Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                t23 t23Var = (t23) ef1Var.f;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ((d43) t23Var.e.b).a(new xy2((Object) t23Var, (Object) str18, (byte) 4));
                c43 c43Var = new c43(new y2a((Object) t23Var, (byte) 25), le1Var, defaultUncaughtExceptionHandler, t23Var.j);
                t23Var.n = c43Var;
                Thread.setDefaultUncaughtExceptionHandler(c43Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    ((t23) ef1Var.f).c(str18);
                }
                if (!exists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Successfully configured exception handler.", null);
                    }
                    ((d43) p97Var4.b).a(new u23(ef1Var, le1Var, (byte) 0));
                } else {
                    if (Log.isLoggable(str5, 3)) {
                        Log.d(str5, "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    ef1Var.b(le1Var);
                }
            } catch (Exception e6) {
                Log.e(str5, "Crashlytics was not started due to an exception during initialization", e6);
                ef1Var.f = null;
            }
            dq4Var = new dq4(ef1Var);
        } catch (PackageManager.NameNotFoundException e7) {
            Log.e(str5, "Error retrieving app package info.", e7);
            dq4Var = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        if (currentTimeMillis2 > 16) {
            String n = wz8.n(currentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable(str5, 3)) {
                Log.d(str5, n, null);
            }
        }
        return dq4Var;
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
        byte b = this.a;
    }

    public /* synthetic */ lz2(pk pkVar, Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public /* synthetic */ lz2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // n4b
    public final void q() {
    }

    private final void j(View view, float f, float f2) {
    }

    private final void k(View view, float f, float f2) {
    }
}
