// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m06 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qc6 b;

    public /* synthetic */ m06(qc6 qc6Var, byte b) {
        this.a = b;
        this.b = qc6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        qc6 qc6Var = this.b;
        qc6 qc6Var2 = (qc6) obj;
        qc6 qc6Var3 = (qc6) obj2;
        switch (b) {
            case 0:
                if (qc6Var2 != qc6Var) {
                    if (qc6Var3 != qc6Var) {
                        int i = qc6Var2.k;
                        int i2 = qc6Var3.k;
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
                if (qc6Var2 != qc6Var) {
                    if (qc6Var3 != qc6Var) {
                        List list = r7c.N;
                        int indexOf = list.indexOf(qc6Var2.f);
                        int indexOf2 = list.indexOf(qc6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = qc6Var2.k;
                            int i4 = qc6Var3.k;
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
