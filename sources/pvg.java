// default package

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class pvg extends z33 {
    public final ym7 b;

    public pvg(ym7 ym7Var) {
        super((byte) 4);
        this.b = ym7Var;
    }

    @Override // z33
    public final Object a(Object obj) {
        sgi b = ahi.b();
        ym7 ym7Var = this.b;
        Context b2 = ym7Var.b();
        uyh uyhVar = new uyh();
        uyhVar.b = new AtomicLong(-1L);
        uyhVar.a = new hf4(b2, hf4.o, new ife("mlkit:vision"), s75.c);
        return new woh(ym7Var, (jmb) obj, b, uyhVar);
    }
}
