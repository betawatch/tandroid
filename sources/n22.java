// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n22 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o22 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ n22(o22 o22Var, String str, int i, byte b) {
        this.a = b;
        this.b = o22Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                o22 o22Var = this.b;
                String str = this.c;
                int i = this.d;
                o22Var.getClass();
                pm.h3(new n22(o22Var, str, i, (byte) 1));
                break;
            default:
                o22 o22Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                o22Var2.getClass();
                int i3 = yhf.w0;
                Utilities.g.b(new k01(o22Var2, str2, new ArrayList(wu2.r(i3).c0.values()), new ArrayList(wu2.r(i3).i0), i3, i2));
                break;
        }
    }
}
