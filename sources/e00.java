// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class e00 extends AudioDeviceCallback {
    public final /* synthetic */ g00 a;

    public e00(g00 g00Var) {
        this.a = g00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        g00 g00Var = this.a;
        if (jhc.l(audioDeviceInfoArr, (AudioDeviceInfo) g00Var.s)) {
            g00Var.s = null;
        }
        g00Var.o();
    }
}
