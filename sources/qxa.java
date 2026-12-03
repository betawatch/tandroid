// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qxa implements md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q0b b;

    public /* synthetic */ qxa(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.S1();
                break;
            case 1:
                ywc.O0(q0bVar.a, q0bVar.H0, q0bVar.getContext());
                break;
            default:
                q0bVar.S1();
                break;
        }
    }
}
