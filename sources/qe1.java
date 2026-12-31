// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class qe1 extends he9 {
    @Override // he9
    public final void b(MediaError mediaError) {
        qe4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // he9
    public final void g() {
        qe4.b("onStatusUpdated");
        up.G();
    }
}
