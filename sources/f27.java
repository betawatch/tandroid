// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class f27 implements n27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o27 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f27(o27 o27Var, Object obj, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = obj;
    }

    @Override // n27
    public final void a(u07 u07Var) {
        byte b = this.a;
        Object obj = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                w17 w17Var = o27Var.j;
                w17Var.t();
                ((so2) obj).e(w17Var.t);
                break;
            default:
                String str = ((lw6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    amd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    w17 w17Var2 = o27Var.j;
                    w17Var2.t();
                    ul8 ul8Var = w17Var2.t;
                    if (ul8Var.m0(17)) {
                        wxb y0 = ul8Var.y0();
                        vxb vxbVar = new vxb();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, vxbVar, 0L).b.a, str)) {
                                ul8Var.O(i);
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
