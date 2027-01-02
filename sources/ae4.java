// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ae4 extends jw2 {
    public ce4 a;
    public id4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ ce4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae4(ce4 ce4Var, jw2 jw2Var) {
        super(jw2Var);
        this.e = ce4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
