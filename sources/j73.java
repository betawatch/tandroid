// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class j73 extends jw2 {
    public w73 a;
    public zk7 b;
    public /* synthetic */ Object c;
    public final /* synthetic */ w73 d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j73(w73 w73Var, jw2 jw2Var) {
        super(jw2Var);
        this.d = w73Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.b(this);
    }
}
