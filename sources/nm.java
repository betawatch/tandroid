// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nm implements c86, ef3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public nm(View view) {
        this.a = view;
    }

    @Override // ef3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // c86
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nm)) {
            return false;
        }
        return this.a.equals(((nm) obj).a);
    }

    @Override // c86
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // c86
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
