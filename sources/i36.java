// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i36 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf6 b;

    public /* synthetic */ i36(nf6 nf6Var, byte b) {
        this.a = b;
        this.b = nf6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        nf6 nf6Var = this.b;
        nf6 nf6Var2 = (nf6) obj;
        nf6 nf6Var3 = (nf6) obj2;
        switch (b) {
            case 0:
                if (nf6Var2 != nf6Var) {
                    if (nf6Var3 != nf6Var) {
                        int i = nf6Var2.k;
                        int i2 = nf6Var3.k;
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
                if (nf6Var2 != nf6Var) {
                    if (nf6Var3 != nf6Var) {
                        List list = zac.N;
                        int indexOf = list.indexOf(nf6Var2.f);
                        int indexOf2 = list.indexOf(nf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = nf6Var2.k;
                            int i4 = nf6Var3.k;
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
