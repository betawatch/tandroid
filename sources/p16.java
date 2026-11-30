// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p16 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud6 b;

    public /* synthetic */ p16(ud6 ud6Var, byte b) {
        this.a = b;
        this.b = ud6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        ud6 ud6Var = this.b;
        ud6 ud6Var2 = (ud6) obj;
        ud6 ud6Var3 = (ud6) obj2;
        switch (b) {
            case 0:
                if (ud6Var2 != ud6Var) {
                    if (ud6Var3 != ud6Var) {
                        int i = ud6Var2.k;
                        int i2 = ud6Var3.k;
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
                if (ud6Var2 != ud6Var) {
                    if (ud6Var3 != ud6Var) {
                        List list = y8c.N;
                        int indexOf = list.indexOf(ud6Var2.f);
                        int indexOf2 = list.indexOf(ud6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = ud6Var2.k;
                            int i4 = ud6Var3.k;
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
