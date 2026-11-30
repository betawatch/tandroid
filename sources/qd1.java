// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qd1 extends cc9 {
    @Override // cc9
    public final void b(MediaError mediaError) {
        yc4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // cc9
    public final void g() {
        yc4.b("onStatusUpdated");
        fo.E();
    }
}
