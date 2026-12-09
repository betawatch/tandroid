// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c42 extends i4d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ gf9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(uz0 uz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = uz0Var;
    }

    @Override // i4d
    public final void a(int i, Object obj) {
        byte b = this.x;
        gf9 gf9Var = this.y;
        switch (b) {
            case 0:
                vv2 vv2Var = ((d42) ((uz0) gf9Var).f).O;
                if (vv2Var != null) {
                    vv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((i5d) gf9Var).d.F0(this, obj, i);
                break;
            default:
                ((j5d) gf9Var).F.presentFragment(new dzb(obj, null, true));
                break;
        }
    }

    @Override // i4d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((i5d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c42(gf9 gf9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = gf9Var;
    }
}
