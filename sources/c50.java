// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c50 {
    public final AudioTrack a;
    public final hf9 b;
    public final Handler c;
    public a50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [a50, android.media.AudioRouting$OnRoutingChangedListener] */
    public c50(AudioTrack audioTrack, hf9 hf9Var) {
        this.a = audioTrack;
        this.b = hf9Var;
        Handler q = gic.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: a50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final c50 c50Var = c50.this;
                if (c50Var.d == null) {
                    return;
                }
                oe0.a().execute(new Runnable() { // from class: b50
                    @Override // java.lang.Runnable
                    public final void run() {
                        c50.this.a(audioRouting);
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
            this.c.post(new w30(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        a50 a50Var = this.d;
        a50Var.getClass();
        this.a.removeOnRoutingChangedListener(a50Var);
        this.d = null;
    }
}
