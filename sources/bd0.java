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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class bd0 extends FrameLayout implements as7 {
    public static final /* synthetic */ int G = 0;
    public yc0 E;
    public boolean F;
    public final OvershootInterpolator a;
    public final hd b;
    public final tc0 c;
    public final ActionBarPopupWindow$ActionBarPopupWindowLayout d;
    public final uc0 e;
    public final stb f;
    public final y25 h;
    public AnimatorSet n;
    public boolean r;
    public cd0[] s;
    public final View w;
    public boolean x;
    public String y;

    public bd0(Context context, stb stbVar, uc0 uc0Var) {
        super(context);
        this.a = new OvershootInterpolator(1.02f);
        y25 y25Var = new y25();
        this.h = y25Var;
        jm0 jm0Var = new jm0(y25Var, y25Var, y25Var);
        this.e = uc0Var;
        this.f = stbVar;
        jm0Var.h = new zoc(this);
        jm0Var.i = this;
        View view = new View(context);
        this.w = view;
        view.setOnClickListener(new k1(this, (byte) 15));
        addView(view, sye.c(-1.0f, -1));
        hd hdVar = new hd((byte) 2, context, (Object) this);
        this.b = hdVar;
        addView(hdVar, sye.c(-1.0f, -1));
        tc0 tc0Var = new tc0(context, stbVar);
        this.c = tc0Var;
        float M = pl.M(12.0f);
        gj gjVar = aoc.a;
        tc0Var.setOutlineProvider(new ync(0, M));
        tc0Var.setElevation(pl.M(4.0f));
        tc0Var.setClipToOutline(true);
        hdVar.addView(tc0Var, sye.e(0, 0, 1));
        if (Build.VERSION.SDK_INT >= 28) {
            tc0Var.setOutlineSpotShadowColor(TLObject.FLAG_31);
            tc0Var.setOutlineAmbientShadowColor(TLObject.FLAG_31);
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, stbVar, context);
        this.d = actionBarPopupWindow$ActionBarPopupWindowLayout;
        hm0 c = jm0Var.c(actionBarPopupWindow$ActionBarPopupWindowLayout, null, false);
        c.q(h0e.k(stbVar));
        c.r(pl.M(8.0f));
        c.S.e = true;
        c.s(pl.M(12.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(c);
        hdVar.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, sye.h(-2.0f, -2.0f, 8388611));
    }

    public final void a(wc0 wc0Var) {
        this.s = wc0Var.i;
        byte b = 0;
        boolean z = wc0Var.c != null;
        tc0 tc0Var = this.c;
        tc0Var.c = z;
        tc0Var.invalidate();
        this.y = wc0Var.f;
        yc0 yc0Var = this.E;
        if (yc0Var != null) {
            if (yc0Var.g) {
                yc0Var.g = false;
                yc0Var.b.n(yc0Var.a, yc0Var.e);
            }
            this.E = null;
        }
        yc0 yc0Var2 = wc0Var.j;
        if (yc0Var2 != null) {
            this.E = yc0Var2;
            ad0 ad0Var = new ad0(this, wc0Var, b);
            if (!yc0Var2.g) {
                yc0Var2.g = true;
                yc0Var2.f = ad0Var;
                yc0Var2.b.a(yc0Var2.a, yc0Var2.e);
                yc0Var2.a();
            }
        }
        int i = ygc.t0;
        er5 er5Var = wc0Var.c;
        String str = wc0Var.e;
        er5 er5Var2 = wc0Var.a;
        er5 er5Var3 = wc0Var.b;
        String str2 = wc0Var.d;
        BitmapDrawable bitmapDrawable = wc0Var.g;
        Object obj = wc0Var.h;
        bf0 bf0Var = (bf0) tc0Var.d;
        bf0Var.getImageReceiver().d = i;
        bf0Var.getImageReceiver().Y(er5Var, str, er5Var2, null, er5Var3, str2, bitmapDrawable, 0L, null, obj, 1);
        bf0Var.f();
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        int i2 = 0;
        while (true) {
            cd0[] cd0VarArr = this.s;
            if (i2 >= cd0VarArr.length) {
                b(true);
                return;
            }
            cd0 cd0Var = cd0VarArr[i2];
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = actionBarPopupWindow$ActionBarPopupWindowLayout;
            a8 c = r7.c(i2 == 0, i2 == this.s.length - 1, actionBarPopupWindow$ActionBarPopupWindowLayout2, cd0Var.c, qf6.M0(cd0Var.b, cd0Var.a), false, this.f);
            c.setTag(Integer.valueOf(i2));
            c.setOnClickListener(new t(this, cd0Var, (byte) 23));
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
        ofFloat.setInterpolator(z ? this.a : k63.h);
        final byte b = 0;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zc0
            public final /* synthetic */ bd0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b2 = b;
                boolean z2 = z;
                bd0 bd0Var = this.b;
                switch (b2) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd0Var.d;
                        hd hdVar = bd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = yze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        hdVar.setScaleX(f);
                        hdVar.setScaleY(f);
                        hdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        bd0Var.c.setTranslationY(pl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        bd0Var.w.setAlpha(floatValue2);
                        bd0Var.invalidate();
                        break;
                }
            }
        });
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        final byte b2 = 1;
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: zc0
            public final /* synthetic */ bd0 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b22 = b2;
                boolean z2 = z;
                bd0 bd0Var = this.b;
                switch (b22) {
                    case 0:
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = bd0Var.d;
                        hd hdVar = bd0Var.b;
                        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue = 1.0f - floatValue;
                        }
                        float a = yze.a(floatValue, 0.0f, 1.0f);
                        float f = (0.3f * floatValue) + 0.7f;
                        hdVar.setScaleX(f);
                        hdVar.setScaleY(f);
                        hdVar.setAlpha(a);
                        float f2 = 1.0f - floatValue;
                        bd0Var.c.setTranslationY(pl.M(40.0f) * f2);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setTranslationY((-pl.M(70.0f)) * f2);
                        float f3 = (floatValue * 0.05f) + 0.95f;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleX(f3);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setScaleY(f3);
                        break;
                    default:
                        float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        if (!z2) {
                            floatValue2 = 1.0f - floatValue2;
                        }
                        bd0Var.w.setAlpha(floatValue2);
                        bd0Var.invalidate();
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
        this.n.addListener(new y7((byte) 4, (Object) this, z));
        this.n.start();
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tc0 tc0Var = this.c;
        boolean z = tc0Var.c;
        RadialProgress2 radialProgress2 = (RadialProgress2) tc0Var.e;
        if (!z || TextUtils.isEmpty(this.y)) {
            return;
        }
        if (i == es7.Y1) {
            if (TextUtils.equals((String) objArr[0], this.y)) {
                radialProgress2.o(true, 1.0f);
            }
        } else if (i == es7.X1 && TextUtils.equals((String) objArr[0], this.y)) {
            radialProgress2.o(true, Math.min(1.0f, ((Long) objArr[1]).longValue() / ((Long) objArr[2]).longValue()));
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
        es7.f(ygc.t0).b(this, es7.Y1);
        es7.f(ygc.t0).b(this, es7.X1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(ygc.t0).n(this, es7.Y1);
        es7.f(ygc.t0).n(this, es7.X1);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i != 0 && i2 != 0 && this.r) {
            this.w.setBackground(null);
            pl.e3(new f00(this, (byte) 7));
        }
        sl0.d(this.h, this);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = this.d;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.invalidate();
        }
    }
}
