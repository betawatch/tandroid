// default package

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class l3 extends g3 implements SortedSet {
    public final /* synthetic */ rm7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(rm7 rm7Var, SortedMap sortedMap) {
        super(rm7Var, sortedMap);
        this.d = rm7Var;
    }

    public SortedMap c() {
        return (SortedMap) this.b;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return c().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return c().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new l3(this.d, c().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return c().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new l3(this.d, c().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new l3(this.d, c().tailMap(obj));
    }
}
