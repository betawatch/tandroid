// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class k17 implements s17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t17 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ k17(t17 t17Var, Object obj, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = obj;
    }

    @Override // s17
    public final void a(a07 a07Var) {
        byte b = this.a;
        Object obj = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                b17 b17Var = t17Var.j;
                b17Var.t();
                ((eo2) obj).e(b17Var.t);
                break;
            default:
                String str = ((qv6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    bld.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    b17 b17Var2 = t17Var.j;
                    b17Var2.t();
                    el8 el8Var = b17Var2.t;
                    if (el8Var.m0(17)) {
                        exb y0 = el8Var.y0();
                        dxb dxbVar = new dxb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, dxbVar, 0L).b.a, str)) {
                                el8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        bld.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
