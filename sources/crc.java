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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class crc implements t57 {
    public final bd2 a;
    public final u99 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final n22 i;
    public final wqb j;
    public float k;
    public float l;

    public crc(bd2 bd2Var, ns1 ns1Var, u99 u99Var, n22 n22Var, wqb wqbVar) {
        this.j = wqbVar;
        this.a = bd2Var;
        this.i = n22Var;
        this.b = u99Var;
        bd2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ns1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.M;
            recordCircle.N = true;
            recordCircle.O = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, hm.L(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = bd2Var.getMessageObject().m1;
        ((ArrayList) n22Var.c).add(this);
        n22Var.a();
        ((ViewGroup) n22Var.d).invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new fpc(this, n22Var, (byte) 2));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new brc(this, bd2Var, n22Var));
        if (bd2Var.getSeekBarWaveform() != null) {
            q1a seekBarWaveform = bd2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            bd2 bd2Var2 = seekBarWaveform.n;
            if (bd2Var2 != null) {
                bd2Var2.invalidate();
            }
        }
    }

    @Override // t57
    public final void a(final Canvas canvas) {
        float x;
        final float y;
        float y2;
        float x2;
        float f;
        final float f2 = this.d;
        float f3 = f2 > 0.6f ? 1.0f : f2 / 0.6f;
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        n22 n22Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.K) - n22Var.getX();
            y = (recordCircle.getY() + recordCircle.L) - n22Var.getY();
        }
        bd2 bd2Var = this.a;
        int i = bd2Var.getMessageObject().m1;
        int i2 = this.h;
        u99 u99Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (u99Var.getY() + (bd2Var.getY() + bd2Var.getRadialProgress().a.centerY())) - n22Var.getY();
            x2 = (u99Var.getX() + (bd2Var.getX() + bd2Var.getRadialProgress().a.centerX())) - n22Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = r53.f.getInterpolation(f2);
        float interpolation2 = r53.h.getInterpolation(f2);
        final float f4 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f5 = 1.0f - interpolation;
        final float f6 = (y2 * interpolation) + (y * f5);
        float height = bd2Var.getRadialProgress().a.height() / 2.0f;
        float f7 = (height * interpolation) + (this.c * f5);
        u99Var.getY();
        n22Var.getY();
        u99Var.getMeasuredHeight();
        if (n22Var.getMeasuredHeight() > 0) {
            n22Var.getMeasuredHeight();
        }
        int i3 = bd2Var.getRadialProgress().p;
        int i4 = brb.Pe;
        wqb wqbVar = this.j;
        float f8 = f3;
        int v0 = brb.v0(i4, wqbVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f9 = co2.f(interpolation, v0, brb.v0(i3, wqbVar));
        Paint paint = this.e;
        paint.setColor(f9);
        if (recordCircle != null) {
            float f10 = 1.0f - f8;
            gl0 gl0Var = recordCircle.h;
            gl0 gl0Var2 = recordCircle.n;
            f = x;
            float interpolation3 = r53.g.getInterpolation(recordCircle.I);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f11 = chatActivityEnterView.X4;
            float f12 = f11 > 0.7f ? 1.0f : f11 / 0.7f;
            canvas.save();
            float f13 = ((gl0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.V4 * f12 * interpolation3 * f10;
            canvas.scale(f13, f13, f4, f6);
            gl0Var2.a(f4, f6, canvas, gl0Var2.d);
            canvas.restore();
            float f14 = ((gl0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.V4 * f12 * interpolation3 * f10;
            canvas.save();
            canvas.scale(f14, f14, f4, f6);
            gl0Var.a(f4, f6, canvas, gl0Var.d);
            canvas.restore();
        } else {
            f = x;
        }
        canvas.drawCircle(f4, f6, f7, paint);
        canvas.save();
        final float f15 = f7 / height;
        canvas.scale(f15, f15, f4, f6);
        final float centerX = f4 - bd2Var.getRadialProgress().a.centerX();
        final float centerY = f6 - bd2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        bd2Var.getRadialProgress().E = interpolation;
        bd2Var.getRadialProgress().B = false;
        final float f16 = f;
        bd2Var.E1(canvas, interpolation, new Runnable() { // from class: arc
            @Override // java.lang.Runnable
            public final void run() {
                float f17;
                Canvas canvas2;
                Drawable drawable;
                crc crcVar = crc.this;
                RadialProgress2 radialProgress = crcVar.a.getRadialProgress();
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
                ChatActivityEnterView.RecordCircle recordCircle2 = crcVar.g;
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
                        rect.set(bq1.A(2, i5, drawable), bq1.y(2, i6, drawable), bq1.w(2, i5, drawable), bq1.i(2, i6, drawable));
                        if (drawable2 != null) {
                            drawable2.setBounds(bq1.A(2, i5, drawable2), bq1.y(2, i6, drawable2), bq1.w(2, i5, drawable2), bq1.i(2, i6, drawable2));
                        }
                    } else {
                        f17 = f24;
                        canvas2 = canvas3;
                        drawable = chatActivityEnterView2.d1 ? chatActivityEnterView2.E4 : chatActivityEnterView2.D4;
                        rect.set(i5 - hm.L(12.0f), i6 - hm.L(12.0f), hm.L(12.0f) + i5, hm.L(12.0f) + i6);
                    }
                    Drawable drawable3 = drawable;
                    Drawable drawable4 = drawable2;
                    drawable3.setBounds(rect);
                    recordCircle2.d0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.M - hm.L(19.0f)) / Math.max(1.0f, recordCircle2.r - hm.L(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable3, drawable4, recordCircle2.f, (int) (255.0f * f17));
                }
                canvas3.scale(f20, f20, f22, f23);
                canvas3.translate(f18, f19);
            }
        });
        bd2Var.getRadialProgress().B = true;
        bd2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
