// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ek extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ c68 c;
    public final Object d;
    public final /* synthetic */ c68 e;
    public final /* synthetic */ c68 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(Context context, al alVar, c68 c68Var, rp0 rp0Var, sp0 sp0Var) {
        super(context);
        this.c = c68Var;
        this.e = rp0Var;
        this.f = sp0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        de9.o(textPaint, an.M(20.0f));
        textPaint.setColor(alVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((rp0) this.e).getRight() - an.M(12.0f), (getHeight() / 2.0f) - an.M(11.0f), (TextPaint) this.d);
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
        c68 c68Var = this.c;
        c68 c68Var2 = this.e;
        c68 c68Var3 = this.f;
        switch (b) {
            case 0:
                c68 c68Var4 = (c68) this.d;
                this.b = true;
                Point point = an.q;
                i3 = point.x > point.y ? 3 : 5;
                c68Var.setItemCount(i3);
                c68Var4.setItemCount(i3);
                c68Var2.setItemCount(i3);
                c68Var3.setItemCount(i3);
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var4.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var2.getLayoutParams().height = an.M(42.0f) * i3;
                c68Var3.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                sp0 sp0Var = (sp0) c68Var3;
                rp0 rp0Var = (rp0) c68Var2;
                this.b = true;
                Point point2 = an.q;
                i3 = point2.x > point2.y ? 3 : 5;
                c68Var.setItemCount(i3);
                rp0Var.setItemCount(i3);
                sp0Var.setItemCount(i3);
                c68Var.getLayoutParams().height = an.M(42.0f) * i3;
                rp0Var.getLayoutParams().height = an.M(42.0f) * i3;
                sp0Var.getLayoutParams().height = an.M(42.0f) * i3;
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
    public ek(Context context, c68 c68Var, c68 c68Var2, c68 c68Var3, c68 c68Var4) {
        super(context);
        this.c = c68Var;
        this.d = c68Var2;
        this.e = c68Var3;
        this.f = c68Var4;
        this.b = false;
    }
}
