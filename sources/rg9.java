// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class rg9 extends ViewGroup.MarginLayoutParams {
    public fh9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public rg9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        fh9 fh9Var = this.a;
        if (fh9Var == null) {
            return -1;
        }
        return fh9Var.b();
    }

    public final int b() {
        fh9 fh9Var = this.a;
        if (fh9Var == null) {
            return -1;
        }
        return fh9Var.c();
    }

    public rg9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public rg9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public rg9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public rg9(rg9 rg9Var) {
        super((ViewGroup.LayoutParams) rg9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
