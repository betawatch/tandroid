// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ng1 extends er9 {
    @Override // er9
    public final void b(MediaError mediaError) {
        mk4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // er9
    public final void g() {
        mk4.b("onStatusUpdated");
        fq.E();
    }
}
