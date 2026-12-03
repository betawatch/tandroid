// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ k11 c;

    public /* synthetic */ ln0(AtomicBoolean atomicBoolean, k11 k11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = k11Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        k11 k11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    k11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && k11Var != null) {
                    k11Var.b();
                    break;
                }
                break;
        }
    }
}
