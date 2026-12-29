// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class iq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq4 b;

    public /* synthetic */ iq4(pq4 pq4Var, byte b) {
        this.a = b;
        this.b = pq4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq4 pq4Var = this.b;
        switch (b) {
            case 0:
                pq4Var.t();
                if (pq4Var.b.g()) {
                    nm.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!pq4Var.b.z()) {
                    pq4Var.y = false;
                    pq4Var.q(false);
                    pq4Var.A = false;
                    break;
                } else {
                    nm.i3(this, 1500L);
                    break;
                }
        }
    }
}
