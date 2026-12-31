// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class rh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ lrb c;

    public /* synthetic */ rh7(wi7 wi7Var, lrb lrbVar, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = lrbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lrb lrbVar = this.c;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                ws7 notificationCenter = wi7Var.getNotificationCenter();
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(33, lrbVar, 0, bool, bool);
                break;
            default:
                ws7 notificationCenter2 = wi7Var.getNotificationCenter();
                Boolean bool2 = Boolean.FALSE;
                notificationCenter2.k(33, lrbVar, 0, bool2, bool2);
                break;
        }
    }
}
