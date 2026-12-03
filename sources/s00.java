// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
