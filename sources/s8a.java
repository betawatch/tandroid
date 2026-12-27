// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s8a extends p13 {
    public jqa a;
    public ex7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ jqa d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8a(jqa jqaVar, p13 p13Var) {
        super(p13Var);
        this.d = jqaVar;
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.E(this);
    }
}
