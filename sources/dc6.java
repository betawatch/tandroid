// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc6 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lo6 b;

    public /* synthetic */ dc6(lo6 lo6Var, byte b) {
        this.a = b;
        this.b = lo6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        lo6 lo6Var = this.b;
        lo6 lo6Var2 = (lo6) obj;
        lo6 lo6Var3 = (lo6) obj2;
        switch (b) {
            case 0:
                if (lo6Var2 != lo6Var) {
                    if (lo6Var3 != lo6Var) {
                        int i = lo6Var2.k;
                        int i2 = lo6Var3.k;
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
                if (lo6Var2 != lo6Var) {
                    if (lo6Var3 != lo6Var) {
                        List list = z7e.S;
                        int indexOf = list.indexOf(lo6Var2.f);
                        int indexOf2 = list.indexOf(lo6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = lo6Var2.k;
                            int i4 = lo6Var3.k;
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
