// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no0 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ d21 c;

    public /* synthetic */ no0(AtomicBoolean atomicBoolean, d21 d21Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = d21Var;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        d21 d21Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    d21Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && d21Var != null) {
                    d21Var.b();
                    break;
                }
                break;
        }
    }
}
