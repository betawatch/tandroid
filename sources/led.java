// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class led implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oed b;

    public /* synthetic */ led(oed oedVar, byte b) {
        this.a = b;
        this.b = oedVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oed oedVar = this.b;
        switch (b) {
            case 0:
                oedVar.performClick();
                break;
            default:
                oedVar.h.invalidate();
                oedVar.n.invalidate();
                oedVar.e.invalidate();
                break;
        }
    }
}
