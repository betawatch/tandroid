// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gxf extends VolumeProvider {
    public final /* synthetic */ zy3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gxf(zy3 zy3Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = zy3Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        zy3 zy3Var = this.a;
        ((x25) ((qg2) zy3Var.f).d).a.post(new v25(zy3Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        zy3 zy3Var = this.a;
        ((x25) ((qg2) zy3Var.f).d).a.post(new v25(zy3Var, i, (byte) 0));
    }
}
