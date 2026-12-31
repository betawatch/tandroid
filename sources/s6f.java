// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class s6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b7f b;

    public /* synthetic */ s6f(b7f b7fVar, byte b) {
        this.a = b;
        this.b = b7fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l86 l86Var;
        byte b = this.a;
        b7f b7fVar = this.b;
        switch (b) {
            case 0:
                b7fVar.S = null;
                b7fVar.j();
                break;
            default:
                long j = b7fVar.b;
                if (!b7fVar.d && b7fVar.y > 0.0f && (l86Var = (l86) b7fVar.r.getLayoutManager()) != null && l86Var.M0() >= ((ArrayList) b7fVar.s.d).size() - 3) {
                    if (!b7fVar.i()) {
                        r5f r5fVar = gg7.w1(b7fVar.a).m4;
                        long j2 = -j;
                        if (!r5fVar.f(j2)) {
                            r5fVar.p(j2);
                            break;
                        }
                    } else {
                        b7fVar.j();
                        break;
                    }
                }
                break;
        }
    }
}
