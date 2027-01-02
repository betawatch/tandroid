// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class maa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xaa b;

    public /* synthetic */ maa(xaa xaaVar, byte b) {
        this.a = b;
        this.b = xaaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xaa xaaVar = this.b;
        switch (b) {
            case 0:
                xaaVar.i0();
                break;
            case 1:
                i4h.u(xaaVar.getParentActivity(), md6.M0(2131752077, null));
                break;
            default:
                xaaVar.c.j3.O(true);
                break;
        }
    }
}
