// default package

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bf1 implements hf8 {
    public final /* synthetic */ byte a;

    public /* synthetic */ bf1(byte b) {
        this.a = b;
    }

    @Override // hf8
    public final void a(Status status) {
        switch (this.a) {
            case 0:
                gp.b.decrementAndGet();
                break;
            case 1:
                gp.b.decrementAndGet();
                break;
            case 2:
                gp.b.decrementAndGet();
                break;
            case 3:
                gp.b.decrementAndGet();
                break;
            default:
                gp.b.decrementAndGet();
                break;
        }
    }
}
