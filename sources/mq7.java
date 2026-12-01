// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq7 b;
    public final /* synthetic */ fz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ mq7(pq7 pq7Var, fz9 fz9Var, String str, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = fz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fz9 fz9Var = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131742844, null)).j();
                break;
            case 1:
                pq7Var.getClass();
                fz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(pq7Var.a).i(ve6.M0(2131743312, null)).j();
                break;
            case 2:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131752526, null)).j();
                break;
            default:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(pq7Var.a).i(ve6.M0(2131746054, null)).j();
                break;
        }
    }
}
