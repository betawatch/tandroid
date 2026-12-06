// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bn implements nb6, ah3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public bn(View view) {
        this.a = view;
    }

    @Override // ah3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // nb6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bn)) {
            return false;
        }
        return this.a.equals(((bn) obj).a);
    }

    @Override // nb6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // nb6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
