// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f50 {
    public final AudioTrack a;
    public final rk6 b;
    public final Handler c;
    public d50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, d50] */
    public f50(AudioTrack audioTrack, rk6 rk6Var) {
        this.a = audioTrack;
        this.b = rk6Var;
        Handler q = ifc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: d50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final f50 f50Var = f50.this;
                if (f50Var.d == null) {
                    return;
                }
                re0.a().execute(new Runnable() { // from class: e50
                    @Override // java.lang.Runnable
                    public final void run() {
                        f50.this.a(audioRouting);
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
            this.c.post(new x30(this, routedDevice, (byte) 4));
        }
    }

    public final void b() {
        d50 d50Var = this.d;
        d50Var.getClass();
        this.a.removeOnRoutingChangedListener(d50Var);
        this.d = null;
    }
}
