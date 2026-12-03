// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr7 b;
    public final /* synthetic */ vz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ cr7(fr7 fr7Var, vz9 vz9Var, String str, byte b) {
        this.a = b;
        this.b = fr7Var;
        this.c = vz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        vz9 vz9Var = this.c;
        fr7 fr7Var = this.b;
        switch (b) {
            case 0:
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(fr7Var.a).i(of6.M0(2131742838, null)).j();
                break;
            case 1:
                fr7Var.getClass();
                vz9Var.dismiss();
                ol.g("@".concat(str));
                b41.b0(fr7Var.a).i(of6.M0(2131743306, null)).j();
                break;
            case 2:
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(fr7Var.a).i(of6.M0(2131752526, null)).j();
                break;
            default:
                vz9Var.dismiss();
                ol.g(str);
                b41.b0(fr7Var.a).i(of6.M0(2131746049, null)).j();
                break;
        }
    }
}
