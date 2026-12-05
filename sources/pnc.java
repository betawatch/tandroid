// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pnc extends qo2 {
    public final /* synthetic */ qnc E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pnc(qnc qncVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.E = qncVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        qnc qncVar = this.E;
        boolean z = qncVar.d;
        float f = qncVar.N;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
