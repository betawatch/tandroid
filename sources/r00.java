// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        if (gic.l(audioDeviceInfoArr, (AudioDeviceInfo) t00Var.s)) {
            t00Var.s = null;
        }
        t00Var.o();
    }
}
