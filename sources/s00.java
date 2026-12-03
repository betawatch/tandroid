// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class s00 extends AudioDeviceCallback {
    public final /* synthetic */ u00 a;

    public s00(u00 u00Var) {
        this.a = u00Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.o();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        u00 u00Var = this.a;
        if (hic.l(audioDeviceInfoArr, (AudioDeviceInfo) u00Var.s)) {
            u00Var.s = null;
        }
        u00Var.o();
    }
}
