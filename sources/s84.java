// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class s84 {
    public final WeakReference a;
    public final r84 b;
    public final /* synthetic */ t84 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, r84] */
    public s84(t84 t84Var, Context context) {
        this.c = t84Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: r84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                t84 t84Var2 = s84.this.c;
                if (t84Var2.i0) {
                    return;
                }
                t84Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new fg2(t84Var.v.a(t84Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
