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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mu0 extends e implements r28 {
    public static final k93 I = new k93(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public TLRPC.UserFull b;
    public xfa c;
    public nu0 d;
    public lu0 e;
    public c4b f;
    public boolean h;
    public final hu0 n;
    public float r;
    public fr s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public mu0(Bundle bundle) {
        super(bundle);
        this.n = new hu0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static mu0 m0(int i, long j) {
        TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
        if (b2 == null || !b2.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull c2 = cq7.w1(i).c2(j);
        boolean z = e41.a;
        if (c2 == null || c2.bot_profile_widget == null) {
            return null;
        }
        return new mu0(jz6.j(j, "user_id"));
    }

    public static void r0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        c4b a = this.simpleActionBar.F().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(uo6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, uo6.M0(2131752949, null));
        this.f.e(2, R.drawable.msg_discussion, uo6.M0(2131752955, null));
        this.f.e(3, R.drawable.msg_search, uo6.M0(2131745398, null));
        this.f.e(4, R.drawable.msg_mute, uo6.M0(2131747948, null));
        this.f.e(5, R.drawable.msg_unmute, uo6.M0(2131743298, null));
        this.f.e(6, R.drawable.msg_share, uo6.M0(2131752925, null));
        this.f.e(7, R.drawable.msg_block2, uo6.M0(2131752950, null));
        this.f.e(8, R.drawable.msg_retry, uo6.M0(2131752938, null));
        this.f.e(9, R.drawable.menu_privacy_policy, uo6.M0(2131752956, null));
        this.f.e(10, R.drawable.msg_report, uo6.M0(2131745793, null));
        x0();
        this.c = new xfa(this, context);
        this.d = new nu0(context, this.currentAccount, this.a, getResourceProvider(), new ju0(this));
        xfa xfaVar = this.c;
        wg0 wg0Var = new wg0(this, (byte) 14);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(xfaVar, wg0Var);
        this.c.addView(this.d, eff.c(-1.0f, -1));
        this.fragmentView = this.c;
        zi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new ud0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        lu0 lu0Var = new lu0(this, context, baseSimpleGlass);
        this.e = lu0Var;
        this.c.addView(lu0Var, eff.c(-1.0f, -1));
        ho0 ho0Var = this.e.a;
        ho0Var.q(che.m(getResourceProvider()));
        ho0Var.r(cn.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        nu0 nu0Var;
        if (i == v28.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                y0();
                x0();
                return;
            }
            return;
        }
        if (i == 2) {
            lu0 lu0Var = this.e;
            if (lu0Var != null) {
                lu0Var.c();
            }
            x0();
            return;
        }
        if (i != v28.r || (nu0Var = this.d) == null) {
            return;
        }
        nu0Var.j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = cn.B(getThemedColor(d7c.X5));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean l0() {
        if (getMessagesController().C0.indexOfKey(this.a) >= 0) {
            return true;
        }
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    public final void n0(int i) {
        boolean z;
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(jz6.j(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            o0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = b2 == null ? null : lvc.p(b2);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, uo6.M0(2131752925, null)), 500);
                        return;
                    } catch (Exception e) {
                        rk4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && b2 != null) {
                    el.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                }
                if (i == 8) {
                    hu0 hu0Var = new hu0(this, c == true ? 1 : 0);
                    if (l0()) {
                        getMessagesController().z5(hu0Var, j);
                        return;
                    } else {
                        hu0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    rw0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        gs9.A0(this.currentAccount, getParentActivity(), b61.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        b61.A(this, z, getResourceProvider()).j();
        x0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(boolean z) {
        if (q0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        wx1 wx1Var = new wx1(bundle);
        presentFragment(wx1Var);
        if (z) {
            cn.h3(new d10(wx1Var, (byte) 1), 300L);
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
        fr frVar;
        ho0 ho0Var;
        wx1 q0 = q0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (q0 != null && this.c != null && !cn.S1()) {
            a actionBar = q0.getActionBar();
            ot1 ot1Var = q0.t1;
            Rect rect = new Rect();
            if (actionBar != null && ot1Var != null && ot1Var.getVisibility() == 0 && (ho0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                ho0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    frVar = new fr((byte) 2);
                    RectF rectF = (RectF) frVar.a;
                    frVar.e = actionBar;
                    frVar.f = ot1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    r0(ot1Var.e, iArr, (RectF) frVar.b);
                    r0(ot1Var.getTitleTextView(), iArr, (RectF) frVar.c);
                    r0(ot1Var.getSubtitleTextView(), iArr, (RectF) frVar.d);
                    if (frVar != null && this.d != null) {
                        this.s = frVar;
                        this.w = false;
                        float f = 1.0f;
                        v0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new f0(this, (byte) 20));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? I : k93.g);
                        animatorSet.addListener(new k8(this, frVar, runnable, b));
                        this.y = animatorSet;
                        z47 z47Var = new z47((Object) this, (Object) animatorSet, (Object) frVar, (byte) 24);
                        if (!z) {
                            cn.h3(new ku0(this, animatorSet, System.currentTimeMillis(), z47Var), 16L);
                            return animatorSet;
                        }
                        z47Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        frVar = null;
        if (frVar != null) {
            this.s = frVar;
            this.w = false;
            float f3 = 1.0f;
            v0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new f0(this, (byte) 20));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? I : k93.g);
            animatorSet.addListener(new k8(this, frVar, runnable, b));
            this.y = animatorSet;
            z47 z47Var2 = new z47((Object) this, (Object) animatorSet, (Object) frVar, (byte) 24);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        cq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        TLRPC.UserFull c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().k3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, v28.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, v28.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v28.r);
        nu0 nu0Var = this.d;
        if (nu0Var != null) {
            nu0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        nu0 nu0Var = this.d;
        if (nu0Var != null) {
            nu0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nu0 nu0Var = this.d;
        if (nu0Var != null) {
            nu0Var.setActive(true);
            this.d.j();
        }
        x0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            cn.h3(new hu0(this, (byte) 0), 32L);
        }
    }

    public final void p0(RectF rectF) {
        fr frVar = this.s;
        if (frVar != null) {
            RectF rectF2 = (RectF) frVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(cn.V1(rectF2.left, 0.0f, f), cn.V1(rectF2.top, 0.0f, f), cn.V1(rectF2.right, this.c.getWidth(), f), cn.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final wx1 q0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof wx1) {
                wx1 wx1Var = (wx1) eVar;
                if (wx1Var.a() == this.a) {
                    return wx1Var;
                }
            }
        }
        return null;
    }

    public final void s0() {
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new km(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    public final float t0() {
        xfa xfaVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (xfaVar = this.c) == null || xfaVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(float f) {
        this.x = f;
        xfa xfaVar = this.c;
        if (xfaVar != null) {
            xfaVar.invalidate();
            this.d.invalidateOutline();
            nu0 nu0Var = this.d;
            fr frVar = this.s;
            float f2 = 1.0f;
            nu0Var.setAlpha((frVar == null || this.w) ? frVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            v3b v3bVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            v3bVar.setAlpha(f2);
        }
        lu0 lu0Var = this.e;
        if (lu0Var != null) {
            lu0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        c4b c4bVar = this.f;
        if (z) {
            c4bVar.S(i);
        } else {
            c4bVar.u(i);
        }
    }

    public final void x0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean l0 = l0();
        w0(4, !t2);
        w0(5, t2);
        w0(7, !l0);
        w0(8, l0);
    }

    public final void y0() {
        boolean z = e41.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        nu0 nu0Var = this.d;
        if (nu0Var != null) {
            if (tL_botProfileWidget != null) {
                nu0Var.setWidget(tL_botProfileWidget);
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
}
