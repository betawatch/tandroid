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
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kt0 extends e implements uv7 {
    public static final h63 I = new h63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public rzc b;
    public u6a c;
    public lt0 d;
    public jt0 e;
    public tta f;
    public boolean h;
    public final gt0 n;
    public float r;
    public qq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public kt0(Bundle bundle) {
        super(bundle);
        this.n = new gt0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static kt0 n0(int i, long j) {
        qzc b2 = gj7.w1(i).b2(Long.valueOf(j));
        if (b2 == null || !b2.bot || z.a()) {
            return null;
        }
        rzc c2 = gj7.w1(i).c2(j);
        boolean z = y21.a;
        if (c2 == null || c2.bot_profile_widget == null) {
            return null;
        }
        return new kt0(ss6.k(j, "user_id"));
    }

    public static void s0(View view, int[] iArr, RectF rectF) {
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 10));
        tta a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(ki6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, ki6.M0(2131752949, null));
        this.f.e(2, R.drawable.msg_discussion, ki6.M0(2131752955, null));
        this.f.e(3, R.drawable.msg_search, ki6.M0(2131745398, null));
        this.f.e(4, R.drawable.msg_mute, ki6.M0(2131747948, null));
        this.f.e(5, R.drawable.msg_unmute, ki6.M0(2131743298, null));
        this.f.e(6, R.drawable.msg_share, ki6.M0(2131752925, null));
        this.f.e(7, R.drawable.msg_block2, ki6.M0(2131752950, null));
        this.f.e(8, R.drawable.msg_retry, ki6.M0(2131752938, null));
        this.f.e(9, R.drawable.menu_privacy_policy, ki6.M0(2131752956, null));
        this.f.e(10, R.drawable.msg_report, ki6.M0(2131745793, null));
        x0();
        this.c = new u6a(this, context);
        this.d = new lt0(context, this.currentAccount, this.a, getResourceProvider(), new pp6(this, (byte) 9));
        u6a u6aVar = this.c;
        ag0 ag0Var = new ag0(this, (byte) 14);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(u6aVar, ag0Var);
        this.c.addView(this.d, nqh.c(-1.0f, -1));
        this.fragmentView = this.c;
        di0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new cd0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        jt0 jt0Var = new jt0(this, context, baseSimpleGlass);
        this.e = jt0Var;
        this.c.addView(jt0Var, nqh.c(-1.0f, -1));
        in0 in0Var = this.e.a;
        in0Var.q(ksg.m(getResourceProvider()));
        in0Var.r(nm.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        lt0 lt0Var;
        if (i == yv7.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (rzc) objArr[1];
                y0();
                x0();
                return;
            }
            return;
        }
        if (i == 2) {
            jt0 jt0Var = this.e;
            if (jt0Var != null) {
                jt0Var.c();
            }
            x0();
            return;
        }
        if (i != yv7.r || (lt0Var = this.d) == null) {
            return;
        }
        lt0Var.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = nm.B(getThemedColor(aje.X5));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final boolean m0() {
        if (getMessagesController().C0.indexOfKey(this.a) >= 0) {
            return true;
        }
        rzc rzcVar = this.b;
        return rzcVar != null && rzcVar.blocked;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i) {
        boolean z;
        gj7 messagesController = getMessagesController();
        long j = this.a;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(ss6.k(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            p0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = b2 == null ? null : n6f.p(b2);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, ki6.M0(2131752925, null)), 500);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && b2 != null) {
                    qk.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                }
                if (i == 8) {
                    gt0 gt0Var = new gt0(this, c == true ? 1 : 0);
                    if (m0()) {
                        getMessagesController().A5(gt0Var, j);
                        return;
                    } else {
                        gt0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    nv0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        uj9.A0(this.currentAccount, getParentActivity(), u41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        u41.A(this, z, getResourceProvider()).j();
        x0();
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
        qq qqVar;
        in0 in0Var;
        yv1 r0 = r0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (r0 != null && this.c != null && !nm.S1()) {
            a actionBar = r0.getActionBar();
            xr1 xr1Var = r0.t1;
            Rect rect = new Rect();
            if (actionBar != null && xr1Var != null && xr1Var.getVisibility() == 0 && (in0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                in0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    qqVar = new qq((byte) 2);
                    RectF rectF = (RectF) qqVar.a;
                    qqVar.e = actionBar;
                    qqVar.f = xr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    s0(xr1Var.e, iArr, (RectF) qqVar.b);
                    s0(xr1Var.getTitleTextView(), iArr, (RectF) qqVar.c);
                    s0(xr1Var.getSubtitleTextView(), iArr, (RectF) qqVar.d);
                    if (qqVar != null && this.d != null) {
                        this.s = qqVar;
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
                        animatorSet.setInterpolator(!z ? I : h63.g);
                        animatorSet.addListener(new i8(this, qqVar, runnable, b));
                        this.y = animatorSet;
                        jy6 jy6Var = new jy6((Object) this, (Object) animatorSet, (Object) qqVar, (byte) 24);
                        if (!z) {
                            nm.i3(new it0(this, animatorSet, System.currentTimeMillis(), jy6Var), 16L);
                            return animatorSet;
                        }
                        jy6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        qqVar = null;
        if (qqVar != null) {
            this.s = qqVar;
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
            animatorSet.setInterpolator(!z ? I : h63.g);
            animatorSet.addListener(new i8(this, qqVar, runnable, b));
            this.y = animatorSet;
            jy6 jy6Var2 = new jy6((Object) this, (Object) animatorSet, (Object) qqVar, (byte) 24);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        gj7 messagesController = getMessagesController();
        long j = this.a;
        qzc b2 = messagesController.b2(Long.valueOf(j));
        if (b2 == null) {
            return false;
        }
        rzc c2 = getMessagesController().c2(j);
        this.b = c2;
        if (c2 == null) {
            getMessagesController().k3(b2, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, yv7.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, yv7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, yv7.r);
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.f();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            lt0Var.setActive(true);
            this.d.k();
        }
        x0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            nm.i3(new gt0(this, (byte) 0), 32L);
        }
    }

    public final void p0(boolean z) {
        if (r0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        yv1 yv1Var = new yv1(bundle);
        presentFragment(yv1Var);
        if (z) {
            nm.i3(new m00(yv1Var, (byte) 1), 300L);
        }
    }

    public final void q0(RectF rectF) {
        qq qqVar = this.s;
        if (qqVar != null) {
            RectF rectF2 = (RectF) qqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(nm.V1(rectF2.left, 0.0f, f), nm.V1(rectF2.top, 0.0f, f), nm.V1(rectF2.right, this.c.getWidth(), f), nm.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final yv1 r0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (yv1Var.a() == this.a) {
                    return yv1Var;
                }
            }
        }
        return null;
    }

    public final void t0() {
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new vl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    public final float u0() {
        u6a u6aVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (u6aVar = this.c) == null || u6aVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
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
        u6a u6aVar = this.c;
        if (u6aVar != null) {
            u6aVar.invalidate();
            this.d.invalidateOutline();
            lt0 lt0Var = this.d;
            qq qqVar = this.s;
            float f2 = 1.0f;
            lt0Var.setAlpha((qqVar == null || this.w) ? qqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            mta mtaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            mtaVar.setAlpha(f2);
        }
        jt0 jt0Var = this.e;
        if (jt0Var != null) {
            jt0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        tta ttaVar = this.f;
        if (z) {
            ttaVar.S(i);
        } else {
            ttaVar.u(i);
        }
    }

    public final void x0() {
        if (this.f == null) {
            return;
        }
        boolean t2 = getMessagesController().t2(this.a, 0L, null);
        boolean m0 = m0();
        w0(4, !t2);
        w0(5, t2);
        w0(7, !m0);
        w0(8, m0);
    }

    public final void y0() {
        boolean z = y21.a;
        rzc rzcVar = this.b;
        nrb nrbVar = rzcVar != null ? rzcVar.bot_profile_widget : null;
        lt0 lt0Var = this.d;
        if (lt0Var != null) {
            if (nrbVar != null) {
                lt0Var.setWidget(nrbVar);
                this.d.k();
            } else {
                if (rzcVar == null || this.h || this.finishing) {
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
