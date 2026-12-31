// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mp4 extends v2 {
    public final /* synthetic */ byte d = 0;
    public final Serializable e;

    public mp4(vr5 vr5Var, int i) {
        super(vr5Var.size(), i);
        this.e = vr5Var;
    }

    @Override // v2
    public final Object a(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((Iterable[]) obj)[i].iterator();
            default:
                return ((vr5) obj).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public mp4(int i, Iterable[] iterableArr) {
        super(i, 0);
        this.e = iterableArr;
    }
}
