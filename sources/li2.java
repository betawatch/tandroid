// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class li2 extends ao {
    public final /* synthetic */ byte s;
    public Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - ul.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, er8.E(17.0f, getMeasuredHeight(), 2), ul.M(17.0f) + measuredWidth, (ul.M(17.0f) + getMeasuredHeight()) / 2);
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
                pp8 pp8Var = (pp8) this.w;
                rp8 rp8Var = pp8Var.d;
                if (pp8Var == rp8Var.h1.getPinnedHeader()) {
                    rp8Var.h1.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // ao, android.view.View
    public final void onDraw(Canvas canvas) {
        int r1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((ni2) this.w).f();
                break;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (r1 = svb.r1(0.15f, svb.x0(null, svb.L6, false)))) {
                    shapeDrawable.getPaint().setColor(r1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                break;
            case 5:
                canvas.save();
                canvas.translate(ul.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - ul.M(30.0f), ul.M(11.0f));
                ((gic) this.w).b.draw(canvas);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // ao, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                cd6 cd6Var = (cd6) this.w;
                TextView textView = cd6Var.f;
                TextView textView2 = cd6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = ul.q.x - ul.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - textView2.getPaint().measureText(textView2.getText().toString())) - textView.getPaint().measureText(textView.getText().toString())), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(24.0f), TLObject.FLAG_30));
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
                rp8 rp8Var = ((pp8) this.w).d;
                in inVar = rp8.H1;
                return rp8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                rp8 rp8Var = ((pp8) this.w).d;
                in inVar = rp8.H1;
                return rp8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ li2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li2(gic gicVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = gicVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li2(cd6 cd6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = cd6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li2(p6b p6bVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}
