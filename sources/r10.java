// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        if (lbf.m(audioDeviceInfoArr, (AudioDeviceInfo) t10Var.s)) {
            t10Var.s = null;
        }
        t10Var.q();
    }
}
