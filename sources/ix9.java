// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ix9 extends xy2 {
    public hea a;
    public zn7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ hea d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix9(hea heaVar, xy2 xy2Var) {
        super(xy2Var);
        this.d = heaVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.D(this);
    }
}
