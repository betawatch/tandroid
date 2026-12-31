// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mfa extends ix2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ nfa b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mfa(nfa nfaVar, ix2 ix2Var) {
        super(ix2Var);
        this.b = nfaVar;
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
