// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class io implements xj6, cl3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public io(View view) {
        this.a = view;
    }

    @Override // cl3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // xj6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io)) {
            return false;
        }
        return this.a.equals(((io) obj).a);
    }

    @Override // xj6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // xj6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
