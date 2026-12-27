// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p52 extends u0f {
    public final /* synthetic */ byte x;
    public final /* synthetic */ on9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p52(c11 c11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = c11Var;
    }

    @Override // u0f
    public final void a(int i, Object obj) {
        byte b = this.x;
        on9 on9Var = this.y;
        switch (b) {
            case 0:
                fy2 fy2Var = ((q52) ((c11) on9Var).f).R;
                if (fy2Var != null) {
                    fy2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((t1f) on9Var).d.N0(this, obj, i);
                break;
            default:
                ((u1f) on9Var).I.presentFragment(new atd(obj, null, true));
                break;
        }
    }

    @Override // u0f
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((t1f) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p52(on9 on9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = on9Var;
    }
}
