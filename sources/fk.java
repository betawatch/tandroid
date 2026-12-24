// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fk extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ h68 c;
    public final Object d;
    public final /* synthetic */ h68 e;
    public final /* synthetic */ h68 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(Context context, bl blVar, h68 h68Var, vp0 vp0Var, wp0 wp0Var) {
        super(context);
        this.c = h68Var;
        this.e = vp0Var;
        this.f = wp0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        dg9.p(textPaint, cn.M(20.0f));
        textPaint.setColor(blVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((vp0) this.e).getRight() - cn.M(12.0f), (getHeight() / 2.0f) - cn.M(11.0f), (TextPaint) this.d);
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
        h68 h68Var = this.c;
        h68 h68Var2 = this.e;
        h68 h68Var3 = this.f;
        switch (b) {
            case 0:
                h68 h68Var4 = (h68) this.d;
                this.b = true;
                Point point = cn.q;
                i3 = point.x > point.y ? 3 : 5;
                h68Var.setItemCount(i3);
                h68Var4.setItemCount(i3);
                h68Var2.setItemCount(i3);
                h68Var3.setItemCount(i3);
                h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var4.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var2.getLayoutParams().height = cn.M(42.0f) * i3;
                h68Var3.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                wp0 wp0Var = (wp0) h68Var3;
                vp0 vp0Var = (vp0) h68Var2;
                this.b = true;
                Point point2 = cn.q;
                i3 = point2.x > point2.y ? 3 : 5;
                h68Var.setItemCount(i3);
                vp0Var.setItemCount(i3);
                wp0Var.setItemCount(i3);
                h68Var.getLayoutParams().height = cn.M(42.0f) * i3;
                vp0Var.getLayoutParams().height = cn.M(42.0f) * i3;
                wp0Var.getLayoutParams().height = cn.M(42.0f) * i3;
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
    public fk(Context context, h68 h68Var, h68 h68Var2, h68 h68Var3, h68 h68Var4) {
        super(context);
        this.c = h68Var;
        this.d = h68Var2;
        this.e = h68Var3;
        this.f = h68Var4;
        this.b = false;
    }
}
