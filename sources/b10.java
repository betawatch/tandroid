// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class b10 extends AudioDeviceCallback {
    public final /* synthetic */ d10 a;

    public b10(d10 d10Var) {
        this.a = d10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        d10 d10Var = this.a;
        if (nkc.l(audioDeviceInfoArr, (AudioDeviceInfo) d10Var.s)) {
            d10Var.s = null;
        }
        d10Var.o();
    }
}
