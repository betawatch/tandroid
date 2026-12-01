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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class cs0 extends e implements kr7 {
    public static final q53 F = new q53(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public rt c;
    public ds0 d;
    public bs0 e;
    public sqa f;
    public boolean h;
    public final wr0 n;
    public float r;
    public dp s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public cs0(Bundle bundle) {
        super(bundle);
        this.n = new wr0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static cs0 f0(int i, long j) {
        TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = fg7.s1(i).Y1(j);
        boolean z = r11.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new cs0(rw6.k(j, "user_id"));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 9));
        sqa a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(ue6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, ue6.M0(2131752979, null));
        this.f.e(2, R.drawable.msg_discussion, ue6.M0(2131752985, null));
        this.f.e(3, R.drawable.msg_search, ue6.M0(2131745554, null));
        this.f.e(4, R.drawable.msg_mute, ue6.M0(2131748060, null));
        this.f.e(5, R.drawable.msg_unmute, ue6.M0(2131743494, null));
        this.f.e(6, R.drawable.msg_share, ue6.M0(2131752955, null));
        this.f.e(7, R.drawable.msg_block2, ue6.M0(2131752980, null));
        this.f.e(8, R.drawable.msg_retry, ue6.M0(2131752968, null));
        this.f.e(9, R.drawable.menu_privacy_policy, ue6.M0(2131752986, null));
        this.f.e(10, R.drawable.msg_report, ue6.M0(2131745948, null));
        p0();
        this.c = new rt(this, context);
        this.d = new ds0(context, this.currentAccount, this.a, getResourceProvider(), new zr0(this));
        rt rtVar = this.c;
        ng0 ng0Var = new ng0(this, (byte) 12);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(rtVar, ng0Var);
        this.c.addView(this.d, vxe.c(-1.0f, -1));
        this.fragmentView = this.c;
        pg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new xr0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        bs0 bs0Var = new bs0(this, context, baseSimpleGlass);
        this.e = bs0Var;
        this.c.addView(bs0Var, vxe.c(-1.0f, -1));
        ul0 ul0Var = this.e.a;
        ul0Var.q(izd.l(getResourceProvider()));
        ul0Var.r(gl.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ds0 ds0Var;
        if (i == or7.E0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
                return;
            }
            return;
        }
        if (i == 2) {
            bs0 bs0Var = this.e;
            if (bs0Var != null) {
                bs0Var.c();
            }
            p0();
            return;
        }
        if (i != or7.r || (ds0Var = this.d) == null) {
            return;
        }
        ds0Var.j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final boolean e0() {
        if (getMessagesController().x0.indexOfKey(this.a) >= 0) {
            return true;
        }
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    public final void g0(int i) {
        boolean z;
        fg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(rw6.k(j, "user_id"), null));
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
                    String p = X1 == null ? null : rgc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().N2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, ue6.M0(2131752955, null)), 500);
                        return;
                    } catch (Exception e) {
                        zd4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    ij.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    wr0 wr0Var = new wr0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().t5(wr0Var, j);
                        return;
                    } else {
                        wr0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    iu0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        ig9.z0(this.currentAccount, getParentActivity(), p31.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        p31.A(this, z, getResourceProvider()).j();
        p0();
    }

    public final void h0(boolean z) {
        if (j0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        ov1 ov1Var = new ov1(bundle);
        presentFragment(ov1Var);
        if (z) {
            gl.e3(new yy(ov1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        dp dpVar = this.s;
        if (dpVar != null) {
            RectF rectF2 = (RectF) dpVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(gl.S1(rectF2.left, 0.0f, f), gl.S1(rectF2.top, 0.0f, f), gl.S1(rectF2.right, this.c.getWidth(), f), gl.S1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = gl.B(getThemedColor(etb.d6));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final ov1 j0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof ov1) {
                ov1 ov1Var = (ov1) eVar;
                if (ov1Var.a() == this.a) {
                    return ov1Var;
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new ok(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    public final float m0() {
        rt rtVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (rtVar = this.c) == null || rtVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        rt rtVar = this.c;
        if (rtVar != null) {
            rtVar.invalidate();
            this.d.invalidateOutline();
            ds0 ds0Var = this.d;
            dp dpVar = this.s;
            float f2 = 1.0f;
            ds0Var.setAlpha((dpVar == null || this.w) ? dpVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            lqa lqaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            lqaVar.setAlpha(f2);
        }
        bs0 bs0Var = this.e;
        if (bs0Var != null) {
            bs0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        sqa sqaVar = this.f;
        if (z) {
            sqaVar.S(i);
        } else {
            sqaVar.u(i);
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
        dp dpVar;
        ul0 ul0Var;
        ov1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !gl.P1()) {
            a actionBar = j0.getActionBar();
            er1 er1Var = j0.p1;
            Rect rect = new Rect();
            if (actionBar != null && er1Var != null && er1Var.getVisibility() == 0 && (ul0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                ul0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    dpVar = new dp((byte) 2);
                    RectF rectF = (RectF) dpVar.a;
                    dpVar.e = actionBar;
                    dpVar.f = er1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(er1Var.e, iArr, (RectF) dpVar.b);
                    k0(er1Var.getTitleTextView(), iArr, (RectF) dpVar.c);
                    k0(er1Var.getSubtitleTextView(), iArr, (RectF) dpVar.d);
                    if (dpVar != null && this.d != null) {
                        this.s = dpVar;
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
                        animatorSet.setInterpolator(!z ? F : q53.g);
                        animatorSet.addListener(new i8(this, dpVar, runnable, b));
                        this.y = animatorSet;
                        gv6 gv6Var = new gv6((Object) this, (Object) animatorSet, (Object) dpVar, (byte) 25);
                        if (!z) {
                            gl.e3(new as0(this, animatorSet, System.currentTimeMillis(), gv6Var), 16L);
                            return animatorSet;
                        }
                        gv6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        dpVar = null;
        if (dpVar != null) {
            this.s = dpVar;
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
            animatorSet.setInterpolator(!z ? F : q53.g);
            animatorSet.addListener(new i8(this, dpVar, runnable, b));
            this.y = animatorSet;
            gv6 gv6Var2 = new gv6((Object) this, (Object) animatorSet, (Object) dpVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        fg7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, or7.E0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, or7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, or7.E0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, or7.r);
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            ds0Var.setActive(true);
            this.d.j();
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            gl.e3(new wr0(this, (byte) 0), 32L);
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
        boolean z = r11.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        ds0 ds0Var = this.d;
        if (ds0Var != null) {
            if (tL_botProfileWidget != null) {
                ds0Var.setWidget(tL_botProfileWidget);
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
