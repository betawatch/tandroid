// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public abstract class ow1 extends FrameLayout {
    public hd a;
    public mw1 b;
    public boolean c;

    public final void a(mw1 mw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = mw1Var;
            mw1Var.setVisibility(8);
            addView(mw1Var, layoutParams);
        }
    }

    public final void b(hd hdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = hdVar;
            addView(hdVar, layoutParams);
        }
    }

    public mw1 getEditView() {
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
