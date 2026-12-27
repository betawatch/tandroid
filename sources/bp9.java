// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class bp9 extends ViewGroup.MarginLayoutParams {
    public pp9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public bp9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        pp9 pp9Var = this.a;
        if (pp9Var == null) {
            return -1;
        }
        return pp9Var.c();
    }

    public bp9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bp9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bp9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public bp9(bp9 bp9Var) {
        super((ViewGroup.LayoutParams) bp9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
