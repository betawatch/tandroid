// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class si extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ pw7 c;
    public final Object d;
    public final /* synthetic */ pw7 e;
    public final /* synthetic */ pw7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(Context context, oj ojVar, pw7 pw7Var, un0 un0Var, vn0 vn0Var) {
        super(context);
        this.c = pw7Var;
        this.e = un0Var;
        this.f = vn0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        io9.o(textPaint, pl.M(20.0f));
        textPaint.setColor(ojVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((un0) this.e).getRight() - pl.M(12.0f), (getHeight() / 2.0f) - pl.M(11.0f), (TextPaint) this.d);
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
        pw7 pw7Var = this.c;
        pw7 pw7Var2 = this.e;
        pw7 pw7Var3 = this.f;
        switch (b) {
            case 0:
                pw7 pw7Var4 = (pw7) this.d;
                this.b = true;
                Point point = pl.q;
                i3 = point.x > point.y ? 3 : 5;
                pw7Var.setItemCount(i3);
                pw7Var4.setItemCount(i3);
                pw7Var2.setItemCount(i3);
                pw7Var3.setItemCount(i3);
                pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var4.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var2.getLayoutParams().height = pl.M(42.0f) * i3;
                pw7Var3.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                vn0 vn0Var = (vn0) pw7Var3;
                un0 un0Var = (un0) pw7Var2;
                this.b = true;
                Point point2 = pl.q;
                i3 = point2.x > point2.y ? 3 : 5;
                pw7Var.setItemCount(i3);
                un0Var.setItemCount(i3);
                vn0Var.setItemCount(i3);
                pw7Var.getLayoutParams().height = pl.M(42.0f) * i3;
                un0Var.getLayoutParams().height = pl.M(42.0f) * i3;
                vn0Var.getLayoutParams().height = pl.M(42.0f) * i3;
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
    public si(Context context, pw7 pw7Var, pw7 pw7Var2, pw7 pw7Var3, pw7 pw7Var4) {
        super(context);
        this.c = pw7Var;
        this.d = pw7Var2;
        this.e = pw7Var3;
        this.f = pw7Var4;
        this.b = false;
    }
}
