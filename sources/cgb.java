// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class cgb implements pm4 {
    public final /* synthetic */ ugb a;

    public cgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    @Override // pm4
    public final void setInvert(float f) {
        ugb ugbVar = this.a;
        gl.k3(ugbVar.n, f > 0.5f);
        gl.n3(ugbVar.n, f > 0.5f);
    }

    @Override // pm4
    public final void invalidate() {
    }
}
