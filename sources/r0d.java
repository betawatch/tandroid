// default package

import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class r0d extends pq2 {
    public final /* synthetic */ s0d H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0d(s0d s0dVar, Drawable drawable, Drawable drawable2) {
        super(drawable, drawable2);
        this.H = s0dVar;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        s0d s0dVar = this.H;
        boolean z = s0dVar.d;
        float f = s0dVar.Q;
        if (z) {
            super.setBounds(i, (int) (i2 - f), i3, i4);
        } else {
            super.setBounds(i, i2, i3, (int) (i4 + f));
        }
    }
}
