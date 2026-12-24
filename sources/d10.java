// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class d10 extends AudioDeviceCallback {
    public final /* synthetic */ f10 a;

    public d10(f10 f10Var) {
        this.a = f10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        f10 f10Var = this.a;
        if (spc.l(audioDeviceInfoArr, (AudioDeviceInfo) f10Var.s)) {
            f10Var.s = null;
        }
        f10Var.o();
    }
}
