// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class jb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac7 b;

    public /* synthetic */ jb7(ac7 ac7Var, byte b) {
        this.a = b;
        this.b = ac7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ac7Var.m0(new jb7(ac7Var, (byte) 1));
                break;
            default:
                ac7Var.p0();
                break;
        }
    }
}
