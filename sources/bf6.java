// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ bf6(hf6 hf6Var, Integer num, byte b) {
        this.a = b;
        this.b = hf6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                if (!hf6Var.b.isEmpty()) {
                    hm.c3(new bf6(hf6Var, num, b2));
                    break;
                }
                break;
            default:
                hf6Var.getNotificationCenter().k(77, num);
                break;
        }
    }
}
