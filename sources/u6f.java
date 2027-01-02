// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d7f b;

    public /* synthetic */ u6f(d7f d7fVar, byte b) {
        this.a = b;
        this.b = d7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h66 h66Var;
        byte b = this.a;
        d7f d7fVar = this.b;
        switch (b) {
            case 0:
                d7fVar.S = null;
                d7fVar.j();
                break;
            default:
                long j = d7fVar.b;
                if (!d7fVar.d && d7fVar.y > 0.0f && (h66Var = (h66) d7fVar.r.getLayoutManager()) != null && h66Var.M0() >= ((ArrayList) d7fVar.s.d).size() - 3) {
                    if (!d7fVar.i()) {
                        t5f t5fVar = rd7.w1(d7fVar.a).m4;
                        long j2 = -j;
                        if (!t5fVar.f(j2)) {
                            t5fVar.p(j2);
                            break;
                        }
                    } else {
                        d7fVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
