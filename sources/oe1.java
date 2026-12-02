// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
