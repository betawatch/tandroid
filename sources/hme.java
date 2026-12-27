// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hme extends kr2 {
    public final /* synthetic */ ime H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hme(ime imeVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = imeVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        ime imeVar = this.H;
        boolean z = imeVar.n;
        float f = imeVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
