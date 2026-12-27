// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class io implements zj6, dl3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public io(View view) {
        this.a = view;
    }

    @Override // dl3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // zj6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof io)) {
            return false;
        }
        return this.a.equals(((io) obj).a);
    }

    @Override // zj6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // zj6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
