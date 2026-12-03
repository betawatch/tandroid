// default package

import java.util.Comparator;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h36 implements Comparator {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf6 b;

    public /* synthetic */ h36(mf6 mf6Var, byte b) {
        this.a = b;
        this.b = mf6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.a;
        mf6 mf6Var = this.b;
        mf6 mf6Var2 = (mf6) obj;
        mf6 mf6Var3 = (mf6) obj2;
        switch (b) {
            case 0:
                if (mf6Var2 != mf6Var) {
                    if (mf6Var3 != mf6Var) {
                        int i = mf6Var2.k;
                        int i2 = mf6Var3.k;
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
                if (mf6Var2 != mf6Var) {
                    if (mf6Var3 != mf6Var) {
                        List list = zac.N;
                        int indexOf = list.indexOf(mf6Var2.f);
                        int indexOf2 = list.indexOf(mf6Var3.f);
                        if (indexOf >= 0) {
                            if (indexOf2 >= 0) {
                                break;
                            }
                        } else if (indexOf2 < 0) {
                            int i3 = mf6Var2.k;
                            int i4 = mf6Var3.k;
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
