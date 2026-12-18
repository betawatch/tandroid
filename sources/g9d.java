// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class g9d extends VolumeProvider {
    public final /* synthetic */ k44 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9d(k44 k44Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = k44Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        k44 k44Var = this.a;
        ((la5) ((re3) k44Var.f).d).a.post(new ja5(k44Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        k44 k44Var = this.a;
        ((la5) ((re3) k44Var.f).d).a.post(new ja5(k44Var, i, (byte) 0));
    }
}
