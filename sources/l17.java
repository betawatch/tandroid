// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l17 implements t17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l17(u17 u17Var, Object obj, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = obj;
    }

    @Override // t17
    public final void a(b07 b07Var) {
        byte b = this.a;
        Object obj = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                c17 c17Var = u17Var.j;
                c17Var.t();
                ((eo2) obj).e(c17Var.t);
                break;
            default:
                String str = ((rv6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    ald.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    c17 c17Var2 = u17Var.j;
                    c17Var2.t();
                    cl8 cl8Var = c17Var2.t;
                    if (cl8Var.m0(17)) {
                        cxb y0 = cl8Var.y0();
                        bxb bxbVar = new bxb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, bxbVar, 0L).b.a, str)) {
                                cl8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        ald.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
