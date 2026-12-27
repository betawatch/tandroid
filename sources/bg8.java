// default package

import java.util.Comparator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bg8 implements Comparator {
    public final int a(z6c z6cVar) {
        if (z6cVar instanceof a7c) {
            return 0;
        }
        if (z6cVar instanceof e7c) {
            return 1;
        }
        if (z6cVar instanceof f7c) {
            return 2;
        }
        if (z6cVar instanceof g7c) {
            return 3;
        }
        if (z6cVar instanceof h7c) {
            return 4;
        }
        if (z6cVar instanceof i7c) {
            return 5;
        }
        if (z6cVar instanceof c7c) {
            return 6;
        }
        if (z6cVar instanceof d7c) {
            return 7;
        }
        if (z6cVar instanceof b7c) {
            return rg8.p1(((b7c) z6cVar).field);
        }
        return 100;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a = a((z6c) obj);
        int a2 = a((z6c) obj2);
        if (a < a2) {
            return -1;
        }
        return a > a2 ? 1 : 0;
    }
}
