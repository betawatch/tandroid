// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        if (gmc.l(audioDeviceInfoArr, (AudioDeviceInfo) e10Var.s)) {
            e10Var.s = null;
        }
        e10Var.o();
    }
}
