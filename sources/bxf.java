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
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bxf implements d77 {
    public final hc2 a;
    public final rb9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final e77 i;
    public final wue j;
    public float k;
    public float l;

    public bxf(hc2 hc2Var, xr1 xr1Var, rb9 rb9Var, e77 e77Var, wue wueVar) {
        this.j = wueVar;
        this.a = hc2Var;
        this.i = e77Var;
        this.b = rb9Var;
        hc2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = xr1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, pm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = hc2Var.getMessageObject().m1;
        ((ArrayList) e77Var.b).add(this);
        e77Var.a();
        ((ViewGroup) e77Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new r7b(this, e77Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new axf(this, hc2Var, e77Var));
        if (hc2Var.getSeekBarWaveform() != null) {
            y2a seekBarWaveform = hc2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            hc2 hc2Var2 = seekBarWaveform.n;
            if (hc2Var2 != null) {
                hc2Var2.invalidate();
            }
        }
    }

    @Override // d77
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        e77 e77Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - e77Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - e77Var.getY();
        }
        hc2 hc2Var = this.a;
        int i = hc2Var.getMessageObject().m1;
        int i2 = this.h;
        rb9 rb9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (rb9Var.getY() + (hc2Var.getY() + hc2Var.getRadialProgress().a.centerY())) - e77Var.getY();
            x2 = (rb9Var.getX() + (hc2Var.getX() + hc2Var.getRadialProgress().a.centerX())) - e77Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = t43.f.getInterpolation(f2);
        float interpolation2 = t43.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = hc2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        rb9Var.getY();
        e77Var.getY();
        rb9Var.getMeasuredHeight();
        if (e77Var.getMeasuredHeight() > 0) {
            e77Var.getMeasuredHeight();
        }
        int i3 = hc2Var.getRadialProgress().p;
        int i4 = ave.Je;
        wue wueVar = this.j;
        float f8 = f3;
        int u0 = ave.u0(i4, wueVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = en2.f(interpolation, u0, ave.u0(i3, wueVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            bm0 bm0Var = recordCircle.h;
            bm0 bm0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = t43.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((bm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            bm0Var2.a(f4, f6, canvas, bm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((bm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            bm0Var.a(f4, f6, canvas, bm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - hc2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - hc2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        hc2Var.getRadialProgress().E = interpolation;
        hc2Var.getRadialProgress().B = false;
        final float f17 = f;
        hc2Var.I1(canvas, interpolation, new Runnable() { // from class: zwf
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                bxf bxfVar = bxf.this;
                RadialProgress2 radialProgress = bxfVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = bxfVar.g;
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
                        rect.set(vp1.z(2, i5, drawable), vp1.y(2, i6, drawable), vp1.w(2, i5, drawable), vp1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(vp1.z(2, i5, drawable2), vp1.y(2, i6, drawable2), vp1.w(2, i5, drawable2), vp1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - pm.M(12.0f), i6 - pm.M(12.0f), pm.M(12.0f) + i5, pm.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - pm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - pm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        hc2Var.getRadialProgress().B = true;
        hc2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
