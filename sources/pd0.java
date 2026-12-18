// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class pd0 extends FrameLayout {
    public final xf0 a;
    public final RadialProgress2 b;
    public boolean c;
    public ValueAnimator d;
    public ValueAnimator e;
    public final int f;

    public pd0(Context context, f6c f6cVar) {
        super(context);
        this.f = cm.M(64.0f);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        xf0Var.setAspectFit(true);
        xf0Var.setRoundRadius(cm.M(12.0f));
        addView(xf0Var, zdf.c(-1.0f, -1));
        RadialProgress2 radialProgress2 = new RadialProgress2(this, f6cVar);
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
            boolean z = s instanceof gn;
            final byte b = 1;
            RadialProgress2 radialProgress2 = this.b;
            if (z && ((gn) s).d[4] > 0) {
                ValueAnimator valueAnimator = this.e;
                final byte b2 = 0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    if ((radialProgress2.c ? radialProgress2.j : radialProgress2.i).w < 1.0f) {
                        radialProgress2.n(true, 1.0f);
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(((Float) this.e.getAnimatedValue()).floatValue(), 0.0f);
                    this.d = ofFloat;
                    ofFloat.addListener(new g0(this, (byte) 19));
                    this.d.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: od0
                        public final /* synthetic */ pd0 b;

                        {
                            this.b = this;
                        }

                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            byte b3 = b2;
                            pd0 pd0Var = this.b;
                            switch (b3) {
                                case 0:
                                    pd0Var.invalidate();
                                    break;
                                default:
                                    pd0Var.invalidate();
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
                ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: od0
                    public final /* synthetic */ pd0 b;

                    {
                        this.b = this;
                    }

                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        byte b3 = b;
                        pd0 pd0Var = this.b;
                        switch (b3) {
                            case 0:
                                pd0Var.invalidate();
                                break;
                            default:
                                pd0Var.invalidate();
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
