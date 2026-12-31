// default package

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gjh extends cih {
    public final transient xkg s;
    public final transient Object[] w;
    public final transient int x;

    public gjh(xkg xkgVar, Object[] objArr, int i) {
        super((byte) 5);
        this.s = xkgVar;
        this.w = objArr;
        this.x = i;
    }

    public final ghh A() {
        return new ajh(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.s.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        ghh ghhVar = this.n;
        if (ghhVar == null) {
            ghhVar = A();
            this.n = ghhVar;
        }
        return ghhVar.listIterator(0);
    }

    @Override // edg
    public final int p(Object[] objArr) {
        ghh ghhVar = this.n;
        if (ghhVar == null) {
            ghhVar = A();
            this.n = ghhVar;
        }
        return ghhVar.p(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.x;
    }
}
