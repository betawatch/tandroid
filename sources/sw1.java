// default package

import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class sw1 extends FrameLayout {
    public ld a;
    public qw1 b;
    public boolean c;

    public final void a(qw1 qw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = qw1Var;
            qw1Var.setVisibility(8);
            addView(qw1Var, layoutParams);
        }
    }

    public final void b(ld ldVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ldVar;
            addView(ldVar, layoutParams);
        }
    }

    public qw1 getEditView() {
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
