// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class l89 extends ViewGroup.MarginLayoutParams {
    public z89 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public l89(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        z89 z89Var = this.a;
        if (z89Var == null) {
            return -1;
        }
        return z89Var.c();
    }

    public l89(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public l89(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public l89(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public l89(l89 l89Var) {
        super((ViewGroup.LayoutParams) l89Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
