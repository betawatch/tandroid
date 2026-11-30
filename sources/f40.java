// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class f40 {
    public final AudioTrack a;
    public final wj6 b;
    public final Handler c;
    public d40 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, d40] */
    public f40(AudioTrack audioTrack, wj6 wj6Var) {
        this.a = audioTrack;
        this.b = wj6Var;
        Handler q = xec.q(null);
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
