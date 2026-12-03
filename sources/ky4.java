// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class ky4 {
    public final List a;
    public final boolean b;

    public ky4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            pf6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((i43) it.next()) instanceof my4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                pf6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (i43 i43Var : this.a) {
            }
        }
    }
}
