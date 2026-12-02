// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public abstract class aw1 extends FrameLayout {
    public yc a;
    public yv1 b;
    public boolean c;

    public final void a(yv1 yv1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = yv1Var;
            yv1Var.setVisibility(8);
            addView(yv1Var, layoutParams);
        }
    }

    public final void b(yc ycVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ycVar;
            addView(ycVar, layoutParams);
        }
    }

    public yv1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        this.c = z;
        this.a.setVisibility(z ? 8 : 0);
        this.b.setVisibility(z ? 0 : 8);
    }

    public void setEditSuggestionMode(boolean z) {
        setEditMode(z);
        if (z) {
            this.a.setVisibility(0);
        }
        this.b.a[0].setOnlyIconMode(z);
        this.b.a[1].setOnlyIconMode(z);
    }
}
