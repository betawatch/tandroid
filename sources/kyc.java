// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class kyc extends VolumeProvider {
    public final /* synthetic */ m14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyc(m14 m14Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = m14Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        m14 m14Var = this.a;
        ((t55) ((jp3) m14Var.f).d).a.post(new r55(m14Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        m14 m14Var = this.a;
        ((t55) ((jp3) m14Var.f).d).a.post(new r55(m14Var, i, (byte) 0));
    }
}
