// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rb7 implements zb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ac7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rb7(ac7 ac7Var, Object obj, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = obj;
    }

    @Override // zb7
    public final void a(ha7 ha7Var) {
        byte b = this.a;
        Object obj = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ib7 ib7Var = ac7Var.j;
                ib7Var.t();
                ((ur2) obj).e(ib7Var.t);
                break;
            default:
                String str = ((a67) obj).a;
                if (TextUtils.isEmpty(str)) {
                    j3e.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    ib7 ib7Var2 = ac7Var.j;
                    ib7Var2.t();
                    px8 px8Var = ib7Var2.t;
                    if (px8Var.m0(17)) {
                        wcc y0 = px8Var.y0();
                        vcc vccVar = new vcc();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, vccVar, 0L).b.a, str)) {
                                px8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        j3e.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
