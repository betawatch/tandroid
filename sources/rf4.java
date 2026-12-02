// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class rf4 extends View {
    public final Paint a;
    public final Paint b;
    private final Path c;
    public int d;
    public int e;
    public upb[] f;
    public RectF[] h;
    public float n;
    public o78 r;
    public int s;

    public rf4(Context context) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.c = new Path();
        this.d = -1;
        this.e = -1;
        this.s = -1;
    }

    public final void a(float f, int i, int i2, Canvas canvas) {
        upb[] upbVarArr = this.f;
        int length = upbVarArr.length;
        int i3 = 0;
        float f2 = f;
        while (i3 < length) {
            upb upbVar = upbVarArr[i3];
            int i4 = i2;
            upbVar.c(f2, i / 2.0f, 1.0f, i4, canvas);
            f2 += upbVar.j() + gl.M(24.0f);
            i3++;
            i2 = i4;
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.f == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = 4.0f;
        int M = gl.M(4.0f) + nm9.y(24.0f, this.f.length, gl.M(4.0f));
        int i = 0;
        while (true) {
            upb[] upbVarArr = this.f;
            if (i >= upbVarArr.length) {
                break;
            }
            M = (int) (upbVarArr[i].j() + M);
            i++;
        }
        float M2 = (height - gl.M(36.0f)) / 2.0f;
        float M3 = (gl.M(36.0f) + height) / 2.0f;
        float f2 = (width - M) / 2.0f;
        float M4 = gl.M(16.0f) + f2;
        RectF rectF = gl.P;
        rectF.set(f2, M2, M + f2, M3);
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), this.a);
        float M5 = f2 + gl.M(16.0f);
        int i2 = 0;
        while (i2 < this.f.length) {
            this.h[i2].set(M5 - gl.M(16.0f), M2, this.f[i2].j() + M5 + gl.M(16.0f), M3);
            M5 += this.f[i2].j() + gl.M(24.0f);
            i2++;
            f = f;
        }
        gl.M(f);
        int j = Utilities.j((int) Math.floor(this.n), this.f.length - 1, 0);
        int j2 = Utilities.j((int) Math.ceil(this.n), this.f.length - 1, 0);
        float M6 = this.h[j].left + gl.M(r16);
        float M7 = this.h[j2].left + gl.M(r16);
        float f3 = this.n;
        float S1 = gl.S1(M6, M7, (float) (f3 - Math.floor(f3)));
        float M8 = this.h[j].right - gl.M(r16);
        float M9 = this.h[j2].right - gl.M(r16);
        float f4 = this.n;
        float S12 = gl.S1(M8, M9, (float) (f4 - Math.floor(f4)));
        RectF rectF2 = gl.P;
        rectF2.set(S1, (height - gl.M(28.0f)) / 2.0f, S12, (gl.M(28.0f) + height) / 2.0f);
        this.c.rewind();
        this.c.addRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), Path.Direction.CW);
        canvas.drawRoundRect(rectF2, gl.M(15.0f), gl.M(15.0f), this.b);
        a(M4, height, this.d, canvas);
        canvas.save();
        canvas.clipPath(this.c);
        a(M4, height, this.e, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vr1 vr1Var;
        int i = 0;
        if (this.f == null || this.h == null) {
            return false;
        }
        while (true) {
            RectF[] rectFArr = this.h;
            if (i >= rectFArr.length) {
                i = -1;
                break;
            }
            if (rectFArr[i].contains(motionEvent.getX(), motionEvent.getY())) {
                break;
            }
            i++;
        }
        if (i >= 0 && i != this.s) {
            this.s = i;
            o78 o78Var = this.r;
            if (o78Var != null && (vr1Var = o78Var.b.J) != null) {
                vr1Var.E(i);
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.s = -1;
        }
        if (motionEvent.getAction() != 0 || i < 0) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.a.setColor(i);
        invalidate();
    }

    public void setSelected(float f) {
        if (Math.abs(f - this.n) > 0.001f) {
            invalidate();
        }
        this.n = f;
    }

    public void setSelectedColor(int i) {
        this.b.setColor(i);
        invalidate();
    }

    public void setSelectedTextColor(int i) {
        this.e = i;
        invalidate();
    }

    public void setTabs(CharSequence... charSequenceArr) {
        this.f = new upb[charSequenceArr.length];
        this.h = new RectF[charSequenceArr.length];
        for (int i = 0; i < charSequenceArr.length; i++) {
            this.f[i] = new upb(charSequenceArr[i], 14.0f, gl.o());
            this.h[i] = new RectF();
        }
        invalidate();
    }

    public void setTextColor(int i) {
        this.d = i;
        invalidate();
    }
}
