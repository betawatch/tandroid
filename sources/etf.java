// default package

import java.util.Collection;
import java.util.Comparator;
import java.util.SortedSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class etf {
    public static bqf a;

    public static synchronized ksf a(orf orfVar) {
        ksf ksfVar;
        synchronized (etf.class) {
            bqf bqfVar = a;
            if (bqfVar == null) {
                bqfVar = new bqf((byte) 1);
                a = bqfVar;
            }
            ksfVar = (ksf) bqfVar.c(orfVar);
        }
        return ksfVar;
    }

    public static boolean b(Comparator comparator, Collection collection) {
        Object obj;
        comparator.getClass();
        collection.getClass();
        if (collection instanceof SortedSet) {
            obj = ((SortedSet) collection).comparator();
            if (obj == null) {
                obj = lce.b;
            }
        } else {
            if (!(collection instanceof ebe)) {
                return false;
            }
            obj = ((ebe) collection).s;
        }
        return comparator.equals(obj);
    }
}
