// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class sbd extends VolumeProvider {
    public final /* synthetic */ r54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sbd(r54 r54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = r54Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        r54 r54Var = this.a;
        ((vb5) ((b73) r54Var.f).d).a.post(new tb5(r54Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        r54 r54Var = this.a;
        ((vb5) ((b73) r54Var.f).d).a.post(new tb5(r54Var, i, (byte) 0));
    }
}
