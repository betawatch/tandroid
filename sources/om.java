// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class om implements f96, hf3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public om(View view) {
        this.a = view;
    }

    @Override // hf3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // f96
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof om)) {
            return false;
        }
        return this.a.equals(((om) obj).a);
    }

    @Override // f96
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // f96
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
