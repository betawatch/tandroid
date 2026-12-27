// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class k1b extends p13 {
    public String a;
    public i1b b;
    public /* synthetic */ Object c;
    public final /* synthetic */ l1b d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1b(l1b l1bVar, o13 o13Var) {
        super(o13Var);
        this.d = l1bVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
