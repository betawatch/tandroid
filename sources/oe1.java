// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class oe1 extends df9 {
    @Override // df9
    public final void b(MediaError mediaError) {
        ue4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // df9
    public final void g() {
        ue4.b("onStatusUpdated");
        so.E();
    }
}
