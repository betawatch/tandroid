// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n26 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se6 b;

    public /* synthetic */ n26(se6 se6Var, byte b) {
        this.a = b;
        this.b = se6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        se6 se6Var = this.b;
        se6 se6Var2 = (se6) obj;
        se6 se6Var3 = (se6) obj2;
        switch (b) {
            case 0:
                if (se6Var2 != se6Var) {
                    if (se6Var3 != se6Var) {
                        int i = se6Var2.k;
                        int i2 = se6Var3.k;
                        if (i == i2) {
                            break;
                        } else if (i <= i2) {
                            if (i >= i2) {
                            }
                        }
                    }
                    break;
                }
                break;
            default:
                if (se6Var2 != se6Var) {
                    if (se6Var3 != se6Var) {
                        List list = dac.N;
                        int indexOf = list.indexOf(se6Var2.f);
                        int indexOf2 = list.indexOf(se6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = se6Var2.k;
                            int i4 = se6Var3.k;
                            if (i3 == i4) {
                                break;
                            } else if (i3 <= i4) {
                                if (i3 >= i4) {
                                }
                            }
                        }
                    }
                    break;
                }
                break;
        }
        return -1;
    }
}
