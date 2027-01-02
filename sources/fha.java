// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fha extends jw2 {
    public gha a;
    public /* synthetic */ Object b;
    public final /* synthetic */ gha c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fha(gha ghaVar, jw2 jw2Var) {
        super(jw2Var);
        this.c = ghaVar;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.a(null, this);
    }
}
