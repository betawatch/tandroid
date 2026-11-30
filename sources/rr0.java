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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class rr0 extends e implements ap7 {
    public static final t43 F = new t43(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public st c;
    public sr0 d;
    public qr0 e;
    public doa f;
    public boolean h;
    public final lr0 n;
    public float r;
    public ep s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public rr0(Bundle bundle) {
        super(bundle);
        this.n = new lr0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static rr0 d0(int i, long j) {
        TLRPC.User X1 = ce7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = ce7.s1(i).Y1(j);
        boolean z = g11.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new rr0(uv6.k(j, "user_id"));
    }

    public static void i0(View view, int[] iArr, RectF rectF) {
        if (view == null) {
            return;
        }
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        rectF.set(iArr2[0] - iArr[0], iArr2[1] - iArr[1], view.getWidth() + r2, view.getHeight() + (iArr2[1] - iArr[1]));
    }

    public final boolean c0() {
        if (getMessagesController().x0.indexOfKey(this.a) >= 0) {
            return true;
        }
        TLRPC.UserFull userFull = this.b;
        return userFull != null && userFull.blocked;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 9));
        doa a = this.simpleActionBar.v().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(sc6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, sc6.M0(2131752979, null));
        this.f.e(2, R.drawable.msg_discussion, sc6.M0(2131752985, null));
        this.f.e(3, R.drawable.msg_search, sc6.M0(2131745556, null));
        this.f.e(4, R.drawable.msg_mute, sc6.M0(2131748060, null));
        this.f.e(5, R.drawable.msg_unmute, sc6.M0(2131743496, null));
        this.f.e(6, R.drawable.msg_share, sc6.M0(2131752955, null));
        this.f.e(7, R.drawable.msg_block2, sc6.M0(2131752980, null));
        this.f.e(8, R.drawable.msg_retry, sc6.M0(2131752968, null));
        this.f.e(9, R.drawable.menu_privacy_policy, sc6.M0(2131752986, null));
        this.f.e(10, R.drawable.msg_report, sc6.M0(2131745950, null));
        n0();
        this.c = new st(this, context);
        this.d = new sr0(context, this.currentAccount, this.a, getResourceProvider(), new or0(this));
        st stVar = this.c;
        tg0 tg0Var = new tg0(this, (byte) 11);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(stVar, tg0Var);
        this.c.addView(this.d, que.c(-1.0f, -1));
        this.fragmentView = this.c;
        eg0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.i(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new mr0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        qr0 qr0Var = new qr0(this, context, baseSimpleGlass);
        this.e = qr0Var;
        this.c.addView(qr0Var, que.c(-1.0f, -1));
        jl0 jl0Var = this.e.a;
        jl0Var.q(awd.l(getResourceProvider()));
        jl0Var.r(gl.M(6.0f));
        this.e.c();
        o0();
        return this.fragmentView;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sr0 sr0Var;
        if (i == ep7.E0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                o0();
                n0();
                return;
            }
            return;
        }
        if (i == 2) {
            qr0 qr0Var = this.e;
            if (qr0Var != null) {
                qr0Var.c();
            }
            n0();
            return;
        }
        if (i != ep7.r || (sr0Var = this.d) == null) {
            return;
        }
        sr0Var.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(int i) {
        boolean z;
        ce7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(uv6.k(j, "user_id"), null));
            return;
        }
        if (i == 2 || i == 3) {
            f0(i == 3);
            return;
        }
        if (i == 4) {
            z = true;
        } else {
            if (i != 5) {
                if (i == 6) {
                    String p = X1 == null ? null : cec.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().N2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, sc6.M0(2131752955, null)), 500);
                        return;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    ij.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    lr0 lr0Var = new lr0(this, c == true ? 1 : 0);
                    if (c0()) {
                        getMessagesController().t5(lr0Var, j);
                        return;
                    } else {
                        lr0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    wt0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        xd9.F0(this.currentAccount, getParentActivity(), e31.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        e31.A(this, z, getResourceProvider()).j();
        n0();
    }

    public final void f0(boolean z) {
        if (h0() != null && !z) {
            finishFragment();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.a);
        cv1 cv1Var = new cv1(bundle);
        presentFragment(cv1Var);
        if (z) {
            gl.e3(new my(cv1Var, (byte) 1), 300L);
        }
    }

    public final void g0(RectF rectF) {
        ep epVar = this.s;
        if (epVar != null) {
            RectF rectF2 = (RectF) epVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(gl.S1(rectF2.left, 0.0f, f), gl.S1(rectF2.top, 0.0f, f), gl.S1(rectF2.right, this.c.getWidth(), f), gl.S1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final cv1 h0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof cv1) {
                cv1 cv1Var = (cv1) eVar;
                if (cv1Var.a() == this.a) {
                    return cv1Var;
                }
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = gl.B(getThemedColor(pqb.d6));
        }
        return f > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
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
                yc4.g(e, true);
            }
        }
    }

    public final float k0() {
        st stVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (stVar = this.c) == null || stVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void l0(float f) {
        this.x = f;
        st stVar = this.c;
        if (stVar != null) {
            stVar.invalidate();
            this.d.invalidateOutline();
            sr0 sr0Var = this.d;
            ep epVar = this.s;
            float f2 = 1.0f;
            sr0Var.setAlpha((epVar == null || this.w) ? epVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            vna vnaVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            vnaVar.setAlpha(f2);
        }
        qr0 qr0Var = this.e;
        if (qr0Var != null) {
            qr0Var.invalidate();
        }
        this.glassEngine.g();
    }

    public final void m0(int i, boolean z) {
        doa doaVar = this.f;
        if (z) {
            doaVar.S(i);
        } else {
            doaVar.u(i);
        }
    }

    public final void n0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean c0 = c0();
        m0(4, !p2);
        m0(5, p2);
        m0(7, !c0);
        m0(8, c0);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0() {
        boolean z = g11.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            if (tL_botProfileWidget != null) {
                sr0Var.setWidget(tL_botProfileWidget);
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
        ep epVar;
        jl0 jl0Var;
        cv1 h0 = h0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (h0 != null && this.c != null && !gl.P1()) {
            a actionBar = h0.getActionBar();
            sq1 sq1Var = h0.p1;
            Rect rect = new Rect();
            if (actionBar != null && sq1Var != null && sq1Var.getVisibility() == 0 && (jl0Var = actionBar.a) != null && !actionBar.R0 && actionBar.w1) {
                jl0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    epVar = new ep((byte) 2);
                    RectF rectF = (RectF) epVar.a;
                    epVar.e = actionBar;
                    epVar.f = sq1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    i0(sq1Var.e, iArr, (RectF) epVar.b);
                    i0(sq1Var.getTitleTextView(), iArr, (RectF) epVar.c);
                    i0(sq1Var.getSubtitleTextView(), iArr, (RectF) epVar.d);
                    if (epVar != null && this.d != null) {
                        this.s = epVar;
                        this.w = false;
                        float f = 1.0f;
                        l0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new g0(this, (byte) 18));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? F : t43.g);
                        animatorSet.addListener(new i8(this, epVar, runnable, b));
                        this.y = animatorSet;
                        ht6 ht6Var = new ht6((Object) this, (Object) animatorSet, (Object) epVar, (byte) 25);
                        if (!z) {
                            gl.e3(new pr0(this, animatorSet, System.currentTimeMillis(), ht6Var), 16L);
                            return animatorSet;
                        }
                        ht6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        epVar = null;
        if (epVar != null) {
            this.s = epVar;
            this.w = false;
            float f3 = 1.0f;
            l0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new g0(this, (byte) 18));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? F : t43.g);
            animatorSet.addListener(new i8(this, epVar, runnable, b));
            this.y = animatorSet;
            ht6 ht6Var2 = new ht6((Object) this, (Object) animatorSet, (Object) epVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, ep7.E0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, ep7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.E0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ep7.r);
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        sr0 sr0Var = this.d;
        if (sr0Var != null) {
            sr0Var.setActive(true);
            this.d.k();
        }
        n0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            gl.e3(new lr0(this, (byte) 0), 32L);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
