// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t9b b;

    public /* synthetic */ f9b(t9b t9bVar, byte b) {
        this.a = b;
        this.b = t9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t9b t9bVar = this.b;
        switch (b) {
            case 0:
                t9bVar.j1.f();
                break;
            case 1:
                t9bVar.j1.f();
                break;
            case 2:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, false, false);
                break;
            case 3:
                fg7.s1(t9bVar.a).H3("stickers", t9bVar.B1, 1, null);
                break;
            default:
                t9bVar.dismiss();
                ov6.d0(t9bVar.a).i2(t9bVar.getContext(), t9bVar.I1, 1, t9bVar.B1, false, false);
                break;
        }
    }
}
