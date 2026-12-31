// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public abstract class iv1 extends FrameLayout {
    public ke a;
    public gv1 b;
    public boolean c;

    public final void a(gv1 gv1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = gv1Var;
            gv1Var.setVisibility(8);
            addView(gv1Var, layoutParams);
        }
    }

    public final void b(ke keVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = keVar;
            addView(keVar, layoutParams);
        }
    }

    public gv1 getEditView() {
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
