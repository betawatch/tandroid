// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.PixelCopy;
import android.view.RoundedCorner;
import android.view.View;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class us0 extends e implements ut7 {
    public static final n63 F = new n63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public ku c;
    public vs0 d;
    public ts0 e;
    public hta f;
    public boolean h;
    public final os0 n;
    public float r;
    public wp s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public us0(Bundle bundle) {
        super(bundle);
        this.n = new os0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static us0 f0(int i, long j) {
        TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = qh7.s1(i).Y1(j);
        boolean z = j21.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new us0(ez6.k(j, "user_id"));
    }

    public static void k0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        rectF.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], view.getWidth() + r2, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 9));
        hta a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(fg6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, fg6.M0(2131752980, null));
        this.f.e(2, R.drawable.msg_discussion, fg6.M0(2131752986, null));
        this.f.e(3, R.drawable.msg_search, fg6.M0(2131745509, null));
        this.f.e(4, R.drawable.msg_mute, fg6.M0(2131748058, null));
        this.f.e(5, R.drawable.msg_unmute, fg6.M0(2131743446, null));
        this.f.e(6, R.drawable.msg_share, fg6.M0(2131752956, null));
        this.f.e(7, R.drawable.msg_block2, fg6.M0(2131752981, null));
        this.f.e(8, R.drawable.msg_retry, fg6.M0(2131752969, null));
        this.f.e(9, R.drawable.menu_privacy_policy, fg6.M0(2131752987, null));
        this.f.e(10, R.drawable.msg_report, fg6.M0(2131745904, null));
        p0();
        this.c = new ku(this, context);
        this.d = new vs0(context, this.currentAccount, this.a, getResourceProvider(), new rs0(this));
        ku kuVar = this.c;
        wh0 wh0Var = new wh0(this, (byte) 11);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(kuVar, wh0Var);
        this.c.addView(this.d, n0f.c(-1.0f, -1));
        this.fragmentView = this.c;
        hh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new ps0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        ts0 ts0Var = new ts0(this, context, baseSimpleGlass);
        this.e = ts0Var;
        this.c.addView(ts0Var, n0f.c(-1.0f, -1));
        lm0 lm0Var = this.e.a;
        lm0Var.q(c2e.l(getResourceProvider()));
        lm0Var.r(ul.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vs0 vs0Var;
        if (i == yt7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
                return;
            }
            return;
        }
        if (i == 2) {
            ts0 ts0Var = this.e;
            if (ts0Var != null) {
                ts0Var.c();
            }
            p0();
            return;
        }
        if (i != yt7.r || (vs0Var = this.d) == null) {
            return;
        }
        vs0Var.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final boolean e0() {
        if (getMessagesController().z0.indexOfKey(this.a) >= 0) {
            return true;
        }
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    public final void g0(int i) {
        boolean z;
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(ez6.k(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            h0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = X1 == null ? null : ijc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().P2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, fg6.M0(2131752956, null)), 500);
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    xj.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    os0 os0Var = new os0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().u5(os0Var, j);
                        return;
                    } else {
                        os0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    av0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        oi9.z0(this.currentAccount, getParentActivity(), h41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        h41.A(this, z, getResourceProvider()).j();
        p0();
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        gw1 gw1Var = new gw1(bundle);
        presentFragment(gw1Var);
        if (z) {
            ul.f3(new rz(gw1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        wp wpVar = this.s;
        if (wpVar != null) {
            RectF rectF2 = (RectF) wpVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(ul.T1(rectF2.left, 0.0f, f), ul.T1(rectF2.top, 0.0f, f), ul.T1(rectF2.right, this.c.getWidth(), f), ul.T1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = ul.B(getThemedColor(svb.d6));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final gw1 j0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof gw1) {
                gw1 gw1Var = (gw1) eVar;
                if (gw1Var.a() == this.a) {
                    return gw1Var;
                }
            }
        }
        return null;
    }

    public final void l0() {
        if (Build.VERSION.SDK_INT < 26 || this.c == null || getParentActivity() == null || !this.c.isAttachedToWindow()) {
            return;
        }
        int[] iArr = new int[2];
        this.c.getLocationInWindow(iArr);
        int max = Math.max(1, this.d.x.top);
        int i = iArr[0];
        Rect rect = new Rect(i, iArr[1], this.c.getWidth() + i, iArr[1] + max);
        if (rect.width() > 0) {
            Bitmap createBitmap = Bitmap.createBitmap(16, 4, Bitmap.Config.ARGB_8888);
            try {
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new cl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    public final float m0() {
        ku kuVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (kuVar = this.c) == null || kuVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        ku kuVar = this.c;
        if (kuVar != null) {
            kuVar.invalidate();
            this.d.invalidateOutline();
            vs0 vs0Var = this.d;
            wp wpVar = this.s;
            float f2 = 1.0f;
            vs0Var.setAlpha((wpVar == null || this.w) ? wpVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            ata ataVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            ataVar.setAlpha(f2);
        }
        ts0 ts0Var = this.e;
        if (ts0Var != null) {
            ts0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        hta htaVar = this.f;
        if (z) {
            htaVar.S(i);
        } else {
            htaVar.u(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        wp wpVar;
        lm0 lm0Var;
        gw1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !ul.Q1()) {
            a actionBar = j0.getActionBar();
            xr1 xr1Var = j0.p1;
            Rect rect = new Rect();
            if (actionBar != null && xr1Var != null && xr1Var.getVisibility() == 0 && (lm0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                lm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    wpVar = new wp((byte) 2);
                    RectF rectF = (RectF) wpVar.a;
                    wpVar.e = actionBar;
                    wpVar.f = xr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(xr1Var.e, iArr, (RectF) wpVar.b);
                    k0(xr1Var.getTitleTextView(), iArr, (RectF) wpVar.c);
                    k0(xr1Var.getSubtitleTextView(), iArr, (RectF) wpVar.d);
                    if (wpVar != null && this.d != null) {
                        this.s = wpVar;
                        this.w = false;
                        float f = 1.0f;
                        n0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new g0(this, (byte) 19));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? F : n63.g);
                        animatorSet.addListener(new k8(this, wpVar, runnable, b));
                        this.y = animatorSet;
                        rw6 rw6Var = new rw6((Object) this, (Object) animatorSet, (Object) wpVar, (byte) 25);
                        if (!z) {
                            ul.f3(new ss0(this, animatorSet, System.currentTimeMillis(), rw6Var), 16L);
                            return animatorSet;
                        }
                        rw6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        wpVar = null;
        if (wpVar != null) {
            this.s = wpVar;
            this.w = false;
            float f3 = 1.0f;
            n0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new g0(this, (byte) 19));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? F : n63.g);
            animatorSet.addListener(new k8(this, wpVar, runnable, b));
            this.y = animatorSet;
            rw6 rw6Var2 = new rw6((Object) this, (Object) animatorSet, (Object) wpVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        qh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 == null) {
            return false;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        this.b = Y1;
        if (Y1 == null) {
            getMessagesController().f3(X1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, yt7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, yt7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yt7.r);
        vs0 vs0Var = this.d;
        if (vs0Var != null) {
            vs0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        vs0 vs0Var = this.d;
        if (vs0Var != null) {
            vs0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        vs0 vs0Var = this.d;
        if (vs0Var != null) {
            vs0Var.setActive(true);
            this.d.k();
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            ul.f3(new os0(this, (byte) 0), 32L);
        }
    }

    public final void p0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean e0 = e0();
        o0(4, !p2);
        o0(5, p2);
        o0(7, !e0);
        o0(8, e0);
    }

    public final void q0() {
        boolean z = j21.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        vs0 vs0Var = this.d;
        if (vs0Var != null) {
            if (tL_botProfileWidget != null) {
                vs0Var.setWidget(tL_botProfileWidget);
                this.d.k();
            } else {
                if (userFull == null || this.h || this.finishing) {
                    return;
                }
                this.h = true;
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", this.a);
                presentFragment(new ProfileActivity(bundle, null), true);
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
