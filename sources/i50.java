// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i50 {
    public final AudioTrack a;
    public final in6 b;
    public final Handler c;
    public g50 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.media.AudioRouting$OnRoutingChangedListener, g50] */
    public i50(AudioTrack audioTrack, in6 in6Var) {
        this.a = audioTrack;
        this.b = in6Var;
        Handler q = dkc.q(null);
        this.c = q;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: g50
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final i50 i50Var = i50.this;
                if (i50Var.d == null) {
                    return;
                }
                ue0.a().execute(new Runnable() { // from class: h50
                    @Override // java.lang.Runnable
                    public final void run() {
                        i50.this.a(audioRouting);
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
            this.c.post(new c40(this, routedDevice, (byte) 3));
        }
    }

    public final void b() {
        g50 g50Var = this.d;
        g50Var.getClass();
        this.a.removeOnRoutingChangedListener(g50Var);
        this.d = null;
    }
}
