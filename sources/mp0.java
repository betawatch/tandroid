// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp0 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ j31 c;

    public /* synthetic */ mp0(AtomicBoolean atomicBoolean, j31 j31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = j31Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        j31 j31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    j31Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && j31Var != null) {
                    j31Var.b();
                    break;
                }
                break;
        }
    }
}
