// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class cf1 extends wi9 {
    @Override // wi9
    public final void b(MediaError mediaError) {
        cg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // wi9
    public final void g() {
        cg4.b("onStatusUpdated");
        gp.E();
    }
}
