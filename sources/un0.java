// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un0 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ r11 c;

    public /* synthetic */ un0(AtomicBoolean atomicBoolean, r11 r11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = r11Var;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        r11 r11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    r11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && r11Var != null) {
                    r11Var.b();
                    break;
                }
                break;
        }
    }
}
