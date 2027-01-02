// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class r0b extends FrameLayout implements fq7 {
    public final wq9 H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final rve a;
    public final vf0 b;
    public final RadialProgressView c;
    public final coa d;
    public final x76 e;
    public final e61 f;
    public boolean h;
    public final ave n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public r0b(Context context, View view, int i, ave aveVar) {
        super(context);
        this.x = yhf.w0;
        this.H = new wq9(this, (byte) 11);
        this.K = eve.W6;
        this.n = aveVar;
        this.s = view;
        this.r = i;
        rve rveVar = new rve((byte) 21, context, this);
        this.a = rveVar;
        rveVar.setOrientation(1);
        vf0 vf0Var = new vf0(context);
        this.b = vf0Var;
        vf0Var.setOnClickListener(new baa(this, (byte) 16));
        coa coaVar = new coa(context);
        this.d = coaVar;
        coaVar.setTypeface(pm.o());
        int i2 = eve.A6;
        coaVar.setTag(Integer.valueOf(i2));
        fwe.X(coaVar, i2, aveVar);
        coaVar.setTextSize(1, 20.0f);
        coaVar.setGravity(17);
        x76 x76Var = new x76(context, null);
        this.e = x76Var;
        int i3 = eve.s6;
        x76Var.setTag(Integer.valueOf(i3));
        fwe.X(x76Var, i3, aveVar);
        fwe.G(x76Var, eve.D6, aveVar);
        x76Var.setTextSize(1, 14.0f);
        x76Var.setGravity(17);
        e61 g = dja.g(24, aveVar, context, true);
        this.f = g;
        g.setVisibility(8);
        rveVar.addView(vf0Var, f2i.r(jq7.B1, jq7.B1, 1));
        rveVar.addView(coaVar, f2i.t(-2, -2, 1, 0, 12, 0, 0));
        rveVar.addView(x76Var, f2i.t(-2, -2, 1, 0, 8, 0, 0));
        rveVar.addView(g, f2i.t(-1, 48, 1, 28, 16, 28, 0));
        addView(rveVar, f2i.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, aveVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, f2i.e(-2, -2, 17));
        }
    }

    public void a() {
        invalidate();
    }

    public final void b(int i, boolean z) {
        if (this.w != i) {
            if (getVisibility() != 0) {
                z = false;
            }
            this.w = i;
            float M = (-(i >> 1)) + (i > 0 ? pm.M(20.0f) : 0);
            RadialProgressView radialProgressView = this.c;
            rve rveVar = this.a;
            if (!z) {
                rveVar.setTranslationY(M);
                if (radialProgressView != null) {
                    radialProgressView.setTranslationY(M);
                    return;
                }
                return;
            }
            ViewPropertyAnimator translationY = rveVar.animate().translationY(M);
            q33 q33Var = q33.f;
            translationY.setInterpolator(q33Var).setDuration(250L);
            if (radialProgressView != null) {
                radialProgressView.animate().translationY(M).setInterpolator(q33Var).setDuration(250L);
            }
        }
    }

    public final void c() {
        jpd jpdVar;
        int i;
        int i2 = this.r;
        vf0 vf0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                dsb dsbVar = null;
                int i3 = this.x;
                if (i2 == 16) {
                    jpdVar = null;
                    dsbVar = ut6.e0(i3).W("👍");
                } else {
                    jpd r0 = ut6.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = ut6.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        dsbVar = r0.documents.get(this.r);
                    }
                    jpdVar = r0;
                }
                String str = !a3i.e(3) ? "130_130_firstframe" : "130_130";
                if (dsbVar == null) {
                    ut6.e0(i3).f1("tg_placeholders_android", false, jpdVar == null);
                    vf0Var.getImageReceiver().f();
                    return;
                }
                aeb f = iuh.f(dsbVar.thumbs, this.K, 0.2f, false);
                if (f != null) {
                    f.d = 512;
                    f.e = 512;
                }
                vf0Var.n(vo5.b(dsbVar), str, "tgs", f, jpdVar);
                int i4 = this.r;
                if (i4 == 9 || i4 == 0) {
                    vf0Var.getImageReceiver().L(1);
                    return;
                } else {
                    vf0Var.getImageReceiver().L(2);
                    return;
                }
            }
        }
        vf0Var.setImageDrawable(new n39(R.raw.utyan_empty, pm.M(130.0f), pm.M(130.0f)));
    }

    public final void d(int i, boolean z) {
        boolean z2 = i == 0;
        if (this.N != z2) {
            this.N = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            if (z) {
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.M, z2 ? 1.0f : 0.0f);
                this.L = ofFloat;
                ofFloat.setDuration(480L);
                this.L.setInterpolator(q33.h);
                this.L.addUpdateListener(new vx9(this, (byte) 25));
                this.L.start();
            } else {
                this.M = z2 ? 1.0f : 0.0f;
                a();
            }
        }
        int visibility = getVisibility();
        vf0 vf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        rve rveVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                rveVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                rveVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new q0b(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                vf0Var.getImageReceiver().u0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        rveVar.setAlpha(0.0f);
        rveVar.setScaleX(0.8f);
        rveVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new q0b(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        vf0Var.getImageReceiver().v0();
        vf0Var.getImageReceiver().f();
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                rve rveVar = this.a;
                if (z2) {
                    if (z) {
                        rveVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    rveVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new q0b(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().u0(false);
                    return;
                }
                if (!z) {
                    rveVar.animate().cancel();
                    rveVar.setAlpha(1.0f);
                    rveVar.setScaleX(1.0f);
                    rveVar.setScaleY(1.0f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setVisibility(8);
                        return;
                    } else {
                        radialProgressView.setAlpha(0.0f);
                        radialProgressView.setScaleX(0.5f);
                        radialProgressView.setScaleY(0.5f);
                        return;
                    }
                }
                rveVar.animate().cancel();
                rveVar.setAlpha(0.0f);
                rveVar.setScaleX(0.8f);
                rveVar.setScaleY(0.8f);
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.setAlpha(1.0f);
                    view.setVisibility(0);
                } else {
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setScaleX(1.0f);
                    radialProgressView.setScaleY(1.0f);
                }
            }
        }
    }

    public float getVisibilityFactor() {
        return this.M;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        jq7.f(this.x).b(this, jq7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.x).n(this, jq7.A0);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            rve rveVar = this.a;
            rveVar.setTranslationY(rveVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                rveVar.animate().translationY(0.0f).setInterpolator(q33.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(q33.f).setDuration(250L);
                }
            }
        }
        this.J = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.I = z;
    }

    public void setPreventMoving(boolean z) {
        this.y = z;
        if (z) {
            return;
        }
        this.a.setTranslationY(0.0f);
        RadialProgressView radialProgressView = this.c;
        if (radialProgressView != null) {
            radialProgressView.setTranslationY(0.0f);
        }
    }

    public void setStickerType(int i) {
        if (this.r != i) {
            this.r = i;
            c();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (Character.isWhitespace(charSequence.charAt(i2))) {
                i++;
            }
        }
        if (i > 4 && charSequence.length() > 20) {
            int length = charSequence.length() >> 1;
            int i3 = 0;
            int i4 = -1;
            for (int i5 = 0; i5 < charSequence.length(); i5++) {
                if (Character.isWhitespace(charSequence.charAt(i5))) {
                    int abs = Math.abs(length - i5);
                    if (i4 == -1 || abs < i3) {
                        i4 = i5;
                        i3 = abs;
                    }
                }
            }
            if (i4 > 0) {
                charSequence = ((Object) charSequence.subSequence(0, i4)) + "\n" + ((Object) charSequence.subSequence(i4 + 1, charSequence.length()));
            }
        }
        this.e.setText(charSequence);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        d(i, true);
    }

    public r0b(Context context) {
        this(context, null, 1, null);
    }
}
