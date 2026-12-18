// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class uc4 {
    public final WeakReference a;
    public final sc4 b;
    public final /* synthetic */ vc4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, sc4] */
    public uc4(vc4 vc4Var, Context context) {
        this.c = vc4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: sc4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                vc4 vc4Var2 = uc4.this.c;
                if (vc4Var2.i0) {
                    return;
                }
                vc4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new tc4(vc4Var.v.a(vc4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
