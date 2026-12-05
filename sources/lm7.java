// default package

import j$.util.Objects;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class lm7 {
    public final b9c a;
    public final k9c b;
    public final j9c c;
    public final tdc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public mr4 h;

    public lm7(b9c b9cVar, k9c k9cVar, j9c j9cVar) {
        this.a = b9cVar;
        this.b = k9cVar;
        this.c = j9cVar;
        int i = b9cVar.b;
        mr4 mr4Var = b9cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(mr4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(mr4Var.t) ? new tdc() : null;
    }
}
