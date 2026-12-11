// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class n50 {
    public final AudioTrack a;
    public final no6 b;
    public final Handler c;
    public l50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, l50] */
    public n50(AudioTrack audioTrack, no6 no6Var) {
        this.a = audioTrack;
        this.b = no6Var;
        Handler q = nkc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: l50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final n50 n50Var = n50.this;
                if (n50Var.d == null) {
                    return;
                }
                ze0.a().execute(new Runnable() { // from class: m50
                    @Override // java.lang.Runnable
                    public final void run() {
                        n50.this.a(audioRouting);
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
        l50 l50Var = this.d;
        l50Var.getClass();
        this.a.removeOnRoutingChangedListener(l50Var);
        this.d = null;
    }
}
