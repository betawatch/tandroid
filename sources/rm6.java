// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rm6 extends o3 {
    public final /* synthetic */ Map.Entry b;
    public final /* synthetic */ l36 c;

    public rm6(Map.Entry entry, l36 l36Var) {
        super((byte) 0);
        this.b = entry;
        this.c = l36Var;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.b.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Map.Entry entry = this.b;
        return this.c.n(entry.getKey(), entry.getValue());
    }
}
