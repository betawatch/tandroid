// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class pja extends ez2 {
    public /* synthetic */ Object a;
    public final /* synthetic */ qja b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pja(qja qjaVar, ez2 ez2Var) {
        super(ez2Var);
        this.b = qjaVar;
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= TLObject.FLAG_31;
        return this.b.c(null, this);
    }
}
