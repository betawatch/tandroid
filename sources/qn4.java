// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class qn4 extends View {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qn4(un4 un4Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = un4Var;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        byte b = this.a;
        un4 un4Var = this.b;
        switch (b) {
            case 0:
                un4Var.q.reset();
                un4Var.b(canvas, true);
                break;
            default:
                Matrix matrix = un4Var.q;
                matrix.reset();
                matrix.postTranslate(-getX(), (-getY()) + ul.m);
                matrix.postScale(1.0f / getScaleX(), 1.0f / getScaleY(), getPivotX(), getPivotY());
                un4Var.b(canvas, false);
                break;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 0:
                super.onMeasure(i, i2);
                this.b.g();
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }
}
