// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
