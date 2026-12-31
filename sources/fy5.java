// default package

import java.util.Iterator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fy5 extends o9f {
    public final /* synthetic */ ru4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fy5(Iterator it, ru4 ru4Var) {
        super(it);
        this.b = ru4Var;
    }

    @Override // o9f
    public final Object a(Object obj) {
        return this.b.apply(obj);
    }
}
