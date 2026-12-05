// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class p27 implements x27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y27 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p27(y27 y27Var, Object obj, byte b) {
        this.a = b;
        this.b = y27Var;
        this.c = obj;
    }

    @Override // x27
    public final void a(f17 f17Var) {
        byte b = this.a;
        Object obj = this.c;
        y27 y27Var = this.b;
        switch (b) {
            case 0:
                g27 g27Var = y27Var.j;
                g27Var.t();
                ((so2) obj).e(g27Var.t);
                break;
            default:
                String str = ((vw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    qnd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    g27 g27Var2 = y27Var.j;
                    g27Var2.t();
                    bn8 bn8Var = g27Var2.t;
                    if (bn8Var.m0(17)) {
                        nzb y0 = bn8Var.y0();
                        mzb mzbVar = new mzb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, mzbVar, 0L).b.a, str)) {
                                bn8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        qnd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
