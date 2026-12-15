// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rz4 {
    public final List a;
    public final boolean b;

    public rz4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            hi6.j("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((d53) it.next()) instanceof tz4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                hi6.j("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (d53 d53Var : this.a) {
            }
        }
    }
}
