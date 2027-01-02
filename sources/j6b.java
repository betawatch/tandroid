// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j6b extends FrameLayout {
    public final m8c a;
    public final gf6 b;

    public j6b(Context context, gf6 gf6Var, m8c m8cVar) {
        super(context);
        this.a = m8cVar;
        this.b = gf6Var;
        addView(gf6Var);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        gf6 gf6Var = this.b;
        gf6Var.measure(i, i2);
        int measuredWidth = (gf6Var.getMeasuredWidth() - gf6Var.getPaddingLeft()) - gf6Var.getPaddingRight();
        int measuredHeight = (gf6Var.getMeasuredHeight() - gf6Var.getPaddingTop()) - gf6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        gf6Var.setPivotX(gf6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        gf6Var.setPivotY(gf6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        gf6Var.setTranslationX((f5 / 2.0f) - (f2 + gf6Var.getPaddingLeft()));
        gf6Var.setTranslationY((f6 / 2.0f) - (f4 + gf6Var.getPaddingTop()));
        gf6Var.setScaleX(min);
        gf6Var.setScaleY(min);
    }
}
