// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tib extends p13 {
    public uib a;
    public cv4 b;
    public vib c;
    public x76 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ uib h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tib(uib uibVar, o13 o13Var) {
        super(o13Var);
        this.h = uibVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.f(null, this);
        return k23.a;
    }
}
