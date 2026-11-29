// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cab b;

    public /* synthetic */ aab(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                dab dabVar = cabVar.v;
                dabVar.s = 0;
                dabVar.requestLayout();
                eab eabVar = dabVar.L;
                eabVar.L(eabVar.getWidth(), eabVar.getHeight());
                eabVar.requestLayout();
                break;
            case 1:
                dab dabVar2 = cabVar.v;
                dabVar2.s = 0;
                dabVar2.requestLayout();
                eab eabVar2 = dabVar2.L;
                eabVar2.L(eabVar2.getWidth(), eabVar2.getHeight());
                eabVar2.requestLayout();
                break;
            case 2:
                cabVar.v.post(new aab(cabVar, (byte) 3));
                break;
            default:
                cabVar.v.y = true;
                break;
        }
    }
}
