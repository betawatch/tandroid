// default package

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class od4 implements is9 {
    public final pl2 a = new pl2((byte) 11);
    public final q14 b;
    public final bb7 c;
    public final int d;
    public final mz e;
    public final LogSessionId f;

    public od4(q14 q14Var, bb7 bb7Var, int i, mz mzVar, LogSessionId logSessionId) {
        this.b = q14Var;
        this.c = bb7Var;
        this.d = i;
        this.e = mzVar;
        this.f = logSessionId;
    }

    @Override // is9
    public final qj0[] b(Handler handler, ud4 ud4Var, ud4 ud4Var2, ud4 ud4Var3, ud4 ud4Var4) {
        ArrayList arrayList = new ArrayList();
        q14 q14Var = this.b;
        boolean z = q14Var.b;
        mz mzVar = this.e;
        pl2 pl2Var = this.a;
        bb7 bb7Var = this.c;
        if (!z) {
            arrayList.add(new dd4(bb7Var, pl2Var, mzVar, this.f));
        }
        if (!q14Var.c) {
            arrayList.add(new fd4(bb7Var, this.d, pl2Var, mzVar, this.f, q14Var.e));
        }
        return (qj0[]) arrayList.toArray(new qj0[0]);
    }

    @Override // is9
    public final void a(qj0 qj0Var) {
    }
}
