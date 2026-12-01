// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ftc implements a77 {
    public final yc2 a;
    public final tb9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final b77 i;
    public final ysb j;
    public float k;
    public float l;

    public ftc(yc2 yc2Var, as1 as1Var, tb9 tb9Var, b77 b77Var, ysb ysbVar) {
        this.j = ysbVar;
        this.a = yc2Var;
        this.i = b77Var;
        this.b = tb9Var;
        yc2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = as1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, gl.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = yc2Var.getMessageObject().m1;
        b77Var.a.add(this);
        b77Var.a();
        b77Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new boc(this, b77Var, (byte) 3));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new etc(this, yc2Var, b77Var));
        if (yc2Var.getSeekBarWaveform() != null) {
            r3a seekBarWaveform = yc2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            yc2 yc2Var2 = seekBarWaveform.n;
            if (yc2Var2 != null) {
                yc2Var2.invalidate();
            }
        }
    }

    @Override // a77
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        b77 b77Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - b77Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - b77Var.getY();
        }
        yc2 yc2Var = this.a;
        int i = yc2Var.getMessageObject().m1;
        int i2 = this.h;
        tb9 tb9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (tb9Var.getY() + (yc2Var.getY() + yc2Var.getRadialProgress().a.centerY())) - b77Var.getY();
            x2 = (tb9Var.getX() + (yc2Var.getX() + yc2Var.getRadialProgress().a.centerX())) - b77Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = q53.f.getInterpolation(f2);
        float interpolation2 = q53.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = yc2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        tb9Var.getY();
        b77Var.getY();
        tb9Var.getMeasuredHeight();
        if (b77Var.getMeasuredHeight() > 0) {
            b77Var.getMeasuredHeight();
        }
        int i3 = yc2Var.getRadialProgress().p;
        int i4 = ctb.Pe;
        ysb ysbVar = this.j;
        float f8 = f3;
        int v0 = ctb.v0(i4, ysbVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = yn2.f(interpolation, v0, ctb.v0(i3, ysbVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            rk0 rk0Var = recordCircle.h;
            rk0 rk0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = q53.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.X4;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            canvas.save();
            float f13 = ((rk0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f12 * interpolation3 * f10;
            canvas.scale(f13, f13, f4, f6);
            rk0Var2.a(f4, f6, canvas, rk0Var2.d);
            canvas.restore();
            float f14 = ((rk0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f12 * interpolation3 * f10;
            canvas.save();
            canvas.scale(f14, f14, f4, f6);
            rk0Var.a(f4, f6, canvas, rk0Var.d);
            canvas.restore();
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f15 = f7 / height;
        canvas.scale(f15, f15, f4, f6);
        final float centerX = f4 - yc2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - yc2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        yc2Var.getRadialProgress().E = interpolation;
        yc2Var.getRadialProgress().B = false;
        final float f16 = f;
        yc2Var.E1(canvas, interpolation, new Runnable() { // from class: dtc
            @Override // java.lang.Runnable
            public final void run() {
                float f17;
                Canvas canvas2;
                Drawable drawable;
                ftc ftcVar = ftc.this;
                RadialProgress2 radialProgress = ftcVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f18 = centerX;
                float f19 = centerY;
                canvas3.translate(-f18, -f19);
                float f20 = f15;
                float f21 = 1.0f / f20;
                float f22 = f4;
                float f23 = f6;
                canvas3.scale(f21, f21, f22, f23);
                ChatActivityEnterView.RecordCircle recordCircle2 = ftcVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f16;
                    int i6 = (int) y;
                    float f24 = 1.0f - f2;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.j5;
                    Rect rect = chatActivityEnterView2.H4;
                    Drawable drawable2 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            drawable2 = chatActivityEnterView2.d1 ? chatActivityEnterView2.E4 : chatActivityEnterView2.D4;
                        }
                        drawable = chatActivityEnterView2.F4;
                        f17 = f24;
                        canvas2 = canvas3;
                        rect.set(pp1.A(2, i5, drawable), pp1.y(2, i6, drawable), pp1.w(2, i5, drawable), pp1.i(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(pp1.A(2, i5, drawable2), pp1.y(2, i6, drawable2), pp1.w(2, i5, drawable2), pp1.i(2, i6, drawable2));
                        }
                    } else {
                        f17 = f24;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.d1 ? chatActivityEnterView2.E4 : chatActivityEnterView2.D4;
                        rect.set(i5 - gl.M(12.0f), i6 - gl.M(12.0f), gl.M(12.0f) + i5, gl.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - gl.M(19.0f)) / Math.max(1.0f, recordCircle2.r - gl.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f17));
                }
                canvas3.scale(f20, f20, f22, f23);
                canvas3.translate(f18, f19);
            }
        });
        yc2Var.getRadialProgress().B = true;
        yc2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
