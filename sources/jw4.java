// default package

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jw4 {
    public final List a;
    public final boolean b;

    public jw4(List list, boolean z) {
        this.a = list;
        this.b = z;
        if (list.isEmpty()) {
            ld6.l("credentialOptions should not be empty");
            throw null;
        }
        if (list.size() > 1) {
            List list2 = list;
            int i = 0;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    if ((((o13) it.next()) instanceof lw4) && (i = i + 1) < 0) {
                        throw new ArithmeticException("Count overflow has happened.");
                    }
                }
            }
            if (i > 0 && i != this.a.size()) {
                ld6.l("Digital Credential Option cannot be used with other credential option.");
                throw null;
            }
            for (o13 o13Var : this.a) {
            }
        }
    }
}
