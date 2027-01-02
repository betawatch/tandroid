// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r7f extends ogf {
    public final qg2 q3;
    public final un r3;
    public final un s3;
    public final RectF t3;
    public final Paint u3;
    public final un v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final /* synthetic */ c8f z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7f(c8f c8fVar, Activity activity, int i, q7f q7fVar, j7f j7fVar, j7f j7fVar2, ave aveVar) {
        super(activity, i, 0, false, q7fVar, j7fVar, j7fVar2, aveVar);
        this.z3 = c8fVar;
        this.q3 = new qg2((byte) 21);
        q33 q33Var = q33.h;
        this.r3 = new un(320L, this, q33Var);
        this.s3 = new un(320L, this, q33Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new un(420L, this, q33Var);
        this.y3 = new Paint(1);
    }

    @Override // a89
    public final Integer d1(int i) {
        return 0;
    }

    @Override // ogf, a89, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        int i;
        boolean z;
        float e = this.r3.e(canScrollHorizontally(-1));
        float e2 = this.s3.e(canScrollHorizontally(1));
        int i2 = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        boolean z2 = i2 > 0 || e2 > 0.0f;
        if (z2) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), jq7.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof x7f) {
                x7f x7fVar = (x7f) childAt;
                if (x7fVar.s) {
                    if (width > x7fVar.getX()) {
                        width = x7fVar.getX();
                        RecyclerView.U(x7fVar);
                    }
                    if (f4 < x7fVar.getX() + x7fVar.getWidth()) {
                        f4 = x7fVar.getX() + x7fVar.getWidth();
                        RecyclerView.U(x7fVar);
                    }
                }
            }
        }
        ave aveVar = this.r2;
        if (f4 > width) {
            int q1 = eve.q1(0.06f, eve.u0(eve.A6, aveVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = pm.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + pm.M(1.0f), (getHeight() - pm.M(28.0f)) / 2.0f, f4 - pm.M(1.0f), (pm.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u0 = eve.u0(eve.V8, aveVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (pm.M(-17.0f) + f4), (int) (rectF.top + pm.M(10.0f)), (int) (f4 + pm.M(-7.0f)), (int) (rectF.top + pm.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        c8f c8fVar = this.z3;
        long j = c8fVar.O;
        long j2 = c8fVar.i0;
        un unVar = this.v3;
        if (j != j2) {
            c8fVar.P = j;
            unVar.f(true, 0.0f);
        }
        c8fVar.O = c8fVar.i0;
        x7f x7fVar2 = null;
        x7f x7fVar3 = null;
        int i4 = 0;
        while (i4 < getChildCount()) {
            View childAt2 = getChildAt(i4);
            if (childAt2 instanceof x7f) {
                x7f x7fVar4 = (x7f) childAt2;
                if (!x7fVar4.y) {
                    i = i2;
                    if (x7fVar4.getTopicId() == c8fVar.i0) {
                        x7fVar2 = x7fVar4;
                    }
                    z = z2;
                    if (x7fVar4.getTopicId() == c8fVar.P) {
                        x7fVar3 = x7fVar4;
                    }
                    i4++;
                    i2 = i;
                    z2 = z;
                }
            }
            i = i2;
            z = z2;
            i4++;
            i2 = i;
            z2 = z;
        }
        int i5 = i2;
        boolean z3 = z2;
        if (x7fVar2 != null) {
            float x = x7fVar2.getX() + pm.M(f);
            float y = x7fVar2.getY() + pm.M(4.0f);
            float x2 = (x7fVar2.getX() + x7fVar2.getWidth()) - pm.M(f);
            float y2 = (x7fVar2.getY() + getHeight()) - pm.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (x7fVar3 != null) {
                RectF rectF3 = pm.P;
                rectF3.set(x7fVar3.getX() + pm.M(f), x7fVar3.getY() + pm.M(4.0f), (x7fVar3.getX() + x7fVar3.getWidth()) - pm.M(f), (x7fVar3.getY() + getHeight()) - pm.M(4.0f));
                pm.Z1(unVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = im2.p(eve.u0(eve.xi, aveVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, pm.M(f2), pm.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            qg2 qg2Var = this.q3;
            if (i5 > 0) {
                RectF rectF4 = pm.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, pm.M(12.0f), getHeight());
                qg2Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = pm.P;
                rectF5.set(getWidth() - pm.M(12.0f), f3, getWidth(), getHeight());
                qg2Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
