// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class gwc extends VolumeProvider {
    public final /* synthetic */ w04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gwc(w04 w04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = w04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        w04 w04Var = this.a;
        ((z35) ((uo3) w04Var.f).d).a.post(new x35(w04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        w04 w04Var = this.a;
        ((z35) ((uo3) w04Var.f).d).a.post(new x35(w04Var, i, (byte) 0));
    }
}
