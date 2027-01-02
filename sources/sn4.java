// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sn4 extends v2 {
    public final /* synthetic */ byte d = 0;
    public final Serializable e;

    public sn4(xp5 xp5Var, int i) {
        super(xp5Var.size(), i);
        this.e = xp5Var;
    }

    @Override // v2
    public final Object a(int i) {
        byte b = this.d;
        Object obj = this.e;
        switch (b) {
            case 0:
                return ((Iterable[]) obj)[i].iterator();
            default:
                return ((xp5) obj).get(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public sn4(int i, Iterable[] iterableArr) {
        super(i, 0);
        this.e = iterableArr;
    }
}
