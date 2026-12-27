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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class odb extends View implements ypd {
    public ndb a;
    public final e2b b;
    public int c;
    public sw9 d;
    public boolean e;
    public Paint f;
    public LinearGradient h;
    public Matrix n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public odb(Context context) {
        super(context);
        int i = pwa.o() == 2 ? q28.d3 : pwa.o() == 1 ? 100 : 50;
        this.b = new e2b((Object) this, (byte) 1);
        this.e = true;
        this.a = new ndb(i);
        a();
    }

    public void a() {
        ndb ndbVar = this.a;
        ndbVar.N = 100;
        ndbVar.L = true;
        ndbVar.G = true;
        ndbVar.J = true;
        ndbVar.H = true;
        ndbVar.r = (byte) 4;
        ndbVar.w = 0.98f;
        ndbVar.v = 0.98f;
        ndbVar.u = 0.98f;
        ndbVar.c();
    }

    public final void b(float f) {
        float f2 = f < 60.0f ? 5.0f : f < 180.0f ? 9.0f : 15.0f;
        AnimatorSet animatorSet = new AnimatorSet();
        gfa gfaVar = new gfa(this, (byte) 19);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, f2);
        ofFloat.addUpdateListener(gfaVar);
        ofFloat.setDuration(600L);
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 1.0f);
        ofFloat2.addUpdateListener(gfaVar);
        ofFloat2.setDuration(2000L);
        animatorSet.playTogether(ofFloat, ofFloat2);
        animatorSet.start();
    }

    public final void c() {
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, an.M(12.0f), new int[]{16777215, -1}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.h = linearGradient;
        this.f.setShader(linearGradient);
        this.n = new Matrix();
    }

    public int getStarsRectWidth() {
        return an.M(140.0f);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        sw9 sw9Var = new sw9(this, (byte) 13);
        this.d = sw9Var;
        gl6.a(sw9Var);
        boolean e = gl6.e(131072);
        if (this.e != e) {
            this.e = e;
            invalidate();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        HashSet hashSet;
        super.onDetachedFromWindow();
        sw9 sw9Var = this.d;
        if (sw9Var == null || (hashSet = gl6.n) == null) {
            return;
        }
        hashSet.remove(sw9Var);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        super.onDraw(canvas);
        if (this.e) {
            if (this.f != null) {
                canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
            }
            this.a.d(canvas2);
            if (this.f != null) {
                canvas2.save();
                this.n.reset();
                this.n.postTranslate(0.0f, (getHeight() + 1) - an.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, getHeight() - an.M(12.0f), getWidth(), getHeight(), this.f);
                this.n.reset();
                this.n.postRotate(180.0f);
                this.n.postTranslate(0.0f, an.M(12.0f));
                this.h.setLocalMatrix(this.n);
                canvas2.drawRect(0.0f, 0.0f, getWidth(), an.M(12.0f), this.f);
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
        this.a.a.set(0.0f, 0.0f, getStarsRectWidth(), an.M(140.0f));
        this.a.a.offset((getMeasuredWidth() - this.a.a.width()) / 2.0f, (getMeasuredHeight() - this.a.a.height()) / 2.0f);
        this.a.b.set(-an.M(15.0f), -an.M(15.0f), an.M(15.0f) + getMeasuredWidth(), an.M(15.0f) + getMeasuredHeight());
        if (this.c != measuredHeight) {
            this.c = measuredHeight;
            this.a.f();
        }
    }

    public void setPaused(boolean z) {
        ndb ndbVar = this.a;
        if (z == ndbVar.g) {
            return;
        }
        ndbVar.g = z;
        if (z) {
            ndbVar.Q = System.currentTimeMillis();
            return;
        }
        for (int i = 0; i < this.a.n.size(); i++) {
            mdb mdbVar = (mdb) this.a.n.get(i);
            mdbVar.a = (System.currentTimeMillis() - this.a.Q) + mdbVar.a;
        }
        invalidate();
    }

    @Override // ypd
    public final void updateColors() {
        e2b e2bVar = this.b;
        removeCallbacks(e2bVar);
        postDelayed(e2bVar, 150L);
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
