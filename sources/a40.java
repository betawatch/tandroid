// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class a40 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c40 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a40(c40 c40Var, String str, byte b) {
        this.a = b;
        this.b = c40Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c40 c40Var = this.b;
                String str = this.c;
                c40Var.n = null;
                pm.h3(new a40(c40Var, str, (byte) 1));
                break;
            default:
                c40 c40Var2 = this.b;
                String str2 = this.c;
                c40Var2.getClass();
                Utilities.g.b(new b40(c40Var2, str2, new ArrayList(((d40) c40Var2.r).p2)));
                break;
        }
    }
}
