// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class o73 extends jw2 {
    public w73 a;
    public jya b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ w73 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o73(w73 w73Var, iw2 iw2Var) {
        super(iw2Var);
        this.e = w73Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.g(false, this);
    }
}
