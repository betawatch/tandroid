// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ k21 c;

    public /* synthetic */ no0(AtomicBoolean atomicBoolean, k21 k21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = k21Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        k21 k21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    k21Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && k21Var != null) {
                    k21Var.b();
                    break;
                }
                break;
        }
    }
}
