// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ff1 extends rj9 {
    @Override // rj9
    public final void b(MediaError mediaError) {
        ug4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // rj9
    public final void g() {
        ug4.b("onStatusUpdated");
        sp.E();
    }
}
