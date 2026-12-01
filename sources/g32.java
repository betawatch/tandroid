// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class g32 extends u0d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ sb9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g32(xy0 xy0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = xy0Var;
    }

    @Override // u0d
    public final void a(int i, Object obj) {
        byte b = this.x;
        sb9 sb9Var = this.y;
        switch (b) {
            case 0:
                su2 su2Var = ((h32) ((xy0) sb9Var).f).O;
                if (su2Var != null) {
                    su2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((q1d) sb9Var).d.E0(this, obj, i);
                break;
            default:
                ((s1d) sb9Var).F.presentFragment(new svb(obj, null, true));
                break;
        }
    }

    @Override // u0d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((q1d) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g32(sb9 sb9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = sb9Var;
    }
}
