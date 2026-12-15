// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class in implements nd6, qh3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public in(View view) {
        this.a = view;
    }

    @Override // qh3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // nd6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in)) {
            return false;
        }
        return this.a.equals(((in) obj).a);
    }

    @Override // nd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // nd6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
