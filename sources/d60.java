// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class d60 {
    public final AudioTrack a;
    public final dig b;
    public final Handler c;
    public b60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, b60] */
    public d60(AudioTrack audioTrack, dig digVar) {
        this.a = audioTrack;
        this.b = digVar;
        Handler r = pjf.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: b60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final d60 d60Var = d60.this;
                if (d60Var.d == null) {
                    return;
                }
                jf0.a().execute(new Runnable() { // from class: c60
                    @Override // java.lang.Runnable
                    public final void run() {
                        d60.this.a(audioRouting);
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
            this.c.post(new e20(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        b60 b60Var = this.d;
        b60Var.getClass();
        this.a.removeOnRoutingChangedListener(b60Var);
        this.d = null;
    }
}
