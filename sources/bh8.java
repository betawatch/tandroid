// default package

import java.util.Comparator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bh8 implements Comparator {
    public final int a(h8c h8cVar) {
        if (h8cVar instanceof i8c) {
            return 0;
        }
        if (h8cVar instanceof m8c) {
            return 1;
        }
        if (h8cVar instanceof n8c) {
            return 2;
        }
        if (h8cVar instanceof o8c) {
            return 3;
        }
        if (h8cVar instanceof p8c) {
            return 4;
        }
        if (h8cVar instanceof q8c) {
            return 5;
        }
        if (h8cVar instanceof k8c) {
            return 6;
        }
        if (h8cVar instanceof l8c) {
            return 7;
        }
        if (h8cVar instanceof j8c) {
            return rh8.p1(((j8c) h8cVar).field);
        }
        return 100;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int a = a((h8c) obj);
        int a2 = a((h8c) obj2);
        if (a < a2) {
            return -1;
        }
        return a > a2 ? 1 : 0;
    }
}
