// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ixf extends VolumeProvider {
    public final /* synthetic */ o04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ixf(o04 o04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = o04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        o04 o04Var = this.a;
        ((t45) ((oh2) o04Var.f).d).a.post(new r45(o04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        o04 o04Var = this.a;
        ((t45) ((oh2) o04Var.f).d).a.post(new r45(o04Var, i, (byte) 0));
    }
}
