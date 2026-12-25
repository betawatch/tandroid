// default package

import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum q2e {
    b(-999),
    /* JADX INFO: Fake field, exist only in values array */
    EF18(-3),
    /* JADX INFO: Fake field, exist only in values array */
    EF27(-2),
    /* JADX INFO: Fake field, exist only in values array */
    EF36(-1),
    /* JADX INFO: Fake field, exist only in values array */
    EF44(0),
    /* JADX INFO: Fake field, exist only in values array */
    EF52(1),
    /* JADX INFO: Fake field, exist only in values array */
    EF60(2),
    /* JADX INFO: Fake field, exist only in values array */
    EF70(3),
    /* JADX INFO: Fake field, exist only in values array */
    EF83(4),
    /* JADX INFO: Fake field, exist only in values array */
    EF96(5),
    /* JADX INFO: Fake field, exist only in values array */
    EF109(6),
    /* JADX INFO: Fake field, exist only in values array */
    EF122(7),
    /* JADX INFO: Fake field, exist only in values array */
    EF133(8),
    /* JADX INFO: Fake field, exist only in values array */
    EF148(11),
    /* JADX INFO: Fake field, exist only in values array */
    EF163(12);

    public static final z9e c;
    public final int a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    static {
        boolean z = false;
        lr lrVar = new lr((byte) 21, z);
        lrVar.c = new Object[8];
        lrVar.b = 0;
        q2e[] values = values();
        int length = values.length;
        for (?? r2 = z; r2 < length; r2++) {
            q2e q2eVar = values[r2];
            Integer valueOf = Integer.valueOf(q2eVar.a);
            int i = lrVar.b + 1;
            Object[] objArr = (Object[]) lrVar.c;
            int length2 = objArr.length;
            int i2 = i << 1;
            if (i2 > length2) {
                if (i2 > length2) {
                    length2 = length2 + (length2 >> 1) + 1;
                    length2 = length2 < i2 ? Integer.highestOneBit(i2 - 1) << 1 : length2;
                    if (length2 < 0) {
                        length2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    }
                }
                objArr = Arrays.copyOf(objArr, length2);
                lrVar.c = objArr;
            }
            int i3 = lrVar.b;
            int i4 = i3 << 1;
            objArr[i4] = valueOf;
            objArr[i4 + 1] = q2eVar;
            lrVar.b = i3 + 1;
        }
        q6e q6eVar = (q6e) lrVar.d;
        if (q6eVar != null) {
            throw q6eVar.a();
        }
        z9e c2 = z9e.c(lrVar.b, (Object[]) lrVar.c, lrVar);
        q6e q6eVar2 = (q6e) lrVar.d;
        if (q6eVar2 != null) {
            throw q6eVar2.a();
        }
        c = c2;
    }

    q2e(int i) {
        this.a = i;
    }
}
