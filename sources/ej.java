// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ej extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ oy7 c;
    public final Object d;
    public final /* synthetic */ oy7 e;
    public final /* synthetic */ oy7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, ak akVar, oy7 oy7Var, fo0 fo0Var, go0 go0Var) {
        super(context);
        this.c = oy7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        ps9.o(textPaint, bm.M(20.0f));
        textPaint.setColor(akVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((fo0) this.e).getRight() - bm.M(12.0f), (getHeight() / 2.0f) - bm.M(11.0f), (TextPaint) this.d);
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
        oy7 oy7Var = this.c;
        oy7 oy7Var2 = this.e;
        oy7 oy7Var3 = this.f;
        switch (b) {
            case 0:
                oy7 oy7Var4 = (oy7) this.d;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                oy7Var.setItemCount(i3);
                oy7Var4.setItemCount(i3);
                oy7Var2.setItemCount(i3);
                oy7Var3.setItemCount(i3);
                oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                oy7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                oy7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                oy7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                go0 go0Var = (go0) oy7Var3;
                fo0 fo0Var = (fo0) oy7Var2;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                oy7Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                go0Var.setItemCount(i3);
                oy7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                fo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                go0Var.getLayoutParams().height = bm.M(42.0f) * i3;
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
    public ej(Context context, oy7 oy7Var, oy7 oy7Var2, oy7 oy7Var3, oy7 oy7Var4) {
        super(context);
        this.c = oy7Var;
        this.d = oy7Var2;
        this.e = oy7Var3;
        this.f = oy7Var4;
        this.b = false;
    }
}
