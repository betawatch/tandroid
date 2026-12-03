// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
