// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class r57 implements y57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z57 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r57(z57 z57Var, Object obj, byte b) {
        this.a = b;
        this.b = z57Var;
        this.c = obj;
    }

    @Override // y57
    public final void a(g47 g47Var) {
        byte b = this.a;
        Object obj = this.c;
        z57 z57Var = this.b;
        switch (b) {
            case 0:
                i57 i57Var = z57Var.j;
                i57Var.t();
                ((lp2) obj).e(i57Var.t);
                break;
            default:
                String str = ((xz6) obj).a;
                if (TextUtils.isEmpty(str)) {
                    rtd.f("MediaSessionLegacyStub", "onRemoveQueueItem(): Media ID shouldn't be null");
                    break;
                } else {
                    i57 i57Var2 = z57Var.j;
                    i57Var2.t();
                    br8 br8Var = i57Var2.t;
                    if (br8Var.m0(17)) {
                        y4c y0 = br8Var.y0();
                        x4c x4cVar = new x4c();
                        for (int i = 0; i < y0.o(); i++) {
                            if (TextUtils.equals(y0.m(i, x4cVar, 0L).b.a, str)) {
                                br8Var.O(i);
                                break;
                            }
                        }
                        break;
                    } else {
                        rtd.f("MediaSessionLegacyStub", "Can't remove item by ID without COMMAND_GET_TIMELINE being available");
                        break;
                    }
                }
        }
    }
}
