// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class tw1 extends FrameLayout {
    public jd a;
    public rw1 b;
    public boolean c;

    public final void a(rw1 rw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = rw1Var;
            rw1Var.setVisibility(8);
            addView(rw1Var, layoutParams);
        }
    }

    public final void b(jd jdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = jdVar;
            addView(jdVar, layoutParams);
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
