// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class ita extends View implements xue {
    public hta a;
    public final wq9 b;
    public int c;
    public tg9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ita(Context context) {
        super(context);
        int i = yda.o() == 2 ? jq7.d3 : yda.o() == 1 ? 100 : 50;
        this.b = new wq9(this, (byte) 8);
        this.e = true;
        this.a = new hta(i);
        a();
    }

    public void a() {
        hta htaVar = this.a;
        htaVar.N = 100;
        htaVar.L = true;
        htaVar.G = true;
        htaVar.J = true;
        htaVar.H = true;
        htaVar.r = (byte) 4;
        htaVar.w = 0.98f;
        htaVar.v = 0.98f;
        htaVar.u = 0.98f;
        htaVar.c();
    }

    public final void b(float f) {
        float f2 = f < 60.0f ? 5.0f : f < 180.0f ? 9.0f : 15.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        vx9 vx9Var = new vx9(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(vx9Var);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(vx9Var);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return pm.M(140.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        tg9 tg9Var = new tg9(this, (byte) 13);
        this.d = tg9Var;
        a3i.a(tg9Var);
        boolean e = a3i.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        tg9 tg9Var = this.d;
        if (tg9Var == null || (hashSet = a3i.n) == null) {
            return;
        }
        hashSet.remove(tg9Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.e) {
            if (this.f != null) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            this.a.d(canvas2);
            if (this.f != null) {
                canvas2.save();
                this.n.reset();
                this.n.postTranslate(0.0f, (getHeight() + 1) - pm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - pm.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, pm.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), pm.M(12.0f), this.f);
                canvas2.restore();
                canvas2.restore();
            }
            if (this.a.g) {
                return;
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredHeight = getMeasuredHeight() + (getMeasuredWidth() << 16);
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), pm.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-pm.M(15.0f), -pm.M(15.0f), pm.M(15.0f) + getMeasuredWidth(), pm.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        hta htaVar = this.a;
        if (z == htaVar.g) {
            return;
        }
        htaVar.g = z;
        if (z) {
            htaVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            gta gtaVar = (gta) this.a.n.get(i);
            gtaVar.a = (System.currentTimeMillis() - this.a.Q) + gtaVar.a;
        }
        invalidate();
    }

    @Override // xue
    public final void updateColors() {
        wq9 wq9Var = this.b;
        removeCallbacks(wq9Var);
        postDelayed(wq9Var, 150L);
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
