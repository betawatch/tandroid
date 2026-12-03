// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class nw1 extends FrameLayout {
    public gd a;
    public lw1 b;
    public boolean c;

    public final void a(lw1 lw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = lw1Var;
            lw1Var.setVisibility(8);
            addView(lw1Var, layoutParams);
        }
    }

    public final void b(gd gdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = gdVar;
            addView(gdVar, layoutParams);
        }
    }

    public lw1 getEditView() {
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
