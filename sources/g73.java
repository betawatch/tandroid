// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g73 extends jw2 {
    public /* synthetic */ Object a;
    public int b;
    public final /* synthetic */ h73 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g73(h73 h73Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = h73Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.b |= TLObject.FLAG_31;
        return this.c.c(null, this);
    }
}
