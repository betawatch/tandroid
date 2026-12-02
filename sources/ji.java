// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ji extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ pu7 c;
    public final Object d;
    public final /* synthetic */ pu7 e;
    public final /* synthetic */ pu7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji(Context context, fj fjVar, pu7 pu7Var, hn0 hn0Var, in0 in0Var) {
        super(context);
        this.c = pu7Var;
        this.e = hn0Var;
        this.f = in0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        nm9.o(textPaint, gl.M(20.0f));
        textPaint.setColor(fjVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((hn0) this.e).getRight() - gl.M(12.0f), (getHeight() / 2.0f) - gl.M(11.0f), (TextPaint) this.d);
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
        pu7 pu7Var = this.c;
        pu7 pu7Var2 = this.e;
        pu7 pu7Var3 = this.f;
        switch (b) {
            case 0:
                pu7 pu7Var4 = (pu7) this.d;
                this.b = true;
                Point point = gl.q;
                i3 = point.x > point.y ? 3 : 5;
                pu7Var.setItemCount(i3);
                pu7Var4.setItemCount(i3);
                pu7Var2.setItemCount(i3);
                pu7Var3.setItemCount(i3);
                pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var4.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var2.getLayoutParams().height = gl.M(42.0f) * i3;
                pu7Var3.getLayoutParams().height = gl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                in0 in0Var = (in0) pu7Var3;
                hn0 hn0Var = (hn0) pu7Var2;
                this.b = true;
                Point point2 = gl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                pu7Var.setItemCount(i3);
                hn0Var.setItemCount(i3);
                in0Var.setItemCount(i3);
                pu7Var.getLayoutParams().height = gl.M(42.0f) * i3;
                hn0Var.getLayoutParams().height = gl.M(42.0f) * i3;
                in0Var.getLayoutParams().height = gl.M(42.0f) * i3;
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
    public ji(Context context, pu7 pu7Var, pu7 pu7Var2, pu7 pu7Var3, pu7 pu7Var4) {
        super(context);
        this.c = pu7Var;
        this.d = pu7Var2;
        this.e = pu7Var3;
        this.f = pu7Var4;
        this.b = false;
    }
}
