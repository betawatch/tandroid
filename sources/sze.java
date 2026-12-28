// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class sze implements b66, a66 {
    public final /* synthetic */ i0f a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ sze(i0f i0fVar, xa7 xa7Var, long j, int i) {
        this.a = i0fVar;
        this.b = xa7Var;
        this.c = j;
        this.d = i;
    }

    @Override // b66
    public final void a(String str) {
        nm.h3(new oze(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override // a66
    public final void o(Exception exc) {
        nm.h3(new xd7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
