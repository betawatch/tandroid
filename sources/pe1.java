// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pe1 extends mc9 {
    @Override // mc9
    public final void b(MediaError mediaError) {
        fd4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // mc9
    public final void g() {
        fd4.b("onStatusUpdated");
        gp.E();
    }
}
