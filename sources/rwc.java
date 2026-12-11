// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class rwc extends VolumeProvider {
    public final /* synthetic */ z04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rwc(z04 z04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = z04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        z04 z04Var = this.a;
        ((e55) ((wo3) z04Var.f).d).a.post(new c55(z04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        z04 z04Var = this.a;
        ((e55) ((wo3) z04Var.f).d).a.post(new c55(z04Var, i, (byte) 0));
    }
}
