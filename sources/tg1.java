// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class tg1 extends kr9 {
    @Override // kr9
    public final void b(MediaError mediaError) {
        tk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // kr9
    public final void g() {
        tk4.b("onStatusUpdated");
        hq.E();
    }
}
