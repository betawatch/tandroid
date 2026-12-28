// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i86 implements d8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                gj7 gj7Var = (gj7) obj3;
                d21 d21Var = (d21) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                qzc b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : gj7Var.b2(l);
                int i = this.b;
                if (b2 != null && !n6f.D(b2)) {
                    launchActivity.Y(i, b2, this.c, d21Var);
                    break;
                } else {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            emb.w(null, 2131747703, u41.b0(R), null);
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
                wie wieVar = (wie) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new gza(context, wieVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
