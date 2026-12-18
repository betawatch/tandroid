// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fm7 implements Consumer {
    public final /* synthetic */ ep7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ fm7(ep7 ep7Var, long j) {
        this.a = ep7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        ep7 ep7Var = this.a;
        ep7Var.getClass();
        cm.f3(new xj7(ep7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
