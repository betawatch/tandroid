// default package

import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class un implements yd6, hi3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public un(View view) {
        this.a = view;
    }

    @Override // hi3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // yd6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof un)) {
            return false;
        }
        return this.a.equals(((un) obj).a);
    }

    @Override // yd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // yd6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
