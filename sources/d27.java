// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class d27 implements l27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d27(m27 m27Var, Object obj, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = obj;
    }

    @Override // l27
    public final void a(t07 t07Var) {
        byte b = this.a;
        Object obj = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                u17 u17Var = m27Var.j;
                u17Var.t();
                ((ro2) obj).e(u17Var.t);
                break;
            default:
                String str = ((jw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    amd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    u17 u17Var2 = m27Var.j;
                    u17Var2.t();
                    tl8 tl8Var = u17Var2.t;
                    if (tl8Var.m0(17)) {
                        wxb y0 = tl8Var.y0();
                        vxb vxbVar = new vxb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, vxbVar, 0L).b.a, str)) {
                                tl8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        amd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
