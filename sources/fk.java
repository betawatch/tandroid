// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fk extends LinearLayout {
    public final /* synthetic */ byte a = 1;
    public boolean b;
    public final /* synthetic */ t58 c;
    public final Object d;
    public final /* synthetic */ t58 e;
    public final /* synthetic */ t58 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fk(Context context, bl blVar, t58 t58Var, up0 up0Var, vp0 vp0Var) {
        super(context);
        this.c = t58Var;
        this.e = up0Var;
        this.f = vp0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        hd9.o(textPaint, cn.M(20.0f));
        textPaint.setColor(blVar.a);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        switch (this.a) {
            case 1:
                super.onDraw(canvas);
                canvas.drawText(":", ((up0) this.e).getRight() - cn.M(12.0f), (getHeight() / 2.0f) - cn.M(11.0f), (TextPaint) this.d);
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
        t58 t58Var = this.c;
        t58 t58Var2 = this.e;
        t58 t58Var3 = this.f;
        switch (b) {
            case 0:
                t58 t58Var4 = (t58) this.d;
                this.b = true;
                Point point = cn.q;
                i3 = point.x > point.y ? 3 : 5;
                t58Var.setItemCount(i3);
                t58Var4.setItemCount(i3);
                t58Var2.setItemCount(i3);
                t58Var3.setItemCount(i3);
                t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var4.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var2.getLayoutParams().height = cn.M(42.0f) * i3;
                t58Var3.getLayoutParams().height = cn.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                vp0 vp0Var = (vp0) t58Var3;
                up0 up0Var = (up0) t58Var2;
                this.b = true;
                Point point2 = cn.q;
                i3 = point2.x > point2.y ? 3 : 5;
                t58Var.setItemCount(i3);
                up0Var.setItemCount(i3);
                vp0Var.setItemCount(i3);
                t58Var.getLayoutParams().height = cn.M(42.0f) * i3;
                up0Var.getLayoutParams().height = cn.M(42.0f) * i3;
                vp0Var.getLayoutParams().height = cn.M(42.0f) * i3;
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
    public fk(Context context, t58 t58Var, t58 t58Var2, t58 t58Var3, t58 t58Var4) {
        super(context);
        this.c = t58Var;
        this.d = t58Var2;
        this.e = t58Var3;
        this.f = t58Var4;
        this.b = false;
    }
}
