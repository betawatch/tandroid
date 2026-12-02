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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class os0 extends e implements as7 {
    public static final j63 F = new j63(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF E;
    public final long a;
    public TLRPC.UserFull b;
    public eu c;
    public ps0 d;
    public ns0 e;
    public ira f;
    public boolean h;
    public final is0 n;
    public float r;
    public qp s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public os0(Bundle bundle) {
        super(bundle);
        this.n = new is0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.E = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static os0 f0(int i, long j) {
        TLRPC.User X1 = zg7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = zg7.s1(i).Y1(j);
        boolean z = d21.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new os0(ny6.k(j, "user_id"));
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
        ira a = this.simpleActionBar.E().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(pf6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, pf6.M0(2131752979, null));
        this.f.e(2, R.drawable.msg_discussion, pf6.M0(2131752985, null));
        this.f.e(3, R.drawable.msg_search, pf6.M0(2131745551, null));
        this.f.e(4, R.drawable.msg_mute, pf6.M0(2131748057, null));
        this.f.e(5, R.drawable.msg_unmute, pf6.M0(2131743490, null));
        this.f.e(6, R.drawable.msg_share, pf6.M0(2131752955, null));
        this.f.e(7, R.drawable.msg_block2, pf6.M0(2131752980, null));
        this.f.e(8, R.drawable.msg_retry, pf6.M0(2131752968, null));
        this.f.e(9, R.drawable.menu_privacy_policy, pf6.M0(2131752986, null));
        this.f.e(10, R.drawable.msg_report, pf6.M0(2131745945, null));
        p0();
        this.c = new eu(this, context);
        this.d = new ps0(context, this.currentAccount, this.a, getResourceProvider(), new ls0(this));
        eu euVar = this.c;
        ah0 ah0Var = new ah0(this, (byte) 12);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(euVar, ah0Var);
        this.c.addView(this.d, tye.c(-1.0f, -1));
        this.fragmentView = this.c;
        ch0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.o = new js0(this, (byte) 0);
        this.simpleActionBar.setBackground(null);
        ns0 ns0Var = new ns0(this, context, baseSimpleGlass);
        this.e = ns0Var;
        this.c.addView(ns0Var, tye.c(-1.0f, -1));
        gm0 gm0Var = this.e.a;
        gm0Var.q(i0e.l(getResourceProvider()));
        gm0Var.r(ol.M(6.0f));
        this.e.c();
        q0();
        return this.fragmentView;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ps0 ps0Var;
        if (i == es7.E0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                q0();
                p0();
                return;
            }
            return;
        }
        if (i == 2) {
            ns0 ns0Var = this.e;
            if (ns0Var != null) {
                ns0Var.c();
            }
            p0();
            return;
        }
        if (i != es7.r || (ps0Var = this.d) == null) {
            return;
        }
        ps0Var.j();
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
        zg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(ny6.k(j, "user_id"), null));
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
                    String p = X1 == null ? null : mhc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().N2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, pf6.M0(2131752955, null)), 500);
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    qj.r(this, false, null, X1, false, true, false, true, new o(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    is0 is0Var = new is0(this, c == true ? 1 : 0);
                    if (e0()) {
                        getMessagesController().s5(is0Var, j);
                        return;
                    } else {
                        is0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    uu0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        yg9.z0(this.currentAccount, getParentActivity(), b41.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        b41.A(this, z, getResourceProvider()).j();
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
            ol.e3(new lz(bw1Var, (byte) 1), 300L);
        }
    }

    public final void i0(RectF rectF) {
        qp qpVar = this.s;
        if (qpVar != null) {
            RectF rectF2 = (RectF) qpVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(ol.S1(rectF2.left, 0.0f, f), ol.S1(rectF2.top, 0.0f, f), ol.S1(rectF2.right, this.c.getWidth(), f), ol.S1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = ol.B(getThemedColor(xtb.d6));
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new wk(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    public final float m0() {
        eu euVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (euVar = this.c) == null || euVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void n0(float f) {
        this.x = f;
        eu euVar = this.c;
        if (euVar != null) {
            euVar.invalidate();
            this.d.invalidateOutline();
            ps0 ps0Var = this.d;
            qp qpVar = this.s;
            float f2 = 1.0f;
            ps0Var.setAlpha((qpVar == null || this.w) ? qpVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            bra braVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            braVar.setAlpha(f2);
        }
        ns0 ns0Var = this.e;
        if (ns0Var != null) {
            ns0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return false;
    }

    public final void o0(int i, boolean z) {
        ira iraVar = this.f;
        if (z) {
            iraVar.S(i);
        } else {
            iraVar.u(i);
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
        qp qpVar;
        gm0 gm0Var;
        bw1 j0 = j0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (j0 != null && this.c != null && !ol.P1()) {
            a actionBar = j0.getActionBar();
            rr1 rr1Var = j0.p1;
            Rect rect = new Rect();
            if (actionBar != null && rr1Var != null && rr1Var.getVisibility() == 0 && (gm0Var = actionBar.a) != null && !actionBar.R0 && actionBar.x1) {
                gm0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    qpVar = new qp((byte) 2);
                    RectF rectF = (RectF) qpVar.a;
                    qpVar.e = actionBar;
                    qpVar.f = rr1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    k0(rr1Var.e, iArr, (RectF) qpVar.b);
                    k0(rr1Var.getTitleTextView(), iArr, (RectF) qpVar.c);
                    k0(rr1Var.getSubtitleTextView(), iArr, (RectF) qpVar.d);
                    if (qpVar != null && this.d != null) {
                        this.s = qpVar;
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
                        animatorSet.addListener(new i8(this, qpVar, runnable, b));
                        this.y = animatorSet;
                        aw6 aw6Var = new aw6((Object) this, (Object) animatorSet, (Object) qpVar, (byte) 25);
                        if (!z) {
                            ol.e3(new ms0(this, animatorSet, System.currentTimeMillis(), aw6Var), 16L);
                            return animatorSet;
                        }
                        aw6Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        qpVar = null;
        if (qpVar != null) {
            this.s = qpVar;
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
            animatorSet.addListener(new i8(this, qpVar, runnable, b));
            this.y = animatorSet;
            aw6 aw6Var2 = new aw6((Object) this, (Object) animatorSet, (Object) qpVar, (byte) 25);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        zg7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (X1 == null) {
            return false;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(j);
        this.b = Y1;
        if (Y1 == null) {
            getMessagesController().e3(X1, this.classGuid, true, null);
        }
        getNotificationCenter().a(this, es7.E0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, es7.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.E0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, es7.r);
        ps0 ps0Var = this.d;
        if (ps0Var != null) {
            ps0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ps0 ps0Var = this.d;
        if (ps0Var != null) {
            ps0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ps0 ps0Var = this.d;
        if (ps0Var != null) {
            ps0Var.setActive(true);
            this.d.j();
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            ol.e3(new is0(this, (byte) 0), 32L);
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
        boolean z = d21.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        ps0 ps0Var = this.d;
        if (ps0Var != null) {
            if (tL_botProfileWidget != null) {
                ps0Var.setWidget(tL_botProfileWidget);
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
