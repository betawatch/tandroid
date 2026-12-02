// default package

import android.view.View;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nm implements da6, bg3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public nm(View view) {
        this.a = view;
    }

    @Override // bg3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // da6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nm)) {
            return false;
        }
        return this.a.equals(((nm) obj).a);
    }

    @Override // da6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // da6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
