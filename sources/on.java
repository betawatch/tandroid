// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class on implements x86, eg3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public on(View view) {
        this.a = view;
    }

    @Override // eg3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // x86
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof on)) {
            return false;
        }
        return this.a.equals(((on) obj).a);
    }

    @Override // x86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // x86
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
