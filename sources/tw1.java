// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class tw1 extends FrameLayout {
    public kd a;
    public rw1 b;
    public boolean c;

    public final void a(rw1 rw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = rw1Var;
            rw1Var.setVisibility(8);
            addView(rw1Var, layoutParams);
        }
    }

    public final void b(kd kdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = kdVar;
            addView(kdVar, layoutParams);
        }
    }

    public rw1 getEditView() {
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
