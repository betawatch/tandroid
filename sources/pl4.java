// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pl4 extends p13 {
    public ql4 a;
    public Object b;
    public Object c;
    public bm4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ql4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pl4(ql4 ql4Var, p13 p13Var) {
        super(p13Var);
        this.f = ql4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
