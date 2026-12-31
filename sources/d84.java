// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d84 {
    public final WeakReference a;
    public final b84 b;
    public final /* synthetic */ e84 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [b84, java.util.function.IntConsumer] */
    public d84(e84 e84Var, Context context) {
        this.c = e84Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: b84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                e84 e84Var2 = d84.this.c;
                if (e84Var2.i0) {
                    return;
                }
                e84Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new c84(e84Var.v.a(e84Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
