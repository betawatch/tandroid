// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class be4 extends jw2 {
    public ce4 a;
    public Object b;
    public Object c;
    public ne4 d;
    public /* synthetic */ Object e;
    public final /* synthetic */ ce4 f;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be4(ce4 ce4Var, jw2 jw2Var) {
        super(jw2Var);
        this.f = ce4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= TLObject.FLAG_31;
        return this.f.b(null, this);
    }
}
