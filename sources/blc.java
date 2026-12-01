// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class blc extends co2 {
    public final /* synthetic */ clc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public blc(clc clcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = clcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        clc clcVar = this.E;
        boolean z = clcVar.d;
        float f = clcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
