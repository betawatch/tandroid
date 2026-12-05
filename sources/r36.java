// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r36 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xf6 b;

    public /* synthetic */ r36(xf6 xf6Var, byte b) {
        this.a = b;
        this.b = xf6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        xf6 xf6Var = this.b;
        xf6 xf6Var2 = (xf6) obj;
        xf6 xf6Var3 = (xf6) obj2;
        switch (b) {
            case 0:
                if (xf6Var2 != xf6Var) {
                    if (xf6Var3 != xf6Var) {
                        int i = xf6Var2.k;
                        int i2 = xf6Var3.k;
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
                if (xf6Var2 != xf6Var) {
                    if (xf6Var3 != xf6Var) {
                        List list = ncc.O;
                        int indexOf = list.indexOf(xf6Var2.f);
                        int indexOf2 = list.indexOf(xf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = xf6Var2.k;
                            int i4 = xf6Var3.k;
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
