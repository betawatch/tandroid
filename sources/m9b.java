// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class m9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cab b;

    public /* synthetic */ m9b(cab cabVar, byte b) {
        this.a = b;
        this.b = cabVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cab cabVar = this.b;
        switch (b) {
            case 0:
                cabVar.M1 = true;
                cabVar.A0(null);
                nm.i3(new m9b(cabVar, (byte) 1), 240L);
                break;
            case 1:
                cabVar.dismiss();
                break;
            default:
                r9b r9bVar = cabVar.r1;
                r9bVar.J = false;
                r9bVar.invalidate();
                break;
        }
    }
}
