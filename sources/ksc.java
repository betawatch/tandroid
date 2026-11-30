// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ksc extends VolumeProvider {
    public final /* synthetic */ az3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ksc(az3 az3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = az3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        az3 az3Var = this.a;
        ((s15) ((cn3) az3Var.f).d).a.post(new q15(az3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        az3 az3Var = this.a;
        ((s15) ((cn3) az3Var.f).d).a.post(new q15(az3Var, i, (byte) 0));
    }
}
