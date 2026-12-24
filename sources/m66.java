// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m66 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ti6 b;

    public /* synthetic */ m66(ti6 ti6Var, byte b) {
        this.a = b;
        this.b = ti6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ti6 ti6Var = this.b;
        ti6 ti6Var2 = (ti6) obj;
        ti6 ti6Var3 = (ti6) obj2;
        switch (b) {
            case 0:
                if (ti6Var2 != ti6Var) {
                    if (ti6Var3 != ti6Var) {
                        int i = ti6Var2.k;
                        int i2 = ti6Var3.k;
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
                if (ti6Var2 != ti6Var) {
                    if (ti6Var3 != ti6Var) {
                        List list = bic.O;
                        int indexOf = list.indexOf(ti6Var2.f);
                        int indexOf2 = list.indexOf(ti6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ti6Var2.k;
                            int i4 = ti6Var3.k;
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
