// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class qd1 extends jd9 {
    @Override // jd9
    public final void b(MediaError mediaError) {
        ed4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // jd9
    public final void g() {
        ed4.b("onStatusUpdated");
        go.E();
    }
}
