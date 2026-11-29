// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class krc extends VolumeProvider {
    public final /* synthetic */ tz3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krc(tz3 tz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = tz3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        tz3 tz3Var = this.a;
        ((t15) ((wn3) tz3Var.f).d).a.post(new r15(tz3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        tz3 tz3Var = this.a;
        ((t15) ((wn3) tz3Var.f).d).a.post(new r15(tz3Var, i, (byte) 0));
    }
}
