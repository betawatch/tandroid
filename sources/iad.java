// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class iad extends VolumeProvider {
    public final /* synthetic */ p54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iad(p54 p54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = p54Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        p54 p54Var = this.a;
        ((sb5) ((z63) p54Var.f).d).a.post(new qb5(p54Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        p54 p54Var = this.a;
        ((sb5) ((z63) p54Var.f).d).a.post(new qb5(p54Var, i, (byte) 0));
    }
}
