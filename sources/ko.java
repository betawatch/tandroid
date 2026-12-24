// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ko implements fk6, kl3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public ko(View view) {
        this.a = view;
    }

    @Override // kl3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // fk6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ko)) {
            return false;
        }
        return this.a.equals(((ko) obj).a);
    }

    @Override // fk6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // fk6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
