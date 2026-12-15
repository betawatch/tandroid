// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ej extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ ry7 c;
    public final Object d;
    public final /* synthetic */ ry7 e;
    public final /* synthetic */ ry7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, ak akVar, ry7 ry7Var, fo0 fo0Var, go0 go0Var) {
        super(context);
        this.c = ry7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        ss9.o(textPaint, bm.M(20.0f));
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
        ry7 ry7Var = this.c;
        ry7 ry7Var2 = this.e;
        ry7 ry7Var3 = this.f;
        switch (b) {
            case 0:
                ry7 ry7Var4 = (ry7) this.d;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                ry7Var.setItemCount(i3);
                ry7Var4.setItemCount(i3);
                ry7Var2.setItemCount(i3);
                ry7Var3.setItemCount(i3);
                ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                ry7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                go0 go0Var = (go0) ry7Var3;
                fo0 fo0Var = (fo0) ry7Var2;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ry7Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                go0Var.setItemCount(i3);
                ry7Var.getLayoutParams().height = bm.M(42.0f) * i3;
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
    public ej(Context context, ry7 ry7Var, ry7 ry7Var2, ry7 ry7Var3, ry7 ry7Var4) {
        super(context);
        this.c = ry7Var;
        this.d = ry7Var2;
        this.e = ry7Var3;
        this.f = ry7Var4;
        this.b = false;
    }
}
