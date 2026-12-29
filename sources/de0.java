// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public abstract class de0 extends FrameLayout implements ax7 {
    public static final /* synthetic */ int J = 0;
    public yd0 H;
    public boolean I;
    public final OvershootInterpolator a;
    public final ie b;
    public final wd0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final xd0 e;
    public final ule f;
    public final z65 h;
    public AnimatorSet n;
    public boolean r;
    public ee0[] s;
    public final View w;
    public boolean x;
    public String y;

    public de0(Context context, ule uleVar, xd0 xd0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        z65 z65Var = new z65();
        this.h = z65Var;
        kn0 kn0Var = new kn0(z65Var, z65Var, z65Var);
        this.e = xd0Var;
        this.f = uleVar;
        kn0Var.h = new tjf(this);
        kn0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new j1(this, (byte) 17));
        addView(view, euh.c(-1.0f, -1));
        ie ieVar = new ie((byte) 2, context, (Object) this);
        this.b = ieVar;
        addView(ieVar, euh.c(-1.0f, -1));
        wd0 wd0Var = new wd0(context, uleVar);
        this.c = wd0Var;
        float M = nm.M(12.0f);
        hk hkVar = uif.a;
        wd0Var.setOutlineProvider(new sif(0, M));
        wd0Var.setElevation(nm.M(4.0f));
        wd0Var.setClipToOutline(true);
        ieVar.addView(wd0Var, euh.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            wd0Var.setOutlineSpotShadowColor(TLObject.FLAG_31);
            wd0Var.setOutlineAmbientShadowColor(TLObject.FLAG_31);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, uleVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        in0 c = kn0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(awg.k(uleVar));
        c.r(nm.M(8.0f));
        c.V.e = true;
        c.s(nm.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        ieVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, euh.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(zd0 zd0Var) {
        this.s = zd0Var.i;
        byte b = 0;
        boolean z = zd0Var.c != null;
        wd0 wd0Var = this.c;
        wd0Var.c = z;
        wd0Var.invalidate();
        this.y = zd0Var.f;
        yd0 yd0Var = this.H;
        if (yd0Var != null) {
            if (yd0Var.g) {
                yd0Var.g = false;
                yd0Var.b.n(yd0Var.a, yd0Var.e);
            }
            this.H = null;
        }
        yd0 yd0Var2 = zd0Var.j;
        if (yd0Var2 != null) {
            this.H = yd0Var2;
            ce0 ce0Var = new ce0(this, zd0Var, b);
            if (!yd0Var2.g) {
                yd0Var2.g = true;
                yd0Var2.f = ce0Var;
                yd0Var2.b.a(yd0Var2.a, yd0Var2.e);
                switch (yd0Var2.h) {
                    case 0:
                        mk7.w1(t9f.w0).h3(yd0Var2.d, ((bxb) yd0Var2.c).id, false);
                        break;
                    default:
                        mk7.w1(t9f.w0).r3(yd0Var2.d, (k2d) yd0Var2.c, false);
                        break;
                }
            }
        }
        int i = t9f.w0;
        au5 au5Var = zd0Var.c;
        String str = zd0Var.e;
        au5 au5Var2 = zd0Var.a;
        au5 au5Var3 = zd0Var.b;
        String str2 = zd0Var.d;
        BitmapDrawable bitmapDrawable = zd0Var.g;
        Object obj = zd0Var.h;
        cg0 cg0Var = wd0Var.a;
        cg0Var.getImageReceiver().d = i;
        cg0Var.getImageReceiver().W(au5Var, str, au5Var2, null, au5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        cg0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            ee0[] ee0VarArr = this.s;
            if (i2 >= ee0VarArr.length) {
                b(true);
                return;
            }
            ee0 ee0Var = ee0VarArr[i2];
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            a8 c = r7.c(i2 == 0, i2 == this.s.length - 1, actionBarPopupWindow$ActionBarPopupWindowLayout2, ee0Var.c, fj6.M0(ee0Var.b, ee0Var.a), false, this.f);
            c.setTag(Integer.valueOf(i2));
            c.setOnClickListener(new s(this, ee0Var, (byte) 23));
            i2++;
            actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarPopupWindow$ActionBarPopupWindowLayout2;
        }
    }

    public final void b(final boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setInterpolator(z ? this.a : i63.h);
        final byte b = 0;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: be0
            public final /* synthetic */ de0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = b;
                boolean z2 = z;
                de0 de0Var = this.b;
                switch (b2) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = de0Var.d;
                        ie ieVar = de0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = mvh.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ieVar.setScaleX(f);
                        ieVar.setScaleY(f);
                        ieVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        de0Var.c.setTranslationY(nm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-nm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        de0Var.w.setAlpha(floatValue2);
                        de0Var.invalidate();
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        final byte b2 = 1;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: be0
            public final /* synthetic */ de0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                boolean z2 = z;
                de0 de0Var = this.b;
                switch (b22) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = de0Var.d;
                        ie ieVar = de0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = mvh.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        ieVar.setScaleX(f);
                        ieVar.setScaleY(f);
                        ieVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        de0Var.c.setTranslationY(nm.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-nm.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        de0Var.w.setAlpha(floatValue2);
                        de0Var.invalidate();
                        break;
                }
            }
        });
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.n = animatorSet2;
        animatorSet2.setDuration(z ? 190L : 150L);
        this.n.playTogether(ofFloat, ofFloat2);
        this.n.addListener(new y7((Object) this, z, (byte) 4));
        this.n.start();
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wd0 wd0Var = this.c;
        boolean z = wd0Var.c;
        RadialProgress2 radialProgress2 = wd0Var.b;
        if (!z || TextUtils.isEmpty(this.y)) {
            return;
        }
        if (i == ex7.a2) {
            if (TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.n(true, 1.0f);
            }
        } else if (i == ex7.Z1 && TextUtils.equals((String) objArr[0], this.y)) {
            radialProgress2.n(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        if (keyEvent.getKeyCode() != 4 && keyEvent.getKeyCode() != 111) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (getKeyDispatcherState() == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
            if (keyDispatcherState2 != null) {
                keyDispatcherState2.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1 || (keyDispatcherState = getKeyDispatcherState()) == null || !keyDispatcherState.isTracking(keyEvent) || keyEvent.isCanceled()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b(false);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(t9f.w0).b(this, ex7.a2);
        ex7.f(t9f.w0).b(this, ex7.Z1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(t9f.w0).n(this, ex7.a2);
        ex7.f(t9f.w0).n(this, ex7.Z1);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            nm.h3(new qz(this, (byte) 10));
        }
        vm0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
