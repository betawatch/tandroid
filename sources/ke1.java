// default package

import com.google.android.gms.cast.MediaError;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ke1 extends oa9 {
    @Override // oa9
    public final void b(MediaError mediaError) {
        xc4.d("Chromecast Media Error: " + mediaError);
    }

    @Override // oa9
    public final void g() {
        xc4.b("onStatusUpdated");
        up.G();
    }
}
