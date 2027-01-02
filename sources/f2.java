// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class f2 extends jw2 {
    public wr9 a;
    public /* synthetic */ Object b;
    public final /* synthetic */ vm7 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(vm7 vm7Var, iw2 iw2Var) {
        super(iw2Var);
        this.c = vm7Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= TLObject.FLAG_31;
        return this.c.q(null, this);
    }
}
