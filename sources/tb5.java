// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class tb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca5 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tb5(ca5 ca5Var, String str, byte b) {
        this.a = b;
        this.b = ca5Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ca5 ca5Var = this.b;
        switch (b) {
            case 0:
                ca5Var.a(str);
                break;
            default:
                ca5Var.a(str);
                break;
        }
    }
}
