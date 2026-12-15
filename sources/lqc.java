// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lqc extends lp2 {
    public final /* synthetic */ mqc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqc(mqc mqcVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = mqcVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        mqc mqcVar = this.E;
        boolean z = mqcVar.d;
        float f = mqcVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
