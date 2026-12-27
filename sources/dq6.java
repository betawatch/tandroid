// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ dq6(jq6 jq6Var, Integer num, byte b) {
        this.a = b;
        this.b = jq6Var;
        this.c = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        Integer num = this.c;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                if (!jq6Var.b.isEmpty()) {
                    an.h3(new dq6(jq6Var, num, b2));
                    break;
                }
                break;
            default:
                jq6Var.getNotificationCenter().k(79, num);
                break;
        }
    }
}
