// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sma extends gy2 {
    public String a;
    public qma b;
    public /* synthetic */ Object c;
    public final /* synthetic */ tma d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sma(tma tmaVar, fy2 fy2Var) {
        super(fy2Var);
        this.d = tmaVar;
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
