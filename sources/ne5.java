// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ne5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pe5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ ne5(pe5 pe5Var, String str, int i, byte b) {
        this.a = b;
        this.b = pe5Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                pe5 pe5Var = this.b;
                String str = this.c;
                int i = this.d;
                if (pe5Var.e != null) {
                    pe5Var.e = null;
                    gl.d3(new ne5(pe5Var, str, i, (byte) 1));
                    break;
                }
                break;
            default:
                pe5 pe5Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                pe5Var2.e = null;
                if (!fd2.T(pe5Var2.x.P1) && pe5Var2.x.Q1 != null) {
                    arrayList = new ArrayList(pe5Var2.x.Q1.participants.participants);
                }
                ArrayList arrayList2 = arrayList;
                if (arrayList2 != null) {
                    Utilities.g.c(new kq6((Object) pe5Var2, (Object) str2, i2, (Object) arrayList2, (byte) 27));
                } else {
                    pe5Var2.h = false;
                }
                pe5Var2.d.g(str2, fd2.w(3, pe5Var2.x.P1), false, true, false, fd2.T(pe5Var2.x.P1) ? pe5Var2.x.P1.id : 0L, false, 2, i2);
                break;
        }
    }
}
