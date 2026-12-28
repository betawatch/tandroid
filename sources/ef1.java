// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ef1 extends zh9 {
    @Override // zh9
    public final void b(MediaError mediaError) {
        tg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // zh9
    public final void g() {
        tg4.b("onStatusUpdated");
        sp.E();
    }
}
