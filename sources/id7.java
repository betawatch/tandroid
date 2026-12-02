// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class id7 implements Consumer {
    public final /* synthetic */ fg7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ id7(fg7 fg7Var, long j) {
        this.a = fg7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        fg7 fg7Var = this.a;
        fg7Var.getClass();
        gl.d3(new za7(fg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
