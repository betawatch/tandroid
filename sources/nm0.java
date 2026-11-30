// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm0 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ m01 c;

    public /* synthetic */ nm0(AtomicBoolean atomicBoolean, m01 m01Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = m01Var;
    }

    @Override // ngc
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
