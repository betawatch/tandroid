// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ u76(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                ij7 ij7Var = (ij7) obj3;
                u11 u11Var = (u11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.D1;
                TLRPC.User X1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : ij7Var.X1(l);
                int i = this.b;
                if (X1 != null && !klc.D(X1)) {
                    launchActivity.X(i, X1, this.c, u11Var);
                    break;
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (X1 == null) {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            c4c.x(null, 2131747780, m41.b0(Q), null);
                            break;
                        }
                    } else {
                        launchActivity.m0(i, X1.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                rxb rxbVar = (rxb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new u0b(context, rxbVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
