// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q22 extends rzc {
    public final /* synthetic */ byte x;
    public final /* synthetic */ qa9 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q22(my0 my0Var, Context context) {
        super(context, 1);
        this.x = (byte) 0;
        this.y = my0Var;
    }

    @Override // rzc
    public final void a(int i, Object obj) {
        byte b = this.x;
        qa9 qa9Var = this.y;
        switch (b) {
            case 0:
                yt2 yt2Var = ((r22) ((my0) qa9Var).f).y;
                if (yt2Var != null) {
                    yt2Var.accept(obj);
                    break;
                }
                break;
            case 1:
                ((n0d) qa9Var).d.E0(this, obj, i);
                break;
            default:
                ((p0d) qa9Var).F.presentFragment(new nub(obj, null, true));
                break;
        }
    }

    @Override // rzc
    public final boolean b(Object obj, int i) {
        switch (this.x) {
            case 1:
                return ((n0d) this.y).d.F0(this, obj, i);
            default:
                return super.b(obj, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q22(qa9 qa9Var, Context context, byte b) {
        super(context, 5);
        this.x = b;
        this.y = qa9Var;
    }
}
