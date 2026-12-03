// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class pe1 extends ef9 {
    @Override // ef9
    public final void b(MediaError mediaError) {
        ve4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ef9
    public final void g() {
        ve4.b("onStatusUpdated");
        to.E();
    }
}
