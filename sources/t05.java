// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t05 {
    public final List a;
    public final boolean b;

    public t05(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            ej6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((g43) it.next()) instanceof v05) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                ej6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (g43 g43Var : this.a) {
            }
        }
    }
}
