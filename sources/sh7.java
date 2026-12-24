// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class sh7 implements Consumer {
    public final /* synthetic */ pk7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ sh7(pk7 pk7Var, long j) {
        this.a = pk7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        pk7 pk7Var = this.a;
        pk7Var.getClass();
        bm.g3(new if7(pk7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
