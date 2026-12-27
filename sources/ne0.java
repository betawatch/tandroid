// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ne0 extends FrameLayout {
    public final vg0 a;
    public final RadialProgress2 b;
    public boolean c;
    public ValueAnimator d;
    public ValueAnimator e;
    public final int f;

    public ne0(Context context, krd krdVar) {
        super(context);
        this.f = an.M(64.0f);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        vg0Var.setAspectFit(true);
        vg0Var.setRoundRadius(an.M(12.0f));
        addView(vg0Var, tzg.c(-1.0f, -1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, krdVar);
        this.b = radialProgress2;
        radialProgress2.E = 0.0f;
        radialProgress2.setIcon(10, false, false);
        radialProgress2.setColors(1107296256, 1107296256, -1, -1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.c) {
            Drawable s = this.a.getImageReceiver().s();
            boolean z = s instanceof fo;
            final byte b = 1;
            RadialProgress2 radialProgress2 = this.b;
            if (z && ((fo) s).d[4] > 0) {
                ValueAnimator valueAnimator = this.e;
                final byte b2 = 0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.n(true, 1.0f);
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) this.e.getAnimatedValue()).floatValue(), 0.0f);
                    this.d = ofFloat;
                    ofFloat.addListener(new g0(this, (byte) 21));
                    this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: me0
                        public final /* synthetic */ ne0 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            byte b3 = b2;
                            ne0 ne0Var = this.b;
                            switch (b3) {
                                case 0:
                                    ne0Var.invalidate();
                                    break;
                                default:
                                    ne0Var.invalidate();
                                    break;
                            }
                        }
                    });
                    this.d.setDuration(250L);
                    this.d.start();
                } else {
                    this.c = false;
                }
            } else if (this.e == null) {
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.e = ofFloat2;
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: me0
                    public final /* synthetic */ ne0 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b3 = b;
                        ne0 ne0Var = this.b;
                        switch (b3) {
                            case 0:
                                ne0Var.invalidate();
                                break;
                            default:
                                ne0Var.invalidate();
                                break;
                        }
                    }
                });
                this.e.setStartDelay(250L);
                this.e.setDuration(250L);
                this.e.start();
            }
            ValueAnimator valueAnimator2 = this.d;
            if (valueAnimator2 != null) {
                radialProgress2.E = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                radialProgress2.draw(canvas);
                return;
            }
            ValueAnimator valueAnimator3 = this.e;
            if (valueAnimator3 != null) {
                radialProgress2.E = ((Float) valueAnimator3.getAnimatedValue()).floatValue();
                radialProgress2.draw(canvas);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int i5 = this.f;
        this.b.o(width - i5, height - i5, width + i5, height + i5);
    }
}
