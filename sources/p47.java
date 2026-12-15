// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class p47 implements w47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x47 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p47(x47 x47Var, Object obj, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = obj;
    }

    @Override // w47
    public final void a(d37 d37Var) {
        byte b = this.a;
        Object obj = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                g47 g47Var = x47Var.j;
                g47Var.t();
                ((np2) obj).e(g47Var.t);
                break;
            default:
                String str = ((vy6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    nqd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    g47 g47Var2 = x47Var.j;
                    g47Var2.t();
                    lp8 lp8Var = g47Var2.t;
                    if (lp8Var.m0(17)) {
                        l2c y0 = lp8Var.y0();
                        k2c k2cVar = new k2c();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, k2cVar, 0L).b.a, str)) {
                                lp8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        nqd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
