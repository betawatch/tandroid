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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rue implements wg7 {
    public final wf2 a;
    public final oo9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final xg7 i;
    public final krd j;
    public float k;
    public float l;

    public rue(wf2 wf2Var, eu1 eu1Var, oo9 oo9Var, xg7 xg7Var, krd krdVar) {
        this.j = krdVar;
        this.a = wf2Var;
        this.i = xg7Var;
        this.b = oo9Var;
        wf2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = eu1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = wf2Var.getMessageObject().m1;
        xg7Var.a.add(this);
        xg7Var.a();
        xg7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new kob(this, xg7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new que(this, wf2Var, xg7Var));
        if (wf2Var.getSeekBarWaveform() != null) {
            yga seekBarWaveform = wf2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            wf2 wf2Var2 = seekBarWaveform.n;
            if (wf2Var2 != null) {
                wf2Var2.invalidate();
            }
        }
    }

    @Override // wg7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        xg7 xg7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - xg7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - xg7Var.getY();
        }
        wf2 wf2Var = this.a;
        int i = wf2Var.getMessageObject().m1;
        int i2 = this.h;
        oo9 oo9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (oo9Var.getY() + (wf2Var.getY() + wf2Var.getRadialProgress().a.centerY())) - xg7Var.getY();
            x2 = (oo9Var.getX() + (wf2Var.getX() + wf2Var.getRadialProgress().a.centerX())) - xg7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = d93.f.getInterpolation(f2);
        float interpolation2 = d93.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = wf2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        oo9Var.getY();
        xg7Var.getY();
        oo9Var.getMeasuredHeight();
        if (xg7Var.getMeasuredHeight() > 0) {
            xg7Var.getMeasuredHeight();
        }
        int i3 = wf2Var.getRadialProgress().p;
        int i4 = ord.Je;
        krd krdVar = this.j;
        float f8 = f3;
        int u0 = ord.u0(i4, krdVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = gr2.f(interpolation, u0, ord.u0(i3, krdVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            dn0 dn0Var = recordCircle.h;
            dn0 dn0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = d93.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((dn0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            dn0Var2.a(f4, f6, canvas, dn0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((dn0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            dn0Var.a(f4, f6, canvas, dn0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - wf2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - wf2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        wf2Var.getRadialProgress().E = interpolation;
        wf2Var.getRadialProgress().B = false;
        final float f17 = f;
        wf2Var.H1(canvas, interpolation, new Runnable() { // from class: pue
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                rue rueVar = rue.this;
                RadialProgress2 radialProgress = rueVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = rueVar.g;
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
                        rect.set(xr1.z(2, i5, drawable), xr1.y(2, i6, drawable), xr1.w(2, i5, drawable), xr1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(xr1.z(2, i5, drawable2), xr1.y(2, i6, drawable2), xr1.w(2, i5, drawable2), xr1.j(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.g1 ? chatActivityEnterView2.H4 : chatActivityEnterView2.G4;
                        rect.set(i5 - an.M(12.0f), i6 - an.M(12.0f), an.M(12.0f) + i5, an.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - an.M(19.0f)) / Math.max(1.0f, recordCircle2.r - an.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        wf2Var.getRadialProgress().B = true;
        wf2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
