// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kv4 extends p13 {
    public lv4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ lv4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv4(lv4 lv4Var, o13 o13Var) {
        super(o13Var);
        this.c = lv4Var;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
