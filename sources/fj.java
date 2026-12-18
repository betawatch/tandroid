// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fj extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ s48 c;
    public final Object d;
    public final /* synthetic */ s48 e;
    public final /* synthetic */ s48 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj(Context context, bk bkVar, s48 s48Var, vo0 vo0Var, wo0 wo0Var) {
        super(context);
        this.c = s48Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        le9.p(textPaint, cm.M(20.0f));
        textPaint.setColor(bkVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((vo0) this.e).getRight() - cm.M(12.0f), (getHeight() / 2.0f) - cm.M(11.0f), (TextPaint) this.d);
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
        s48 s48Var = this.c;
        s48 s48Var2 = this.e;
        s48 s48Var3 = this.f;
        switch (b) {
            case 0:
                s48 s48Var4 = (s48) this.d;
                this.b = true;
                Point point = cm.q;
                i3 = point.x > point.y ? 3 : 5;
                s48Var.setItemCount(i3);
                s48Var4.setItemCount(i3);
                s48Var2.setItemCount(i3);
                s48Var3.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var4.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var2.getLayoutParams().height = cm.M(42.0f) * i3;
                s48Var3.getLayoutParams().height = cm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                wo0 wo0Var = (wo0) s48Var3;
                vo0 vo0Var = (vo0) s48Var2;
                this.b = true;
                Point point2 = cm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                s48Var.setItemCount(i3);
                vo0Var.setItemCount(i3);
                wo0Var.setItemCount(i3);
                s48Var.getLayoutParams().height = cm.M(42.0f) * i3;
                vo0Var.getLayoutParams().height = cm.M(42.0f) * i3;
                wo0Var.getLayoutParams().height = cm.M(42.0f) * i3;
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
    public fj(Context context, s48 s48Var, s48 s48Var2, s48 s48Var3, s48 s48Var4) {
        super(context);
        this.c = s48Var;
        this.d = s48Var2;
        this.e = s48Var3;
        this.f = s48Var4;
        this.b = false;
    }
}
