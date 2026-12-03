// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class juc extends VolumeProvider {
    public final /* synthetic */ r04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public juc(r04 r04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = r04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        r04 r04Var = this.a;
        ((j35) ((no3) r04Var.f).d).a.post(new h35(r04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        r04 r04Var = this.a;
        ((j35) ((no3) r04Var.f).d).a.post(new h35(r04Var, i, (byte) 0));
    }
}
