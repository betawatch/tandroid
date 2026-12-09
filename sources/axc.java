// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class axc extends VolumeProvider {
    public final /* synthetic */ b14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public axc(b14 b14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = b14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        b14 b14Var = this.a;
        ((e55) ((xo3) b14Var.f).d).a.post(new c55(b14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        b14 b14Var = this.a;
        ((e55) ((xo3) b14Var.f).d).a.post(new c55(b14Var, i, (byte) 0));
    }
}
