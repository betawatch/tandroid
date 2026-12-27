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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class n3e extends qce {
    public final s63 q3;
    public final go r3;
    public final go s3;
    public final RectF t3;
    public final Paint u3;
    public final go v3;
    public Drawable w3;
    public int x3;
    public final Paint y3;
    public final /* synthetic */ z3e z3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3e(z3e z3eVar, Activity activity, int i, m3e m3eVar, g3e g3eVar, g3e g3eVar2, bqd bqdVar) {
        super(activity, i, 0, false, m3eVar, g3eVar, g3eVar2, bqdVar);
        this.z3 = z3eVar;
        this.q3 = new s63((byte) 13);
        c93 c93Var = c93.h;
        this.r3 = new go(320L, this, c93Var);
        this.s3 = new go(320L, this, c93Var);
        this.t3 = new RectF();
        this.u3 = new Paint(1);
        this.v3 = new go(420L, this, c93Var);
        this.y3 = new Paint(1);
    }

    @Override // pn9
    public final Integer d1(int i) {
        return 0;
    }

    @Override // qce, pn9, android.view.ViewGroup, android.view.View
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
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
        } else {
            canvas2 = canvas;
        }
        float width = getWidth();
        float f4 = 0.0f;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof u3e) {
                u3e u3eVar = (u3e) childAt;
                if (u3eVar.s) {
                    if (width > u3eVar.getX()) {
                        width = u3eVar.getX();
                        RecyclerView.U(u3eVar);
                    }
                    if (f4 < u3eVar.getX() + u3eVar.getWidth()) {
                        f4 = u3eVar.getX() + u3eVar.getWidth();
                        RecyclerView.U(u3eVar);
                    }
                }
            }
        }
        bqd bqdVar = this.r2;
        if (f4 > width) {
            int q1 = fqd.q1(0.06f, fqd.u0(fqd.A6, bqdVar));
            Paint paint = this.y3;
            paint.setColor(q1);
            RectF rectF = an.P;
            f2 = 14.0f;
            f = 1.0f;
            rectF.set(width + an.M(1.0f), (getHeight() - an.M(28.0f)) / 2.0f, f4 - an.M(1.0f), (an.M(28.0f) + getHeight()) / 2.0f);
            canvas2.drawRoundRect(rectF, an.M(14.0f), an.M(14.0f), paint);
            if (this.w3 == null) {
                this.w3 = getContext().getResources().getDrawable(R.drawable.msg_limit_pin).mutate();
            }
            int u0 = fqd.u0(fqd.V8, bqdVar);
            if (this.x3 != u0) {
                Drawable drawable = this.w3;
                this.x3 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            this.w3.setBounds((int) (an.M(-17.0f) + f4), (int) (rectF.top + an.M(10.0f)), (int) (f4 + an.M(-7.0f)), (int) (rectF.top + an.M(20.0f)));
            this.w3.draw(canvas2);
        } else {
            f = 1.0f;
            f2 = 14.0f;
        }
        super.dispatchDraw(canvas);
        z3e z3eVar = this.z3;
        long j = z3eVar.O;
        long j2 = z3eVar.i0;
        go goVar = this.v3;
        if (j != j2) {
            z3eVar.P = j;
            goVar.f(true, 0.0f);
        }
        z3eVar.O = z3eVar.i0;
        u3e u3eVar2 = null;
        u3e u3eVar3 = null;
        int i4 = 0;
        while (i4 < getChildCount()) {
            View childAt2 = getChildAt(i4);
            if (childAt2 instanceof u3e) {
                u3e u3eVar4 = (u3e) childAt2;
                if (!u3eVar4.y) {
                    i = i2;
                    if (u3eVar4.getTopicId() == z3eVar.i0) {
                        u3eVar2 = u3eVar4;
                    }
                    z = z2;
                    if (u3eVar4.getTopicId() == z3eVar.P) {
                        u3eVar3 = u3eVar4;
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
        if (u3eVar2 != null) {
            float x = u3eVar2.getX() + an.M(f);
            float y = u3eVar2.getY() + an.M(4.0f);
            float x2 = (u3eVar2.getX() + u3eVar2.getWidth()) - an.M(f);
            float y2 = (u3eVar2.getY() + getHeight()) - an.M(4.0f);
            RectF rectF2 = this.t3;
            rectF2.set(x, y, x2, y2);
            if (u3eVar3 != null) {
                RectF rectF3 = an.P;
                rectF3.set(u3eVar3.getX() + an.M(f), u3eVar3.getY() + an.M(4.0f), (u3eVar3.getX() + u3eVar3.getWidth()) - an.M(f), (u3eVar3.getY() + getHeight()) - an.M(4.0f));
                an.Z1(goVar.f(false, f), rectF3, rectF2, rectF2);
            }
            int p = fr2.p(fqd.u0(fqd.xi, bqdVar), 31);
            Paint paint2 = this.u3;
            paint2.setColor(p);
            canvas2.drawRoundRect(rectF2, an.M(f2), an.M(f2), paint2);
        }
        if (z3) {
            canvas2.save();
            s63 s63Var = this.q3;
            if (i5 > 0) {
                RectF rectF4 = an.P;
                f3 = 0.0f;
                rectF4.set(0.0f, 0.0f, an.M(12.0f), getHeight());
                s63Var.l(canvas2, rectF4, 0, e);
            } else {
                f3 = 0.0f;
            }
            if (e2 > f3) {
                RectF rectF5 = an.P;
                rectF5.set(getWidth() - an.M(12.0f), f3, getWidth(), getHeight());
                s63Var.l(canvas2, rectF5, 2, e2);
            }
            canvas2.restore();
            canvas2.restore();
        }
    }
}
