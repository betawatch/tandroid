// default package

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gd4 implements dr9 {
    public final fl2 a = new fl2((byte) 11);
    public final k14 b;
    public final fa7 c;
    public final int d;
    public final kz e;
    public final LogSessionId f;

    public gd4(k14 k14Var, fa7 fa7Var, int i, kz kzVar, LogSessionId logSessionId) {
        this.b = k14Var;
        this.c = fa7Var;
        this.d = i;
        this.e = kzVar;
        this.f = logSessionId;
    }

    @Override // dr9
    public final nj0[] b(Handler handler, md4 md4Var, md4 md4Var2, md4 md4Var3, md4 md4Var4) {
        ArrayList arrayList = new ArrayList();
        k14 k14Var = this.b;
        boolean z = k14Var.b;
        kz kzVar = this.e;
        fl2 fl2Var = this.a;
        fa7 fa7Var = this.c;
        if (!z) {
            arrayList.add(new vc4(fa7Var, fl2Var, kzVar, this.f));
        }
        if (!k14Var.c) {
            arrayList.add(new xc4(fa7Var, this.d, fl2Var, kzVar, this.f, k14Var.e));
        }
        return (nj0[]) arrayList.toArray(new nj0[0]);
    }

    @Override // dr9
    public final void a(nj0 nj0Var) {
    }
}
