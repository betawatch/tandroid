// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c56 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh6 b;

    public /* synthetic */ c56(hh6 hh6Var, byte b) {
        this.a = b;
        this.b = hh6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        hh6 hh6Var = this.b;
        hh6 hh6Var2 = (hh6) obj;
        hh6 hh6Var3 = (hh6) obj2;
        switch (b) {
            case 0:
                if (hh6Var2 != hh6Var) {
                    if (hh6Var3 != hh6Var) {
                        int i = hh6Var2.k;
                        int i2 = hh6Var3.k;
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
                if (hh6Var2 != hh6Var) {
                    if (hh6Var3 != hh6Var) {
                        List list = ndc.O;
                        int indexOf = list.indexOf(hh6Var2.f);
                        int indexOf2 = list.indexOf(hh6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = hh6Var2.k;
                            int i4 = hh6Var3.k;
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
