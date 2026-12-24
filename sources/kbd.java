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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class kbd implements gh7 {
    public final eg2 a;
    public final uo9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final hh7 i;
    public final h8c j;
    public float k;
    public float l;

    public kbd(eg2 eg2Var, lu1 lu1Var, uo9 uo9Var, hh7 hh7Var, h8c h8cVar) {
        this.j = h8cVar;
        this.a = eg2Var;
        this.i = hh7Var;
        this.b = uo9Var;
        eg2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = lu1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, cn.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = eg2Var.getMessageObject().m1;
        hh7Var.a.add(this);
        hh7Var.a();
        hh7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new rob(this, hh7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new jbd(this, eg2Var, hh7Var));
        if (eg2Var.getSeekBarWaveform() != null) {
            gha seekBarWaveform = eg2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            eg2 eg2Var2 = seekBarWaveform.n;
            if (eg2Var2 != null) {
                eg2Var2.invalidate();
            }
        }
    }

    @Override // gh7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        hh7 hh7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - hh7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - hh7Var.getY();
        }
        eg2 eg2Var = this.a;
        int i = eg2Var.getMessageObject().m1;
        int i2 = this.h;
        uo9 uo9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (uo9Var.getY() + (eg2Var.getY() + eg2Var.getRadialProgress().a.centerY())) - hh7Var.getY();
            x2 = (uo9Var.getX() + (eg2Var.getX() + eg2Var.getRadialProgress().a.centerX())) - hh7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = m93.f.getInterpolation(f2);
        float interpolation2 = m93.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = eg2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        uo9Var.getY();
        hh7Var.getY();
        uo9Var.getMeasuredHeight();
        if (hh7Var.getMeasuredHeight() > 0) {
            hh7Var.getMeasuredHeight();
        }
        int i3 = eg2Var.getRadialProgress().p;
        int i4 = l8c.Je;
        h8c h8cVar = this.j;
        float f8 = f3;
        int u0 = l8c.u0(i4, h8cVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = or2.f(interpolation, u0, l8c.u0(i3, h8cVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            hn0 hn0Var = recordCircle.h;
            hn0 hn0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = m93.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((hn0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            hn0Var2.a(f4, f6, canvas, hn0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((hn0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            hn0Var.a(f4, f6, canvas, hn0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - eg2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - eg2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        eg2Var.getRadialProgress().E = interpolation;
        eg2Var.getRadialProgress().B = false;
        final float f17 = f;
        eg2Var.G1(canvas, interpolation, new Runnable() { // from class: ibd
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                kbd kbdVar = kbd.this;
                RadialProgress2 radialProgress = kbdVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f19 = centerX;
                float f20 = centerY;
                canvas3.translate(-f19, -f20);
                float f21 = f16;
                float f22 = 1.0f / f21;
                float f23 = f4;
                float f24 = f6;
                canvas3.scale(f22, f22, f23, f24);
                ChatActivityEnterView.RecordCircle recordCircle2 = kbdVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f2;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.m5;
                    Rect rect = chatActivityEnterView2.K4;
                    Drawable drawable2 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            drawable2 = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        }
                        drawable = chatActivityEnterView2.I4;
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(ds1.z(2, i5, drawable), ds1.y(2, i6, drawable), ds1.w(2, i5, drawable), ds1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(ds1.z(2, i5, drawable2), ds1.y(2, i6, drawable2), ds1.w(2, i5, drawable2), ds1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - cn.M(12.0f), i6 - cn.M(12.0f), cn.M(12.0f) + i5, cn.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - cn.M(19.0f)) / Math.max(1.0f, recordCircle2.r - cn.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        eg2Var.getRadialProgress().B = true;
        eg2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
