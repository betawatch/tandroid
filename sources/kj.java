// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kj extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ ns7 c;
    public final Object d;
    public final /* synthetic */ ns7 e;
    public final /* synthetic */ ns7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kj(Context context, gk gkVar, ns7 ns7Var, wn0 wn0Var, xn0 xn0Var) {
        super(context);
        this.c = ns7Var;
        this.e = wn0Var;
        this.f = xn0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        mk9.p(textPaint, hm.L(20.0f));
        textPaint.setColor(gkVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((wn0) this.e).getRight() - hm.L(12.0f), (getHeight() / 2.0f) - hm.L(11.0f), (TextPaint) this.d);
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
        ns7 ns7Var = this.c;
        ns7 ns7Var2 = this.e;
        ns7 ns7Var3 = this.f;
        switch (b) {
            case 0:
                ns7 ns7Var4 = (ns7) this.d;
                this.b = true;
                Point point = hm.q;
                i3 = point.x > point.y ? 3 : 5;
                ns7Var.setItemCount(i3);
                ns7Var4.setItemCount(i3);
                ns7Var2.setItemCount(i3);
                ns7Var3.setItemCount(i3);
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var4.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var2.getLayoutParams().height = hm.L(42.0f) * i3;
                ns7Var3.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                xn0 xn0Var = (xn0) ns7Var3;
                wn0 wn0Var = (wn0) ns7Var2;
                this.b = true;
                Point point2 = hm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ns7Var.setItemCount(i3);
                wn0Var.setItemCount(i3);
                xn0Var.setItemCount(i3);
                ns7Var.getLayoutParams().height = hm.L(42.0f) * i3;
                wn0Var.getLayoutParams().height = hm.L(42.0f) * i3;
                xn0Var.getLayoutParams().height = hm.L(42.0f) * i3;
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
    public kj(Context context, ns7 ns7Var, ns7 ns7Var2, ns7 ns7Var3, ns7 ns7Var4) {
        super(context);
        this.c = ns7Var;
        this.d = ns7Var2;
        this.e = ns7Var3;
        this.f = ns7Var4;
        this.b = false;
    }
}
