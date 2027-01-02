// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qof extends mm2 {
    public final /* synthetic */ rof H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qof(rof rofVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = rofVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        rof rofVar = this.H;
        boolean z = rofVar.n;
        float f = rofVar.U;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
