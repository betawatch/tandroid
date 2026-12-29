// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.text.TextPaint;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uj extends LinearLayout {
    public final /* synthetic */ byte a = 0;
    public boolean b;
    public final /* synthetic */ c08 c;
    public final Object d;
    public final /* synthetic */ c08 e;
    public final /* synthetic */ c08 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj(Context context, nk nkVar, c08 c08Var, vo0 vo0Var, wo0 wo0Var) {
        super(context);
        this.c = c08Var;
        this.e = vo0Var;
        this.f = wo0Var;
        this.b = false;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        setWillNotDraw(false);
        y69.o(textPaint, nm.M(20.0f));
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
        c08 c08Var = this.c;
        c08 c08Var2 = this.e;
        c08 c08Var3 = this.f;
        switch (b) {
            case 0:
                c08 c08Var4 = (c08) this.d;
                this.b = true;
                Point point = nm.q;
                i3 = point.x > point.y ? 3 : 5;
                c08Var.setItemCount(i3);
                c08Var4.setItemCount(i3);
                c08Var2.setItemCount(i3);
                c08Var3.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var4.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var2.getLayoutParams().height = nm.M(42.0f) * i3;
                c08Var3.getLayoutParams().height = nm.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                break;
            default:
                wo0 wo0Var = (wo0) c08Var3;
                vo0 vo0Var = (vo0) c08Var2;
                this.b = true;
                Point point2 = nm.q;
                i3 = point2.x > point2.y ? 3 : 5;
                c08Var.setItemCount(i3);
                vo0Var.setItemCount(i3);
                wo0Var.setItemCount(i3);
                c08Var.getLayoutParams().height = nm.M(42.0f) * i3;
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
    public uj(Context context, c08 c08Var, c08 c08Var2, c08 c08Var3, c08 c08Var4) {
        super(context);
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.f = c08Var4;
        this.b = false;
    }
}
