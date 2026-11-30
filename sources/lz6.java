// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class lz6 implements tz6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lz6(uz6 uz6Var, Object obj, byte b) {
        this.a = b;
        this.b = uz6Var;
        this.c = obj;
    }

    @Override // tz6
    public final void a(by6 by6Var) {
        byte b = this.a;
        Object obj = this.c;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                cz6 cz6Var = uz6Var.j;
                cz6Var.t();
                ((kn2) obj).e(cz6Var.t);
                break;
            default:
                String str = ((rt6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    bid.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    cz6 cz6Var2 = uz6Var.j;
                    cz6Var2.t();
                    qi8 qi8Var = cz6Var2.t;
                    if (qi8Var.m0(17)) {
                        qub y0 = qi8Var.y0();
                        pub pubVar = new pub();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, pubVar, 0L).b.a, str)) {
                                qi8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        bid.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
