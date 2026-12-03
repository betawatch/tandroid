// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class kuc extends VolumeProvider {
    public final /* synthetic */ r04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kuc(r04 r04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = r04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        r04 r04Var = this.a;
        ((k35) ((no3) r04Var.f).d).a.post(new i35(r04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        r04 r04Var = this.a;
        ((k35) ((no3) r04Var.f).d).a.post(new i35(r04Var, i, (byte) 0));
    }
}
