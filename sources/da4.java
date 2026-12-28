// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class da4 {
    public final WeakReference a;
    public final ba4 b;
    public final /* synthetic */ ea4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [ba4, java.util.function.IntConsumer] */
    public da4(ea4 ea4Var, Context context) {
        this.c = ea4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: ba4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                ea4 ea4Var2 = da4.this.c;
                if (ea4Var2.i0) {
                    return;
                }
                ea4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new ca4(ea4Var.v.a(ea4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
