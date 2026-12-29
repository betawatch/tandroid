// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class k66 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cj6 b;

    public /* synthetic */ k66(cj6 cj6Var, byte b) {
        this.a = b;
        this.b = cj6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        cj6 cj6Var = this.b;
        cj6 cj6Var2 = (cj6) obj;
        cj6 cj6Var3 = (cj6) obj2;
        switch (b) {
            case 0:
                if (cj6Var2 != cj6Var) {
                    if (cj6Var3 != cj6Var) {
                        int i = cj6Var2.k;
                        int i2 = cj6Var3.k;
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
                if (cj6Var2 != cj6Var) {
                    if (cj6Var3 != cj6Var) {
                        List list = x3f.W;
                        int indexOf = list.indexOf(cj6Var2.f);
                        int indexOf2 = list.indexOf(cj6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = cj6Var2.k;
                            int i4 = cj6Var3.k;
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
