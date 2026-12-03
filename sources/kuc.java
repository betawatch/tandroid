// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class kuc extends VolumeProvider {
    public final /* synthetic */ s04 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kuc(s04 s04Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = s04Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        s04 s04Var = this.a;
        ((l35) ((oo3) s04Var.f).d).a.post(new j35(s04Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        s04 s04Var = this.a;
        ((l35) ((oo3) s04Var.f).d).a.post(new j35(s04Var, i, (byte) 0));
    }
}
