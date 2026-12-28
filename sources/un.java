// default package

import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class un implements ud6, gi3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public un(View view) {
        this.a = view;
    }

    @Override // gi3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // ud6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof un)) {
            return false;
        }
        return this.a.equals(((un) obj).a);
    }

    @Override // ud6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ud6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
