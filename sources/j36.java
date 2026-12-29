// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class j36 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l36 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ j36(l36 l36Var, boolean z, byte b) {
        this.a = b;
        this.b = l36Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        l36 l36Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new j36(l36Var, z, (byte) 1));
                break;
            default:
                l36Var.setJoinRequest(z);
                break;
        }
    }
}
