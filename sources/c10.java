// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class c10 extends AudioDeviceCallback {
    public final /* synthetic */ e10 a;

    public c10(e10 e10Var) {
        this.a = e10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        e10 e10Var = this.a;
        if (wkc.l(audioDeviceInfoArr, (AudioDeviceInfo) e10Var.s)) {
            e10Var.s = null;
        }
        e10Var.o();
    }
}
