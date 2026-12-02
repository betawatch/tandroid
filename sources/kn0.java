// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
