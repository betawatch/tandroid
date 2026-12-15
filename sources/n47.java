// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class n47 implements u47 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ n47(v47 v47Var, Object obj, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = obj;
    }

    @Override // u47
    public final void a(b37 b37Var) {
        byte b = this.a;
        Object obj = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                e47 e47Var = v47Var.j;
                e47Var.t();
                ((np2) obj).e(e47Var.t);
                break;
            default:
                String str = ((ty6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    lqd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    e47 e47Var2 = v47Var.j;
                    e47Var2.t();
                    jp8 jp8Var = e47Var2.t;
                    if (jp8Var.m0(17)) {
                        j2c y0 = jp8Var.y0();
                        i2c i2cVar = new i2c();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, i2cVar, 0L).b.a, str)) {
                                jp8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        lqd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
