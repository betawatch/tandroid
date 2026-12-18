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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class nt0 extends e implements r18 {
    public static final i83 I = new i83(0.2d, 0.1d, 0.35d, 0.9d);
    public final RectF H;
    public final long a;
    public TLRPC.UserFull b;
    public gfa c;
    public ot0 d;
    public mt0 e;
    public g3b f;
    public boolean h;
    public final it0 n;
    public float r;
    public fq s;
    public boolean w;
    public float x;
    public AnimatorSet y;

    public nt0(Bundle bundle) {
        super(bundle);
        this.n = new it0(this, (byte) 0);
        this.r = -1.0f;
        this.x = 1.0f;
        this.H = new RectF();
        this.a = bundle.getLong("user_id");
        this.hasOwnBackground = true;
    }

    public static nt0 m0(int i, long j) {
        TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
        if (X1 == null || !X1.bot || z.a()) {
            return null;
        }
        TLRPC.UserFull Y1 = ep7.s1(i).Y1(j);
        boolean z = g31.a;
        if (Y1 == null || Y1.bot_profile_widget == null) {
            return null;
        }
        return new nt0(ny6.i(j, "user_id"));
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
        g3b a = this.simpleActionBar.C().a(0, R.drawable.ic_ab_other);
        this.f = a;
        a.setContentDescription(on6.M0(2131754834, null));
        this.f.e(1, R.drawable.msg_info, on6.M0(2131752981, null));
        this.f.e(2, R.drawable.msg_discussion, on6.M0(2131752987, null));
        this.f.e(3, R.drawable.msg_search, on6.M0(2131745440, null));
        this.f.e(4, R.drawable.msg_mute, on6.M0(2131747989, null));
        this.f.e(5, R.drawable.msg_unmute, on6.M0(2131743371, null));
        this.f.e(6, R.drawable.msg_share, on6.M0(2131752957, null));
        this.f.e(7, R.drawable.msg_block2, on6.M0(2131752982, null));
        this.f.e(8, R.drawable.msg_retry, on6.M0(2131752970, null));
        this.f.e(9, R.drawable.menu_privacy_policy, on6.M0(2131752988, null));
        this.f.e(10, R.drawable.msg_report, on6.M0(2131745835, null));
        w0();
        this.c = new gfa(this, context);
        this.d = new ot0(context, this.currentAccount, this.a, getResourceProvider(), new kt0(this));
        gfa gfaVar = this.c;
        xh0 xh0Var = new xh0(this, (byte) 12);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(gfaVar, xh0Var);
        this.c.addView(this.d, zdf.c(-1.0f, -1));
        this.fragmentView = this.c;
        zh0 baseSimpleGlass = getBaseSimpleGlass();
        baseSimpleGlass.k(this.c, this.simpleActionBar, getResourceProvider());
        baseSimpleGlass.p = new uc0(this, (byte) 1);
        this.simpleActionBar.setBackground(null);
        mt0 mt0Var = new mt0(this, context, baseSimpleGlass);
        this.e = mt0Var;
        this.c.addView(mt0Var, zdf.c(-1.0f, -1));
        hn0 hn0Var = this.e.a;
        hn0Var.q(pfe.l(getResourceProvider()));
        hn0Var.r(cm.M(6.0f));
        this.e.c();
        x0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ot0 ot0Var;
        if (i == v18.G0) {
            if (((Long) objArr[0]).longValue() == this.a) {
                this.b = (TLRPC.UserFull) objArr[1];
                x0();
                w0();
                return;
            }
            return;
        }
        if (i == 2) {
            mt0 mt0Var = this.e;
            if (mt0Var != null) {
                mt0Var.c();
            }
            w0();
            return;
        }
        if (i != v18.r || (ot0Var = this.d) == null) {
            return;
        }
        ot0Var.k();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        float f = this.r;
        if (f < 0.0f) {
            f = cm.B(getThemedColor(j6c.X5));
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
        ep7 messagesController = getMessagesController();
        long j = this.a;
        TLRPC.User X1 = messagesController.X1(Long.valueOf(j));
        if (i == -1) {
            finishFragment();
            return;
        }
        char c = 1;
        if (i == 1) {
            presentFragment(new ProfileActivity(ny6.i(j, "user_id"), null));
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
                    String p = X1 == null ? null : muc.p(X1);
                    if (TextUtils.isEmpty(p)) {
                        return;
                    }
                    try {
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.putExtra("android.intent.extra.TEXT", "https://" + getMessagesController().S2 + "/" + p);
                        startActivityForResult(Intent.createChooser(intent, on6.M0(2131752957, null)), 500);
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                if (i == 7 && X1 != null) {
                    ek.r(this, false, null, X1, false, true, false, true, new n(this, X1, (byte) 23));
                    return;
                }
                if (i == 8) {
                    it0 it0Var = new it0(this, c == true ? 1 : 0);
                    if (l0()) {
                        getMessagesController().u5(it0Var, j);
                        return;
                    } else {
                        it0Var.run();
                        return;
                    }
                }
                if (i == 9) {
                    tv0.l(this.currentAccount, j);
                    return;
                } else {
                    if (i == 10) {
                        or9.y0(this.currentAccount, getParentActivity(), d51.b0(this), j);
                        return;
                    }
                    return;
                }
            }
            z = false;
        }
        getNotificationsController().G(this.a, 0L, z);
        d51.A(this, z, getResourceProvider()).j();
        w0();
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
        zw1 zw1Var = new zw1(bundle);
        presentFragment(zw1Var);
        if (z) {
            cm.g3(new d00(zw1Var, (byte) 1), 300L);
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
        fq fqVar;
        hn0 hn0Var;
        zw1 q0 = q0();
        AnimatorSet animatorSet = null;
        byte b = 1;
        if (q0 != null && this.c != null && !cm.R1()) {
            a actionBar = q0.getActionBar();
            ss1 ss1Var = q0.s1;
            Rect rect = new Rect();
            if (actionBar != null && ss1Var != null && ss1Var.getVisibility() == 0 && (hn0Var = actionBar.a) != null && !actionBar.U0 && actionBar.A1) {
                hn0Var.b(rect);
                if (rect.width() > 0 && rect.height() > 0) {
                    fqVar = new fq((byte) 2);
                    RectF rectF = (RectF) fqVar.a;
                    fqVar.e = actionBar;
                    fqVar.f = ss1Var;
                    int[] iArr = new int[2];
                    this.c.getLocationInWindow(iArr);
                    actionBar.getLocationInWindow(new int[2]);
                    rectF.set(rect);
                    rectF.offset(r11[0] - iArr[0], r11[1] - iArr[1]);
                    r0(ss1Var.e, iArr, (RectF) fqVar.b);
                    r0(ss1Var.getTitleTextView(), iArr, (RectF) fqVar.c);
                    r0(ss1Var.getSubtitleTextView(), iArr, (RectF) fqVar.d);
                    if (fqVar != null && this.d != null) {
                        this.s = fqVar;
                        this.w = false;
                        float f = 1.0f;
                        u0(!z ? 0.0f : 1.0f);
                        float f2 = 0.0f;
                        animatorSet = new AnimatorSet();
                        if (!z) {
                            f2 = 1.0f;
                            f = 0.0f;
                        }
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                        ofFloat.addUpdateListener(new f0(this, (byte) 19));
                        animatorSet.playTogether(ofFloat);
                        animatorSet.setDuration(!z ? 260L : 220L);
                        animatorSet.setInterpolator(!z ? I : i83.g);
                        animatorSet.addListener(new k8(this, fqVar, runnable, b));
                        this.y = animatorSet;
                        e47 e47Var = new e47((Object) this, (Object) animatorSet, (Object) fqVar, (byte) 24);
                        if (!z) {
                            cm.g3(new lt0(this, animatorSet, System.currentTimeMillis(), e47Var), 16L);
                            return animatorSet;
                        }
                        e47Var.run();
                    }
                    return animatorSet;
                }
            }
        }
        fqVar = null;
        if (fqVar != null) {
            this.s = fqVar;
            this.w = false;
            float f3 = 1.0f;
            u0(!z ? 0.0f : 1.0f);
            float f22 = 0.0f;
            animatorSet = new AnimatorSet();
            if (!z) {
            }
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f22, f3);
            ofFloat2.addUpdateListener(new f0(this, (byte) 19));
            animatorSet.playTogether(ofFloat2);
            animatorSet.setDuration(!z ? 260L : 220L);
            animatorSet.setInterpolator(!z ? I : i83.g);
            animatorSet.addListener(new k8(this, fqVar, runnable, b));
            this.y = animatorSet;
            e47 e47Var2 = new e47((Object) this, (Object) animatorSet, (Object) fqVar, (byte) 24);
            if (!z) {
            }
        }
        return animatorSet;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ep7 messagesController = getMessagesController();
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
        getNotificationCenter().a(this, v18.G0);
        getNotificationCenter().a(this, 2);
        getNotificationCenter().a(this, v18.r);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.G0);
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, v18.r);
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.c();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.setActive(false);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            ot0Var.setActive(true);
            this.d.k();
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z) {
            cm.g3(new it0(this, (byte) 0), 32L);
        }
    }

    public final void p0(RectF rectF) {
        fq fqVar = this.s;
        if (fqVar != null) {
            RectF rectF2 = (RectF) fqVar.a;
            float f = this.x;
            if (f < 1.0f) {
                rectF.set(cm.U1(rectF2.left, 0.0f, f), cm.U1(rectF2.top, 0.0f, f), cm.U1(rectF2.right, this.c.getWidth(), f), cm.U1(rectF2.bottom, this.c.getHeight(), f));
                return;
            }
        }
        rectF.set(0.0f, 0.0f, this.c.getWidth(), this.c.getHeight());
    }

    public final zw1 q0() {
        if (getParentLayout() != null) {
            List fragmentStack = getParentLayout().getFragmentStack();
            int indexOf = fragmentStack == null ? -1 : fragmentStack.indexOf(this);
            e eVar = indexOf > 0 ? (e) fragmentStack.get(indexOf - 1) : null;
            if (eVar instanceof zw1) {
                zw1 zw1Var = (zw1) eVar;
                if (zw1Var.a() == this.a) {
                    return zw1Var;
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
                PixelCopy.request(getParentActivity().getWindow(), rect, createBitmap, new kl(this, createBitmap, (byte) 1), new Handler(Looper.getMainLooper()));
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    public final float t0() {
        gfa gfaVar;
        RoundedCorner roundedCorner;
        if (Build.VERSION.SDK_INT < 31 || (gfaVar = this.c) == null || gfaVar.getRootWindowInsets() == null || (roundedCorner = this.c.getRootWindowInsets().getRoundedCorner(0)) == null) {
            return 0.0f;
        }
        return roundedCorner.getRadius();
    }

    public final void u0(float f) {
        this.x = f;
        gfa gfaVar = this.c;
        if (gfaVar != null) {
            gfaVar.invalidate();
            this.d.invalidateOutline();
            ot0 ot0Var = this.d;
            fq fqVar = this.s;
            float f2 = 1.0f;
            ot0Var.setAlpha((fqVar == null || this.w) ? fqVar == null ? 1.0f : Math.min(1.0f, this.x / 0.22f) : 0.0f);
            z2b z2bVar = this.simpleActionBar;
            if (this.s != null && !this.w) {
                f2 = 0.0f;
            }
            z2bVar.setAlpha(f2);
        }
        mt0 mt0Var = this.e;
        if (mt0Var != null) {
            mt0Var.invalidate();
        }
        this.glassEngine.g();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(int i, boolean z) {
        g3b g3bVar = this.f;
        if (z) {
            g3bVar.S(i);
        } else {
            g3bVar.u(i);
        }
    }

    public final void w0() {
        if (this.f == null) {
            return;
        }
        boolean p2 = getMessagesController().p2(this.a, 0L, null);
        boolean l0 = l0();
        v0(4, !p2);
        v0(5, p2);
        v0(7, !l0);
        v0(8, l0);
    }

    public final void x0() {
        boolean z = g31.a;
        TLRPC.UserFull userFull = this.b;
        TL_bots.TL_botProfileWidget tL_botProfileWidget = userFull != null ? userFull.bot_profile_widget : null;
        ot0 ot0Var = this.d;
        if (ot0Var != null) {
            if (tL_botProfileWidget != null) {
                ot0Var.setWidget(tL_botProfileWidget);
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
}
