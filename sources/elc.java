// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class elc extends co2 {
    public final /* synthetic */ flc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elc(flc flcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = flcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        flc flcVar = this.E;
        boolean z = flcVar.d;
        float f = flcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
