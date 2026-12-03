// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class moc extends voc {
    public final /* synthetic */ woc u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public moc(woc wocVar, Context context, boolean z, int i, stb stbVar) {
        super(i, stbVar, context, z);
        this.u0 = wocVar;
    }

    @Override // voc
    public final void f(float f, int i, int i2) {
        super.f(f, i, i2);
        this.u0.y(f <= 0.5f ? i : i2, i < i2);
    }
}
