// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp0 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ e31 c;

    public /* synthetic */ jp0(AtomicBoolean atomicBoolean, e31 e31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = e31Var;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        e31 e31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    e31Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && e31Var != null) {
                    e31Var.b();
                    break;
                }
                break;
        }
    }
}
