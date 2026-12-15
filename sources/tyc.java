// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tyc extends VolumeProvider {
    public final /* synthetic */ o14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tyc(o14 o14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = o14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        o14 o14Var = this.a;
        ((v55) ((lp3) o14Var.f).d).a.post(new t55(o14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        o14 o14Var = this.a;
        ((v55) ((lp3) o14Var.f).d).a.post(new t55(o14Var, i, (byte) 0));
    }
}
