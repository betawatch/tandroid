// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
