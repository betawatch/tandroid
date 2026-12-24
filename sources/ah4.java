// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ah4 extends oz2 {
    public ch4 a;
    public jg4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ch4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah4(ch4 ch4Var, oz2 oz2Var) {
        super(oz2Var);
        this.e = ch4Var;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
