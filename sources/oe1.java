// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class oe1 extends ef9 {
    @Override // ef9
    public final void b(MediaError mediaError) {
        ve4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ef9
    public final void g() {
        ve4.b("onStatusUpdated");
        so.E();
    }
}
