// default package

import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ko implements dk6, il3 {
    public final View a;
    public boolean b;
    public boolean c;
    public byte d;
    public int e;

    public ko(View view) {
        this.a = view;
    }

    @Override // il3
    public final void a() {
        if (!this.b) {
            this.a.setVisibility(8);
        }
        this.c = false;
    }

    @Override // dk6
    public final int b(boolean z) {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ko)) {
            return false;
        }
        return this.a.equals(((ko) obj).a);
    }

    @Override // dk6
    public final int getHeight() {
        return this.a.getMeasuredHeight();
    }

    @Override // dk6
    public final int getWidth() {
        return this.a.getMeasuredWidth();
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
