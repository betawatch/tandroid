// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l64 {
    public final WeakReference a;
    public final j64 b;
    public final /* synthetic */ m64 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [j64, java.util.function.IntConsumer] */
    public l64(m64 m64Var, Context context) {
        this.c = m64Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: j64
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                m64 m64Var2 = l64.this.c;
                if (m64Var2.i0) {
                    return;
                }
                m64Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new k64(m64Var.v.a(m64Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
