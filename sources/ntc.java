// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ntc extends VolumeProvider {
    public final /* synthetic */ xz3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ntc(xz3 xz3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = xz3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        xz3 xz3Var = this.a;
        ((q25) ((vn3) xz3Var.f).d).a.post(new o25(xz3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        xz3 xz3Var = this.a;
        ((q25) ((vn3) xz3Var.f).d).a.post(new o25(xz3Var, i, (byte) 0));
    }
}
