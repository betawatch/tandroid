// default package

import java.util.Iterator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cw5 extends p9f {
    public final /* synthetic */ xs4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw5(Iterator it, xs4 xs4Var) {
        super(it);
        this.b = xs4Var;
    }

    @Override // p9f
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
