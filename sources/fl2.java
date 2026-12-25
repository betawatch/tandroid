// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fl2 extends kp {
    public final /* synthetic */ byte s;
    public Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - cn.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, k09.E(17.0f, getMeasuredHeight(), 2), cn.M(17.0f) + measuredWidth, (cn.M(17.0f) + getMeasuredHeight()) / 2);
                drawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.s) {
            case 3:
                super.invalidate();
                vy8 vy8Var = (vy8) this.w;
                xy8 xy8Var = vy8Var.d;
                if (vy8Var == xy8Var.k1.getPinnedHeader()) {
                    xy8Var.k1.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // kp, android.view.View
    public final void onDraw(Canvas canvas) {
        int q1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((hl2) this.w).f();
                break;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (q1 = d7c.q1(0.15f, d7c.v0(null, d7c.F6, false)))) {
                    shapeDrawable.getPaint().setColor(q1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                break;
            case 5:
                canvas.save();
                canvas.translate(cn.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - cn.M(30.0f), cn.M(11.0f));
                ((luc) this.w).b.draw(canvas);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // kp, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                sl6 sl6Var = (sl6) this.w;
                TextView textView = sl6Var.f;
                TextView textView2 = sl6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = cn.q.x - cn.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - k09.e(textView2, textView2.getPaint())) - k09.e(textView, textView.getPaint())), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(24.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        switch (this.s) {
            case 3:
                xy8 xy8Var = ((vy8) this.w).d;
                ro roVar = xy8.K1;
                return xy8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                xy8 xy8Var = ((vy8) this.w).d;
                ro roVar = xy8.K1;
                return xy8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fl2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(luc lucVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = lucVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(sl6 sl6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = sl6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl2(shb shbVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
