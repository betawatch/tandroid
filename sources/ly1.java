// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class ly1 extends FrameLayout {
    public me a;
    public jy1 b;
    public boolean c;

    public final void a(jy1 jy1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = jy1Var;
            jy1Var.setVisibility(8);
            addView(jy1Var, layoutParams);
        }
    }

    public final void b(me meVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = meVar;
            addView(meVar, layoutParams);
        }
    }

    public jy1 getEditView() {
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
