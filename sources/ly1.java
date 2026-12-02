// default package

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
