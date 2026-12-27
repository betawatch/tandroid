// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp0 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ f31 c;

    public /* synthetic */ jp0(AtomicBoolean atomicBoolean, f31 f31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = f31Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        f31 f31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    f31Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && f31Var != null) {
                    f31Var.b();
                    break;
                }
                break;
        }
    }
}
