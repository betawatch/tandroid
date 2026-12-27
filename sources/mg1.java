// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class mg1 extends fq9 {
    @Override // fq9
    public final void b(MediaError mediaError) {
        lk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // fq9
    public final void g() {
        lk4.b("onStatusUpdated");
        fq.E();
    }
}
