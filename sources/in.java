// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class in implements sd6, qh3 {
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

    @Override // sd6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in)) {
            return false;
        }
        return this.a.equals(((in) obj).a);
    }

    @Override // sd6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // sd6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
