// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class u32 extends q1d {
    public final /* synthetic */ byte x;
    public final /* synthetic */ lc9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u32(kz0 kz0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = kz0Var;
    }

    @Override // q1d
    public final void a(int i, Object obj) {
        byte b = this.x;
        lc9 lc9Var = this.y;
        switch (b) {
            case 0:
                mv2 mv2Var = ((v32) ((kz0) lc9Var).f).O;
                if (mv2Var != null) {
                    mv2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((q2d) lc9Var).d.F0(this, obj, i);
                break;
            default:
                ((s2d) lc9Var).F.presentFragment(new mwb(obj, null, true));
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
    public /* synthetic */ u32(lc9 lc9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = lc9Var;
    }
}
