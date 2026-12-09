// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class a94 {
    public final WeakReference a;
    public final z84 b;
    public final /* synthetic */ b94 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, z84] */
    public a94(b94 b94Var, Context context) {
        this.c = b94Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: z84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                b94 b94Var2 = a94.this.c;
                if (b94Var2.i0) {
                    return;
                }
                b94Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new og2(b94Var.v.a(b94Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
