// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d32 b;
    public final /* synthetic */ String c;

    public /* synthetic */ aa2(d32 d32Var, String str, byte b) {
        this.a = b;
        this.b = d32Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                d32 d32Var = this.b;
                String str = this.c;
                d32Var.getClass();
                pm.h3(new aa2(d32Var, str, (byte) 1));
                break;
            default:
                d32 d32Var2 = this.b;
                String str2 = this.c;
                d32Var2.h = null;
                Utilities.g.b(new jo1((byte) 16, d32Var2, new ArrayList(((ba2) d32Var2.n).w), str2));
                break;
        }
    }
}
