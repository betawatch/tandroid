// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ rf5(tf5 tf5Var, String str, int i, byte b) {
        this.a = b;
        this.b = tf5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                tf5 tf5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (tf5Var.e != null) {
                    tf5Var.e = null;
                    hl.d3(new rf5(tf5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                tf5 tf5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                tf5Var2.e = null;
                if (!gd2.T(tf5Var2.x.P1) && tf5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(tf5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new nr6((Object) tf5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    tf5Var2.h = false;
                }
                tf5Var2.d.g(str2, gd2.w(3, tf5Var2.x.P1), false, true, false, gd2.T(tf5Var2.x.P1) ? tf5Var2.x.P1.id : 0L, false, 2, i2);
                break;
        }
    }
}
