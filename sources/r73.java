// default package

import java.io.Serializable;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class r73 extends jw2 {
    public Object a;
    public Object b;
    public Serializable c;
    public j99 d;
    public boolean e;
    public int f;
    public /* synthetic */ Object h;
    public final /* synthetic */ w73 n;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r73(w73 w73Var, jw2 jw2Var) {
        super(jw2Var);
        this.n = w73Var;
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        this.h = obj;
        this.r |= TLObject.FLAG_31;
        return this.n.h(false, this);
    }
}
