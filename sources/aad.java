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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class aad implements rg7 {
    public final dg2 a;
    public final un9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final sg7 i;
    public final z6c j;
    public float k;
    public float l;

    public aad(dg2 dg2Var, ju1 ju1Var, un9 un9Var, sg7 sg7Var, z6c z6cVar) {
        this.j = z6cVar;
        this.a = dg2Var;
        this.i = sg7Var;
        this.b = un9Var;
        dg2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ju1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, cn.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = dg2Var.getMessageObject().m1;
        sg7Var.a.add(this);
        sg7Var.a();
        sg7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new snb(this, sg7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new z9d(this, dg2Var, sg7Var));
        if (dg2Var.getSeekBarWaveform() != null) {
            gga seekBarWaveform = dg2Var.getSeekBarWaveform();
            seekBarWaveform.v.f(true, 0.0f);
            dg2 dg2Var2 = seekBarWaveform.n;
            if (dg2Var2 != null) {
                dg2Var2.invalidate();
            }
        }
    }

    @Override // rg7
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        sg7 sg7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - sg7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - sg7Var.getY();
        }
        dg2 dg2Var = this.a;
        int i = dg2Var.getMessageObject().m1;
        int i2 = this.h;
        un9 un9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (un9Var.getY() + (dg2Var.getY() + dg2Var.getRadialProgress().a.centerY())) - sg7Var.getY();
            x2 = (un9Var.getX() + (dg2Var.getX() + dg2Var.getRadialProgress().a.centerX())) - sg7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = k93.f.getInterpolation(f2);
        float interpolation2 = k93.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = dg2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        un9Var.getY();
        sg7Var.getY();
        un9Var.getMeasuredHeight();
        if (sg7Var.getMeasuredHeight() > 0) {
            sg7Var.getMeasuredHeight();
        }
        int i3 = dg2Var.getRadialProgress().p;
        int i4 = d7c.Je;
        z6c z6cVar = this.j;
        float f8 = f3;
        int u0 = d7c.u0(i4, z6cVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = mr2.f(interpolation, u0, d7c.u0(i3, z6cVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            gn0 gn0Var = recordCircle.h;
            gn0 gn0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = k93.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.a5;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((gn0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            gn0Var2.a(f4, f6, canvas, gn0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((gn0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            gn0Var.a(f4, f6, canvas, gn0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - dg2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - dg2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        dg2Var.getRadialProgress().E = interpolation;
        dg2Var.getRadialProgress().B = false;
        final float f17 = f;
        dg2Var.G1(canvas, interpolation, new Runnable() { // from class: y9d
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                aad aadVar = aad.this;
                RadialProgress2 radialProgress = aadVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = aadVar.g;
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
                        rect.set(bs1.z(2, i5, drawable), bs1.y(2, i6, drawable), bs1.w(2, i5, drawable), bs1.j(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(bs1.z(2, i5, drawable2), bs1.y(2, i6, drawable2), bs1.w(2, i5, drawable2), bs1.j(2, i6, drawable2));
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
        dg2Var.getRadialProgress().B = true;
        dg2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
