// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe6 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ fe6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                wp7 wp7Var = (wp7) obj3;
                e31 e31Var = (e31) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                TLRPC.User b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : wp7Var.b2(l);
                int i = this.b;
                if (b2 != null && !nee.D(b2)) {
                    launchActivity.Y(i, b2, this.c, e31Var);
                    break;
                } else {
                    if (e31Var != null) {
                        e31Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            uwb.v(null, 2131747703, w51.b0(R), null);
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
                bqd bqdVar = (bqd) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new j9b(context, bqdVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
