// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ri extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ ev7 c;
    public final Object d;
    public final /* synthetic */ ev7 e;
    public final /* synthetic */ ev7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri(Context context, nj njVar, ev7 ev7Var, tn0 tn0Var, un0 un0Var) {
        super(context);
        this.c = ev7Var;
        this.e = tn0Var;
        this.f = un0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        cn9.p(textPaint, ol.M(20.0f));
        textPaint.setColor(njVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((tn0) this.e).getRight() - ol.M(12.0f), (getHeight() / 2.0f) - ol.M(11.0f), (TextPaint) this.d);
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        byte b = this.a;
        ev7 ev7Var = this.c;
        ev7 ev7Var2 = this.e;
        ev7 ev7Var3 = this.f;
        switch (b) {
            case 0:
                ev7 ev7Var4 = (ev7) this.d;
                this.b = true;
                Point point = ol.q;
                i3 = point.x > point.y ? 3 : 5;
                ev7Var.setItemCount(i3);
                ev7Var4.setItemCount(i3);
                ev7Var2.setItemCount(i3);
                ev7Var3.setItemCount(i3);
                ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var4.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var2.getLayoutParams().height = ol.M(42.0f) * i3;
                ev7Var3.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                un0 un0Var = (un0) ev7Var3;
                tn0 tn0Var = (tn0) ev7Var2;
                this.b = true;
                Point point2 = ol.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ev7Var.setItemCount(i3);
                tn0Var.setItemCount(i3);
                un0Var.setItemCount(i3);
                ev7Var.getLayoutParams().height = ol.M(42.0f) * i3;
                tn0Var.getLayoutParams().height = ol.M(42.0f) * i3;
                un0Var.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
            default:
                if (!this.b) {
                    super.requestLayout();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ri(Context context, ev7 ev7Var, ev7 ev7Var2, ev7 ev7Var3, ev7 ev7Var4) {
        super(context);
        this.c = ev7Var;
        this.d = ev7Var2;
        this.e = ev7Var3;
        this.f = ev7Var4;
        this.b = false;
    }
}
