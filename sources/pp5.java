// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class pp5 extends bq5 {
    public static pp5 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        op5 op5Var = new op5(entrySet != null ? entrySet.size() : 4, (byte) 6);
        op5Var.b0(entrySet);
        return op5Var.Y();
    }

    @Override // bq5
    /* renamed from: i */
    public final tp5 values() {
        return ((ca9) this).n.keySet();
    }

    @Override // bq5, java.util.Map
    public final Collection values() {
        return ((ca9) this).n.keySet();
    }
}
