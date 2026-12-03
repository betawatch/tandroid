// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ j11 c;

    public /* synthetic */ kn0(AtomicBoolean atomicBoolean, j11 j11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = j11Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    j11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && j11Var != null) {
                    j11Var.b();
                    break;
                }
                break;
        }
    }
}
