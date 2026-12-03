// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class mpa extends yy2 {
    public String a;
    public kpa b;
    public /* synthetic */ Object c;
    public final /* synthetic */ npa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mpa(npa npaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = npaVar;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
