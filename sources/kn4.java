// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kn4 extends jw2 {
    public ln4 a;
    public Object b;
    public /* synthetic */ Object c;
    public final /* synthetic */ ln4 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn4(ln4 ln4Var, iw2 iw2Var) {
        super(iw2Var);
        this.d = ln4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.c(null, this);
    }
}
