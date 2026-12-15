// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fw9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s89 b;

    public /* synthetic */ fw9(s89 s89Var, byte b) {
        this.a = b;
        this.b = s89Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                ((gy9) s89Var.b).i.post(new wx9(s89Var, exc, (byte) 0));
                break;
            default:
                ((gy9) s89Var.b).i.post(new wx9(s89Var, exc, (byte) 1));
                break;
        }
    }
}
