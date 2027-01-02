// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pha extends jw2 {
    public String a;
    public nha b;
    public /* synthetic */ Object c;
    public final /* synthetic */ qha d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pha(qha qhaVar, iw2 iw2Var) {
        super(iw2Var);
        this.d = qhaVar;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= TLObject.FLAG_31;
        return this.d.e(null, null, this);
    }
}
