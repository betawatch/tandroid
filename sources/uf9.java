// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class uf9 extends ViewGroup.MarginLayoutParams {
    public ig9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public uf9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ig9 ig9Var = this.a;
        if (ig9Var == null) {
            return -1;
        }
        return ig9Var.b();
    }

    public final int b() {
        ig9 ig9Var = this.a;
        if (ig9Var == null) {
            return -1;
        }
        return ig9Var.c();
    }

    public uf9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public uf9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public uf9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public uf9(uf9 uf9Var) {
        super((ViewGroup.LayoutParams) uf9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
