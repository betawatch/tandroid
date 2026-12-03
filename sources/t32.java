// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t32 extends p1d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ kc9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(jz0 jz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = jz0Var;
    }

    @Override // p1d
    public final void a(int i, Object obj) {
        byte b = this.x;
        kc9 kc9Var = this.y;
        switch (b) {
            case 0:
                lv2 lv2Var = ((u32) ((jz0) kc9Var).f).O;
                if (lv2Var != null) {
                    lv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((p2d) kc9Var).d.F0(this, obj, i);
                break;
            default:
                ((r2d) kc9Var).F.presentFragment(new mwb(obj, null, true));
                break;
        }
    }

    @Override // p1d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((p2d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t32(kc9 kc9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = kc9Var;
    }
}
