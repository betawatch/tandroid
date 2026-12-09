// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mq4 implements xp4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg9 b;

    public /* synthetic */ mq4(sg9 sg9Var, byte b) {
        this.a = b;
        this.b = sg9Var;
    }

    @Override // xp4
    public final Object c(Object obj, gz2 gz2Var) {
        byte b = this.a;
        sg9 sg9Var = this.b;
        switch (b) {
            case 0:
                sg9Var.a = obj;
                throw new j1(this);
            default:
                sg9Var.a = obj;
                throw new j1(this);
        }
    }
}
