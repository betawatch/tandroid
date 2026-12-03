// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class r00 extends AudioDeviceCallback {
    public final /* synthetic */ t00 a;

    public r00(t00 t00Var) {
        this.a = t00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        t00 t00Var = this.a;
        if (hic.l(audioDeviceInfoArr, (AudioDeviceInfo) t00Var.s)) {
            t00Var.s = null;
        }
        t00Var.o();
    }
}
