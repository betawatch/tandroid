// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class jha extends xy2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ kha b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jha(kha khaVar, xy2 xy2Var) {
        super(xy2Var);
        this.b = khaVar;
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
