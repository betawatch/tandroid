// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class tcf extends vo2 {
    public final /* synthetic */ ucf H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tcf(ucf ucfVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = ucfVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        ucf ucfVar = this.H;
        boolean z = ucfVar.n;
        float f = ucfVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
