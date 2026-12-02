// default package

import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public enum rld {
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

    public static final btd c;
    public final int a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    static {
        boolean z = false;
        jp jpVar = new jp((byte) 20, z);
        jpVar.c = new Object[8];
        jpVar.b = 0;
        rld[] values = values();
        int length = values.length;
        for (?? r2 = z; r2 < length; r2++) {
            rld rldVar = values[r2];
            Integer valueOf = Integer.valueOf(rldVar.a);
            int i = jpVar.b + 1;
            Object[] objArr = (Object[]) jpVar.c;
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
                jpVar.c = objArr;
            }
            int i3 = jpVar.b;
            int i4 = i3 << 1;
            objArr[i4] = valueOf;
            objArr[i4 + 1] = rldVar;
            jpVar.b = i3 + 1;
        }
        tpd tpdVar = (tpd) jpVar.d;
        if (tpdVar != null) {
            throw tpdVar.a();
        }
        btd c2 = btd.c(jpVar.b, (Object[]) jpVar.c, jpVar);
        tpd tpdVar2 = (tpd) jpVar.d;
        if (tpdVar2 != null) {
            throw tpdVar2.a();
        }
        c = c2;
    }

    rld(int i) {
        this.a = i;
    }
}
