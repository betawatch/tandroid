// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b56 implements yjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b56(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // yjf
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                gg7 gg7Var = (gg7) obj3;
                t11 t11Var = (t11) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                s8d b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : gg7Var.b2(l);
                int i = this.b;
                if (b2 != null && !iif.D(b2)) {
                    launchActivity.Y(i, b2, this.c, t11Var);
                    break;
                } else {
                    if (t11Var != null) {
                        t11Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            loa.v(null, 2131747670, j41.b0(R), null);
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
                wue wueVar = (wue) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new iua(context, wueVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
