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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jwc implements c97 {
    public final td2 a;
    public final ye9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final d97 i;
    public final ewb j;
    public float k;
    public float l;

    public jwc(td2 td2Var, ws1 ws1Var, ye9 ye9Var, d97 d97Var, ewb ewbVar) {
        this.j = ewbVar;
        this.a = td2Var;
        this.i = d97Var;
        this.b = ye9Var;
        td2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ws1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, am.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = td2Var.getMessageObject().m1;
        d97Var.a.add(this);
        d97Var.a();
        d97Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new jdb(this, d97Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new iwc(this, td2Var, d97Var));
        if (td2Var.getSeekBarWaveform() != null) {
            o6a seekBarWaveform = td2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            td2 td2Var2 = seekBarWaveform.n;
            if (td2Var2 != null) {
                td2Var2.invalidate();
            }
        }
    }

    @Override // c97
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        d97 d97Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - d97Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - d97Var.getY();
        }
        td2 td2Var = this.a;
        int i = td2Var.getMessageObject().m1;
        int i2 = this.h;
        ye9 ye9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (ye9Var.getY() + (td2Var.getY() + td2Var.getRadialProgress().a.centerY())) - d97Var.getY();
            x2 = (ye9Var.getX() + (td2Var.getX() + td2Var.getRadialProgress().a.centerX())) - d97Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = r63.f.getInterpolation(f2);
        float interpolation2 = r63.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = td2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        ye9Var.getY();
        d97Var.getY();
        ye9Var.getMeasuredHeight();
        if (d97Var.getMeasuredHeight() > 0) {
            d97Var.getMeasuredHeight();
        }
        int i3 = td2Var.getRadialProgress().p;
        int i4 = jwb.Pe;
        ewb ewbVar = this.j;
        float f8 = f3;
        int w0 = jwb.w0(i4, ewbVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = vo2.f(interpolation, w0, jwb.w0(i3, ewbVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            ql0 ql0Var = recordCircle.h;
            ql0 ql0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = r63.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.X4;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((ql0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            ql0Var2.a(f4, f6, canvas, ql0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((ql0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            ql0Var.a(f4, f6, canvas, ql0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - td2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - td2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        td2Var.getRadialProgress().E = interpolation;
        td2Var.getRadialProgress().B = false;
        final float f17 = f;
        td2Var.F1(canvas, interpolation, new Runnable() { // from class: hwc
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                jwc jwcVar = jwc.this;
                RadialProgress2 radialProgress = jwcVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = jwcVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f2;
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
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(kq1.A(2, i5, drawable), kq1.z(2, i6, drawable), kq1.x(2, i5, drawable), kq1.k(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(kq1.A(2, i5, drawable2), kq1.z(2, i6, drawable2), kq1.x(2, i5, drawable2), kq1.k(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.d1 ? chatActivityEnterView2.E4 : chatActivityEnterView2.D4;
                        rect.set(i5 - am.M(12.0f), i6 - am.M(12.0f), am.M(12.0f) + i5, am.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - am.M(19.0f)) / Math.max(1.0f, recordCircle2.r - am.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        td2Var.getRadialProgress().B = true;
        td2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
