// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class l86 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ l86(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                mk7 mk7Var = (mk7) obj3;
                e21 e21Var = (e21) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                k2d b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : mk7Var.b2(l);
                int i = this.b;
                if (b2 != null && !faf.D(b2)) {
                    launchActivity.Y(i, b2, this.c, e21Var);
                    break;
                } else {
                    if (e21Var != null) {
                        e21Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            mob.w(null, 2131747670, v41.b0(R), null);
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
                ule uleVar = (ule) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new a1b(context, uleVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
