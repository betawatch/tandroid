// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ ox7 c;
    public final Object d;
    public final /* synthetic */ ox7 e;
    public final /* synthetic */ ox7 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj(Context context, zj zjVar, ox7 ox7Var, fo0 fo0Var, go0 go0Var) {
        super(context);
        this.c = ox7Var;
        this.e = fo0Var;
        this.f = go0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        gp9.p(textPaint, am.M(20.0f));
        textPaint.setColor(zjVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((fo0) this.e).getRight() - am.M(12.0f), (getHeight() / 2.0f) - am.M(11.0f), (TextPaint) this.d);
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
        ox7 ox7Var = this.c;
        ox7 ox7Var2 = this.e;
        ox7 ox7Var3 = this.f;
        switch (b) {
            case 0:
                ox7 ox7Var4 = (ox7) this.d;
                this.b = true;
                Point point = am.q;
                i3 = point.x > point.y ? 3 : 5;
                ox7Var.setItemCount(i3);
                ox7Var4.setItemCount(i3);
                ox7Var2.setItemCount(i3);
                ox7Var3.setItemCount(i3);
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var4.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var2.getLayoutParams().height = am.M(42.0f) * i3;
                ox7Var3.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                go0 go0Var = (go0) ox7Var3;
                fo0 fo0Var = (fo0) ox7Var2;
                this.b = true;
                Point point2 = am.q;
                i3 = point2.x > point2.y ? 3 : 5;
                ox7Var.setItemCount(i3);
                fo0Var.setItemCount(i3);
                go0Var.setItemCount(i3);
                ox7Var.getLayoutParams().height = am.M(42.0f) * i3;
                fo0Var.getLayoutParams().height = am.M(42.0f) * i3;
                go0Var.getLayoutParams().height = am.M(42.0f) * i3;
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
    public dj(Context context, ox7 ox7Var, ox7 ox7Var2, ox7 ox7Var3, ox7 ox7Var4) {
        super(context);
        this.c = ox7Var;
        this.d = ox7Var2;
        this.e = ox7Var3;
        this.f = ox7Var4;
        this.b = false;
    }
}
