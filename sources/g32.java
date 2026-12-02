// default package

import android.content.Context;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g32 extends v0d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ tb9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g32(xy0 xy0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = xy0Var;
    }

    @Override // v0d
    public final void a(int i, Object obj) {
        byte b = this.x;
        tb9 tb9Var = this.y;
        switch (b) {
            case 0:
                su2 su2Var = ((h32) ((xy0) tb9Var).f).O;
                if (su2Var != null) {
                    su2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((r1d) tb9Var).d.F0(this, obj, i);
                break;
            default:
                ((t1d) tb9Var).F.presentFragment(new uvb(obj, null, true));
                break;
        }
    }

    @Override // v0d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((r1d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g32(tb9 tb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = tb9Var;
    }
}
