// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g56 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ g56(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                yg7 yg7Var = (yg7) obj3;
                j11 j11Var = (j11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.C1;
                TLRPC.User X1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : yg7Var.X1(l);
                int i = this.b;
                if (X1 != null && !lhc.D(X1)) {
                    launchActivity.X(i, X1, this.c, j11Var);
                    break;
                } else {
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    if (X1 == null) {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            ttb.x(null, 2131747852, b41.b0(Q), null);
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
                rtb rtbVar = (rtb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new xwa(context, rtbVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
