// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class i56 implements zd2 {
    public final /* synthetic */ jl3 a;
    public final /* synthetic */ int b;

    public i56(jl3 jl3Var, int i) {
        this.a = jl3Var;
        this.b = i;
    }

    @Override // zd2
    public final void b(int i, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        this.a.removeSelfFromStack();
        ws7.f(this.b).k(ws7.s, new Object[0]);
    }

    @Override // zd2
    public final void a(s8d s8dVar) {
    }
}
