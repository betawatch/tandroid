// default package

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class j8h {
    public static final el6 i = new el6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final hia a;
    public final dgg b;
    public final y8g c;
    public Long e;
    public o0f g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public j8h(Context context, hf4 hf4Var, hia hiaVar, dgg dggVar, y8g y8gVar) {
        this.a = hiaVar;
        this.b = dggVar;
        this.c = y8gVar;
    }

    public final void a(final b6i b6iVar, final int i2) {
        this.f.execute(new Runnable() { // from class: b1h
            /* JADX WARN: Removed duplicated region for block: B:13:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void run() {
                rb0 rb0Var;
                o0f o0fVar;
                z5i n = b6i.n(b6iVar);
                j8h j8hVar = j8h.this;
                String str = j8hVar.d;
                n.c();
                b6i.v((b6i) n.b, str);
                n.c();
                b6i.w((b6i) n.b, str);
                Long l = j8hVar.e;
                if (l != null) {
                    int longValue = (int) l.longValue();
                    n.c();
                    b6i.x((b6i) n.b, longValue);
                }
                b6i b6iVar2 = (b6i) n.a();
                byte b = j8hVar.h;
                int i3 = b - 1;
                rb0 rb0Var2 = null;
                if (b == 0) {
                    throw null;
                }
                short s = i2;
                if (i3 != 0) {
                    if (i3 == 1) {
                        rb0Var = new rb0(Integer.valueOf(s - 1), b6iVar2, dv8.a, null);
                    }
                    j8h.i.b("analytics event: %s", rb0Var2);
                    dvh.h(rb0Var2);
                    o0fVar = j8hVar.g;
                    if (o0fVar == null) {
                        o0fVar.a(rb0Var2, new wte((byte) 7));
                        return;
                    }
                    return;
                }
                rb0Var = new rb0(Integer.valueOf(s - 1), b6iVar2, dv8.b, null);
                rb0Var2 = rb0Var;
                j8h.i.b("analytics event: %s", rb0Var2);
                dvh.h(rb0Var2);
                o0fVar = j8hVar.g;
                if (o0fVar == null) {
                }
            }
        });
    }
}
