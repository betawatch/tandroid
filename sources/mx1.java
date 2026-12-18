// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class mx1 extends FrameLayout {
    public ld a;
    public kx1 b;
    public boolean c;

    public final void a(kx1 kx1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = kx1Var;
            kx1Var.setVisibility(8);
            addView(kx1Var, layoutParams);
        }
    }

    public final void b(ld ldVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ldVar;
            addView(ldVar, layoutParams);
        }
    }

    public kx1 getEditView() {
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
