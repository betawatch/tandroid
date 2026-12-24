// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class in implements ee6, nh3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public in(View view) {
        this.a = view;
    }

    @Override // nh3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // ee6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in)) {
            return false;
        }
        return this.a.equals(((in) obj).a);
    }

    @Override // ee6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // ee6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
