// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ kh5(mh5 mh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = mh5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                mh5 mh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (mh5Var.e != null) {
                    mh5Var.e = null;
                    pl.e3(new kh5(mh5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                mh5 mh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                mh5Var2.e = null;
                if (!oe2.T(mh5Var2.x.L1) && mh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(mh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new ft6((Object) mh5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    mh5Var2.h = false;
                }
                mh5Var2.d.g(str2, oe2.w(3, mh5Var2.x.L1), false, true, false, oe2.T(mh5Var2.x.L1) ? mh5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
