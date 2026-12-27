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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class dte implements ig7 {
    public final vf2 a;
    public final pn9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final jg7 i;
    public final bqd j;
    public float k;
    public float l;

    public dte(vf2 vf2Var, du1 du1Var, pn9 pn9Var, jg7 jg7Var, bqd bqdVar) {
        this.j = bqdVar;
        this.a = vf2Var;
        this.i = jg7Var;
        this.b = pn9Var;
        vf2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = du1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, an.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = vf2Var.getMessageObject().m1;
        jg7Var.a.add(this);
        jg7Var.a();
        jg7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new lnb(this, jg7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new cte(this, vf2Var, jg7Var));
        if (vf2Var.getSeekBarWaveform() != null) {
            zfa seekBarWaveform = vf2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            vf2 vf2Var2 = seekBarWaveform.n;
            if (vf2Var2 != null) {
                vf2Var2.invalidate();
            }
        }
    }

    @Override // ig7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        jg7 jg7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - jg7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - jg7Var.getY();
        }
        vf2 vf2Var = this.a;
        int i = vf2Var.getMessageObject().m1;
        int i2 = this.h;
        pn9 pn9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (pn9Var.getY() + (vf2Var.getY() + vf2Var.getRadialProgress().a.centerY())) - jg7Var.getY();
            x2 = (pn9Var.getX() + (vf2Var.getX() + vf2Var.getRadialProgress().a.centerX())) - jg7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = c93.f.getInterpolation(f2);
        float interpolation2 = c93.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = vf2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        pn9Var.getY();
        jg7Var.getY();
        pn9Var.getMeasuredHeight();
        if (jg7Var.getMeasuredHeight() > 0) {
            jg7Var.getMeasuredHeight();
        }
        int i3 = vf2Var.getRadialProgress().p;
        int i4 = fqd.Je;
        bqd bqdVar = this.j;
        float f8 = f3;
        int u0 = fqd.u0(i4, bqdVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = fr2.f(interpolation, u0, fqd.u0(i3, bqdVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            dn0 dn0Var = recordCircle.h;
            dn0 dn0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = c93.g.getInterpolation(recordCircle.L);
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
        final float centerX = f4 - vf2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - vf2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        vf2Var.getRadialProgress().E = interpolation;
        vf2Var.getRadialProgress().B = false;
        final float f17 = f;
        vf2Var.H1(canvas, interpolation, new Runnable() { // from class: bte
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                dte dteVar = dte.this;
                RadialProgress2 radialProgress = dteVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = dteVar.g;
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
                        rect.set(wr1.z(2, i5, drawable), wr1.y(2, i6, drawable), wr1.w(2, i5, drawable), wr1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(wr1.z(2, i5, drawable2), wr1.y(2, i6, drawable2), wr1.w(2, i5, drawable2), wr1.j(2, i6, drawable2));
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
        vf2Var.getRadialProgress().B = true;
        vf2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
