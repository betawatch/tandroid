// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class oic extends in2 {
    public final /* synthetic */ pic E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oic(pic picVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = picVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        pic picVar = this.E;
        boolean z = picVar.d;
        float f = picVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
