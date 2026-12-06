// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class rc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ohb b;

    public /* synthetic */ rc8(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ohb ohbVar = this.b;
        switch (b) {
            case 0:
                ohbVar.dismiss();
                break;
            case 1:
                ohbVar.dismiss();
                break;
            default:
                ohbVar.onBackPressed();
                break;
        }
    }
}
