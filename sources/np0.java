// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ l31 c;

    public /* synthetic */ np0(AtomicBoolean atomicBoolean, l31 l31Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = l31Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        l31 l31Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    l31Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && l31Var != null) {
                    l31Var.b();
                    break;
                }
                break;
        }
    }
}
