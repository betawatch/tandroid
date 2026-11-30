// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class f40 {
    public final AudioTrack a;
    public final al6 b;
    public final Handler c;
    public d40 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, d40] */
    public f40(AudioTrack audioTrack, al6 al6Var) {
        this.a = audioTrack;
        this.b = al6Var;
        Handler q = egc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: d40
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final f40 f40Var = f40.this;
                if (f40Var.d == null) {
                    return;
                }
                rd0.a().execute(new Runnable() { // from class: e40
                    @Override // java.lang.Runnable
                    public final void run() {
                        f40.this.a(audioRouting);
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
            this.c.post(new z20(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        d40 d40Var = this.d;
        d40Var.getClass();
        this.a.removeOnRoutingChangedListener(d40Var);
        this.d = null;
    }
}
