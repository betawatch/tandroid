// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class rg1 extends kq9 {
    @Override // kq9
    public final void b(MediaError mediaError) {
        rk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // kq9
    public final void g() {
        rk4.b("onStatusUpdated");
        hq.E();
    }
}
