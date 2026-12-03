// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
