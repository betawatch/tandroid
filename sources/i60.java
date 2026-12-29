// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class i60 {
    public final AudioTrack a;
    public final oag b;
    public final Handler c;
    public g60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, g60] */
    public i60(AudioTrack audioTrack, oag oagVar) {
        this.a = audioTrack;
        this.b = oagVar;
        Handler r = lbf.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: g60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final i60 i60Var = i60.this;
                if (i60Var.d == null) {
                    return;
                }
                pf0.a().execute(new Runnable() { // from class: h60
                    @Override // java.lang.Runnable
                    public final void run() {
                        i60.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, r);
    }

    public final /* synthetic */ void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new j20(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        g60 g60Var = this.d;
        g60Var.getClass();
        this.a.removeOnRoutingChangedListener(g60Var);
        this.d = null;
    }
}
