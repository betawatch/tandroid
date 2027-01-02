// default package

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class eo0 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ o11 c;

    public /* synthetic */ eo0(AtomicBoolean atomicBoolean, o11 o11Var, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = o11Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        o11 o11Var = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                if (!atomicBoolean.get()) {
                    o11Var.b();
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get() && o11Var != null) {
                    o11Var.b();
                    break;
                }
                break;
        }
    }
}
