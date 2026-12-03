// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class t84 {
    public final WeakReference a;
    public final s84 b;
    public final /* synthetic */ u84 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, s84] */
    public t84(u84 u84Var, Context context) {
        this.c = u84Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: s84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                u84 u84Var2 = t84.this.c;
                if (u84Var2.i0) {
                    return;
                }
                u84Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new gg2(u84Var.v.a(u84Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
