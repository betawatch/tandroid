// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kya extends jw2 {
    public lya a;
    public an4 b;
    public mya c;
    public vw5 d;
    public Object e;
    public /* synthetic */ Object f;
    public final /* synthetic */ lya h;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kya(lya lyaVar, iw2 iw2Var) {
        super(iw2Var);
        this.h = lyaVar;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= TLObject.FLAG_31;
        this.h.q(null, this);
        return dx2.a;
    }
}
