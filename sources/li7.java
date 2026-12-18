// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class li7 extends j12 {
    public final /* synthetic */ j12 C0;
    public final /* synthetic */ boolean D0;
    public final /* synthetic */ ui7 E0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li7(ui7 ui7Var, Context context, int i, f6c f6cVar, j12 j12Var, boolean z) {
        super(i, f6cVar, context, false);
        this.E0 = ui7Var;
        this.C0 = j12Var;
        this.D0 = z;
    }

    @Override // j12
    public final boolean b() {
        return this.C0.b();
    }

    @Override // j12
    public final boolean c() {
        return this.C0.c();
    }

    @Override // j12
    public final boolean e() {
        return (this.D0 && this.E0.x0 && this.w <= 0) ? false : true;
    }

    @Override // j12
    public final int getFillColor() {
        return this.C0.getFillColor();
    }

    @Override // j12
    public final boolean j() {
        return this.C0.j();
    }
}
