// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class iy4 {
    public final List a;
    public final boolean b;

    public iy4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            nf6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((h43) it.next()) instanceof ky4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                nf6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (h43 h43Var : this.a) {
            }
        }
    }
}
