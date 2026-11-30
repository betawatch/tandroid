// default package

import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq3 b;

    public /* synthetic */ jq3(pq3 pq3Var, byte b) {
        this.a = b;
        this.b = pq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pq3 pq3Var = this.b;
        switch (b) {
            case 0:
                pq3Var.b();
                break;
            case 1:
                pq3Var.e = false;
                mq3 mq3Var = pq3Var.s;
                if (mq3Var != null) {
                    mq3Var.a(true);
                    pq3Var.s = null;
                }
                oq3 oq3Var = pq3Var.n;
                if (oq3Var != null) {
                    oq3Var.a();
                }
                pq3Var.c = false;
                pq3Var.d();
                break;
            default:
                if (pq3Var.c && pq3Var.r != null) {
                    pq3Var.n.b(R.raw.error, 3500, sc6.N0("VideoConvertFail"));
                    pq3Var.c = false;
                    pq3Var.d();
                    break;
                }
                break;
        }
    }
}
