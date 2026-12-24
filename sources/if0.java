// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class if0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy4 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ if0(xy4 xy4Var, Object obj, byte b) {
        this.a = b;
        this.b = xy4Var;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        xy4 xy4Var = this.b;
        switch (b) {
            case 0:
                if (xy4Var.a == 0) {
                    xy4Var.t(obj);
                    break;
                }
                break;
            default:
                int i = xy4Var.a - 1;
                xy4Var.a = i;
                if (i == 0) {
                    xy4Var.t(obj);
                    break;
                }
                break;
        }
    }
}
