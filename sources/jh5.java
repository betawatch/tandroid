// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ jh5(lh5 lh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = lh5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                lh5 lh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (lh5Var.e != null) {
                    lh5Var.e = null;
                    ol.d3(new jh5(lh5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                lh5 lh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                lh5Var2.e = null;
                if (!ne2.T(lh5Var2.x.L1) && lh5Var2.x.M1 != null) {
                    arrayList = new ArrayList(lh5Var2.x.M1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new et6((Object) lh5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    lh5Var2.h = false;
                }
                lh5Var2.d.g(str2, ne2.w(3, lh5Var2.x.L1), false, true, false, ne2.T(lh5Var2.x.L1) ? lh5Var2.x.L1.id : 0L, false, 2, i2);
                break;
        }
    }
}
