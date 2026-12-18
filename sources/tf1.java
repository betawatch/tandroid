// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class tf1 extends sp9 {
    @Override // sp9
    public final void b(MediaError mediaError) {
        pj4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // sp9
    public final void g() {
        pj4.b("onStatusUpdated");
        hp.E();
    }
}
