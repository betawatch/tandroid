// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ej extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ uz7 c;
    public final Object d;
    public final /* synthetic */ uz7 e;
    public final /* synthetic */ uz7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(Context context, ak akVar, uz7 uz7Var, do0 do0Var, eo0 eo0Var) {
        super(context);
        this.c = uz7Var;
        this.e = do0Var;
        this.f = eo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        nu9.p(textPaint, bm.M(20.0f));
        textPaint.setColor(akVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((do0) this.e).getRight() - bm.M(12.0f), (getHeight() / 2.0f) - bm.M(11.0f), (TextPaint) this.d);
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
        uz7 uz7Var = this.c;
        uz7 uz7Var2 = this.e;
        uz7 uz7Var3 = this.f;
        switch (b) {
            case 0:
                uz7 uz7Var4 = (uz7) this.d;
                this.b = true;
                Point point = bm.q;
                i3 = point.x > point.y ? 3 : 5;
                uz7Var.setItemCount(i3);
                uz7Var4.setItemCount(i3);
                uz7Var2.setItemCount(i3);
                uz7Var3.setItemCount(i3);
                uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var4.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var2.getLayoutParams().height = bm.M(42.0f) * i3;
                uz7Var3.getLayoutParams().height = bm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                eo0 eo0Var = (eo0) uz7Var3;
                do0 do0Var = (do0) uz7Var2;
                this.b = true;
                Point point2 = bm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                uz7Var.setItemCount(i3);
                do0Var.setItemCount(i3);
                eo0Var.setItemCount(i3);
                uz7Var.getLayoutParams().height = bm.M(42.0f) * i3;
                do0Var.getLayoutParams().height = bm.M(42.0f) * i3;
                eo0Var.getLayoutParams().height = bm.M(42.0f) * i3;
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
    public ej(Context context, uz7 uz7Var, uz7 uz7Var2, uz7 uz7Var3, uz7 uz7Var4) {
        super(context);
        this.c = uz7Var;
        this.d = uz7Var2;
        this.e = uz7Var3;
        this.f = uz7Var4;
        this.b = false;
    }
}
