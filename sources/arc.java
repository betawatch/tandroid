// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class arc extends VolumeProvider {
    public final /* synthetic */ xy3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public arc(xy3 xy3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = xy3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        xy3 xy3Var = this.a;
        ((x05) ((zm3) xy3Var.f).d).a.post(new v05(xy3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        xy3 xy3Var = this.a;
        ((x05) ((zm3) xy3Var.f).d).a.post(new v05(xy3Var, i, (byte) 0));
    }
}
