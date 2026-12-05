// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t32 extends g3d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ sd9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t32(kz0 kz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = kz0Var;
    }

    @Override // g3d
    public final void a(int i, Object obj) {
        byte b = this.x;
        sd9 sd9Var = this.y;
        switch (b) {
            case 0:
                lv2 lv2Var = ((u32) ((kz0) sd9Var).f).O;
                if (lv2Var != null) {
                    lv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((f4d) sd9Var).d.F0(this, obj, i);
                break;
            default:
                ((h4d) sd9Var).F.presentFragment(new cyb(obj, null, true));
                break;
        }
    }

    @Override // g3d
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((f4d) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t32(sd9 sd9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = sd9Var;
    }
}
