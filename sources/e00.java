// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class e00 extends AudioDeviceCallback {
    public final /* synthetic */ g00 a;

    public e00(g00 g00Var) {
        this.a = g00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        g00 g00Var = this.a;
        if (mhc.l(audioDeviceInfoArr, (AudioDeviceInfo) g00Var.s)) {
            g00Var.s = null;
        }
        g00Var.o();
    }
}
