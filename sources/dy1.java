// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class dy1 extends FrameLayout {
    public me a;
    public by1 b;
    public boolean c;

    public final void a(by1 by1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = by1Var;
            by1Var.setVisibility(8);
            addView(by1Var, layoutParams);
        }
    }

    public final void b(me meVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = meVar;
            addView(meVar, layoutParams);
        }
    }

    public by1 getEditView() {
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
