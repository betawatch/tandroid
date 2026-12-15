// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ehb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fhb b;

    public /* synthetic */ ehb(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                ghb ghbVar = fhbVar.v;
                ghbVar.s = 0;
                ghbVar.requestLayout();
                hhb hhbVar = ghbVar.L;
                hhbVar.L(hhbVar.getWidth(), hhbVar.getHeight());
                hhbVar.requestLayout();
                break;
            case 1:
                ghb ghbVar2 = fhbVar.v;
                ghbVar2.s = 0;
                ghbVar2.requestLayout();
                hhb hhbVar2 = ghbVar2.L;
                hhbVar2.L(hhbVar2.getWidth(), hhbVar2.getHeight());
                hhbVar2.requestLayout();
                break;
            case 2:
                fhbVar.v.post(new ehb(fhbVar, (byte) 3));
                break;
            default:
                fhbVar.v.y = true;
                break;
        }
    }
}
