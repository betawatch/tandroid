// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he6 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ he6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                kq7 kq7Var = (kq7) obj3;
                f31 f31Var = (f31) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                TLRPC.User b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : kq7Var.b2(l);
                int i = this.b;
                if (b2 != null && !zfe.D(b2)) {
                    launchActivity.Y(i, b2, this.c, f31Var);
                    break;
                } else {
                    if (f31Var != null) {
                        f31Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            ayb.v(null, 2131747703, x51.b0(R), null);
                            break;
                        }
                    } else {
                        launchActivity.n0(i, b2.id, null);
                        break;
                    }
                }
                break;
            default:
                Context context = (Context) obj3;
                krd krdVar = (krd) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new iab(context, krdVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
