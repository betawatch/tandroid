// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fb7 implements Consumer {
    public final /* synthetic */ ce7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ fb7(ce7 ce7Var, long j) {
        this.a = ce7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        ce7 ce7Var = this.a;
        ce7Var.getClass();
        gl.d3(new w87(ce7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
