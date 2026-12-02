// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
