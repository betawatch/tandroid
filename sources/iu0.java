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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iu0 extends e implements a38 {
    public static final d93 I = new d93(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public TLRPC.UserFull b;
    public pga c;
    public ju0 d;
    public hu0 e;
    public u4b f;
    public boolean h;
    public final du0 n;
    public float r;
    public dr s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public iu0(Bundle bundle) {
        super(bundle);
        this.n = new du0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static iu0 n0(int i, long j) {
        TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
        if (b2 == null || !b2.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull c2 = kq7.w1(i).c2(j);
        boolean z = a41.a;
        if (c2 == null || c2.bot_profile_widget == null) {
            return null;
        }
        return new iu0(qz6.j(j, "user_id"));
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
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 10));
        u4b a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(qo6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, qo6.M0(2131752949, null));
        this.f.e(2, R.drawable.msg_discussion, qo6.M0(2131752955, null));
        this.f.e(3, R.drawable.msg_search, qo6.M0(2131745398, null));
        this.f.e(4, R.drawable.msg_mute, qo6.M0(2131747948, null));
        this.f.e(5, R.drawable.msg_unmute, qo6.M0(2131743298, null));
        this.f.e(6, R.drawable.msg_share, qo6.M0(2131752925, null));
        this.f.e(7, R.drawable.msg_block2, qo6.M0(2131752950, null));
        this.f.e(8, R.drawable.msg_retry, qo6.M0(2131752938, null));
        this.f.e(9, R.drawable.menu_privacy_policy, qo6.M0(2131752956, null));
        this.f.e(10, R.drawable.msg_report, qo6.M0(2131745793, null));
        x0();
        this.c = new pga(this, context);
        this.d = new ju0(context, this.currentAccount, this.a, getResourceProvider(), new fu0(this));
        pga pgaVar = this.c;
        tg0 tg0Var = new tg0(this, (byte) 14);
        WeakHashMap weakHashMap = sne.a;
        kne.i(pgaVar, tg0Var);
        this.c.addView(this.d, tzg.c(-1.0f, -1));
        this.fragmentView = this.c;
        wi0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new sd0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        hu0 hu0Var = new hu0(this, context, baseSimpleGlass);
        this.e = hu0Var;
        this.c.addView(hu0Var, tzg.c(-1.0f, -1));
        eo0 eo0Var = this.e.a;
        eo0Var.q(r1g.m(getResourceProvider()));
        eo0Var.r(an.M(6.0f));
        this.e.c();
        y0();
        return this.fragmentView;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ju0 ju0Var;
        if (i == e38.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                y0();
                x0();
                return;
            }
            return;
        }
        if (i == 2) {
            hu0 hu0Var = this.e;
            if (hu0Var != null) {
                hu0Var.c();
            }
            x0();
            return;
        }
        if (i != e38.r || (ju0Var = this.d) == null) {
            return;
        }
        ju0Var.j();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = an.B(getThemedColor(ord.X5));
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
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i) {
        boolean z;
        kq7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User b2 = messagesController.b2(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(qz6.j(j, "user_id"), null));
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
                    String p = b2 == null ? null : zfe.p(b2);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, qo6.M0(2131752925, null)), 500);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && b2 != null) {
                    dl.r(this, false, null, b2, false, true, false, true, new n(this, b2, (byte) 23));
                    return;
                }
                if (i == 8) {
                    du0 du0Var = new du0(this, c == true ? 1 : 0);
                    if (m0()) {
                        getMessagesController().A5(du0Var, j);
                        return;
                    } else {
                        du0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    nw0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        zs9.A0(this.currentAccount, getParentActivity(), x51.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        x51.A(this, z, getResourceProvider()).j();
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
        dr drVar;
        eo0 eo0Var;
        rx1 r0 = r0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (r0 != null && this.c != null && !an.S1()) {
            a actionBar = r0.getActionBar();
            kt1 kt1Var = r0.t1;
            Rect rect = new Rect();
            if (actionBar != null && kt1Var != null && kt1Var.getVisibility() == 0 && (eo0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                eo0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    drVar = new dr((byte) 2);
                    RectF rectF = (RectF) drVar.a;
                    drVar.e = actionBar;
                    drVar.f = kt1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    s0(kt1Var.e, iArr, (RectF) drVar.b);
                    s0(kt1Var.getTitleTextView(), iArr, (RectF) drVar.c);
                    s0(kt1Var.getSubtitleTextView(), iArr, (RectF) drVar.d);
                    if (drVar != null && this.d != null) {
                        this.s = drVar;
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
                        animatorSet.setInterpolator(!z ? I : d93.g);
                        animatorSet.addListener(new k8(this, drVar, runnable, b));
                        this.y = animatorSet;
                        h57 h57Var = new h57((Object) this, (Object) animatorSet, (Object) drVar, (byte) 24);
                        if (!z) {
                            an.i3(new gu0(this, animatorSet, System.currentTimeMillis(), h57Var), 16L);
                            return animatorSet;
                        }
                        h57Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        drVar = null;
        if (drVar != null) {
            this.s = drVar;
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
            animatorSet.setInterpolator(!z ? I : d93.g);
            animatorSet.addListener(new k8(this, drVar, runnable, b));
            this.y = animatorSet;
            h57 h57Var2 = new h57((Object) this, (Object) animatorSet, (Object) drVar, (byte) 24);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        kq7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, e38.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, e38.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.r);
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            ju0Var.setActive(true);
            this.d.j();
        }
        x0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            an.i3(new du0(this, (byte) 0), 32L);
        }
    }

    public final void p0(boolean z) {
        if (r0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        rx1 rx1Var = new rx1(bundle);
        presentFragment(rx1Var);
        if (z) {
            an.i3(new b10(rx1Var, (byte) 1), 300L);
        }
    }

    public final void q0(RectF rectF) {
        dr drVar = this.s;
        if (drVar != null) {
            RectF rectF2 = (RectF) drVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(an.V1(rectF2.left, 0.0f, f), an.V1(rectF2.top, 0.0f, f), an.V1(rectF2.right, this.c.getWidth(), f), an.V1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final rx1 r0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof rx1) {
                rx1 rx1Var = (rx1) eVar;
                if (rx1Var.a() == this.a) {
                    return rx1Var;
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new im(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    public final float u0() {
        pga pgaVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (pgaVar = this.c) == null || pgaVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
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
        pga pgaVar = this.c;
        if (pgaVar != null) {
            pgaVar.invalidate();
            this.d.invalidateOutline();
            ju0 ju0Var = this.d;
            dr drVar = this.s;
            float f2 = 1.0f;
            ju0Var.setAlpha((drVar == null || this.w) ? drVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            n4b n4bVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            n4bVar.setAlpha(f2);
        }
        hu0 hu0Var = this.e;
        if (hu0Var != null) {
            hu0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void w0(int i, boolean z) {
        u4b u4bVar = this.f;
        if (z) {
            u4bVar.S(i);
        } else {
            u4bVar.u(i);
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
        boolean z = a41.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        ju0 ju0Var = this.d;
        if (ju0Var != null) {
            if (tL_botProfileWidget != null) {
                ju0Var.setWidget(tL_botProfileWidget);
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
