// default package

import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class uc3 implements rt3 {
    public final pt3 a;
    public mt3 b;
    public boolean c;
    public final /* synthetic */ vc3 d;

    public uc3(vc3 vc3Var, pt3 pt3Var) {
        this.d = vc3Var;
        this.a = pt3Var;
    }

    @Override // rt3
    public final void release() {
        Handler handler = this.d.K;
        handler.getClass();
        wjc.X(handler, new be2(this, (byte) 28));
    }
}
