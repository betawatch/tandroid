// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fg4 extends xy2 {
    public hg4 a;
    public of4 b;
    public boolean c;
    public /* synthetic */ Object d;
    public final /* synthetic */ hg4 e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg4(hg4 hg4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = hg4Var;
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= TLObject.FLAG_31;
        return this.e.a(null, this);
    }
}
