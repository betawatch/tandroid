// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ t11 c;

    public /* synthetic */ ho0(AtomicBoolean atomicBoolean, t11 t11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = t11Var;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        t11 t11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    t11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && t11Var != null) {
                    t11Var.b();
                    break;
                }
                break;
        }
    }
}
