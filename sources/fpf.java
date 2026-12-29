// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fpf extends VolumeProvider {
    public final /* synthetic */ i24 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fpf(i24 i24Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = i24Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        i24 i24Var = this.a;
        ((n75) ((cl2) i24Var.f).d).a.post(new l75(i24Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        i24 i24Var = this.a;
        ((n75) ((cl2) i24Var.f).d).a.post(new l75(i24Var, i, (byte) 0));
    }
}
