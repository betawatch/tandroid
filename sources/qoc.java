// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qoc extends zo2 {
    public final /* synthetic */ roc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qoc(roc rocVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = rocVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        roc rocVar = this.E;
        boolean z = rocVar.d;
        float f = rocVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
