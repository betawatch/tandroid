// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ e21 c;

    public /* synthetic */ no0(AtomicBoolean atomicBoolean, e21 e21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = e21Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        e21 e21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    e21Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && e21Var != null) {
                    e21Var.b();
                    break;
                }
                break;
        }
    }
}
