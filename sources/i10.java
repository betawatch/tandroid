// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class i10 extends AudioDeviceCallback {
    public final /* synthetic */ k10 a;

    public i10(k10 k10Var) {
        this.a = k10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        k10 k10Var = this.a;
        if (ovc.m(audioDeviceInfoArr, (AudioDeviceInfo) k10Var.s)) {
            k10Var.s = null;
        }
        k10Var.o();
    }
}
