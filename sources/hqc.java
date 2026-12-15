// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hqc extends lp2 {
    public final /* synthetic */ iqc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hqc(iqc iqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = iqcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        iqc iqcVar = this.E;
        boolean z = iqcVar.d;
        float f = iqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
