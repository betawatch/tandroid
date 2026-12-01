// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ptc extends VolumeProvider {
    public final /* synthetic */ wz3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptc(wz3 wz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = wz3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        wz3 wz3Var = this.a;
        ((p25) ((un3) wz3Var.f).d).a.post(new n25(wz3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        wz3 wz3Var = this.a;
        ((p25) ((un3) wz3Var.f).d).a.post(new n25(wz3Var, i, (byte) 0));
    }
}
