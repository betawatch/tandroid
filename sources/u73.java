// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class u73 extends jw2 {
    public h99 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ w73 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u73(w73 w73Var, jw2 jw2Var) {
        super(jw2Var);
        this.c = w73Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.i(null, false, this);
    }
}
