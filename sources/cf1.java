// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cf1 extends qi9 {
    @Override // qi9
    public final void b(MediaError mediaError) {
        zf4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // qi9
    public final void g() {
        zf4.b("onStatusUpdated");
        gp.E();
    }
}
