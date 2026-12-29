// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class oh9 extends ViewGroup.MarginLayoutParams {
    public ci9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public oh9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ci9 ci9Var = this.a;
        if (ci9Var == null) {
            return -1;
        }
        return ci9Var.c();
    }

    public oh9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oh9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oh9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public oh9(oh9 oh9Var) {
        super((ViewGroup.LayoutParams) oh9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
