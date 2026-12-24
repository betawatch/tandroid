// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bj2 extends jo {
    public final /* synthetic */ byte s;
    public Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - bm.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, vu8.E(17.0f, getMeasuredHeight(), 2), bm.M(17.0f) + measuredWidth, (bm.M(17.0f) + getMeasuredHeight()) / 2);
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
                gt8 gt8Var = (gt8) this.w;
                it8 it8Var = gt8Var.d;
                if (gt8Var == it8Var.h1.getPinnedHeader()) {
                    it8Var.h1.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // jo, android.view.View
    public final void onDraw(Canvas canvas) {
        int p1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((dj2) this.w).f();
                break;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (p1 = p0c.p1(0.15f, p0c.v0(null, p0c.F6, false)))) {
                    shapeDrawable.getPaint().setColor(p1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                break;
            case 5:
                canvas.save();
                canvas.translate(bm.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - bm.M(30.0f), bm.M(11.0f));
                ((mnc) this.w).b.draw(canvas);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // jo, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                tf6 tf6Var = (tf6) this.w;
                TextView textView = tf6Var.f;
                TextView textView2 = tf6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = bm.q.x - bm.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - vu8.e(textView2, textView2.getPaint())) - vu8.e(textView, textView.getPaint())), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(24.0f), TLObject.FLAG_30));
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
                it8 it8Var = ((gt8) this.w).d;
                pn pnVar = it8.H1;
                return it8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                it8 it8Var = ((gt8) this.w).d;
                pn pnVar = it8.H1;
                return it8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(mnc mncVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = mncVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(tf6 tf6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = tf6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj2(tab tabVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
