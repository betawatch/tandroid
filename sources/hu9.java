// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class hu9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg9 b;

    public /* synthetic */ hu9(sg9 sg9Var, byte b) {
        this.a = b;
        this.b = sg9Var;
    }

    public final void a(Exception exc) {
        byte b = this.a;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                ((jw9) sg9Var.b).i.post(new zv9(sg9Var, exc, (byte) 0));
                break;
            default:
                ((jw9) sg9Var.b).i.post(new zv9(sg9Var, exc, (byte) 1));
                break;
        }
    }
}
