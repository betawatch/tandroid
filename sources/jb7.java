// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class jb7 implements rb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jb7(sb7 sb7Var, Object obj, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = obj;
    }

    @Override // rb7
    public final void a(z97 z97Var) {
        byte b = this.a;
        Object obj = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                ab7 ab7Var = sb7Var.j;
                ab7Var.t();
                ((mr2) obj).e(ab7Var.t);
                break;
            default:
                String str = ((t57) obj).a;
                if (TextUtils.isEmpty(str)) {
                    rmf.g("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    ab7 ab7Var2 = sb7Var.j;
                    ab7Var2.t();
                    kx8 kx8Var = ab7Var2.t;
                    if (kx8Var.m0(17)) {
                        awd y0 = kx8Var.y0();
                        zvd zvdVar = new zvd();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, zvdVar, 0L).b.a, str)) {
                                kx8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        rmf.g("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
