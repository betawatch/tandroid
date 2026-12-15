// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class o50 {
    public final AudioTrack a;
    public final yi9 b;
    public final Handler c;
    public m50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, m50] */
    public o50(AudioTrack audioTrack, yi9 yi9Var) {
        this.a = audioTrack;
        this.b = yi9Var;
        Handler q = pmc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: m50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final o50 o50Var = o50.this;
                if (o50Var.d == null) {
                    return;
                }
                af0.a().execute(new Runnable() { // from class: n50
                    @Override // java.lang.Runnable
                    public final void run() {
                        o50.this.a(audioRouting);
                    }
                });
            }
        };
        this.d = r0;
        audioTrack.addOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) r0, q);
    }

    public final /* synthetic */ void a(AudioRouting audioRouting) {
        AudioDeviceInfo routedDevice = audioRouting.getRoutedDevice();
        if (routedDevice != null) {
            this.c.post(new d40(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        m50 m50Var = this.d;
        m50Var.getClass();
        this.a.removeOnRoutingChangedListener(m50Var);
        this.d = null;
    }
}
