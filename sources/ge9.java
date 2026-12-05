// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class ge9 extends ViewGroup.MarginLayoutParams {
    public ue9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public ge9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        ue9 ue9Var = this.a;
        if (ue9Var == null) {
            return -1;
        }
        return ue9Var.b();
    }

    public final int b() {
        ue9 ue9Var = this.a;
        if (ue9Var == null) {
            return -1;
        }
        return ue9Var.c();
    }

    public ge9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ge9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ge9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public ge9(ge9 ge9Var) {
        super((ViewGroup.LayoutParams) ge9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}
