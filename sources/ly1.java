// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ly1 implements ViewTreeObserver.OnDrawListener {
    public final /* synthetic */ mra a;
    public final /* synthetic */ mda b;

    public ly1(mra mraVar, mda mdaVar) {
        this.a = mraVar;
        this.b = mdaVar;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        mra mraVar = this.a;
        mraVar.post(new po1(this, mraVar, this.b, (byte) 10));
    }
}
