// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class q52 extends j2f {
    public final /* synthetic */ byte x;
    public final /* synthetic */ no9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q52(c11 c11Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = c11Var;
    }

    @Override // j2f
    public final void a(int i, Object obj) {
        byte b = this.x;
        no9 no9Var = this.y;
        switch (b) {
            case 0:
                gy2 gy2Var = ((r52) ((c11) no9Var).f).R;
                if (gy2Var != null) {
                    gy2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((i3f) no9Var).d.N0(this, obj, i);
                break;
            default:
                ((j3f) no9Var).I.presentFragment(new jud(obj, null, true));
                break;
        }
    }

    @Override // j2f
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((i3f) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q52(no9 no9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = no9Var;
    }
}
