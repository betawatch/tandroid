// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ka7 extends c02 {
    public final /* synthetic */ boolean A0;
    public final /* synthetic */ ta7 B0;
    public final /* synthetic */ c02 z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka7(ta7 ta7Var, Context context, int i, stb stbVar, c02 c02Var, boolean z) {
        super(i, stbVar, context, false);
        this.B0 = ta7Var;
        this.z0 = c02Var;
        this.A0 = z;
    }

    @Override // c02
    public final boolean b() {
        return this.z0.b();
    }

    @Override // c02
    public final boolean c() {
        return this.z0.c();
    }

    @Override // c02
    public final boolean d() {
        return (this.A0 && this.B0.u0 && this.w <= 0) ? false : true;
    }

    @Override // c02
    public final int getFillColor() {
        return this.z0.getFillColor();
    }

    @Override // c02
    public final boolean j() {
        return this.z0.j();
    }
}
