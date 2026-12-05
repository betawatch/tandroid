// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d50 {
    public final AudioTrack a;
    public final ng9 b;
    public final Handler c;
    public b50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, b50] */
    public d50(AudioTrack audioTrack, ng9 ng9Var) {
        this.a = audioTrack;
        this.b = ng9Var;
        Handler q = wjc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: b50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final d50 d50Var = d50.this;
                if (d50Var.d == null) {
                    return;
                }
                pe0.a().execute(new Runnable() { // from class: c50
                    @Override // java.lang.Runnable
                    public final void run() {
                        d50.this.a(audioRouting);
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
            this.c.post(new x30(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        b50 b50Var = this.d;
        b50Var.getClass();
        this.a.removeOnRoutingChangedListener(b50Var);
        this.d = null;
    }
}
