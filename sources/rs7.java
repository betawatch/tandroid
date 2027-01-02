// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ rs7(ss7 ss7Var, String str, byte b) {
        this.a = b;
        this.b = ss7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ss7 ss7Var = this.b;
                String str = this.c;
                ss7Var.getClass();
                pm.h3(new rs7(ss7Var, str, r1));
                break;
            default:
                ss7 ss7Var2 = this.b;
                String str2 = this.c;
                jv9 jv9Var = ss7Var2.h;
                int i = ss7Var2.n.s;
                jv9Var.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.b(new ka7(ss7Var2, str2, new ArrayList(ss7Var2.n.x), (byte) 26));
                break;
        }
    }
}
