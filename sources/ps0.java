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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ps0 extends e implements nt7 {
    public static final j63 F = new j63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public fu c;
    public qs0 d;
    public os0 e;
    public usa f;
    public boolean h;
    public final js0 n;
    public float r;
    public rp s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public ps0(Bundle bundle) {
        super(bundle);
        this.n = new js0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static ps0 f0(int i, long j) {
        TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = kh7.s1(i).Y1(j);
        boolean z = e21.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new ps0(wx6.k(j, "user_id"));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 9));
        usa a = this.simpleActionBar.D().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(ag6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, ag6.M0(2131752979, null));
        this.f.e(2, R.drawable.msg_discussion, ag6.M0(2131752985, null));
        this.f.e(3, R.drawable.msg_search, ag6.M0(2131745508, null));
        this.f.e(4, R.drawable.msg_mute, ag6.M0(2131748057, null));
        this.f.e(5, R.drawable.msg_unmute, ag6.M0(2131743445, null));
        this.f.e(6, R.drawable.msg_share, ag6.M0(2131752955, null));
        this.f.e(7, R.drawable.msg_block2, ag6.M0(2131752980, null));
        this.f.e(8, R.drawable.msg_retry, ag6.M0(2131752968, null));
        this.f.e(9, R.drawable.menu_privacy_policy, ag6.M0(2131752986, null));
        this.f.e(10, R.drawable.msg_report, ag6.M0(2131745903, null));
        p0();
        this.c = new fu(this, context);
        this.d = new qs0(context, this.currentAccount, this.a, getResourceProvider(), new ms0(this));
        fu fuVar = this.c;
        bh0 bh0Var = new bh0(this, (byte) 12);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(fuVar, bh0Var);
        this.c.addView(this.d, j0f.c(-1.0f, -1));
        this.fragmentView = this.c;
        dh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new ks0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        os0 os0Var = new os0(this, context, baseSimpleGlass);
        this.e = os0Var;
        this.c.addView(os0Var, j0f.c(-1.0f, -1));
        hm0 hm0Var = this.e.a;
        hm0Var.q(x1e.l(getResourceProvider()));
        hm0Var.r(pl.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qs0 qs0Var;
        if (i == rt7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
                return;
            }
            return;
        }
        if (i == 2) {
            os0 os0Var = this.e;
            if (os0Var != null) {
                os0Var.c();
            }
            p0();
            return;
        }
        if (i != rt7.r || (qs0Var = this.d) == null) {
            return;
        }
        qs0Var.j();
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
        kh7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(wx6.k(j, "user_id"), null));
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
                    String p = X1 == null ? null : bjc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().P2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, ag6.M0(2131752955, null)), 500);
                        return;
                    } catch (Exception e) {
                        ef4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    rj.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    js0 js0Var = new js0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().u5(js0Var, j);
                        return;
                    } else {
                        js0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    vu0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        di9.z0(this.currentAccount, getParentActivity(), c41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        c41.A(this, z, getResourceProvider()).j();
        p0();
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        bw1 bw1Var = new bw1(bundle);
        presentFragment(bw1Var);
        if (z) {
            pl.f3(new mz(bw1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        rp rpVar = this.s;
        if (rpVar != null) {
            RectF rectF2 = (RectF) rpVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(pl.T1(rectF2.left, 0.0f, f), pl.T1(rectF2.top, 0.0f, f), pl.T1(rectF2.right, this.c.getWidth(), f), pl.T1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = pl.B(getThemedColor(lvb.d6));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final bw1 j0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof bw1) {
                bw1 bw1Var = (bw1) eVar;
                if (bw1Var.a() == this.a) {
                    return bw1Var;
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new xk(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
    }

    public final float m0() {
        fu fuVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (fuVar = this.c) == null || fuVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        fu fuVar = this.c;
        if (fuVar != null) {
            fuVar.invalidate();
            this.d.invalidateOutline();
            qs0 qs0Var = this.d;
            rp rpVar = this.s;
            float f2 = 1.0f;
            qs0Var.setAlpha((rpVar == null || this.w) ? rpVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            nsa nsaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            nsaVar.setAlpha(f2);
        }
        os0 os0Var = this.e;
        if (os0Var != null) {
            os0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        usa usaVar = this.f;
        if (z) {
            usaVar.S(i);
        } else {
            usaVar.u(i);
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
        rp rpVar;
        hm0 hm0Var;
        bw1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !pl.Q1()) {
            a actionBar = j0.getActionBar();
            rr1 rr1Var = j0.p1;
            Rect rect = new Rect();
            if (actionBar != null && rr1Var != null && rr1Var.getVisibility() == 0 && (hm0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                hm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    rpVar = new rp((byte) 2);
                    RectF rectF = (RectF) rpVar.a;
                    rpVar.e = actionBar;
                    rpVar.f = rr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(rr1Var.e, iArr, (RectF) rpVar.b);
                    k0(rr1Var.getTitleTextView(), iArr, (RectF) rpVar.c);
                    k0(rr1Var.getSubtitleTextView(), iArr, (RectF) rpVar.d);
                    if (rpVar != null && this.d != null) {
                        this.s = rpVar;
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
                        animatorSet.setInterpolator(!z ? F : j63.g);
                        animatorSet.addListener(new j8(this, rpVar, runnable, b));
                        this.y = animatorSet;
                        lw6 lw6Var = new lw6((Object) this, (Object) animatorSet, (Object) rpVar, (byte) 25);
                        if (!z) {
                            pl.f3(new ns0(this, animatorSet, System.currentTimeMillis(), lw6Var), 16L);
                            return animatorSet;
                        }
                        lw6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        rpVar = null;
        if (rpVar != null) {
            this.s = rpVar;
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
            animatorSet.setInterpolator(!z ? F : j63.g);
            animatorSet.addListener(new j8(this, rpVar, runnable, b));
            this.y = animatorSet;
            lw6 lw6Var2 = new lw6((Object) this, (Object) animatorSet, (Object) rpVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kh7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, rt7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, rt7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, rt7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, rt7.r);
        qs0 qs0Var = this.d;
        if (qs0Var != null) {
            qs0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        qs0 qs0Var = this.d;
        if (qs0Var != null) {
            qs0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        qs0 qs0Var = this.d;
        if (qs0Var != null) {
            qs0Var.setActive(true);
            this.d.j();
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            pl.f3(new js0(this, (byte) 0), 32L);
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
        boolean z = e21.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        qs0 qs0Var = this.d;
        if (qs0Var != null) {
            if (tL_botProfileWidget != null) {
                qs0Var.setWidget(tL_botProfileWidget);
                this.d.j();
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
