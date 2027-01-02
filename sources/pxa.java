// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fya b;

    public /* synthetic */ pxa(fya fyaVar, byte b) {
        this.a = b;
        this.b = fyaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fya fyaVar = this.b;
        switch (b) {
            case 0:
                fyaVar.M1 = true;
                fyaVar.A0(null);
                pm.i3(new pxa(fyaVar, (byte) 1), 240L);
                break;
            case 1:
                fyaVar.dismiss();
                break;
            default:
                uxa uxaVar = fyaVar.r1;
                uxaVar.J = false;
                uxaVar.invalidate();
                break;
        }
    }
}
