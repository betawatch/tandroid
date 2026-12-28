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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class elf implements y97 {
    public final od2 a;
    public final kf9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final z97 i;
    public final wie j;
    public float k;
    public float l;

    public elf(od2 od2Var, rs1 rs1Var, kf9 kf9Var, z97 z97Var, wie wieVar) {
        this.j = wieVar;
        this.a = od2Var;
        this.i = z97Var;
        this.b = kf9Var;
        od2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = rs1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, nm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = od2Var.getMessageObject().m1;
        ((ArrayList) z97Var.c).add(this);
        z97Var.a();
        ((ViewGroup) z97Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new bdb(this, z97Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new dlf(this, od2Var, z97Var));
        if (od2Var.getSeekBarWaveform() != null) {
            d7a seekBarWaveform = od2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            od2 od2Var2 = seekBarWaveform.n;
            if (od2Var2 != null) {
                od2Var2.invalidate();
            }
        }
    }

    @Override // y97
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        z97 z97Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - z97Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - z97Var.getY();
        }
        od2 od2Var = this.a;
        int i = od2Var.getMessageObject().m1;
        int i2 = this.h;
        kf9 kf9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (kf9Var.getY() + (od2Var.getY() + od2Var.getRadialProgress().a.centerY())) - z97Var.getY();
            x2 = (kf9Var.getX() + (od2Var.getX() + od2Var.getRadialProgress().a.centerX())) - z97Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = h63.f.getInterpolation(f2);
        float interpolation2 = h63.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = od2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        kf9Var.getY();
        z97Var.getY();
        kf9Var.getMeasuredHeight();
        if (z97Var.getMeasuredHeight() > 0) {
            z97Var.getMeasuredHeight();
        }
        int i3 = od2Var.getRadialProgress().p;
        int i4 = aje.Je;
        wie wieVar = this.j;
        float f8 = f3;
        int u0 = aje.u0(i4, wieVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = ro2.f(interpolation, u0, aje.u0(i3, wieVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            hm0 hm0Var = recordCircle.h;
            hm0 hm0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = h63.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((hm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            hm0Var2.a(f4, f6, canvas, hm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((hm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            hm0Var.a(f4, f6, canvas, hm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - od2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - od2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        od2Var.getRadialProgress().E = interpolation;
        od2Var.getRadialProgress().B = false;
        final float f17 = f;
        od2Var.H1(canvas, interpolation, new Runnable() { // from class: clf
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                elf elfVar = elf.this;
                RadialProgress2 radialProgress = elfVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = elfVar.g;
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
                        rect.set(mq1.z(2, i5, drawable), mq1.y(2, i6, drawable), mq1.w(2, i5, drawable), mq1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(mq1.z(2, i5, drawable2), mq1.y(2, i6, drawable2), mq1.w(2, i5, drawable2), mq1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - nm.M(12.0f), i6 - nm.M(12.0f), nm.M(12.0f) + i5, nm.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - nm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - nm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        od2Var.getRadialProgress().B = true;
        od2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
