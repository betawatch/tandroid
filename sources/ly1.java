// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ ysa a;
    public final /* synthetic */ tea b;

    public ly1(ysa ysaVar, tea teaVar) {
        this.a = ysaVar;
        this.b = teaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        ysa ysaVar = this.a;
        ysaVar.post(new no1(this, ysaVar, this.b, (byte) 10));
    }
}
