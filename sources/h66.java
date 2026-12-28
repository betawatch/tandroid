// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h66 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;

    public /* synthetic */ h66(hi6 hi6Var, byte b) {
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
                        List list = i0f.S;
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
