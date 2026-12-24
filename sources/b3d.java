// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b3d extends sr2 {
    public final /* synthetic */ c3d H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3d(c3d c3dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = c3dVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        c3d c3dVar = this.H;
        boolean z = c3dVar.n;
        float f = c3dVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
