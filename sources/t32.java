// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class t32 extends q1d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ lc9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(jz0 jz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = jz0Var;
    }

    @Override // q1d
    public final void a(int i, Object obj) {
        byte b = this.x;
        lc9 lc9Var = this.y;
        switch (b) {
            case 0:
                lv2 lv2Var = ((u32) ((jz0) lc9Var).f).O;
                if (lv2Var != null) {
                    lv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((q2d) lc9Var).d.F0(this, obj, i);
                break;
            default:
                ((s2d) lc9Var).F.presentFragment(new nwb(obj, null, true));
                break;
        }
    }

    @Override // q1d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((q2d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t32(lc9 lc9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = lc9Var;
    }
}
