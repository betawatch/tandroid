// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq3 b;

    public /* synthetic */ bq3(jq3 jq3Var, byte b) {
        this.a = b;
        this.b = jq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jq3 jq3Var = this.b;
        switch (b) {
            case 0:
                jq3Var.h = true;
                jq3Var.d(null);
                break;
            case 1:
                jq3Var.d(null);
                break;
            case 2:
                jq3Var.d(null);
                break;
            default:
                jq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
