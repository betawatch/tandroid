// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ek extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ o58 c;
    public final Object d;
    public final /* synthetic */ o58 e;
    public final /* synthetic */ o58 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ek(Context context, al alVar, o58 o58Var, rp0 rp0Var, sp0 sp0Var) {
        super(context);
        this.c = o58Var;
        this.e = rp0Var;
        this.f = sp0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        dd9.o(textPaint, an.M(20.0f));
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
        o58 o58Var = this.c;
        o58 o58Var2 = this.e;
        o58 o58Var3 = this.f;
        switch (b) {
            case 0:
                o58 o58Var4 = (o58) this.d;
                this.b = true;
                Point point = an.q;
                i3 = point.x > point.y ? 3 : 5;
                o58Var.setItemCount(i3);
                o58Var4.setItemCount(i3);
                o58Var2.setItemCount(i3);
                o58Var3.setItemCount(i3);
                o58Var.getLayoutParams().height = an.M(42.0f) * i3;
                o58Var4.getLayoutParams().height = an.M(42.0f) * i3;
                o58Var2.getLayoutParams().height = an.M(42.0f) * i3;
                o58Var3.getLayoutParams().height = an.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                sp0 sp0Var = (sp0) o58Var3;
                rp0 rp0Var = (rp0) o58Var2;
                this.b = true;
                Point point2 = an.q;
                i3 = point2.x > point2.y ? 3 : 5;
                o58Var.setItemCount(i3);
                rp0Var.setItemCount(i3);
                sp0Var.setItemCount(i3);
                o58Var.getLayoutParams().height = an.M(42.0f) * i3;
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
    public ek(Context context, o58 o58Var, o58 o58Var2, o58 o58Var3, o58 o58Var4) {
        super(context);
        this.c = o58Var;
        this.d = o58Var2;
        this.e = o58Var3;
        this.f = o58Var4;
        this.b = false;
    }
}
