// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz4 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz4 b;

    public /* synthetic */ gz4(jz4 jz4Var, byte b) {
        this.a = b;
        this.b = jz4Var;
    }

    @Override // tu3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        jz4 jz4Var = this.b;
        switch (b) {
            case 0:
                jz4Var.b(f / 1000.0f);
                break;
            default:
                jz4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
