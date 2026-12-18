// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb6 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ln6 b;

    public /* synthetic */ fb6(ln6 ln6Var, byte b) {
        this.a = b;
        this.b = ln6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ln6 ln6Var = this.b;
        ln6 ln6Var2 = (ln6) obj;
        ln6 ln6Var3 = (ln6) obj2;
        switch (b) {
            case 0:
                if (ln6Var2 != ln6Var) {
                    if (ln6Var3 != ln6Var) {
                        int i = ln6Var2.k;
                        int i2 = ln6Var3.k;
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
                if (ln6Var2 != ln6Var) {
                    if (ln6Var3 != ln6Var) {
                        List list = boc.R;
                        int indexOf = list.indexOf(ln6Var2.f);
                        int indexOf2 = list.indexOf(ln6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ln6Var2.k;
                            int i4 = ln6Var3.k;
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
