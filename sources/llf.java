// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class llf extends VolumeProvider {
    public final /* synthetic */ h24 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public llf(h24 h24Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = h24Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        h24 h24Var = this.a;
        ((m75) ((bl2) h24Var.f).d).a.post(new k75(h24Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        h24 h24Var = this.a;
        ((m75) ((bl2) h24Var.f).d).a.post(new k75(h24Var, i, (byte) 0));
    }
}
