// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fc6 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no6 b;

    public /* synthetic */ fc6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        no6 no6Var = this.b;
        no6 no6Var2 = (no6) obj;
        no6 no6Var3 = (no6) obj2;
        switch (b) {
            case 0:
                if (no6Var2 != no6Var) {
                    if (no6Var3 != no6Var) {
                        int i = no6Var2.k;
                        int i2 = no6Var3.k;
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
                if (no6Var2 != no6Var) {
                    if (no6Var3 != no6Var) {
                        List list = l9e.S;
                        int indexOf = list.indexOf(no6Var2.f);
                        int indexOf2 = list.indexOf(no6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = no6Var2.k;
                            int i4 = no6Var3.k;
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
