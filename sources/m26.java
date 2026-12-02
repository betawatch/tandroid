// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m26 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ re6 b;

    public /* synthetic */ m26(re6 re6Var, byte b) {
        this.a = b;
        this.b = re6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        re6 re6Var = this.b;
        re6 re6Var2 = (re6) obj;
        re6 re6Var3 = (re6) obj2;
        switch (b) {
            case 0:
                if (re6Var2 != re6Var) {
                    if (re6Var3 != re6Var) {
                        int i = re6Var2.k;
                        int i2 = re6Var3.k;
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
                if (re6Var2 != re6Var) {
                    if (re6Var3 != re6Var) {
                        List list = gac.N;
                        int indexOf = list.indexOf(re6Var2.f);
                        int indexOf2 = list.indexOf(re6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = re6Var2.k;
                            int i4 = re6Var3.k;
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
