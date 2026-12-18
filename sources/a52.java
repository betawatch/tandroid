// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class a52 extends ngd {
    public final /* synthetic */ byte x;
    public final /* synthetic */ an9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a52(i01 i01Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = i01Var;
    }

    @Override // ngd
    public final void a(int i, Object obj) {
        byte b = this.x;
        an9 an9Var = this.y;
        switch (b) {
            case 0:
                lx2 lx2Var = ((b52) ((i01) an9Var).f).R;
                if (lx2Var != null) {
                    lx2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((nhd) an9Var).d.N0(this, obj, i);
                break;
            default:
                ((ohd) an9Var).I.presentFragment(new f9c(obj, null, true));
                break;
        }
    }

    @Override // ngd
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((nhd) this.y).d.O0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a52(an9 an9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = an9Var;
    }
}
