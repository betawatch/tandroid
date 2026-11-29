// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nn0 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ l11 c;

    public /* synthetic */ nn0(AtomicBoolean atomicBoolean, l11 l11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = l11Var;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        l11 l11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    l11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && l11Var != null) {
                    l11Var.b();
                    break;
                }
                break;
        }
    }
}
