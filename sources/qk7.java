// default package

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class qk7 extends i13 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qk7(i13 i13Var) {
        super((byte) 0);
        i13Var.getClass();
        ((LinkedHashMap) this.a).putAll((LinkedHashMap) i13Var.a);
    }

    @Override // i13
    public final Object c(h13 h13Var) {
        return ((LinkedHashMap) this.a).get(h13Var);
    }

    public qk7() {
        this(g13.b);
    }
}
