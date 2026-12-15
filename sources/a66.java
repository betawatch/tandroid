// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a66 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;

    public /* synthetic */ a66(hi6 hi6Var, byte b) {
        this.a = b;
        this.b = hi6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        hi6 hi6Var = this.b;
        hi6 hi6Var2 = (hi6) obj;
        hi6 hi6Var3 = (hi6) obj2;
        switch (b) {
            case 0:
                if (hi6Var2 != hi6Var) {
                    if (hi6Var3 != hi6Var) {
                        int i = hi6Var2.k;
                        int i2 = hi6Var3.k;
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
                if (hi6Var2 != hi6Var) {
                    if (hi6Var3 != hi6Var) {
                        List list = lfc.O;
                        int indexOf = list.indexOf(hi6Var2.f);
                        int indexOf2 = list.indexOf(hi6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = hi6Var2.k;
                            int i4 = hi6Var3.k;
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
