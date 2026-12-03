// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class pe1 extends ef9 {
    @Override // ef9
    public final void b(MediaError mediaError) {
        ve4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ef9
    public final void g() {
        ve4.b("onStatusUpdated");
        to.E();
    }
}
