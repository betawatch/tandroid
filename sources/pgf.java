// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pgf extends wo2 {
    public final /* synthetic */ qgf H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pgf(qgf qgfVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = qgfVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        qgf qgfVar = this.H;
        boolean z = qgfVar.n;
        float f = qgfVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
