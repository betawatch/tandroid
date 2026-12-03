// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ j11 c;

    public /* synthetic */ kn0(AtomicBoolean atomicBoolean, j11 j11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = j11Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        j11 j11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    j11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && j11Var != null) {
                    j11Var.b();
                    break;
                }
                break;
        }
    }
}
