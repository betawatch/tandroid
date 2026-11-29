// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h16 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ld6 b;

    public /* synthetic */ h16(ld6 ld6Var, byte b) {
        this.a = b;
        this.b = ld6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ld6 ld6Var = this.b;
        ld6 ld6Var2 = (ld6) obj;
        ld6 ld6Var3 = (ld6) obj2;
        switch (b) {
            case 0:
                if (ld6Var2 != ld6Var) {
                    if (ld6Var3 != ld6Var) {
                        int i = ld6Var2.k;
                        int i2 = ld6Var3.k;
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
                if (ld6Var2 != ld6Var) {
                    if (ld6Var3 != ld6Var) {
                        List list = b8c.N;
                        int indexOf = list.indexOf(ld6Var2.f);
                        int indexOf2 = list.indexOf(ld6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ld6Var2.k;
                            int i4 = ld6Var3.k;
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
