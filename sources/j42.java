// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                am.f3(new j42(k42Var, str, i, (byte) 1));
                break;
            default:
                k42 k42Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                k42Var2.getClass();
                int i3 = djc.t0;
                Utilities.g.b(new r01(k42Var2, str2, new ArrayList(px2.r(i3).Z.values()), new ArrayList(px2.r(i3).f0), i3, i2));
                break;
        }
    }
}
