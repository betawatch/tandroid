// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ce1 extends ne9 {
    @Override // ne9
    public final void b(MediaError mediaError) {
        ae4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ne9
    public final void g() {
        ae4.b("onStatusUpdated");
        fo.E();
    }
}
