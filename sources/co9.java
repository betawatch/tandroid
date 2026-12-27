// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class co9 extends ViewGroup.MarginLayoutParams {
    public qo9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public co9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        qo9 qo9Var = this.a;
        if (qo9Var == null) {
            return -1;
        }
        return qo9Var.c();
    }

    public co9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public co9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public co9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public co9(co9 co9Var) {
        super((ViewGroup.LayoutParams) co9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
