// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class be7 implements Consumer {
    public final /* synthetic */ zg7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ be7(zg7 zg7Var, long j) {
        this.a = zg7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        zg7 zg7Var = this.a;
        zg7Var.getClass();
        ol.d3(new sb7(zg7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
