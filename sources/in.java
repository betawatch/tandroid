// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class in implements sc6, fh3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public in(View view) {
        this.a = view;
    }

    @Override // fh3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // sc6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof in)) {
            return false;
        }
        return this.a.equals(((in) obj).a);
    }

    @Override // sc6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // sc6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
