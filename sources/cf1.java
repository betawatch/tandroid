// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class cf1 extends ui9 {
    @Override // ui9
    public final void b(MediaError mediaError) {
        cg4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ui9
    public final void g() {
        cg4.b("onStatusUpdated");
        gp.E();
    }
}
