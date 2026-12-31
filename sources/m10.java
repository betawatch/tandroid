// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class m10 extends AudioDeviceCallback {
    public final /* synthetic */ o10 a;

    public m10(o10 o10Var) {
        this.a = o10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        o10 o10Var = this.a;
        if (pjf.m(audioDeviceInfoArr, (AudioDeviceInfo) o10Var.s)) {
            o10Var.s = null;
        }
        o10Var.q();
    }
}
