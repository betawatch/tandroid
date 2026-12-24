// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vqb b;

    public /* synthetic */ uqb(vqb vqbVar, byte b) {
        this.a = b;
        this.b = vqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vqb vqbVar = this.b;
        switch (b) {
            case 0:
                wqb wqbVar = vqbVar.v;
                wqbVar.s = 0;
                wqbVar.requestLayout();
                xqb xqbVar = wqbVar.O;
                xqbVar.L(xqbVar.getWidth(), xqbVar.getHeight());
                xqbVar.requestLayout();
                break;
            case 1:
                wqb wqbVar2 = vqbVar.v;
                wqbVar2.s = 0;
                wqbVar2.requestLayout();
                xqb xqbVar2 = wqbVar2.O;
                xqbVar2.L(xqbVar2.getWidth(), xqbVar2.getHeight());
                xqbVar2.requestLayout();
                break;
            case 2:
                vqbVar.v.post(new uqb(vqbVar, (byte) 3));
                break;
            default:
                vqbVar.v.y = true;
                break;
        }
    }
}
