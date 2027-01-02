// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class aq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq7 b;

    public /* synthetic */ aq7(jq7 jq7Var, byte b) {
        this.a = b;
        this.b = jq7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq7 jq7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                jq7Var.c();
                break;
            case 1:
                jq7Var.getClass();
                jq7Var.i = new aq7(jq7Var, (byte) 2);
                break;
            default:
                jq7Var.o();
                break;
        }
    }
}
