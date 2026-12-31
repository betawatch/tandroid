// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rof extends in2 {
    public final /* synthetic */ sof H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rof(sof sofVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = sofVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        sof sofVar = this.H;
        boolean z = sofVar.n;
        float f = sofVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
