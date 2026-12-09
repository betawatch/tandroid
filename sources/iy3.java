// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iy3 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz3 b;

    public /* synthetic */ iy3(mz3 mz3Var, byte b) {
        this.a = b;
        this.b = mz3Var;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        mz3 mz3Var = this.b;
        Integer num = (Integer) obj;
        switch (b) {
            case 0:
                my0 my0Var = mz3Var.c;
                boolean z = mz3Var.q1;
                boolean z2 = mz3Var.d;
                if (z != z2) {
                    mz3Var.q1 = z2;
                    my0Var.clearAnimation();
                    float f = 0.0f;
                    if (mz3Var.d) {
                        int i = bm.q.y;
                        int i2 = mz3Var.e;
                        f = Math.min(0.0f, Math.max(((i - i2) * 0.3f) - mz3Var.t1, (-i2) / 3.0f));
                    }
                    my0Var.animate().translationY(f).setDuration(250L).setInterpolator(kb.w).start();
                    break;
                }
                break;
            case 1:
                ts1 ts1Var = mz3Var.l1;
                if (!ts1Var.q() && ts1Var.getCurrentPosition() != num.intValue()) {
                    ts1Var.E(num.intValue());
                    lz3 lz3Var = mz3Var.m1;
                    lz3Var.G = num.intValue();
                    lz3Var.invalidate();
                    break;
                }
                break;
            default:
                int intValue = num.intValue();
                int i3 = mz3.y1;
                mz3Var.C0(intValue);
                break;
        }
    }
}
