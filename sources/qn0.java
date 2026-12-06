// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qn0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ p11 c;

    public /* synthetic */ qn0(AtomicBoolean atomicBoolean, p11 p11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = p11Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        p11 p11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    p11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && p11Var != null) {
                    p11Var.b();
                    break;
                }
                break;
        }
    }
}
