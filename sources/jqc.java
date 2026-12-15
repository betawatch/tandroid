// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class jqc extends lp2 {
    public final /* synthetic */ kqc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jqc(kqc kqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = kqcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        kqc kqcVar = this.E;
        boolean z = kqcVar.d;
        float f = kqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
