// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ej extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ by7 c;
    public final Object d;
    public final /* synthetic */ by7 e;
    public final /* synthetic */ by7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, ak akVar, by7 by7Var, eo0 eo0Var, fo0 fo0Var) {
        super(context);
        this.c = by7Var;
        this.e = eo0Var;
        this.f = fo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        op9.p(textPaint, bm.M(20.0f));
        textPaint.setColor(akVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((eo0) this.e).getRight() - bm.M(12.0f), (getHeight() / 2.0f) - bm.M(11.0f), (TextPaint) this.d);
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
        by7 by7Var = this.c;
        by7 by7Var2 = this.e;
        by7 by7Var3 = this.f;
        switch (b) {
            case 0:
                by7 by7Var4 = (by7) this.d;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                by7Var.setItemCount(i3);
                by7Var4.setItemCount(i3);
                by7Var2.setItemCount(i3);
                by7Var3.setItemCount(i3);
                by7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                by7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                by7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                by7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                fo0 fo0Var = (fo0) by7Var3;
                eo0 eo0Var = (eo0) by7Var2;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                by7Var.setItemCount(i3);
                eo0Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                by7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                eo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                fo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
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
    public ej(Context context, by7 by7Var, by7 by7Var2, by7 by7Var3, by7 by7Var4) {
        super(context);
        this.c = by7Var;
        this.d = by7Var2;
        this.e = by7Var3;
        this.f = by7Var4;
        this.b = false;
    }
}
