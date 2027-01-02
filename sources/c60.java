// default package

import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class c60 {
    public final AudioTrack a;
    public final yhg b;
    public final Handler c;
    public a60 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [a60, android.media.AudioRouting$OnRoutingChangedListener] */
    public c60(AudioTrack audioTrack, yhg yhgVar) {
        this.a = audioTrack;
        this.b = yhgVar;
        Handler r = ojf.r(null);
        this.c = r;
        ?? r0 = new AudioRouting.OnRoutingChangedListener() { // from class: a60
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(final AudioRouting audioRouting) {
                final c60 c60Var = c60.this;
                if (c60Var.d == null) {
                    return;
                }
                if0.a().execute(new Runnable() { // from class: b60
                    @Override // java.lang.Runnable
                    public final void run() {
                        c60.this.a(audioRouting);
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
            this.c.post(new d20(this, routedDevice, (byte) 5));
        }
    }

    public final void b() {
        a60 a60Var = this.d;
        a60Var.getClass();
        this.a.removeOnRoutingChangedListener(a60Var);
        this.d = null;
    }
}
