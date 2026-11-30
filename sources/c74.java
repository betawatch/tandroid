// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class c74 {
    public final WeakReference a;
    public final b74 b;
    public final /* synthetic */ d74 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [b74, java.util.function.IntConsumer] */
    public c74(d74 d74Var, Context context) {
        this.c = d74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: b74
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                d74 d74Var2 = c74.this.c;
                if (d74Var2.i0) {
                    return;
                }
                d74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new ze2(d74Var.v.a(d74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
