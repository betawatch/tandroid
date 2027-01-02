// default package

import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fa9 extends jq5 {
    public final transient bq5 d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;

    /* JADX WARN: Multi-variable type inference failed */
    public fa9(bq5 bq5Var, Object[] objArr, int i, int i2) {
        this.d = bq5Var;
        this.e = objArr;
        this.f = i;
        this.h = i2;
    }

    @Override // tp5, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.d.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // tp5
    public final int g(int i, Object[] objArr) {
        return c().g(i, objArr);
    }

    @Override // tp5
    public final boolean m() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* renamed from: n */
    public final ugf iterator() {
        return c().listIterator(0);
    }

    @Override // jq5
    public final xp5 r() {
        return new ea9(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.h;
    }
}
