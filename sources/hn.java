// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hn implements rc6, eh3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public hn(View view) {
        this.a = view;
    }

    @Override // eh3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // rc6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hn)) {
            return false;
        }
        return this.a.equals(((hn) obj).a);
    }

    @Override // rc6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // rc6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
