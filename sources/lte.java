// default package

import android.media.VolumeProvider;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lte extends VolumeProvider {
    public final /* synthetic */ k54 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lte(k54 k54Var, int i, int i2, int i3, String str) {
        super(i, i2, i3, str);
        this.a = k54Var;
    }

    @Override // android.media.VolumeProvider
    public final void onAdjustVolume(int i) {
        k54 k54Var = this.a;
        ((ob5) ((s63) k54Var.f).d).a.post(new mb5(k54Var, i, (byte) 1));
    }

    @Override // android.media.VolumeProvider
    public final void onSetVolumeTo(int i) {
        k54 k54Var = this.a;
        ((ob5) ((s63) k54Var.f).d).a.post(new mb5(k54Var, i, (byte) 0));
    }
}
