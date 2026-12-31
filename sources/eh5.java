// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ eh5(fh5 fh5Var, String str, int i, byte b) {
        this.a = b;
        this.b = fh5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                fh5 fh5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (fh5Var.e != null) {
                    fh5Var.e = null;
                    pm.h3(new eh5(fh5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                fh5 fh5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                fh5Var2.e = null;
                if (!gd2.T(fh5Var2.x.O1) && fh5Var2.x.P1 != null) {
                    arrayList = new ArrayList(fh5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new jt6(fh5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    fh5Var2.h = false;
                }
                fh5Var2.d.g(str2, gd2.w(3, fh5Var2.x.O1), false, true, false, gd2.T(fh5Var2.x.O1) ? fh5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
