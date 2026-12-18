// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jn implements wi6, fk3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public jn(View view) {
        this.a = view;
    }

    @Override // fk3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // wi6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jn)) {
            return false;
        }
        return this.a.equals(((jn) obj).a);
    }

    @Override // wi6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // wi6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
