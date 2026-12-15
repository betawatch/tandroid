// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j42 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k42 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ j42(k42 k42Var, String str, int i, byte b) {
        this.a = b;
        this.b = k42Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                k42 k42Var = this.b;
                String str = this.c;
                int i = this.d;
                k42Var.getClass();
                bm.f3(new j42(k42Var, str, i, (byte) 1));
                break;
            default:
                k42 k42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                k42Var2.getClass();
                int i3 = glc.t0;
                Utilities.g.b(new r01(k42Var2, str2, new ArrayList(by2.r(i3).Z.values()), new ArrayList(by2.r(i3).f0), i3, i2));
                break;
        }
    }
}
