// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class if5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jf5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ if5(jf5 jf5Var, String str, int i, byte b) {
        this.a = b;
        this.b = jf5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                jf5 jf5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (jf5Var.e != null) {
                    jf5Var.e = null;
                    pm.h3(new if5(jf5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                jf5 jf5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                jf5Var2.e = null;
                if (!lc2.T(jf5Var2.x.O1) && jf5Var2.x.P1 != null) {
                    arrayList = new ArrayList(jf5Var2.x.P1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.b(new er6(jf5Var2, str2, i2, arrayList2, (byte) 27));
                } else {
                    jf5Var2.h = false;
                }
                jf5Var2.d.g(str2, lc2.w(3, jf5Var2.x.O1), false, true, false, lc2.T(jf5Var2.x.O1) ? jf5Var2.x.O1.id : 0L, false, 2, i2);
                break;
        }
    }
}
