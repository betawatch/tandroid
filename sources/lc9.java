// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class lc9 extends ViewGroup.MarginLayoutParams {
    public zc9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public lc9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        zc9 zc9Var = this.a;
        if (zc9Var == null) {
            return -1;
        }
        return zc9Var.b();
    }

    public final int b() {
        zc9 zc9Var = this.a;
        if (zc9Var == null) {
            return -1;
        }
        return zc9Var.c();
    }

    public lc9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lc9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lc9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lc9(lc9 lc9Var) {
        super((ViewGroup.LayoutParams) lc9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
