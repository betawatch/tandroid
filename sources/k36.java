// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l36 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ k36(l36 l36Var, boolean z, boolean z2, byte b) {
        this.a = b;
        this.b = l36Var;
        this.c = z;
        this.d = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        boolean z2 = this.c;
        l36 l36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new k36(l36Var, z2, z, (byte) 1));
                break;
            default:
                l36Var.setJoinRequest(z2);
                l36Var.setJoinToSend(z);
                break;
        }
    }
}
