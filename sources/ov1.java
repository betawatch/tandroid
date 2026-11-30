// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class ov1 extends FrameLayout {
    public zc a;
    public mv1 b;
    public boolean c;

    public final void a(mv1 mv1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = mv1Var;
            mv1Var.setVisibility(8);
            addView(mv1Var, layoutParams);
        }
    }

    public final void b(zc zcVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = zcVar;
            addView(zcVar, layoutParams);
        }
    }

    public mv1 getEditView() {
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
