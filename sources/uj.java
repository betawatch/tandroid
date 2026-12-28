// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uj extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ wy7 c;
    public final Object d;
    public final /* synthetic */ wy7 e;
    public final /* synthetic */ wy7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(Context context, nk nkVar, wy7 wy7Var, vo0 vo0Var, wo0 wo0Var) {
        super(context);
        this.c = wy7Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        g59.o(textPaint, nm.M(20.0f));
        textPaint.setColor(nkVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((vo0) this.e).getRight() - nm.M(12.0f), (getHeight() / 2.0f) - nm.M(11.0f), (TextPaint) this.d);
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
        wy7 wy7Var = this.c;
        wy7 wy7Var2 = this.e;
        wy7 wy7Var3 = this.f;
        switch (b) {
            case 0:
                wy7 wy7Var4 = (wy7) this.d;
                this.b = true;
                Point point = nm.q;
                i3 = point.x > point.y ? 3 : 5;
                wy7Var.setItemCount(i3);
                wy7Var4.setItemCount(i3);
                wy7Var2.setItemCount(i3);
                wy7Var3.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var4.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                wy7Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                wo0 wo0Var = (wo0) wy7Var3;
                vo0 vo0Var = (vo0) wy7Var2;
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                wy7Var.setItemCount(i3);
                vo0Var.setItemCount(i3);
                wo0Var.setItemCount(i3);
                wy7Var.getLayoutParams().height = nm.M(42.0f) * i3;
                vo0Var.getLayoutParams().height = nm.M(42.0f) * i3;
                wo0Var.getLayoutParams().height = nm.M(42.0f) * i3;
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
    public uj(Context context, wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, wy7 wy7Var4) {
        super(context);
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.f = wy7Var4;
        this.b = false;
    }
}
