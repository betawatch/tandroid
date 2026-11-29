// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h36 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ h36(Object obj, Object obj2, Object obj3, int i, String str, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // rfc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                ye7 ye7Var = (ye7) obj3;
                l11 l11Var = (l11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.C1;
                TLRPC.User Y1 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : ye7Var.Y1(l);
                int i = this.b;
                if (Y1 != null && !nec.D(Y1)) {
                    launchActivity.X(i, Y1, this.c, l11Var);
                    break;
                } else {
                    if (l11Var != null) {
                        l11Var.b();
                    }
                    if (Y1 == null) {
                        e Q = LaunchActivity.Q();
                        if (Q != null) {
                            yqb.x(null, 2131747833, d41.b0(Q), null);
                            break;
                        }
                    } else {
                        launchActivity.m0(i, Y1.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                wqb wqbVar = (wqb) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new bua(context, wqbVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
