// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ce1 extends oe9 {
    @Override // oe9
    public final void b(MediaError mediaError) {
        zd4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // oe9
    public final void g() {
        zd4.b("onStatusUpdated");
        fo.E();
    }
}
