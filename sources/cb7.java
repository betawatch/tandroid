// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cb7 implements kb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cb7(lb7 lb7Var, Object obj, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = obj;
    }

    @Override // kb7
    public final void a(s97 s97Var) {
        byte b = this.a;
        Object obj = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                ta7 ta7Var = lb7Var.j;
                ta7Var.t();
                ((sr2) obj).e(ta7Var.t);
                break;
            default:
                String str = ((l57) obj).a;
                if (TextUtils.isEmpty(str)) {
                    b2e.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    ta7 ta7Var2 = lb7Var.j;
                    ta7Var2.t();
                    pw8 pw8Var = ta7Var2.t;
                    if (pw8Var.m0(17)) {
                        lbc y0 = pw8Var.y0();
                        kbc kbcVar = new kbc();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, kbcVar, 0L).b.a, str)) {
                                pw8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        b2e.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
