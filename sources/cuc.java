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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cuc implements t77 {
    public final ld2 a;
    public final mc9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final u77 i;
    public final stb j;
    public float k;
    public float l;

    public cuc(ld2 ld2Var, ns1 ns1Var, mc9 mc9Var, u77 u77Var, stb stbVar) {
        this.j = stbVar;
        this.a = ld2Var;
        this.i = u77Var;
        this.b = mc9Var;
        ld2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ns1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, ol.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = ld2Var.getMessageObject().m1;
        u77Var.a.add(this);
        u77Var.a();
        u77Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new apc(this, u77Var, (byte) 3));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new buc(this, ld2Var, u77Var));
        if (ld2Var.getSeekBarWaveform() != null) {
            i4a seekBarWaveform = ld2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            ld2 ld2Var2 = seekBarWaveform.n;
            if (ld2Var2 != null) {
                ld2Var2.invalidate();
            }
        }
    }

    @Override // t77
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        u77 u77Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - u77Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - u77Var.getY();
        }
        ld2 ld2Var = this.a;
        int i = ld2Var.getMessageObject().m1;
        int i2 = this.h;
        mc9 mc9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (mc9Var.getY() + (ld2Var.getY() + ld2Var.getRadialProgress().a.centerY())) - u77Var.getY();
            x2 = (mc9Var.getX() + (ld2Var.getX() + ld2Var.getRadialProgress().a.centerX())) - u77Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = j63.f.getInterpolation(f2);
        float interpolation2 = j63.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = ld2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        mc9Var.getY();
        u77Var.getY();
        mc9Var.getMeasuredHeight();
        if (u77Var.getMeasuredHeight() > 0) {
            u77Var.getMeasuredHeight();
        }
        int i3 = ld2Var.getRadialProgress().p;
        int i4 = xtb.Pe;
        stb stbVar = this.j;
        float f8 = f3;
        int v0 = xtb.v0(i4, stbVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = lo2.f(interpolation, v0, xtb.v0(i3, stbVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            dl0 dl0Var = recordCircle.h;
            dl0 dl0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = j63.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.X4;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            int save = canvas.save();
            float f13 = f12;
            float f14 = ((dl0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f13 * interpolation3 * f10;
            canvas.scale(f14, f14, f4, f6);
            dl0Var2.a(f4, f6, canvas, dl0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((dl0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f13 * interpolation3 * f10;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f4, f6);
            dl0Var.a(f4, f6, canvas, dl0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f16 = f7 / height;
        canvas.scale(f16, f16, f4, f6);
        final float centerX = f4 - ld2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - ld2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        ld2Var.getRadialProgress().E = interpolation;
        ld2Var.getRadialProgress().B = false;
        final float f17 = f;
        ld2Var.E1(canvas, interpolation, new Runnable() { // from class: auc
            @Override // java.lang.Runnable
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                cuc cucVar = cuc.this;
                RadialProgress2 radialProgress = cucVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = cucVar.g;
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
                        rect.set(cq1.A(2, i5, drawable), cq1.y(2, i6, drawable), cq1.w(2, i5, drawable), cq1.i(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(cq1.A(2, i5, drawable2), cq1.y(2, i6, drawable2), cq1.w(2, i5, drawable2), cq1.i(2, i6, drawable2));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.d1 ? chatActivityEnterView2.E4 : chatActivityEnterView2.D4;
                        rect.set(i5 - ol.M(12.0f), i6 - ol.M(12.0f), ol.M(12.0f) + i5, ol.M(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - ol.M(19.0f)) / Math.max(1.0f, recordCircle2.r - ol.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        ld2Var.getRadialProgress().B = true;
        ld2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
