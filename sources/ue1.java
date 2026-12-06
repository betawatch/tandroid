// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ue1 extends ug9 {
    @Override // ug9
    public final void b(MediaError mediaError) {
        if4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // ug9
    public final void g() {
        if4.b("onStatusUpdated");
        yo.E();
    }
}
