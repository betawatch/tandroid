// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ske extends jr2 {
    public final /* synthetic */ tke H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ske(tke tkeVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = tkeVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        tke tkeVar = this.H;
        boolean z = tkeVar.n;
        float f = tkeVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
