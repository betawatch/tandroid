// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cf1 extends ti9 {
    @Override // ti9
    public final void b(MediaError mediaError) {
        bg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ti9
    public final void g() {
        bg4.b("onStatusUpdated");
        gp.E();
    }
}
