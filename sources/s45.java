// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class s45 {
    public final List a;
    public final boolean b;

    public s45(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            no6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((b73) it.next()) instanceof u45) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                no6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (b73 b73Var : this.a) {
            }
        }
    }
}
