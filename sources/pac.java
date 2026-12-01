// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pac implements ura {
    public int a;
    public boolean b;
    public final /* synthetic */ qac c;

    public pac(qac qacVar) {
        this.c = qacVar;
    }

    @Override // ura
    public final void L(int i, boolean z) {
        if (this.a == i && this.b == z) {
            return;
        }
        this.a = i;
        this.b = z;
        if (i > gl.M(20.0f)) {
            qac qacVar = this.c;
            if (qacVar.n0) {
                return;
            }
            qacVar.u0.p0 = false;
            qacVar.n0 = true;
        }
    }
}
