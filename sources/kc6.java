// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class kc6 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro6 b;

    public /* synthetic */ kc6(ro6 ro6Var, byte b) {
        this.a = b;
        this.b = ro6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ro6 ro6Var = this.b;
        ro6 ro6Var2 = (ro6) obj;
        ro6 ro6Var3 = (ro6) obj2;
        switch (b) {
            case 0:
                if (ro6Var2 != ro6Var) {
                    if (ro6Var3 != ro6Var) {
                        int i = ro6Var2.k;
                        int i2 = ro6Var3.k;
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
                if (ro6Var2 != ro6Var) {
                    if (ro6Var3 != ro6Var) {
                        List list = yoc.R;
                        int indexOf = list.indexOf(ro6Var2.f);
                        int indexOf2 = list.indexOf(ro6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ro6Var2.k;
                            int i4 = ro6Var3.k;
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
