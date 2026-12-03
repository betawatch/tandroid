// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class m6a extends n8b {
    public final /* synthetic */ p5a H3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6a(p5a p5aVar, Context context, int i, stb stbVar) {
        super(i, stbVar, context);
        this.H3 = p5aVar;
    }

    @Override // n8b
    public final boolean I1() {
        return gc6.e(16388) || this.H3.G.a0 == 4;
    }

    @Override // n8b
    public final void O1(int i) {
        super.O1(i);
        this.H3.d(false);
    }
}
