// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class s00 extends AudioDeviceCallback {
    public final /* synthetic */ u00 a;

    public s00(u00 u00Var) {
        this.a = u00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.m();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        u00 u00Var = this.a;
        if (ifc.l(audioDeviceInfoArr, (AudioDeviceInfo) u00Var.s)) {
            u00Var.s = null;
        }
        u00Var.m();
    }
}
