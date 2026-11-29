// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sw4 {
    public final List a;
    public final boolean b;

    public sw4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            no5.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((q33) it.next()) instanceof uw4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                no5.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (q33 q33Var : this.a) {
            }
        }
    }
}
