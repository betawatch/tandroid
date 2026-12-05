// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pe1 extends jg9 {
    @Override // jg9
    public final void b(MediaError mediaError) {
        ef4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // jg9
    public final void g() {
        ef4.b("onStatusUpdated");
        to.E();
    }
}
