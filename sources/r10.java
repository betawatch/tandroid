// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r10 extends AudioDeviceCallback {
    public final /* synthetic */ t10 a;

    public r10(t10 t10Var) {
        this.a = t10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        t10 t10Var = this.a;
        if (t7f.m(audioDeviceInfoArr, (AudioDeviceInfo) t10Var.s)) {
            t10Var.s = null;
        }
        t10Var.q();
    }
}
