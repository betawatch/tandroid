// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class q1d extends qr2 {
    public final /* synthetic */ r1d H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1d(r1d r1dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = r1dVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        r1d r1dVar = this.H;
        boolean z = r1dVar.n;
        float f = r1dVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
