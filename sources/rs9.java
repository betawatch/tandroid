// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rs9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc9 b;

    public /* synthetic */ rs9(yc9 yc9Var, byte b) {
        this.a = b;
        this.b = yc9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        yc9 yc9Var = this.b;
        switch (b) {
            case 0:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 0));
                break;
            default:
                ((tu9) yc9Var.b).i.post(new ju9(yc9Var, exc, (byte) 1));
                break;
        }
    }
}
