// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class kc9 extends ViewGroup.MarginLayoutParams {
    public yc9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public kc9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        yc9 yc9Var = this.a;
        if (yc9Var == null) {
            return -1;
        }
        return yc9Var.b();
    }

    public final int b() {
        yc9 yc9Var = this.a;
        if (yc9Var == null) {
            return -1;
        }
        return yc9Var.c();
    }

    public kc9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public kc9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public kc9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public kc9(kc9 kc9Var) {
        super((ViewGroup.LayoutParams) kc9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
