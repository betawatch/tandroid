// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ox4 {
    public final List a;
    public final boolean b;

    public ox4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            te6.i("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((o33) it.next()) instanceof qx4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                te6.i("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (o33 o33Var : this.a) {
            }
        }
    }
}
