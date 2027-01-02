// default package

import android.media.metrics.LogSessionId;
import android.os.Handler;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class a64 implements mb9 {
    public final mg2 a = new mg2((byte) 11);
    public final iv3 b;
    public final yy6 c;
    public final int d;
    public final qy e;
    public final LogSessionId f;

    public a64(iv3 iv3Var, yy6 yy6Var, int i, qy qyVar, LogSessionId logSessionId) {
        this.b = iv3Var;
        this.c = yy6Var;
        this.d = i;
        this.e = qyVar;
        this.f = logSessionId;
    }

    @Override // mb9
    public final ni0[] b(Handler handler, g64 g64Var, g64 g64Var2, g64 g64Var3, g64 g64Var4) {
        ArrayList arrayList = new ArrayList();
        iv3 iv3Var = this.b;
        boolean z = iv3Var.b;
        qy qyVar = this.e;
        mg2 mg2Var = this.a;
        yy6 yy6Var = this.c;
        if (!z) {
            arrayList.add(new p54(yy6Var, mg2Var, qyVar, this.f));
        }
        if (!iv3Var.c) {
            arrayList.add(new r54(yy6Var, this.d, mg2Var, qyVar, this.f, iv3Var.e));
        }
        return (ni0[]) arrayList.toArray(new ni0[0]);
    }

    @Override // mb9
    public final void a(ni0 ni0Var) {
    }
}
