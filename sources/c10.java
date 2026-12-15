// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        if (smc.l(audioDeviceInfoArr, (AudioDeviceInfo) e10Var.s)) {
            e10Var.s = null;
        }
        e10Var.o();
    }
}
