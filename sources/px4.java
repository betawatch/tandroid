// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class px4 {
    public final List a;
    public final boolean b;

    public px4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            ue6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((o33) it.next()) instanceof rx4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                ue6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (o33 o33Var : this.a) {
            }
        }
    }
}
