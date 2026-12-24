// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc6 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uo6 b;

    public /* synthetic */ nc6(uo6 uo6Var, byte b) {
        this.a = b;
        this.b = uo6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        uo6 uo6Var = this.b;
        uo6 uo6Var2 = (uo6) obj;
        uo6 uo6Var3 = (uo6) obj2;
        switch (b) {
            case 0:
                if (uo6Var2 != uo6Var) {
                    if (uo6Var3 != uo6Var) {
                        int i = uo6Var2.k;
                        int i2 = uo6Var3.k;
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
                if (uo6Var2 != uo6Var) {
                    if (uo6Var3 != uo6Var) {
                        List list = hqc.R;
                        int indexOf = list.indexOf(uo6Var2.f);
                        int indexOf2 = list.indexOf(uo6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = uo6Var2.k;
                            int i4 = uo6Var3.k;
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
