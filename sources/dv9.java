// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dv9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dk9 b;

    public /* synthetic */ dv9(dk9 dk9Var, byte b) {
        this.a = b;
        this.b = dk9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        dk9 dk9Var = this.b;
        switch (b) {
            case 0:
                ((fx9) dk9Var.b).i.post(new vw9(dk9Var, exc, (byte) 0));
                break;
            default:
                ((fx9) dk9Var.b).i.post(new vw9(dk9Var, exc, (byte) 1));
                break;
        }
    }
}
