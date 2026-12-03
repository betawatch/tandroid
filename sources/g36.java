// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g36 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf6 b;

    public /* synthetic */ g36(lf6 lf6Var, byte b) {
        this.a = b;
        this.b = lf6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        lf6 lf6Var = this.b;
        lf6 lf6Var2 = (lf6) obj;
        lf6 lf6Var3 = (lf6) obj2;
        switch (b) {
            case 0:
                if (lf6Var2 != lf6Var) {
                    if (lf6Var3 != lf6Var) {
                        int i = lf6Var2.k;
                        int i2 = lf6Var3.k;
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
                if (lf6Var2 != lf6Var) {
                    if (lf6Var3 != lf6Var) {
                        List list = yac.N;
                        int indexOf = list.indexOf(lf6Var2.f);
                        int indexOf2 = list.indexOf(lf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = lf6Var2.k;
                            int i4 = lf6Var3.k;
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
