// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class in4 extends jw2 {
    public jn4 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ jn4 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in4(jn4 jn4Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = jn4Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
