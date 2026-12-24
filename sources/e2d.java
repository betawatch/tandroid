// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class e2d extends VolumeProvider {
    public final /* synthetic */ o14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2d(o14 o14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = o14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        o14 o14Var = this.a;
        ((h65) ((ue3) o14Var.f).d).a.post(new f65(o14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        o14 o14Var = this.a;
        ((h65) ((ue3) o14Var.f).d).a.post(new f65(o14Var, i, (byte) 0));
    }
}
