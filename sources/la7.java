// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class la7 extends d02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ ua7 B0;
    public final /* synthetic */ d02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public la7(ua7 ua7Var, Context context, int i, stb stbVar, d02 d02Var, boolean z) {
        super(i, stbVar, context, false);
        this.B0 = ua7Var;
        this.z0 = d02Var;
        this.A0 = z;
    }

    @Override // d02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // d02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // d02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // d02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // d02
    public final boolean j() {
        return this.z0.j();
    }
}
