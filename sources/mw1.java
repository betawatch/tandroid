// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class mw1 extends FrameLayout {
    public kd a;
    public kw1 b;
    public boolean c;

    public final void a(kw1 kw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = kw1Var;
            kw1Var.setVisibility(8);
            addView(kw1Var, layoutParams);
        }
    }

    public final void b(kd kdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = kdVar;
            addView(kdVar, layoutParams);
        }
    }

    public kw1 getEditView() {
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
