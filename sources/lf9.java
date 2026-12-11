// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class lf9 extends ViewGroup.MarginLayoutParams {
    public zf9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public lf9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        zf9 zf9Var = this.a;
        if (zf9Var == null) {
            return -1;
        }
        return zf9Var.b();
    }

    public final int b() {
        zf9 zf9Var = this.a;
        if (zf9Var == null) {
            return -1;
        }
        return zf9Var.c();
    }

    public lf9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public lf9(lf9 lf9Var) {
        super((ViewGroup.LayoutParams) lf9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
