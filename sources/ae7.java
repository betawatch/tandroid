// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ae7 implements Consumer {
    public final /* synthetic */ yg7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ae7(yg7 yg7Var, long j) {
        this.a = yg7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        yg7 yg7Var = this.a;
        yg7Var.getClass();
        ol.d3(new rb7(yg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
