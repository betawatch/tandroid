// default package

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class l10 extends AudioDeviceCallback {
    public final /* synthetic */ n10 a;

    public l10(n10 n10Var) {
        this.a = n10Var;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.a.q();
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        n10 n10Var = this.a;
        if (ojf.m(audioDeviceInfoArr, (AudioDeviceInfo) n10Var.s)) {
            n10Var.s = null;
        }
        n10Var.q();
    }
}
