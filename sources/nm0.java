// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm0 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ m01 c;

    public /* synthetic */ nm0(AtomicBoolean atomicBoolean, m01 m01Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = m01Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        m01 m01Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    m01Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && m01Var != null) {
                    m01Var.b();
                    break;
                }
                break;
        }
    }
}
