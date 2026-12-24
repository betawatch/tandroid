// default package

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class s32 extends m9d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ ai9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s32(qz0 qz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = qz0Var;
    }

    @Override // m9d
    public final void a(int i, Object obj) {
        byte b = this.x;
        ai9 ai9Var = this.y;
        switch (b) {
            case 0:
                dw2 dw2Var = ((t32) ((qz0) ai9Var).f).O;
                if (dw2Var != null) {
                    dw2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((mad) ai9Var).d.G0(this, obj, i);
                break;
            default:
                ((nad) ai9Var).F.presentFragment(new k3c(obj, null, true));
                break;
        }
    }

    @Override // m9d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((mad) this.y).d.H0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s32(ai9 ai9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = ai9Var;
    }
}
