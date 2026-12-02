// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ce1 extends oe9 {
    @Override // oe9
    public final void b(MediaError mediaError) {
        zd4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // oe9
    public final void g() {
        zd4.b("onStatusUpdated");
        fo.E();
    }
}
