// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class dti {
    public static final zsi a = new zsi();
    public static final bti b = new bti();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) lui.g(obj, j);
        if (list instanceof xsi) {
            unmodifiableList = ((xsi) list).zzd();
        } else {
            if (zsi.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof uti) && (list instanceof isi)) {
                qqi qqiVar = (qqi) ((isi) list);
                boolean z = qqiVar.a;
                if (z && z) {
                    qqiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        lui.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
