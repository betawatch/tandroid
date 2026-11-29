// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class lw1 extends FrameLayout {
    public zd a;
    public jw1 b;
    public boolean c;

    public final void a(jw1 jw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = jw1Var;
            jw1Var.setVisibility(8);
            addView(jw1Var, layoutParams);
        }
    }

    public final void b(zd zdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = zdVar;
            addView(zdVar, layoutParams);
        }
    }

    public jw1 getEditView() {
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
