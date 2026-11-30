// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class q22 extends zxc {
    public final /* synthetic */ byte x;
    public final /* synthetic */ k99 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q22(my0 my0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = my0Var;
    }

    @Override // zxc
    public final void a(int i, Object obj) {
        byte b = this.x;
        k99 k99Var = this.y;
        switch (b) {
            case 0:
                yt2 yt2Var = ((r22) ((my0) k99Var).f).y;
                if (yt2Var != null) {
                    yt2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((wyc) k99Var).d.E0(this, obj, i);
                break;
            default:
                ((yyc) k99Var).F.presentFragment(new ftb(obj, null, true));
                break;
        }
    }

    @Override // zxc
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((wyc) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q22(k99 k99Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = k99Var;
    }
}
