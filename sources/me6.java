// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class me6 implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ me6(byte b, int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
        this.c = str;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                cq7 cq7Var = (cq7) obj3;
                j31 j31Var = (j31) obj2;
                Long l = (Long) obj;
                String str = LaunchActivity.I1;
                TLRPC.User b2 = (l == null || l.longValue() <= 0 || l.longValue() == Long.MAX_VALUE) ? null : cq7Var.b2(l);
                int i = this.b;
                if (b2 != null && !lvc.D(b2)) {
                    launchActivity.Y(i, b2, this.c, j31Var);
                    break;
                } else {
                    if (j31Var != null) {
                        j31Var.b();
                    }
                    if (b2 == null) {
                        e R = LaunchActivity.R();
                        if (R != null) {
                            bxb.v(null, 2131747703, b61.b0(R), null);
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
                z6c z6cVar = (z6c) obj2;
                ArrayList arrayList = (ArrayList) obj;
                ((boolean[]) obj4)[0] = false;
                if (arrayList != null) {
                    new q9b(context, z6cVar, this.b, this.c, arrayList, false).show();
                    break;
                }
                break;
        }
    }
}
