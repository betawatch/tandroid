// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m32 extends jyc {
    public final /* synthetic */ byte x;
    public final /* synthetic */ t99 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(lz0 lz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = lz0Var;
    }

    @Override // jyc
    public final void a(int i, Object obj) {
        byte b = this.x;
        t99 t99Var = this.y;
        switch (b) {
            case 0:
                uu2 uu2Var = ((n32) ((lz0) t99Var).f).y;
                if (uu2Var != null) {
                    uu2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((gzc) t99Var).d.F0(this, obj, i);
                break;
            default:
                ((izc) t99Var).F.presentFragment(new stb(obj, null, true));
                break;
        }
    }

    @Override // jyc
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((gzc) this.y).d.G0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m32(t99 t99Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = t99Var;
    }
}
