// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class d86 {
    public final a86 a;
    public final rfc b = new rfc(0.0f);
    public final rfc c = new rfc(0.0f);
    public final rfc d = new rfc(0.0f);
    public final rfc e = new rfc(0.0f);
    public final rfc f = new rfc(0.0f);
    public final rfc g = new rfc(0.0f);

    public d86(e86 e86Var, a86 a86Var) {
        this.a = a86Var;
    }

    public final void a(int i, boolean z) {
        rfc rfcVar = this.c;
        rfc rfcVar2 = this.b;
        if (z) {
            rfcVar2.c = i;
            rfcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            rfcVar2.d(i);
            rfcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}
