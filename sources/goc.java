// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class goc extends zo2 {
    public final /* synthetic */ hoc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goc(hoc hocVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = hocVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        hoc hocVar = this.E;
        boolean z = hocVar.d;
        float f = hocVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
